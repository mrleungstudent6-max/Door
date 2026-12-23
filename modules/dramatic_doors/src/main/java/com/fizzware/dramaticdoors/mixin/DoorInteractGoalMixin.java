package com.fizzware.dramaticdoors.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.fizzware.dramaticdoors.blocks.ShortDoorBlock;
import com.fizzware.dramaticdoors.blocks.TallDoorBlock;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.DoorInteractGoal;
import net.minecraft.world.level.block.state.BlockState;

@Mixin(DoorInteractGoal.class)
public class DoorInteractGoalMixin
{
	@Shadow
	protected boolean hasDoor;
	@Shadow
	protected Mob mob;
	@Shadow
	protected BlockPos doorPos;

	@Inject(method = "isOpen", at = @At("HEAD"), cancellable = true)
	private void dramaticdoors$isOpen(CallbackInfoReturnable<Boolean> cir) {
		BlockState state = this.mob.level().getBlockState(this.doorPos);
		if (this.hasDoor && state.getBlock() instanceof TallDoorBlock) {
			cir.setReturnValue(state.getValue(TallDoorBlock.OPEN));
		}
		else if (this.hasDoor && state.getBlock() instanceof ShortDoorBlock) {
			cir.setReturnValue(state.getValue(ShortDoorBlock.OPEN));
		}
	}

	@Inject(method = "setOpen", at = @At("TAIL"))
	private void dramaticdoors$setOpen(boolean open, CallbackInfo ci) {
		if (!this.hasDoor) {
			return;
		}
		BlockState state = this.mob.level().getBlockState(this.doorPos);
		if (state.getBlock() instanceof TallDoorBlock door) {
			door.setOpen(this.mob, this.mob.level(), state, this.doorPos, open);
		}
		else if (state.getBlock() instanceof ShortDoorBlock door) {
			door.setOpen(this.mob, this.mob.level(), state, this.doorPos, open);
		}
	}

	@ModifyExpressionValue(method = "canUse", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/DoorBlock;isWoodenDoor(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;)Z"))
	private boolean dramaticdoors$canUse(boolean isWoodenDoor) {
		return isWoodenDoor || TallDoorBlock.isMobInteractable(this.mob.level(), this.doorPos) || ShortDoorBlock.isMobInteractable(this.mob.level(), this.doorPos);
	}
}
