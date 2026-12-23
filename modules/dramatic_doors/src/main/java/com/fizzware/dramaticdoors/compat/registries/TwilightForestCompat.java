package com.fizzware.dramaticdoors.compat.registries;

import com.fizzware.dramaticdoors.compat.CompatChecker;
import com.fizzware.dramaticdoors.compat.Compats;
import com.fizzware.dramaticdoors.compat.DDCompatAdvancement;
import com.fizzware.dramaticdoors.compat.DDCompatRecipe;
import com.fizzware.dramaticdoors.registry.DDNames;
import com.fizzware.dramaticdoors.registry.DDRegistry;

import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.properties.BlockSetType;

public class TwilightForestCompat
{
	public static void registerCompat(CompatChecker checker) {
		registerBlocksItems(checker);
		registerRecipes(checker);
	}
	
	private static void registerBlocksItems(CompatChecker checker) {
		DDRegistry.registerDoorBlockAndItem(DDNames.TALL_CANOPY, DDNames.SHORT_CANOPY, DDRegistry.getBlockFromResourceLocation(Identifier.fromNamespaceAndPath("twilightforest", "canopy_door")), BlockSetType.DEFAULT_WOOD, true);
		DDRegistry.registerDoorBlockAndItem(DDNames.TALL_DARKWOOD, DDNames.SHORT_DARKWOOD, DDRegistry.getBlockFromResourceLocation(Identifier.fromNamespaceAndPath("twilightforest", "dark_door")), BlockSetType.DEFAULT_WOOD, true);
		DDRegistry.registerDoorBlockAndItem(DDNames.TALL_TWILIGHT_MANGROVE, DDNames.SHORT_TWILIGHT_MANGROVE, DDRegistry.getBlockFromResourceLocation(Identifier.fromNamespaceAndPath("twilightforest", "mangrove_door")), BlockSetType.DEFAULT_WOOD, true);
		DDRegistry.registerDoorBlockAndItem(DDNames.TALL_MINEWOOD, DDNames.SHORT_MINEWOOD, DDRegistry.getBlockFromResourceLocation(Identifier.fromNamespaceAndPath("twilightforest", "mining_door")), BlockSetType.DEFAULT_WOOD, true);
		DDRegistry.registerDoorBlockAndItem(DDNames.TALL_SORTINGWOOD, DDNames.SHORT_SORTINGWOOD, DDRegistry.getBlockFromResourceLocation(Identifier.fromNamespaceAndPath("twilightforest", "sorting_door")), BlockSetType.DEFAULT_WOOD, true);
		DDRegistry.registerDoorBlockAndItem(DDNames.TALL_TIMEWOOD, DDNames.SHORT_TIMEWOOD, DDRegistry.getBlockFromResourceLocation(Identifier.fromNamespaceAndPath("twilightforest", "time_door")), BlockSetType.DEFAULT_WOOD, true);
		DDRegistry.registerDoorBlockAndItem(DDNames.TALL_TRANSWOOD, DDNames.SHORT_TRANSWOOD, DDRegistry.getBlockFromResourceLocation(Identifier.fromNamespaceAndPath("twilightforest", "transformation_door")), BlockSetType.DEFAULT_WOOD, true);
		DDRegistry.registerDoorBlockAndItem(DDNames.TALL_TWILIGHT_OAK, DDNames.SHORT_TWILIGHT_OAK, DDRegistry.getBlockFromResourceLocation(Identifier.fromNamespaceAndPath("twilightforest", "twilight_oak_door")), BlockSetType.DEFAULT_WOOD, true);
		if (Compats.isModLoaded("tflostblocks", checker)) {
			DDRegistry.registerDoorBlockAndItem(DDNames.TALL_THORN, DDNames.SHORT_THORN, Properties.of().sound(BlockSoundSets.WOOD).strength(50.0F, 2000.0F).noOcclusion(), BlockSetType.DEFAULT_WOOD, true);
			DDRegistry.registerDoorBlockAndItem(DDNames.TALL_TOWERWOOD, DDNames.SHORT_TOWERWOOD, Properties.of().sound(BlockSoundSets.WOOD).strength(40.0F, 6.0F).noOcclusion(), BlockSetType.DEFAULT_WOOD, true);
		}
	}
	
	private static void registerRecipes(CompatChecker checker) {
		DDCompatAdvancement.createRecipeAdvancement(DDNames.SHORT_CANOPY, Identifier.fromNamespaceAndPath("twilightforest", "canopy_door"), true);
		DDCompatAdvancement.createRecipeAdvancement(DDNames.SHORT_DARKWOOD, Identifier.fromNamespaceAndPath("twilightforest", "dark_door"), true);
		DDCompatAdvancement.createRecipeAdvancement(DDNames.SHORT_TWILIGHT_MANGROVE, Identifier.fromNamespaceAndPath("twilightforest", "mangrove_door"), true);
		DDCompatAdvancement.createRecipeAdvancement(DDNames.SHORT_MINEWOOD, Identifier.fromNamespaceAndPath("twilightforest", "mining_door"), true);
		DDCompatAdvancement.createRecipeAdvancement(DDNames.SHORT_SORTINGWOOD, Identifier.fromNamespaceAndPath("twilightforest", "sorting_door"), true);
		DDCompatAdvancement.createRecipeAdvancement(DDNames.SHORT_TIMEWOOD, Identifier.fromNamespaceAndPath("twilightforest", "time_door"), true);
		DDCompatAdvancement.createRecipeAdvancement(DDNames.SHORT_TRANSWOOD, Identifier.fromNamespaceAndPath("twilightforest", "transformation_door"), true);
		DDCompatAdvancement.createRecipeAdvancement(DDNames.SHORT_TWILIGHT_OAK, Identifier.fromNamespaceAndPath("twilightforest", "twilight_oak_door"), true);
		DDCompatAdvancement.createRecipeAdvancement(DDNames.TALL_CANOPY, Identifier.fromNamespaceAndPath("twilightforest", "canopy_door"));
		DDCompatAdvancement.createRecipeAdvancement(DDNames.TALL_DARKWOOD, Identifier.fromNamespaceAndPath("twilightforest", "dark_door"));
		DDCompatAdvancement.createRecipeAdvancement(DDNames.TALL_TWILIGHT_MANGROVE, Identifier.fromNamespaceAndPath("twilightforest", "mangrove_door"));
		DDCompatAdvancement.createRecipeAdvancement(DDNames.TALL_MINEWOOD, Identifier.fromNamespaceAndPath("twilightforest", "mining_door"));
		DDCompatAdvancement.createRecipeAdvancement(DDNames.TALL_SORTINGWOOD, Identifier.fromNamespaceAndPath("twilightforest", "sorting_door"));
		DDCompatAdvancement.createRecipeAdvancement(DDNames.TALL_TIMEWOOD, Identifier.fromNamespaceAndPath("twilightforest", "time_door"));
		DDCompatAdvancement.createRecipeAdvancement(DDNames.TALL_TRANSWOOD, Identifier.fromNamespaceAndPath("twilightforest", "transformation_door"));
		DDCompatAdvancement.createRecipeAdvancement(DDNames.TALL_TWILIGHT_OAK, Identifier.fromNamespaceAndPath("twilightforest", "twilight_oak_door"));
		
		DDCompatRecipe.createShortDoorRecipe(DDNames.SHORT_CANOPY, Identifier.fromNamespaceAndPath("twilightforest", "canopy_door"), true);
		DDCompatRecipe.createShortDoorRecipe(DDNames.SHORT_DARKWOOD, Identifier.fromNamespaceAndPath("twilightforest", "dark_door"), true);
		DDCompatRecipe.createShortDoorRecipe(DDNames.SHORT_TWILIGHT_MANGROVE, Identifier.fromNamespaceAndPath("twilightforest", "mangrove_door"), true);
		DDCompatRecipe.createShortDoorRecipe(DDNames.SHORT_MINEWOOD, Identifier.fromNamespaceAndPath("twilightforest", "mining_door"), true);
		DDCompatRecipe.createShortDoorRecipe(DDNames.SHORT_SORTINGWOOD, Identifier.fromNamespaceAndPath("twilightforest", "sorting_door"), true);
		DDCompatRecipe.createShortDoorRecipe(DDNames.SHORT_TIMEWOOD, Identifier.fromNamespaceAndPath("twilightforest", "time_door"), true);
		DDCompatRecipe.createShortDoorRecipe(DDNames.SHORT_TRANSWOOD, Identifier.fromNamespaceAndPath("twilightforest", "transformation_door"), true);
		DDCompatRecipe.createShortDoorRecipe(DDNames.SHORT_TWILIGHT_OAK, Identifier.fromNamespaceAndPath("twilightforest", "twilight_oak_door"), true);
		DDCompatRecipe.createTallDoorRecipe(DDNames.TALL_CANOPY, Identifier.fromNamespaceAndPath("twilightforest", "canopy_door"), "tall_tf_wooden_door");
		DDCompatRecipe.createTallDoorRecipe(DDNames.TALL_DARKWOOD, Identifier.fromNamespaceAndPath("twilightforest", "dark_door"), "tall_tf_wooden_door");
		DDCompatRecipe.createTallDoorRecipe(DDNames.TALL_TWILIGHT_MANGROVE, Identifier.fromNamespaceAndPath("twilightforest", "mangrove_door"), "tall_tf_wooden_door");
		DDCompatRecipe.createTallDoorRecipe(DDNames.TALL_MINEWOOD, Identifier.fromNamespaceAndPath("twilightforest", "mining_door"), "tall_tf_wooden_door");
		DDCompatRecipe.createTallDoorRecipe(DDNames.TALL_SORTINGWOOD, Identifier.fromNamespaceAndPath("twilightforest", "sorting_door"), "tall_tf_wooden_door");
		DDCompatRecipe.createTallDoorRecipe(DDNames.TALL_TIMEWOOD, Identifier.fromNamespaceAndPath("twilightforest", "time_door"), "tall_tf_wooden_door");
		DDCompatRecipe.createTallDoorRecipe(DDNames.TALL_TRANSWOOD, Identifier.fromNamespaceAndPath("twilightforest", "transformation_door"), "tall_tf_wooden_door");
		DDCompatRecipe.createTallDoorRecipe(DDNames.TALL_TWILIGHT_OAK, Identifier.fromNamespaceAndPath("twilightforest", "twilight_oak_door"), "tall_tf_wooden_door");
		
		if (Compats.isModLoaded("tflostblocks", checker)) {
			DDCompatAdvancement.createRecipeAdvancement(DDNames.SHORT_THORN, Identifier.fromNamespaceAndPath("tflostblocks", "thorn_door"));
			DDCompatAdvancement.createRecipeAdvancement(DDNames.TALL_THORN, Identifier.fromNamespaceAndPath("tflostblocks", "thorn_door"));
			DDCompatAdvancement.createRecipeAdvancement(DDNames.SHORT_TOWERWOOD, Identifier.fromNamespaceAndPath("tflostblocks", "towerwood_door"));
			DDCompatAdvancement.createRecipeAdvancement(DDNames.TALL_TOWERWOOD, Identifier.fromNamespaceAndPath("tflostblocks", "towerwood_door"));
			
			DDCompatRecipe.createShortDoorRecipe(DDNames.SHORT_THORN, Identifier.fromNamespaceAndPath("tflostblocks", "thorn_door"), true);
			DDCompatRecipe.createTallDoorRecipe(DDNames.TALL_THORN, Identifier.fromNamespaceAndPath("tflostblocks", "thorn_door"), "tall_tf_wooden_door");
			DDCompatRecipe.createShortDoorRecipe(DDNames.SHORT_TOWERWOOD, Identifier.fromNamespaceAndPath("tflostblocks", "towerwood_door"), true);
			DDCompatRecipe.createTallDoorRecipe(DDNames.TALL_TOWERWOOD, Identifier.fromNamespaceAndPath("tflostblocks", "towerwood_door"), "tall_tf_wooden_door");
		}
	}
}
