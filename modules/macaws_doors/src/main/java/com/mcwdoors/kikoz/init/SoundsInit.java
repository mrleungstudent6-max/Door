package com.mcwdoors.kikoz.init;

import com.mcwdoors.kikoz.MacawsDoors;

import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import ultimatedoors.registry.RegistryEntry;
import ultimatedoors.registry.Registrar;

public class SoundsInit
{
	public static final Registrar<SoundEvent> SOUNDS = Registrar.create(Registries.SOUND_EVENT, MacawsDoors.MOD_ID);

	public static final RegistryEntry<SoundEvent> GARAGE = register("block.garage");
	public static final RegistryEntry<SoundEvent> SHOJI = register("block.shoji");

	private static RegistryEntry<SoundEvent> register(String name)
	{
		return SOUNDS.register(name, id -> SoundEvent.createVariableRangeEvent(id));
	}
}
