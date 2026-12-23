package ultimatedoors.platform;

import java.util.Set;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.util.BlockRelocability;

/**
 * A door made of three blocks, which can only be moved together.
 */
public interface TallDoorExtension extends DoorPathExtension
{
	BlockPos getLowerThird(BlockState state, BlockPos pos);

	@Override
	default BlockRelocability getRelocability(LevelReader level, BlockPos pos, BlockState state)
	{
		if (state.is(Tags.Blocks.RELOCATION_NOT_SUPPORTED))
			return BlockRelocability.No.INSTANCE;
		BlockPos lower = getLowerThird(state, pos);
		return new BlockRelocability.Multiblock(Set.of(lower, lower.above(), lower.above(2)));
	}
}
