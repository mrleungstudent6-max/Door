package ultimatedoors.neoforge.mixin;

import java.util.Set;

import org.spongepowered.asm.mixin.Mixin;

import com.fizzware.dramaticdoors.blocks.TallDoorBlock;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.extensions.IBlockExtension;
import net.neoforged.neoforge.common.util.BlockRelocability;
import ultimatedoors.platform.TallDoorExtension;

/** The three blocks can only be moved together. */
@Mixin(TallDoorBlock.class)
public abstract class TallDoorBlockMixin implements IBlockExtension, TallDoorExtension
{
	@Override
	public BlockRelocability getRelocability(LevelReader level, BlockPos pos, BlockState state)
	{
		if (state.is(Tags.Blocks.RELOCATION_NOT_SUPPORTED))
			return BlockRelocability.No.INSTANCE;
		BlockPos lower = getLowerThird(state, pos);
		return new BlockRelocability.Multiblock(Set.of(lower, lower.above(), lower.above(2)));
	}
}
