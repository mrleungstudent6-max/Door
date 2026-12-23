package ultimatedoors.platform;

import java.util.Optional;

import org.jspecify.annotations.Nullable;

import nadiendev.malisiscorerevived.multiblock.IMultiBlockController;
import nadiendev.malisiscorerevived.multiblock.MultiBlockPartBlock;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.common.extensions.IBlockExtension;
import net.minecraft.world.level.block.sounds.BlockSoundSet;

/**
 * A part of a multi block, which behaves like the block which controls it.
 */
public interface MultiBlockPartExtension extends IBlockExtension
{
	@Override
	default boolean isLadder(BlockState state, LevelReader level, BlockPos pos, LivingEntity entity)
	{
		BlockPos origin = MultiBlockPartBlock.getControllerPos(level, pos);
		if (origin == null)
			return false;
		BlockState originState = level.getBlockState(origin);
		return ((IMultiBlockController) originState.getBlock()).isPartLadder(originState, level, origin, pos, entity);
	}

	@Override
	default float getExplosionResistance(BlockState state, BlockGetter level, BlockPos pos, Explosion explosion)
	{
		BlockPos origin = MultiBlockPartBlock.getControllerPos(level, pos);
		if (origin == null)
			return IBlockExtension.super.getExplosionResistance(state, level, pos, explosion);
		return level.getBlockState(origin).getExplosionResistance(level, origin, explosion);
	}

	@Override
	default Optional<ResourceKey<BlockSoundSet>> getSounds(BlockState state, LevelReader level, BlockPos pos, @Nullable Entity entity)
	{
		BlockPos origin = MultiBlockPartBlock.getControllerPos(level, pos);
		if (origin == null)
			return IBlockExtension.super.getSounds(state, level, pos, entity);
		return level.getBlockState(origin).getSoundsKey(level, origin, entity);
	}
}
