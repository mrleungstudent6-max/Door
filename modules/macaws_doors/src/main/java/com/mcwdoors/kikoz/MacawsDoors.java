package com.mcwdoors.kikoz;

import com.mcwdoors.kikoz.init.BlockInit;
import com.mcwdoors.kikoz.init.ItemInit;
import com.mcwdoors.kikoz.init.SoundsInit;
import com.mcwdoors.kikoz.init.TabInit;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

/**
 * Macaw's Doors, by Sketch Macaw and Peachy (MIT).<br>
 * 26.4 port made from the public 1.20.4 sources, with the registry contents, textures, models and data of the official 1.1.5 release
 * (see docs/AUDIT.md : no source is published for the newer versions).
 */
@Mod(MacawsDoors.MOD_ID)
public class MacawsDoors
{
	public static final String MOD_ID = "mcwdoors";

	public MacawsDoors(IEventBus modEventBus)
	{
		SoundsInit.SOUNDS.register(modEventBus);
		BlockInit.BLOCKS.register(modEventBus);
		ItemInit.ITEMS.register(modEventBus);
		TabInit.TABS.register(modEventBus);
	}
}
