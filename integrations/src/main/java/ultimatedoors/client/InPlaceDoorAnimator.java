package ultimatedoors.client;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.jspecify.annotations.Nullable;

import com.fizzware.dramaticdoors.DramaticDoors;
import com.fizzware.dramaticdoors.blocks.ShortDoorBlock;
import com.fizzware.dramaticdoors.blocks.TallDoorBlock;
import com.mcwdoors.kikoz.MacawsDoors;
import com.mcwdoors.kikoz.objects.GarageDoor;
import com.mojang.blaze3d.vertex.PoseStack;

import nadiendev.malisiscorerevived.animation.Transformable;
import nadiendev.malisiscorerevived.animation.Transformation;
import nadiendev.malisiscorerevived.client.render.RecordingBufferSource;
import nadiendev.malisiscorerevived.client.render.RenderUtils;
import nadiendev.malisisdoorsrevived.config.MalisisDoorsConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.block.BlockAndTintGetter;
import net.minecraft.client.renderer.block.dispatch.BlockStateModel;
import net.minecraft.client.renderer.block.dispatch.BlockStateModelPart;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.Vec3;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.ModelEvent;
import net.neoforged.neoforge.client.event.SubmitCustomGeometryEvent;
import net.neoforged.neoforge.client.model.DelegateBlockStateModel;
import net.neoforged.neoforge.common.NeoForge;

/**
 * Plays the animations of Malisis Doors on the doors of Macaw's Doors and Dramatic Doors, without touching the blocks : no copies, no
 * block entities, nothing saved in the world and nothing sent by the server.<br>
 * When a door is seen opening or closing, its model is taken out of the chunk for the time of the animation, and a moving one is drawn
 * instead.<br>
 * Every block of a door is animated on its own. As they all get the same motion at the same time the door moves as one, whether it is
 * made of one, two or three blocks, and there is no link between them to break when one is destroyed.
 */
public class InPlaceDoorAnimator
{
	/** Same as the vanilla doors in Malisis Doors. */
	public static final int ROTATION_TIME = 6;
	public static final int SLIDING_TIME = 8;
	/** The chunk may never be drawn again : don't wait for it longer than this. */
	private static final int MAX_WAIT = 40;

	private static final Map<BlockPos, Animation> ANIMATIONS = new ConcurrentHashMap<>();
	private static int ticks;
	private static @Nullable ClientLevel currentLevel;

	private static final class Animation
	{
		final BlockState closedState;
		final DoorMotion motion;
		final boolean opening;
		final float start;
		final int duration;
		/** Whether the real model is out of the chunk. Read by the threads which build the chunks. */
		volatile boolean hidden = true;
		/** Whether the chunk was built with the real model since it's not hidden anymore. */
		volatile boolean backInChunk;
		int endTick;

		Animation(BlockState closedState, DoorMotion motion, boolean opening, float start, int duration)
		{
			this.closedState = closedState;
			this.motion = motion;
			this.opening = opening;
			this.start = start;
			this.duration = duration;
		}
	}

	public static void init(IEventBus modEventBus)
	{
		modEventBus.addListener(InPlaceDoorAnimator::wrapModels);
		NeoForge.EVENT_BUS.addListener(InPlaceDoorAnimator::tick);
		NeoForge.EVENT_BUS.addListener(InPlaceDoorAnimator::render);
	}

	/**
	 * Whether the block is a door which this class animates.
	 */
	public static boolean isAnimated(Block block)
	{
		if (block instanceof TallDoorBlock || block instanceof ShortDoorBlock)
			return MalisisDoorsConfig.isAnimatedInPlace(DramaticDoors.MOD_ID);
		return isMacawDoor(block) && MalisisDoorsConfig.isAnimatedInPlace(MacawsDoors.MOD_ID);
	}

	private static boolean isMacawDoor(Block block)
	{
		return block instanceof DoorBlock && BuiltInRegistries.BLOCK.getKey(block).getNamespace().equals(MacawsDoors.MOD_ID);
	}

	public static boolean isAnimating(BlockPos pos)
	{
		return ANIMATIONS.containsKey(pos);
	}

	static int ticks()
	{
		return ticks;
	}

	static float partialTick()
	{
		return Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);
	}

	/**
	 * A block of the client level changed (not called for the chunks which are received, so there are no animations for them).
	 */
	public static void onBlockChanged(ClientLevel level, BlockPos pos, BlockState old, BlockState current)
	{
		if (old == current)
			return;
		if (level != currentLevel)
			clear(level);

		if (old.getBlock() instanceof GarageDoor || current.getBlock() instanceof GarageDoor)
		{
			GarageDoorAnimator.onBlockChanged(level, pos, old, current);
			return;
		}

		Block block = current.getBlock();
		if (block != old.getBlock() || !current.hasProperty(BlockStateProperties.OPEN))
		{
			ANIMATIONS.remove(pos);
			return;
		}
		boolean opening = current.getValue(BlockStateProperties.OPEN);
		if (opening == old.getValue(BlockStateProperties.OPEN) || !isAnimated(block))
			return;
		DoorMotion motion = DoorMotion.of(current);
		if (motion == null)
			return;

		int duration = motion.rotates() ? ROTATION_TIME : SLIDING_TIME;
		float now = ticks + partialTick();
		Animation previous = ANIMATIONS.get(pos);
		if (previous != null && previous.opening != opening)
		{
			//turned back halfway : start from where the door is
			float elapsed = Math.min(now - previous.start, duration);
			now -= duration - elapsed;
		}
		ANIMATIONS.put(pos.immutable(), new Animation(current.setValue(BlockStateProperties.OPEN, false), motion, opening, now, duration));
	}

	static void clear(@Nullable ClientLevel level)
	{
		currentLevel = level;
		ANIMATIONS.clear();
		GarageDoorAnimator.clear();
	}

	static void rebuildChunk(ClientLevel level, BlockPos pos)
	{
		BlockState state = level.getBlockState(pos);
		level.sendBlockUpdated(pos, state, state, Block.UPDATE_IMMEDIATE);
	}

	private static void tick(ClientTickEvent.Post event)
	{
		Minecraft minecraft = Minecraft.getInstance();
		if (minecraft.isPaused())
			return;
		ticks++;
		if (minecraft.level != currentLevel)
			clear(minecraft.level);
		if (currentLevel == null)
			return;

		ANIMATIONS.forEach((pos, animation) -> {
			if (animation.hidden)
			{
				if (ticks - animation.start < animation.duration)
					return;
				//the real model goes back in the chunk, the moving one stays there until it is visible
				animation.hidden = false;
				animation.endTick = ticks;
				rebuildChunk(currentLevel, pos);
			}
			else if (animation.backInChunk ? ticks - animation.endTick > 2 : ticks - animation.endTick > MAX_WAIT)
				ANIMATIONS.remove(pos, animation);
		});
		GarageDoorAnimator.tick(currentLevel);
	}

	private static void render(SubmitCustomGeometryEvent event)
	{
		ClientLevel level = Minecraft.getInstance().level;
		if (level == null || level != currentLevel)
			return;

		PoseStack poseStack = event.getPoseStack();
		RecordingBufferSource buffer = new RecordingBufferSource();
		Vec3 camera = event.getLevelRenderState().cameraRenderState.pos;
		float now = ticks + partialTick();

		ANIMATIONS.forEach((pos, animation) -> {
			poseStack.pushPose();
			poseStack.translate(pos.getX() - camera.x, pos.getY() - camera.y, pos.getZ() - camera.z);
			Transformable transformable = Transformable.centered(poseStack);
			Transformation<?> transformation = animation.motion.transformation(animation.opening, animation.duration);
			transformation.transform(transformable, now - animation.start);
			poseStack.translate(-0.5F, -0.5F, -0.5F);
			RenderUtils.renderBlockState(poseStack, buffer, animation.closedState, level, pos, LightCoordsUtil.getLightCoords(level, pos), OverlayTexture.NO_OVERLAY);
			poseStack.popPose();
		});
		GarageDoorAnimator.render(level, poseStack, buffer, camera, now);
		buffer.submit(event.getSubmitNodeCollector());
	}

	private static void wrapModels(ModelEvent.ModifyBakingResult event)
	{
		DoorMotion.clearCache();
		event.getBakingResult().blockStateModels().replaceAll((state, model) -> {
			Block block = state.getBlock();
			if (block instanceof TallDoorBlock || block instanceof ShortDoorBlock || block instanceof GarageDoor || isMacawDoor(block))
				return new HideableModel(model);
			return model;
		});
	}

	/**
	 * The model of a door, which is not in the chunk while the door is moving.
	 */
	private static class HideableModel extends DelegateBlockStateModel
	{
		HideableModel(BlockStateModel delegate)
		{
			super(delegate);
		}

		@Override
		public void collectParts(BlockAndTintGetter level, BlockPos pos, BlockState state, RandomSource random, List<BlockStateModelPart> parts)
		{
			if (state.getBlock() instanceof GarageDoor)
			{
				if (GarageDoorAnimator.isHidden(pos))
					return;
			}
			else
			{
				Animation animation = ANIMATIONS.get(pos);
				if (animation != null)
				{
					if (animation.hidden)
						return;
					animation.backInChunk = true;
				}
			}
			super.collectParts(level, pos, state, random, parts);
		}
	}
}
