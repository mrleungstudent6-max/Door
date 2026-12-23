package com.fizzware.dramaticdoors.neoforge;

import com.fizzware.dramaticdoors.DramaticDoors;
import com.fizzware.dramaticdoors.compat.Compats;
import com.fizzware.dramaticdoors.config.DDConfigCommon;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(DramaticDoors.MOD_ID)
public class DramaticDoorsNeoForge
{
    public DramaticDoorsNeoForge(IEventBus bus) {
    	// Please let this be a normal field trip.    	
    	// With the Mr. Fizzware? No freakin' way! Register events for the Magic NeoForge Bus to take them on an extraordinary trip.
    	Compats.modChecker = NeoforgeUtils.INSTANCE;
    	DDConfigCommon.initializeConfigs();
    	bus.register(DDNeoForgeRegistry.class);
    	bus.register(NeoforgeUtils.class);
    	bus.addListener(DDGeneratedData::addPack);
    }
}
