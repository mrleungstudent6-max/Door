package ultimatedoors.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;
import ultimatedoors.client.InPlaceDoorAnimator;

@Mixin(ClientLevel.class)
public class ClientLevelMixin
{
	//before the chunk is built again
	@Inject(method = "sendBlockUpdated", at = @At("HEAD"))
	private void ultimatedoors$animateDoors(BlockPos pos, BlockState old, BlockState current, int updateFlags, CallbackInfo info)
	{
		InPlaceDoorAnimator.onBlockChanged((ClientLevel) (Object) this, pos, old, current);
	}
}
