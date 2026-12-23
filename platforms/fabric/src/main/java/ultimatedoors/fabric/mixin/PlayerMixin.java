package ultimatedoors.fabric.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import ultimatedoors.platform.CopiedBlockExtension;

/** The copies of a block need the same tools as the original. */
@Mixin(Player.class)
public class PlayerMixin
{
	@ModifyVariable(method = "hasCorrectToolForDrops", at = @At("HEAD"), argsOnly = true)
	private BlockState ultimatedoors$useOriginal(BlockState state)
	{
		BlockState copied = state.getBlock() instanceof CopiedBlockExtension block ? block.getCopiedState(state) : null;
		return copied != null ? copied : state;
	}
}
