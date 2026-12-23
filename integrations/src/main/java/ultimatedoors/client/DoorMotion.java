package ultimatedoors.client;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.joml.Vector3fc;
import org.jspecify.annotations.Nullable;

import nadiendev.malisiscorerevived.animation.Rotation;
import nadiendev.malisiscorerevived.animation.Transformation;
import nadiendev.malisiscorerevived.animation.Translation;
import nadiendev.malisiscorerevived.client.render.RenderUtils;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

/**
 * How the closed model of a door has to move to become its open model.<br>
 * It is deduced from the two models rather than written down for each of the 400 kinds of doors : if the panel has turned, the door
 * rotates around the hinge which leads to the open model ; otherwise it slides by the distance between the two models.
 */
public record DoorMotion(boolean rotates, float x, float z, float angle)
{
	/** Half the width of a door panel : where the hinges are. */
	private static final float HINGE = 1.5F / 16;
	private static final float TOLERANCE = 0.02F;

	private static final Map<BlockState, DoorMotion> CACHE = new ConcurrentHashMap<>();
	private static final DoorMotion NONE = new DoorMotion(false, 0, 0, 0);

	/** The horizontal bounds of a model. */
	private record Bounds(float minX, float minZ, float maxX, float maxZ)
	{
		static @Nullable Bounds of(BlockState state)
		{
			List<BakedQuad> quads = RenderUtils.getQuads(state);
			if (quads.isEmpty())
				return null;
			float minX = Float.MAX_VALUE, minZ = Float.MAX_VALUE, maxX = -Float.MAX_VALUE, maxZ = -Float.MAX_VALUE;
			for (BakedQuad quad : quads)
			{
				for (int i = 0; i < 4; i++)
				{
					Vector3fc p = quad.position(i);
					minX = Math.min(minX, p.x());
					minZ = Math.min(minZ, p.z());
					maxX = Math.max(maxX, p.x());
					maxZ = Math.max(maxZ, p.z());
				}
			}
			return new Bounds(minX, minZ, maxX, maxZ);
		}

		float distance(Bounds other)
		{
			return Math.abs(minX - other.minX) + Math.abs(minZ - other.minZ) + Math.abs(maxX - other.maxX) + Math.abs(maxZ - other.maxZ);
		}

		Bounds move(float x, float z)
		{
			return new Bounds(minX + x, minZ + z, maxX + x, maxZ + z);
		}

		/** A rotation of 90 degrees around a vertical axis. */
		Bounds rotate(float pivotX, float pivotZ, boolean positive)
		{
			//x' = z, z' = -x for the positive one
			float s = positive ? 1 : -1;
			float x1 = pivotX + s * (minZ - pivotZ), x2 = pivotX + s * (maxZ - pivotZ);
			float z1 = pivotZ - s * (minX - pivotX), z2 = pivotZ - s * (maxX - pivotX);
			return new Bounds(Math.min(x1, x2), Math.min(z1, z2), Math.max(x1, x2), Math.max(z1, z2));
		}
	}

	/**
	 * @param state the door, open or closed
	 * @return its motion, or null if it doesn't move
	 */
	public static @Nullable DoorMotion of(BlockState state)
	{
		DoorMotion motion = CACHE.computeIfAbsent(state.setValue(BlockStateProperties.OPEN, false), DoorMotion::compute);
		return motion == NONE ? null : motion;
	}

	/** The models were reloaded. */
	public static void clearCache()
	{
		CACHE.clear();
	}

	private static DoorMotion compute(BlockState closedState)
	{
		Bounds closed = Bounds.of(closedState);
		Bounds open = Bounds.of(closedState.setValue(BlockStateProperties.OPEN, true));
		if (closed == null || open == null)
			return NONE;

		float dx = (open.minX + open.maxX - closed.minX - closed.maxX) / 2;
		float dz = (open.minZ + open.maxZ - closed.minZ - closed.maxZ) / 2;
		float best = closed.move(dx, dz).distance(open);
		DoorMotion motion = Math.abs(dx) + Math.abs(dz) < TOLERANCE ? NONE : new DoorMotion(false, dx, dz, 0);

		//the rotation has to be better than the slide, not only as good
		best -= TOLERANCE;
		for (float x : new float[] { HINGE, 1 - HINGE })
			for (float z : new float[] { HINGE, 1 - HINGE })
				for (boolean positive : new boolean[] { true, false })
				{
					float distance = closed.rotate(x, z, positive).distance(open);
					if (distance < best)
					{
						best = distance;
						motion = new DoorMotion(true, x - 0.5F, z - 0.5F, positive ? 90 : -90);
					}
				}
		return motion;
	}

	/**
	 * How far the end of the motion is from the open model (0 : exactly on it).
	 */
	public float error(BlockState state)
	{
		Bounds closed = Bounds.of(state.setValue(BlockStateProperties.OPEN, false));
		Bounds open = Bounds.of(state.setValue(BlockStateProperties.OPEN, true));
		if (closed == null || open == null)
			return 0;
		return (rotates ? closed.rotate(x + 0.5F, z + 0.5F, angle > 0) : closed.move(x, z)).distance(open);
	}

	/**
	 * The animation of Malisis Doors for this motion, from the center of the block.
	 */
	public Transformation<?> transformation(boolean opening, int duration)
	{
		Transformation<?> transformation = rotates	? new Rotation(angle).aroundAxis(0, 1, 0).offset(x, 0, z)
													: new Translation(0, 0, 0, x, 0, z);
		return transformation.reversed(!opening).forTicks(duration);
	}
}
