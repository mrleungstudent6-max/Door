package com.mcwdoors.kikoz.util;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

/**
 * A wooden door : burns for 300 ticks, like planks.
 */
public class FuelItemBlock extends BlockItem
{
	public FuelItemBlock(Block block, Item.Properties properties)
	{
		super(block, properties.cookingFuel(ContextIntProviders.COOKING_TIME_WOOD_BLOCKS));
	}
}
