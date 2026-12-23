package ultimatedoors.platform;

import org.jspecify.annotations.Nullable;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.PathType;
import net.neoforged.neoforge.common.extensions.IBlockExtension;

/**
 * A block which is a door for the mobs which look for their way.
 */
public interface DoorPathExtension extends IBlockExtension
{
	PathType getDoorPathType(BlockState state);

	@Override
	default @Nullable PathType getBlockPathType(BlockState state, BlockGetter level, BlockPos pos, @Nullable Mob mob)
	{
		return getDoorPathType(state);
	}
}
