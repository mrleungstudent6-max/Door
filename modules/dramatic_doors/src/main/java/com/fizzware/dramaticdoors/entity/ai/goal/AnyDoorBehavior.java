package com.fizzware.dramaticdoors.entity.ai.goal;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.behavior.Behavior;
import net.minecraft.world.entity.ai.behavior.BehaviorControl;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;

/**
 * The vanilla door behavior followed by the ones of the tall and short doors. They are all "one shot" behaviors.
 */
public record AnyDoorBehavior(List<BehaviorControl<LivingEntity>> behaviors) implements BehaviorControl<LivingEntity>
{
	@Override
	public Behavior.Status getStatus() {
		return behaviors.stream().anyMatch(b -> b.getStatus() == Behavior.Status.RUNNING) ? Behavior.Status.RUNNING : Behavior.Status.STOPPED;
	}

	@Override
	public Set<MemoryModuleType<?>> getRequiredMemories() {
		return behaviors.stream().flatMap(b -> b.getRequiredMemories().stream()).collect(Collectors.toSet());
	}

	@Override
	public boolean tryStart(ServerLevel level, LivingEntity body, long timestamp) {
		boolean started = false;
		for (BehaviorControl<LivingEntity> behavior : behaviors) {
			started |= behavior.tryStart(level, body, timestamp);
		}
		return started;
	}

	@Override
	public void tickOrStop(ServerLevel level, LivingEntity body, long timestamp) {
		behaviors.forEach(b -> { if (b.getStatus() == Behavior.Status.RUNNING) b.tickOrStop(level, body, timestamp); });
	}

	@Override
	public void doStop(ServerLevel level, LivingEntity body, long timestamp) {
		behaviors.forEach(b -> { if (b.getStatus() == Behavior.Status.RUNNING) b.doStop(level, body, timestamp); });
	}

	@Override
	public String debugString() {
		return "AnyDoorBehavior";
	}
}
