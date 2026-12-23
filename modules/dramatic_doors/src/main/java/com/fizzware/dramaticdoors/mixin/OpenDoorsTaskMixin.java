package com.fizzware.dramaticdoors.mixin;

import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.fizzware.dramaticdoors.blocks.ShortDoorBlock;
import com.fizzware.dramaticdoors.blocks.TallDoorBlock;
import com.fizzware.dramaticdoors.entity.ai.goal.AnyDoorBehavior;
import com.fizzware.dramaticdoors.entity.ai.goal.OpenShortDoorsTask;
import com.fizzware.dramaticdoors.entity.ai.goal.OpenTallDoorsTask;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.llamalad7.mixinextras.sugar.Local;

import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.behavior.BehaviorControl;
import net.minecraft.world.entity.ai.behavior.InteractWithDoor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.Node;

/**
 * Every mob which opens doors with its brain (villagers, piglins, piglin brutes...) uses the behavior made here.
 */
@Mixin(InteractWithDoor.class)
public class OpenDoorsTaskMixin
{
	@ModifyReturnValue(method = "create", at = @At("RETURN"))
	private static BehaviorControl<LivingEntity> dramaticdoors$openAnyDoor(BehaviorControl<LivingEntity> vanilla) {
		return new AnyDoorBehavior(List.of(vanilla, OpenTallDoorsTask.create(), OpenShortDoorsTask.create()));
	}

	@Inject(method = "closeDoorsThatIHaveOpenedOrPassedThrough", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerLevel;getBlockState(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;"))
	private static void dramaticdoors$closeDoor(ServerLevel level, LivingEntity body, @Nullable Node from, @Nullable Node to, Set<GlobalPos> doors, Optional<List<LivingEntity>> nearestEntities, CallbackInfo ci, @Local BlockPos doorPos) {
		BlockState state = level.getBlockState(doorPos);
		if (TallDoorBlock.isMobInteractable(state) && !InteractWithDoor.areOtherMobsComingThroughDoor(body, doorPos, nearestEntities)) {
			((TallDoorBlock)state.getBlock()).setOpen(body, level, state, doorPos, false);
		}
		else if (ShortDoorBlock.isMobInteractable(state) && !InteractWithDoor.areOtherMobsComingThroughDoor(body, doorPos, nearestEntities)) {
			((ShortDoorBlock)state.getBlock()).setOpen(body, level, state, doorPos, false);
		}
	}
}
