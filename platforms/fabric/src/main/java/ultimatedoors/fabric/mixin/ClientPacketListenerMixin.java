package ultimatedoors.fabric.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.storage.ValueInput;
import ultimatedoors.platform.SyncedBlockEntityExtension;

/** Lets the doors start their animation when the server says that they move. */
@Mixin(ClientPacketListener.class)
public class ClientPacketListenerMixin
{
	@WrapOperation(method = "lambda$handleBlockEntityData$0", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/entity/BlockEntity;loadWithComponents(Lnet/minecraft/world/level/storage/ValueInput;)V"))
	private void ultimatedoors$onPacket(BlockEntity blockEntity, ValueInput input, Operation<Void> original)
	{
		if (blockEntity instanceof SyncedBlockEntityExtension synced)
			synced.onSyncPacket(input);
		else
			original.call(blockEntity, input);
	}
}
