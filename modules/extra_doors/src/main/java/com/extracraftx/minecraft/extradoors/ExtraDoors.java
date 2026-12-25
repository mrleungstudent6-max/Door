package com.extracraftx.minecraft.extradoors;

import com.extracraftx.minecraft.extradoors.block.Blocks;
import com.extracraftx.minecraft.extradoors.sound.Sounds;

/**
 * Doors and trapdoors of gold, bamboo, glass and purpur which each behave in their own way, and doors with a glass pane. From the source
 * of ExtraDoors 1.8 for Minecraft 1.16.
 */
public class ExtraDoors
{
	public static final String MOD_ID = "extradoors";

	public static void init()
	{
		Sounds.SOUNDS.register();
		Blocks.BLOCKS.register();
		Blocks.ITEMS.register();
		ItemGroups.TABS.register();
	}
}
