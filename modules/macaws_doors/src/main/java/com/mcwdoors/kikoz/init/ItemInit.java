package com.mcwdoors.kikoz.init;

import java.util.List;

import com.mcwdoors.kikoz.MacawsDoors;
import com.mcwdoors.kikoz.objects.GarageDoor;
import com.mcwdoors.kikoz.util.FuelItemBlock;
import com.mcwdoors.kikoz.util.GarageToolTip;
import com.mcwdoors.kikoz.util.MetalToolTip;
import com.mcwdoors.kikoz.util.ToolTip;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * One item per door, and the 13 "prints" (the crafting templates of the door styles).
 */
public class ItemInit
{
	public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MacawsDoors.MOD_ID);

	public static final List<String> PRINTS = List.of(	"print_oak", "print_spruce", "print_birch", "print_jungle", "print_acacia", "print_dark_oak",
														"print_mystic", "print_nether", "print_swamp", "print_bamboo", "print_waffle", "print_whispering",
														"print_chevron");

	static
	{
		PRINTS.forEach(name -> ITEMS.registerItem(name, ToolTip::new));
		for (DeferredHolder<Block, ? extends Block> holder : BlockInit.BLOCKS.getEntries())
		{
			String name = holder.getId().getPath();
			DeferredBlock<Block> block = DeferredBlock.createBlock(holder.getId());
			ITEMS.registerItem(name, properties -> {
				if (block.get() instanceof GarageDoor)
					return new GarageToolTip(block.get(), properties);
				if (name.startsWith("metal_") || name.equals("jail_door"))
					return new MetalToolTip(block.get(), properties);
				if (name.equals("sliding_glass_door") || name.equals("store_door"))
					return new BlockItem(block.get(), properties);
				return new FuelItemBlock(block.get(), properties);
			});
		}
	}
}
