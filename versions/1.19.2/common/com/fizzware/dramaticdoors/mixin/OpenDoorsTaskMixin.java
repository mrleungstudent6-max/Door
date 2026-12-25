package com.fizzware.dramaticdoors.mixin;

import java.util.HashSet;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.fizzware.dramaticdoors.blocks.ShortDoorBlock;
import com.fizzware.dramaticdoors.blocks.TallDoorBlock;
import com.llamalad7.mixinextras.sugar.Local;

import net.minecraft.core.BlockPos;
import net.minecraft.core.GlobalPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.Brain;
import net.minecraft.world.entity.ai.behavior.InteractWithDoor;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.Node;
import net.minecraft.world.level.pathfinder.Path;

/**
 * Every mob which opens doors with its brain (villagers, piglins, piglin brutes...) uses this behavior.
 */
@Mixin(InteractWithDoor.class)
public abstract class OpenDoorsTaskMixin
{
	@Shadow
	private static boolean areOtherMobsComingThroughDoor(ServerLevel level, LivingEntity body, BlockPos pos) {
		throw new AssertionError();
	}

	@Inject(method = "start(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/LivingEntity;J)V", at = @At("HEAD"))
	private void dramaticdoors$openAnyDoor(ServerLevel level, LivingEntity body, long timestamp, CallbackInfo ci) {
		Path path = body.getBrain().getMemory(MemoryModuleType.PATH).get();
		dramaticdoors$open(level, body, path.getPreviousNode());
		dramaticdoors$open(level, body, path.getNextNode());
	}

	private static void dramaticdoors$open(ServerLevel level, LivingEntity body, @Nullable Node node) {
		if (node == null) {
			return;
		}
		BlockPos pos = node.asBlockPos();
		BlockState state = level.getBlockState(pos);
		if (!dramaticdoors$setOpen(level, body, state, pos, true)) {
			return;
		}
		Brain<?> brain = body.getBrain();
		Set<GlobalPos> doors = brain.getMemory(MemoryModuleType.DOORS_TO_CLOSE).orElseGet(HashSet::new);
		doors.add(GlobalPos.of(level.dimension(), pos));
		brain.setMemory(MemoryModuleType.DOORS_TO_CLOSE, doors);
	}

	private static boolean dramaticdoors$setOpen(ServerLevel level, LivingEntity body, BlockState state, BlockPos pos, boolean open) {
		if (TallDoorBlock.isMobInteractable(state)) {
			((TallDoorBlock)state.getBlock()).setOpen(body, level, state, pos, open);
		}
		else if (ShortDoorBlock.isMobInteractable(state)) {
			((ShortDoorBlock)state.getBlock()).setOpen(body, level, state, pos, open);
		}
		else {
			return false;
		}
		return true;
	}

	@Inject(method = "closeDoorsThatIHaveOpenedOrPassedThrough", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerLevel;getBlockState(Lnet/minecraft/core/BlockPos;)Lnet/minecraft/world/level/block/state/BlockState;"))
	private static void dramaticdoors$closeDoor(ServerLevel level, LivingEntity body, @Nullable Node from, @Nullable Node to, CallbackInfo ci, @Local BlockPos doorPos) {
		if (!areOtherMobsComingThroughDoor(level, body, doorPos)) {
			dramaticdoors$setOpen(level, body, level.getBlockState(doorPos), doorPos, false);
		}
	}
}
