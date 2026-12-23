package ultimatedoors.vanilla.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.llamalad7.mixinextras.sugar.Local;

import nadiendev.malisiscorerevived.multiblock.MultiBlockPartBlock;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;

/**
 * The particles of the parts of a multi block are the ones of the block which controls them.
 */
@Mixin(ClientLevel.class)
public class MultiBlockPartEffectsMixin
{
	@ModifyVariable(method = "addDestroyBlockEffect", at = @At("HEAD"), argsOnly = true)
	private BlockState ultimatedoors$useController(BlockState state, @Local(argsOnly = true) BlockPos pos)
	{
		if (!(state.getBlock() instanceof MultiBlockPartBlock))
			return state;
		ClientLevel level = (ClientLevel) (Object) this;
		BlockPos origin = MultiBlockPartBlock.getControllerPos(level, pos);
		return origin != null ? level.getBlockState(origin) : state;
	}

	@Inject(method = "addBreakingParticles", at = @At("HEAD"), cancellable = true)
	private void ultimatedoors$noBreakingParticles(BlockPos pos, Direction direction, BlockState state, CallbackInfo info)
	{
		if (state.getBlock() instanceof MultiBlockPartBlock)
			info.cancel();
	}
}
