package ultimatedoors.platform;

import org.jspecify.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.extensions.IBlockExtension;

/**
 * A block which needs the tools of the block it is the copy of.
 */
public interface CopiedBlockExtension extends IBlockExtension
{
	/** The state of the original block, null for the blocks which are not copies. */
	@Nullable
	BlockState getCopiedState(BlockState state);

	@Override
	default boolean canHarvestBlock(BlockState state, BlockGetter level, BlockPos pos, Player player)
	{
		BlockState copied = getCopiedState(state);
		return copied != null ? copied.canHarvestBlock(level, pos, player) : IBlockExtension.super.canHarvestBlock(state, level, pos, player);
	}
}
