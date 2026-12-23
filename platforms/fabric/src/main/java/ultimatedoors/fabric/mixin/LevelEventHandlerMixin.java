package ultimatedoors.fabric.mixin;

import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;

import net.minecraft.client.renderer.LevelEventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.level.block.state.BlockState;
import ultimatedoors.fabric.MultiBlockParts;

/** The sound and the particles of a part of a multi block which is destroyed. */
@Mixin(LevelEventHandler.class)
public class LevelEventHandlerMixin
{
	@Shadow
	@Final
	private ClientLevel level;

	@ModifyExpressionValue(method = "levelEvent", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/Block;stateById(I)Lnet/minecraft/world/level/block/state/BlockState;"))
	private BlockState ultimatedoors$useController(BlockState state, @Local(argsOnly = true) BlockPos pos)
	{
		return MultiBlockParts.getController(level, pos, state);
	}
}
