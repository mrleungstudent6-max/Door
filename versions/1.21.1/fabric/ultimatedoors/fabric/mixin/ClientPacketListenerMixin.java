package ultimatedoors.fabric.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntity;
import ultimatedoors.platform.SyncedBlockEntityExtension;
import ultimatedoors.platform.ValueInput;

/** The lambda of handleBlockEntityData only has its intermediary name. */
@Mixin(ClientPacketListener.class)
public class ClientPacketListenerMixin
{
	@WrapOperation(method = "method_38542", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/entity/BlockEntity;loadWithComponents(Lnet/minecraft/nbt/CompoundTag;Lnet/minecraft/core/HolderLookup$Provider;)V"))
	private void ultimatedoors$onPacket(BlockEntity blockEntity, CompoundTag tag, HolderLookup.Provider registries, Operation<Void> original)
	{
		if (blockEntity instanceof SyncedBlockEntityExtension synced)
			synced.onSyncPacket(new ValueInput(tag, registries));
		else
			original.call(blockEntity, tag, registries);
	}
}
