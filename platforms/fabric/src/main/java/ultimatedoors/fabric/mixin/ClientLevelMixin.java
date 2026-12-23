package ultimatedoors.fabric.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import com.llamalad7.mixinextras.sugar.Local;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import ultimatedoors.fabric.MultiBlockParts;

/** The sound of a part of a multi block which is being mined. */
@Mixin(ClientLevel.class)
public class ClientLevelMixin
{
	@ModifyVariable(method = "playBreakingSound", at = @At("HEAD"), argsOnly = true)
	private BlockState ultimatedoors$useController(BlockState state, @Local(argsOnly = true) BlockPos pos)
	{
		return MultiBlockParts.getController((ClientLevel) (Object) this, pos, state);
	}
}
