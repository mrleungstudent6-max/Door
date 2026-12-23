package ultimatedoors.client;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;

import com.mcwdoors.kikoz.MacawsDoors;
import com.mcwdoors.kikoz.objects.GarageDoor;
import com.mcwdoors.kikoz.objects.GarageDoor.GaragePart;
import com.mojang.blaze3d.vertex.PoseStack;

import nadiendev.malisiscorerevived.client.render.RecordingBufferSource;
import nadiendev.malisiscorerevived.client.render.RenderUtils;
import nadiendev.malisisdoorsrevived.config.MalisisDoorsConfig;
import net.minecraft.client.model.geom.builders.UVPair;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.core.BlockPos;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

/**
 * The garage doors and the portcullises of Macaw's Doors : the curtain is made of blocks which appear and disappear under a box. Here
 * it slides out of the box, and back in it.
 */
class GarageDoorAnimator
{
	private static final int TICKS_PER_BLOCK = 4;
	private static final int MAX_TIME = 30;

	/** One for each column of blocks. The key is the position of the box. */
	private static final Map<BlockPos, Animation> ANIMATIONS = new ConcurrentHashMap<>();

	/** The blocks of the curtains which changed, and what the curtain is made of. */
	private static final Map<BlockPos, BlockState> PENDING = new ConcurrentHashMap<>();

	private static final class Animation
	{
		final BlockState curtain;
		final boolean opening;
		float start;
		volatile int length;
		volatile boolean hidden = true;
		int endTick;

		Animation(BlockState curtain, boolean opening, float start)
		{
			this.curtain = curtain;
			this.opening = opening;
			this.start = start;
		}

		int duration()
		{
			return Math.clamp((long) length * TICKS_PER_BLOCK, 1, MAX_TIME);
		}

		/** How much of the curtain is out of the box, in blocks. */
		float extension(float now)
		{
			float completion = Math.clamp((now - start) / duration(), 0, 1);
			return length * (opening ? 1 - completion : completion);
		}
	}


	static void clear()
	{
		ANIMATIONS.clear();
		PENDING.clear();
	}

	private static boolean isCurtain(BlockState state)
	{
		return state.getBlock() instanceof GarageDoor && state.getValue(GarageDoor.PART) != GaragePart.TOP;
	}

	/**
	 * The box and the blocks of the curtain can come in any order : they are only looked at once they have all been received.
	 */
	static void onBlockChanged(ClientLevel level, BlockPos pos, BlockState old, BlockState current)
	{
		boolean opening = isCurtain(old) && current.isAir();
		boolean closing = isCurtain(current) && !isCurtain(old);
		if (!opening && !closing || !MalisisDoorsConfig.isAnimatedInPlace(MacawsDoors.MOD_ID))
			return;
		PENDING.put(pos.immutable(), opening ? old : current);
	}

	/** Starts the animations of the curtains which changed since the last frame. */
	private static void startPending(ClientLevel level, float now)
	{
		if (PENDING.isEmpty())
			return;
		Map<BlockPos, Animation> started = new HashMap<>();
		PENDING.forEach((pos, curtain) -> {
			boolean opening = level.getBlockState(pos).isAir();
			BlockPos box = findBox(level, pos, curtain);
			//a player can also break the curtain
			if (box == null || level.getBlockState(box).getValue(GarageDoor.OPEN) != opening)
			{
				if (!opening)
					InPlaceDoorAnimator.rebuildChunk(level, pos);
				return;
			}
			Animation animation = started.computeIfAbsent(box, key -> new Animation(curtain, opening, now));
			animation.length = Math.max(animation.length, box.getY() - pos.getY());
		});
		started.forEach((box, animation) -> {
			Animation before = ANIMATIONS.get(box);
			if (before != null && before.hidden && before.opening != animation.opening)
			{
				//turned back halfway : start from where the curtain is
				float completion = Math.min(1, before.extension(now) / animation.length);
				animation.start = now - (animation.opening ? 1 - completion : completion) * animation.duration();
			}
			ANIMATIONS.put(box, animation);
		});
		PENDING.clear();
	}

	/** The box above : there can only be the curtain, or the air it leaves, between the two. */
	private static @Nullable BlockPos findBox(ClientLevel level, BlockPos pos, BlockState curtain)
	{
		BlockPos.MutableBlockPos above = pos.mutable();
		while (level.isInsideBuildHeight(above.move(0, 1, 0).getY()))
		{
			BlockState state = level.getBlockState(above);
			if (state.is(curtain.getBlock()) && state.getValue(GarageDoor.PART) == GaragePart.TOP)
				return above.immutable();
			if (!state.isAir() && !isCurtain(state))
				return null;
		}
		return null;
	}

	static boolean isHidden(BlockPos pos)
	{
		if (PENDING.containsKey(pos))
			return true;
		for (Map.Entry<BlockPos, Animation> entry : ANIMATIONS.entrySet())
		{
			BlockPos box = entry.getKey();
			Animation animation = entry.getValue();
			if (animation.hidden && box.getX() == pos.getX() && box.getZ() == pos.getZ() && pos.getY() < box.getY() && pos.getY() >= box.getY() - animation.length)
				return true;
		}
		return false;
	}

	static void tick(ClientLevel level)
	{
		startPending(level, InPlaceDoorAnimator.ticks());
		ANIMATIONS.forEach((box, animation) -> {
			int ticks = InPlaceDoorAnimator.ticks();
			if (!(level.getBlockState(box).getBlock() instanceof GarageDoor))
				end(level, box, animation, ticks, 0);
			else if (animation.hidden)
			{
				if (ticks - animation.start >= animation.duration())
					end(level, box, animation, ticks, animation.opening ? 0 : 5);
			}
			else if (ticks > animation.endTick)
				ANIMATIONS.remove(box, animation);
		});
	}

	private static void end(ClientLevel level, BlockPos box, Animation animation, int ticks, int delay)
	{
		if (animation.hidden)
		{
			animation.hidden = false;
			animation.endTick = ticks + delay;
			for (int i = 1; i <= animation.length; i++)
				InPlaceDoorAnimator.rebuildChunk(level, box.below(i));
		}
		if (delay == 0)
			ANIMATIONS.remove(box, animation);
	}

	static void render(ClientLevel level, PoseStack poseStack, RecordingBufferSource buffer, Vec3 camera, float now)
	{
		startPending(level, now);
		ANIMATIONS.forEach((box, animation) -> {
			float hiddenLength = animation.length - animation.extension(now);
			List<BakedQuad> quads = RenderUtils.getQuads(animation.curtain);
			//where the curtain comes out : the box is smaller when it's open
			float exit = (float) RenderUtils.getQuads(level.getBlockState(box)).stream().mapToDouble(GarageDoorAnimator::bottom).min().orElse(0);
			for (int i = 0; i <= animation.length; i++)
			{
				float y = hiddenLength - i;
				//this one is still in the box
				if (y >= exit)
					continue;
				BlockPos pos = box.below(Math.max(1, (int) Math.floor(-y)));
				poseStack.pushPose();
				poseStack.translate(box.getX() - camera.x, box.getY() + y - camera.y, box.getZ() - camera.z);
				RenderUtils.renderModel(poseStack,
										buffer,
										animation.curtain,
										y + 1 > exit ? clip(quads, exit - y) : quads,
										level,
										pos,
										LightCoordsUtil.getLightCoords(level, pos),
										OverlayTexture.NO_OVERLAY,
										1,
										null);
				poseStack.popPose();
			}
		});
	}

	private static float bottom(BakedQuad quad)
	{
		return Math.min(Math.min(quad.position(0).y(), quad.position(1).y()), Math.min(quad.position(2).y(), quad.position(3).y()));
	}

	/**
	 * Cuts what is above the height.
	 */
	private static List<BakedQuad> clip(List<BakedQuad> quads, float height)
	{
		List<BakedQuad> result = new ArrayList<>(quads.size());
		for (BakedQuad quad : quads)
		{
			Vector3fc[] positions = new Vector3fc[4];
			long[] uvs = new long[4];
			int above = 0;
			for (int i = 0; i < 4; i++)
			{
				positions[i] = quad.position(i);
				uvs[i] = quad.packedUV(i);
				if (positions[i].y() <= height)
					continue;
				above++;
				//the vertical edge of this vertex
				int other = quad.position(i + 1 & 3).y() <= height ? i + 1 & 3 : i + 3 & 3;
				Vector3fc low = quad.position(other);
				if (low.y() > height)
					continue;
				float t = (height - low.y()) / (positions[i].y() - low.y());
				float u = UVPair.unpackU(quad.packedUV(other));
				float v = UVPair.unpackV(quad.packedUV(other));
				uvs[i] = UVPair.pack(u + (UVPair.unpackU(uvs[i]) - u) * t, v + (UVPair.unpackV(uvs[i]) - v) * t);
				positions[i] = new Vector3f(low).lerp(positions[i], t);
			}
			if (above == 0)
				result.add(quad);
			else if (above < 4)
				result.add(new BakedQuad(	positions[0],
											positions[1],
											positions[2],
											positions[3],
											uvs[0],
											uvs[1],
											uvs[2],
											uvs[3],
											quad.direction(),
											quad.materialInfo(),
											quad.bakedNormals(),
											quad.bakedColors()));
		}
		return result;
	}
}
