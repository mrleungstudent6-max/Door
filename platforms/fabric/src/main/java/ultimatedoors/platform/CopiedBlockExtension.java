package ultimatedoors.platform;

import org.jspecify.annotations.Nullable;

import net.minecraft.world.level.block.state.BlockState;

/**
 * A block which needs the tools of the block it is the copy of (see PlayerMixin).
 */
public interface CopiedBlockExtension
{
	/** The state of the original block, null for the blocks which are not copies. */
	@Nullable
	BlockState getCopiedState(BlockState state);
}
