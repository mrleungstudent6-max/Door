package ultimatedoors.fabric;

import nadiendev.malisiscorerevived.multiblock.MultiBlockPartBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;

/**
 * The parts of the multi blocks behave like the block which controls them. The other mod loaders give the position to the methods of the
 * blocks ; on Fabric the state is replaced where the game uses it.
 */
public final class MultiBlockParts
{
	/** The state of the controller when the block is a part, else the same state. */
	public static BlockState getController(BlockGetter level, BlockPos pos, BlockState state)
	{
		if (!(state.getBlock() instanceof MultiBlockPartBlock))
			return state;
		BlockPos origin = MultiBlockPartBlock.getControllerPos(level, pos);
		return origin != null ? level.getBlockState(origin) : state;
	}

	private MultiBlockParts()
	{}
}
