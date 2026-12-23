package ultimatedoors.platform;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.PathType;

/**
 * A block which is a door for the mobs which look for their way. Given to the LandPathTypeRegistry when the blocks are registered.
 */
public interface DoorPathExtension
{
	PathType getDoorPathType(BlockState state);
}
