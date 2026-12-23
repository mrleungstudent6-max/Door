package com.mcwdoors.kikoz.init;

import com.mcwdoors.kikoz.MacawsDoors;

import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class SoundsInit
{
	public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(Registries.SOUND_EVENT, MacawsDoors.MOD_ID);

	public static final DeferredHolder<SoundEvent, SoundEvent> GARAGE = register("block.garage");
	public static final DeferredHolder<SoundEvent, SoundEvent> SHOJI = register("block.shoji");

	private static DeferredHolder<SoundEvent, SoundEvent> register(String name)
	{
		return SOUNDS.register(name, id -> SoundEvent.createVariableRangeEvent(id));
	}
}
