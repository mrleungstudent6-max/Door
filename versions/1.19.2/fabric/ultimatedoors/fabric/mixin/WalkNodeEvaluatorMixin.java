package ultimatedoors.fabric.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraft.world.level.pathfinder.WalkNodeEvaluator;
import ultimatedoors.platform.DoorPathExtension;

/** The tall and short doors are doors for the mobs: this Fabric API can't say it. */
@Mixin(WalkNodeEvaluator.class)
public class WalkNodeEvaluatorMixin
{
	@Inject(method = "getBlockPathTypeRaw", at = @At("HEAD"), cancellable = true)
	private static void ultimatedoors$getDoorPathType(BlockGetter level, BlockPos pos, CallbackInfoReturnable<BlockPathTypes> cir)
	{
		BlockState state = level.getBlockState(pos);
		if (state.getBlock() instanceof DoorPathExtension door)
		{
			BlockPathTypes type = door.getDoorPathType(state);
			if (type != null)
				cir.setReturnValue(type);
		}
	}
}
