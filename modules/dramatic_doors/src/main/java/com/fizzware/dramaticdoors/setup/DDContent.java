package com.fizzware.dramaticdoors.setup;


import java.util.List;
import net.minecraft.world.item.ItemStack;
import com.fizzware.dramaticdoors.DramaticDoors;
import com.fizzware.dramaticdoors.compat.CompatChecker;
import com.fizzware.dramaticdoors.compat.Compats;
import com.fizzware.dramaticdoors.config.DDConfigCommon;
import com.fizzware.dramaticdoors.registry.DDCreativeTabs;
import com.fizzware.dramaticdoors.registry.DDNames;
import com.fizzware.dramaticdoors.registry.DDRegistry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import ultimatedoors.platform.Platform;
import ultimatedoors.registry.CreativeTabContents;
import oshi.util.tuples.Pair;

public class DDContent implements CompatChecker
{
	public static final DDContent INSTANCE = new DDContent();

	public static void init() {
		Compats.modChecker = INSTANCE;
		DDConfigCommon.initializeConfigs();
		DDRegistration.registerBlocksItems();
		DDGeneratedData.addPack();
	}
	
	@Override
	public boolean isModLoaded(String modid) {
		return Platform.isModLoaded(modid);
	}
	
	@Override
	public boolean isDev() {
		return DDConfigCommon.devMode;
	}
    
	@Override
	public boolean isQuarkModuleEnabled() {
		return INSTANCE.isModLoaded("quark");
	}
    public static void assignItemsToTabs(ResourceKey<CreativeModeTab> tab, CreativeTabContents contents) {
    	
    	// Insert into vanilla tabs.
    	if (tab == CreativeModeTabs.BUILDING_BLOCKS) {
    		for (String wood : List.of("oak", "spruce", "birch", "jungle", "acacia", "dark_oak", "mangrove", "cherry", "pale_oak", "poplar", "bamboo", "crimson", "warped", "iron",
    				"copper", "exposed_copper", "weathered_copper", "oxidized_copper", "waxed_copper", "waxed_exposed_copper", "waxed_weathered_copper", "waxed_oxidized_copper")) {
    			insertNextToVanilla(contents, wood);
    		}
    	}
    	if (tab == CreativeModeTabs.REDSTONE_BLOCKS) {
    		insertNextToVanilla(contents, "iron");
    		insertNextToVanilla(contents, "oak");
    	}
    	// Insert into Dramatic Doors tabs.
    	if (tab == DDCreativeTabs.MAIN_TAB) {
	        for (Pair<String, Item> pair : DDRegistry.DOOR_ITEMS) {
	        	if (!(pair.getA().contains("chipped") || pair.getA().contains("macaw") || pair.getA().contains("manyideas"))) {
	        		contents.add(pair.getB().getDefaultInstance());
	        	}
	        }
    	}
    	if (tab == DDCreativeTabs.CHIPPED_TAB) {
	        for (Pair<String, Item> pair : DDRegistry.DOOR_ITEMS) {
	        	if (pair.getA().contains("chipped")) {
	        		contents.add(pair.getB().getDefaultInstance());
	        	}
	        }
    	}
    	if (tab == DDCreativeTabs.MACAW_TAB) {
	        for (Pair<String, Item> pair : DDRegistry.DOOR_ITEMS) {
	        	if (pair.getA().contains("macaw")) {
	        		contents.add(pair.getB().getDefaultInstance());
	        	}
	        }
    	}
    	if (tab == DDCreativeTabs.MANYIDEAS_TAB) {
	        for (Pair<String, Item> pair : DDRegistry.DOOR_ITEMS) {
	        	if (pair.getA().contains("manyideas")) {
	        		contents.add(pair.getB().getDefaultInstance());
	        	}
	        }
    	}
    }

    private static void insertNextToVanilla(CreativeTabContents contents, String material) {
    	ItemStack vanilla = BuiltInRegistries.ITEM.getValue(Identifier.withDefaultNamespace(material + "_door")).getDefaultInstance();
    	if (!contents.contains(vanilla)) {
    		return; // Another mod removed it.
    	}
    	contents.insertBefore(vanilla, BuiltInRegistries.ITEM.getValue(DDRegistration.id("short_" + material + "_door")).getDefaultInstance());
    	contents.insertAfter(vanilla, BuiltInRegistries.ITEM.getValue(DDRegistration.id("tall_" + material + "_door")).getDefaultInstance());
    }
}
