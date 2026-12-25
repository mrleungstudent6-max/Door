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
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

/**
 * How the closed model of a door has to move to become its open model.<br>
 * It is deduced from the two models rather than written down for each of the 400 kinds of doors : if the panel has turned, the door
 * rotates around the hinge which leads to the open model ; otherwise it slides by the distance between the two models. The hinges of the
 * doors are vertical, the ones of the trapdoors are horizontal.
 *
 * @param axis what it rotates around, null if it slides
 */
public record DoorMotion(Direction.Axis axis, float x, float y, float z, float angle)
{
	/** Half the width of a door panel : where the hinges are. */
	private static final float HINGE = 1.5F / 16;
	private static final float TOLERANCE = 0.02F;
	private static final Direction.Axis[] AXES = Direction.Axis.values();

	private static final Map<BlockState, DoorMotion> CACHE = new ConcurrentHashMap<>();
	private static final DoorMotion NONE = new DoorMotion(null, 0, 0, 0, 0);

	/** The bounds of a model : x, y and z. */
	private record Bounds(float[] min, float[] max)
	{
		static @Nullable Bounds of(BlockState state)
		{
			List<BakedQuad> quads = RenderUtils.getQuads(state);
			if (quads.isEmpty())
				return null;
			float[] min = { Float.MAX_VALUE, Float.MAX_VALUE, Float.MAX_VALUE };
			float[] max = { -Float.MAX_VALUE, -Float.MAX_VALUE, -Float.MAX_VALUE };
			for (BakedQuad quad : quads)
			{
				for (int i = 0; i < 4; i++)
				{
					Vector3fc p = quad.position(i);
					include(min, max, 0, p.x());
					include(min, max, 1, p.y());
					include(min, max, 2, p.z());
				}
			}
			return new Bounds(min, max);
		}

		private static void include(float[] min, float[] max, int axis, float value)
		{
			min[axis] = Math.min(min[axis], value);
			max[axis] = Math.max(max[axis], value);
		}

		float center(int axis)
		{
			return (min[axis] + max[axis]) / 2;
		}

		float distance(Bounds other)
		{
			float distance = 0;
			for (int i = 0; i < 3; i++)
				distance += Math.abs(min[i] - other.min[i]) + Math.abs(max[i] - other.max[i]);
			return distance;
		}

		Bounds move(float x, float y, float z)
		{
			return new Bounds(new float[] { min[0] + x, min[1] + y, min[2] + z }, new float[] { max[0] + x, max[1] + y, max[2] + z });
		}

		/** A rotation of 90 degrees around an axis which goes through the pivot. */
		Bounds rotate(int axis, float[] pivot, boolean positive)
		{
			//b' = -c, c' = b for the positive one, where axis, b and c are x, y and z or what comes from turning them
			int b = (axis + 1) % 3, c = (axis + 2) % 3;
			float s = positive ? 1 : -1;
			float b1 = pivot[b] - s * (min[c] - pivot[c]), b2 = pivot[b] - s * (max[c] - pivot[c]);
			float c1 = pivot[c] + s * (min[b] - pivot[b]), c2 = pivot[c] + s * (max[b] - pivot[b]);
			float[] newMin = min.clone(), newMax = max.clone();
			newMin[b] = Math.min(b1, b2);
			newMax[b] = Math.max(b1, b2);
			newMin[c] = Math.min(c1, c2);
			newMax[c] = Math.max(c1, c2);
			return new Bounds(newMin, newMax);
		}
	}

	public boolean rotates()
	{
		return axis != null;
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

		float dx = open.center(0) - closed.center(0), dy = open.center(1) - closed.center(1), dz = open.center(2) - closed.center(2);
		float best = closed.move(dx, dy, dz).distance(open);
		DoorMotion motion = Math.abs(dx) + Math.abs(dy) + Math.abs(dz) < TOLERANCE ? NONE : new DoorMotion(null, dx, dy, dz, 0);

		//the rotation has to be better than the slide, not only as good
		best -= TOLERANCE;
		boolean trapdoor = closedState.getBlock() instanceof TrapDoorBlock;
		for (Direction.Axis axis : AXES)
		{
			if (axis.isHorizontal() != trapdoor)
				continue;
			int a = axis.ordinal();
			for (float b : new float[] { HINGE, 1 - HINGE })
				for (float c : new float[] { HINGE, 1 - HINGE })
					for (boolean positive : new boolean[] { true, false })
					{
						float[] pivot = { 0.5F, 0.5F, 0.5F };
						pivot[(a + 1) % 3] = b;
						pivot[(a + 2) % 3] = c;
						float distance = closed.rotate(a, pivot, positive).distance(open);
						if (distance < best)
						{
							best = distance;
							motion = new DoorMotion(axis, pivot[0] - 0.5F, pivot[1] - 0.5F, pivot[2] - 0.5F, positive ? 90 : -90);
						}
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
		Bounds end = axis != null	? closed.rotate(axis.ordinal(), new float[] { x + 0.5F, y + 0.5F, z + 0.5F }, angle > 0)
									: closed.move(x, y, z);
		return end.distance(open);
	}

	/**
	 * The animation of Malisis Doors for this motion, from the center of the block.
	 */
	public Transformation<?> transformation(boolean opening, int duration)
	{
		Transformation<?> transformation = axis != null	? new Rotation(angle)	.aroundAxis(axis == Direction.Axis.X ? 1 : 0, axis == Direction.Axis.Y ? 1 : 0, axis == Direction.Axis.Z ? 1 : 0)
																				.offset(x, y, z)
														: new Translation(0, 0, 0, x, y, z);
		return transformation.reversed(!opening).forTicks(duration);
	}
}
