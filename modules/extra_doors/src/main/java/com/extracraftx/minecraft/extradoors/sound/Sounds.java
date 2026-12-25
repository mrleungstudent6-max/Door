package com.extracraftx.minecraft.extradoors.sound;

import com.extracraftx.minecraft.extradoors.ExtraDoors;

import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import ultimatedoors.registry.Registrar;
import ultimatedoors.registry.RegistryEntry;

public class Sounds
{
	public static final Registrar<SoundEvent> SOUNDS = Registrar.create(Registries.SOUND_EVENT, ExtraDoors.MOD_ID);

	public static final RegistryEntry<SoundEvent> LOCKED = SOUNDS.register("locked", id -> SoundEvent.createVariableRangeEvent(id));
}
