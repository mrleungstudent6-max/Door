package ultimatedoors.platform;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

/**
 * A door made of three blocks.
 */
public interface TallDoorExtension extends DoorPathExtension
{
	BlockPos getLowerThird(BlockState state, BlockPos pos);
}
