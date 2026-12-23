package com.fizzware.dramaticdoors.setup;

import ultimatedoors.platform.Platform;
import java.util.Set;

import com.fizzware.dramaticdoors.DramaticDoors;
import com.fizzware.dramaticdoors.blockentities.DDBlockEntities;
import com.fizzware.dramaticdoors.blockentities.TallNetheriteDoorBlockEntity;
import com.fizzware.dramaticdoors.compat.Compats;
import com.fizzware.dramaticdoors.compat.registries.SupplementariesCompat;
import com.fizzware.dramaticdoors.registry.DDCreativeTabs;
import com.fizzware.dramaticdoors.registry.DDNames;
import com.fizzware.dramaticdoors.registry.DDRegistry;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import ultimatedoors.registry.Registration;
import oshi.util.tuples.Pair;

public class DDRegistration
{
	// The doors copy the properties of the doors of the other mods : they have to be registered after them.
	public static void registerBlocksItems() {
		Registration.on(Registries.BLOCK, Registration.AFTER_OTHER_MODS, helper -> {
			// Hook in compats.
			Compats.registerCompats(DDContent.INSTANCE);
	        for (Pair<String, Block> pair : DDRegistry.DOOR_BLOCKS) {
	        	helper.register(id(pair.getA()), pair.getB());
	        }
		});
		Registration.on(Registries.ITEM, Registration.AFTER_OTHER_MODS, helper -> {
			DDRegistry.createItems();
	        for (Pair<String, Item> pair : DDRegistry.DOOR_ITEMS) {
	        	helper.register(id(pair.getA()), pair.getB());
	        }
		});
		Registration.on(Registries.BLOCK_ENTITY_TYPE, Registration.AFTER_OTHER_MODS, helper -> {
			if (Compats.isModLoaded("supplementaries", DDContent.INSTANCE)) {
				DDBlockEntities.TALL_NETHERITE_DOOR = new BlockEntityType<>(TallNetheriteDoorBlockEntity::new, Set.of(SupplementariesCompat.SHORT_NETHERITE_DOOR, SupplementariesCompat.TALL_NETHERITE_DOOR));
				helper.register(id("tall_netherite_door"), DDBlockEntities.TALL_NETHERITE_DOOR);
			}
		});
    	Registration.on(Registries.CREATIVE_MODE_TAB, Registration.AFTER_OTHER_MODS, helper -> {
    		helper.register(DDCreativeTabs.MAIN_TAB.identifier(), tab("itemGroup.dramaticdoors", DDNames.TALL_OAK));
    		if (DDContent.INSTANCE.isModLoaded("chipped")) {
    			helper.register(DDCreativeTabs.CHIPPED_TAB.identifier(), tab("itemGroup.dramaticdoors_chipped", DDNames.TALL_CHIPPED_BIRCH_GATED));
    		}
    		if (DDContent.INSTANCE.isModLoaded("mcwdoors")) {
    			helper.register(DDCreativeTabs.MACAW_TAB.identifier(), tab("itemGroup.dramaticdoors_macaw", DDNames.TALL_MACAW_DARK_OAK_BARN));
    		}
    		if (DDContent.INSTANCE.isModLoaded("manyideas_doors")) {
    			helper.register(DDCreativeTabs.MANYIDEAS_TAB.identifier(), tab("itemGroup.dramaticdoors_manyideas", DDNames.TALL_MANYIDEAS_CRIMSON_BLANK));
    		}
    	});
	}

	private static CreativeModeTab tab(String title, String icon) {
		return Platform.creativeTab(CreativeModeTabs.SPAWN_EGGS).title(Component.translatable(title)).icon(() -> BuiltInRegistries.ITEM.getValue(id(icon)).getDefaultInstance()).build();
	}

	static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(DramaticDoors.MOD_ID, path);
	}
}
