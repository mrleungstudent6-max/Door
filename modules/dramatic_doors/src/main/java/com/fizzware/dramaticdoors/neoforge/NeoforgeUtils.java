package com.fizzware.dramaticdoors.neoforge;


import java.util.List;
import net.minecraft.world.item.ItemStack;
import com.fizzware.dramaticdoors.DramaticDoors;
import com.fizzware.dramaticdoors.compat.CompatChecker;
import com.fizzware.dramaticdoors.config.DDConfigCommon;
import com.fizzware.dramaticdoors.registry.DDCreativeTabs;
import com.fizzware.dramaticdoors.registry.DDNames;
import com.fizzware.dramaticdoors.registry.DDRegistry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab.TabVisibility;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import oshi.util.tuples.Pair;

public class NeoforgeUtils implements CompatChecker
{
	public static final NeoforgeUtils INSTANCE = new NeoforgeUtils();
	
	@Override
	public boolean isModLoaded(String modid) {
		return ModList.get().isLoaded(modid);
	}
	
	@Override
	public boolean isDev() {
		return DDConfigCommon.devMode;
	}
    
	@Override
	public boolean isQuarkModuleEnabled() {
		return INSTANCE.isModLoaded("quark");
	}
	
	@SubscribeEvent
    public static void assignItemsToTabs(BuildCreativeModeTabContentsEvent event) {
    	
    	// Insert into vanilla tabs.
    	if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {
    		for (String wood : List.of("oak", "spruce", "birch", "jungle", "acacia", "dark_oak", "mangrove", "cherry", "pale_oak", "poplar", "bamboo", "crimson", "warped", "iron",
    				"copper", "exposed_copper", "weathered_copper", "oxidized_copper", "waxed_copper", "waxed_exposed_copper", "waxed_weathered_copper", "waxed_oxidized_copper")) {
    			insertNextToVanilla(event, wood);
    		}
    	}
    	if (event.getTabKey() == CreativeModeTabs.REDSTONE_BLOCKS) {
    		insertNextToVanilla(event, "iron");
    		insertNextToVanilla(event, "oak");
    	}
    	// Insert into Dramatic Doors tabs.
    	if (event.getTabKey() == DDCreativeTabs.MAIN_TAB) {
	        for (Pair<String, Item> pair : DDRegistry.DOOR_ITEMS) {
	        	if (!(pair.getA().contains("chipped") || pair.getA().contains("macaw") || pair.getA().contains("manyideas"))) {
	        		event.accept(pair.getB().getDefaultInstance(), TabVisibility.PARENT_AND_SEARCH_TABS);
	        	}
	        }
    	}
    	if (event.getTabKey() == DDCreativeTabs.CHIPPED_TAB) {
	        for (Pair<String, Item> pair : DDRegistry.DOOR_ITEMS) {
	        	if (pair.getA().contains("chipped")) {
	        		event.accept(pair.getB().getDefaultInstance(), TabVisibility.PARENT_AND_SEARCH_TABS);
	        	}
	        }
    	}
    	if (event.getTabKey() == DDCreativeTabs.MACAW_TAB) {
	        for (Pair<String, Item> pair : DDRegistry.DOOR_ITEMS) {
	        	if (pair.getA().contains("macaw")) {
	        		event.accept(pair.getB().getDefaultInstance(), TabVisibility.PARENT_AND_SEARCH_TABS);
	        	}
	        }
    	}
    	if (event.getTabKey() == DDCreativeTabs.MANYIDEAS_TAB) {
	        for (Pair<String, Item> pair : DDRegistry.DOOR_ITEMS) {
	        	if (pair.getA().contains("manyideas")) {
	        		event.accept(pair.getB().getDefaultInstance(), TabVisibility.PARENT_AND_SEARCH_TABS);
	        	}
	        }
    	}
    }

    private static void insertNextToVanilla(BuildCreativeModeTabContentsEvent event, String material) {
    	ItemStack vanilla = BuiltInRegistries.ITEM.getValue(Identifier.withDefaultNamespace(material + "_door")).getDefaultInstance();
    	if (!event.getParentEntries().contains(vanilla)) {
    		return; // Another mod removed it.
    	}
    	event.insertBefore(vanilla, BuiltInRegistries.ITEM.getValue(DDNeoForgeRegistry.id("short_" + material + "_door")).getDefaultInstance(), TabVisibility.PARENT_TAB_ONLY);
    	event.insertAfter(vanilla, BuiltInRegistries.ITEM.getValue(DDNeoForgeRegistry.id("tall_" + material + "_door")).getDefaultInstance(), TabVisibility.PARENT_TAB_ONLY);
    }
}
