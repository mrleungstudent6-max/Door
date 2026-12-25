package com.extracraftx.minecraft.extradoors.block;

import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.properties.BlockSetType;

/**
 * The sounds of the doors, which came from their material in the original : everything but metal sounds like a wooden door when it
 * opens, and like its own material when it is walked on or broken.
 */
public final class DoorTypes
{
	public static final BlockSetType GOLD = BlockSetType.GOLD;
	public static final BlockSetType BAMBOO = create("bamboo", true, BlockSoundSets.BAMBOO);
	public static final BlockSetType GLASS = create("glass", true, BlockSoundSets.GLASS);
	/** What opens doors by hand would not get through this one : it teleports, and only the players. */
	public static final BlockSetType PURPUR = create("purpur", false, BlockSoundSets.STONE);

	private static BlockSetType create(String name, boolean openedByHand, ResourceKey<BlockSoundSet> sounds)
	{
		return new BlockSetType(openedByHand, true, true, BlockSetType.PressurePlateSensitivity.EVERYTHING, sounds,
								SoundEvents.WOODEN_DOOR_CLOSE, SoundEvents.WOODEN_DOOR_OPEN,
								SoundEvents.WOODEN_TRAPDOOR_CLOSE, SoundEvents.WOODEN_TRAPDOOR_OPEN,
								SoundEvents.WOODEN_PRESSURE_PLATE_CLICK_OFF, SoundEvents.WOODEN_PRESSURE_PLATE_CLICK_ON,
								SoundEvents.WOODEN_BUTTON_CLICK_OFF, SoundEvents.WOODEN_BUTTON_CLICK_ON);
	}

	private DoorTypes()
	{}
}
