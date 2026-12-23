package com.fizzware.dramaticdoors.registry;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

import org.jspecify.annotations.Nullable;

import com.fizzware.dramaticdoors.blocks.ShortDoorBlock;
import com.fizzware.dramaticdoors.blocks.ShortWeatheringDoorBlock;
import com.fizzware.dramaticdoors.blocks.TallDoorBlock;
import com.fizzware.dramaticdoors.blocks.TallSlidingDoorBlock;
import com.fizzware.dramaticdoors.blocks.TallStableDoorBlock;
import com.fizzware.dramaticdoors.blocks.TallWeatheringDoorBlock;
import com.fizzware.dramaticdoors.compat.Compats;
import com.fizzware.dramaticdoors.DramaticDoors;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.WeatheringCopper;
import net.minecraft.world.level.block.WeatheringCopper.WeatherState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import oshi.util.tuples.Pair;

public class DDRegistry
{
	public static final List<Pair<String, Block>> DOOR_BLOCKS = new ArrayList<Pair<String, Block>>();
	public static final List<Pair<String, Item>> DOOR_ITEMS = new ArrayList<Pair<String, Item>>();
	
		
	public static void registerVanilla() {
		// Register wooden doors.
		DDRegistry.registerDoorBlockAndItem(DDNames.TALL_OAK, DDNames.SHORT_OAK, Blocks.OAK_DOOR, BlockSetType.DEFAULT_WOOD, true);
		DDRegistry.registerDoorBlockAndItem(DDNames.TALL_SPRUCE, DDNames.SHORT_SPRUCE, Blocks.SPRUCE_DOOR, BlockSetType.DEFAULT_WOOD, true);
		DDRegistry.registerDoorBlockAndItem(DDNames.TALL_BIRCH, DDNames.SHORT_BIRCH, Blocks.BIRCH_DOOR, BlockSetType.DEFAULT_WOOD, true);
		DDRegistry.registerDoorBlockAndItem(DDNames.TALL_JUNGLE, DDNames.SHORT_JUNGLE, Blocks.JUNGLE_DOOR, BlockSetType.DEFAULT_WOOD, true);
		DDRegistry.registerDoorBlockAndItem(DDNames.TALL_ACACIA, DDNames.SHORT_ACACIA, Blocks.ACACIA_DOOR, BlockSetType.DEFAULT_WOOD, true);
		DDRegistry.registerDoorBlockAndItem(DDNames.TALL_DARK_OAK, DDNames.SHORT_DARK_OAK, Blocks.DARK_OAK_DOOR, BlockSetType.DEFAULT_WOOD, true);
		DDRegistry.registerDoorBlockAndItem(DDNames.TALL_MANGROVE, DDNames.SHORT_MANGROVE, Blocks.MANGROVE_DOOR, BlockSetType.DEFAULT_WOOD, true);
		DDRegistry.registerDoorBlockAndItem(DDNames.TALL_CHERRY, DDNames.SHORT_CHERRY, Blocks.CHERRY_DOOR, BlockSetType.CHERRY, true);
		DDRegistry.registerDoorBlockAndItem(DDNames.TALL_PALE_OAK, DDNames.SHORT_PALE_OAK, Blocks.PALE_OAK_DOOR, BlockSetType.DEFAULT_WOOD, true);
		DDRegistry.registerDoorBlockAndItem(DDNames.TALL_POPLAR, DDNames.SHORT_POPLAR, Blocks.POPLAR_DOOR, BlockSetType.DEFAULT_WOOD, true);
		DDRegistry.registerDoorBlockAndItem(DDNames.TALL_BAMBOO, DDNames.SHORT_BAMBOO, Blocks.BAMBOO_DOOR, BlockSetType.BAMBOO, true);
		DDRegistry.registerDoorBlockAndItem(DDNames.TALL_CRIMSON, DDNames.SHORT_CRIMSON, Blocks.CRIMSON_DOOR, BlockSetType.CRIMSON, true);
		DDRegistry.registerDoorBlockAndItem(DDNames.TALL_WARPED, DDNames.SHORT_WARPED, Blocks.WARPED_DOOR, BlockSetType.WARPED, true);
		// Register iron door.
		if (Compats.modChecker.isModLoaded("immersive_weathering")) {
			DDRegistry.registerWeatheringDoorBlockAndItem(DDNames.TALL_IRON, DDNames.SHORT_IRON, Properties.ofFullCopy(Blocks.IRON_DOOR), BlockSetType.IRON, true, WeatherState.UNAFFECTED);
		}
		else {
			DDRegistry.registerDoorBlockAndItem(DDNames.TALL_IRON, DDNames.SHORT_IRON, Blocks.IRON_DOOR, BlockSetType.IRON, true);
		}
		// Register copper doors.
		DDRegistry.registerWeatheringDoorBlockAndItem(DDNames.TALL_COPPER, DDNames.SHORT_COPPER, Properties.ofFullCopy(Blocks.COPPER_DOOR.weathering().unaffected()), BlockSetType.COPPER, true, WeatherState.UNAFFECTED);
		DDRegistry.registerWeatheringDoorBlockAndItem(DDNames.TALL_EXPOSED_COPPER, DDNames.SHORT_EXPOSED_COPPER, Properties.ofFullCopy(Blocks.COPPER_DOOR.weathering().exposed()), BlockSetType.COPPER, true, WeatherState.EXPOSED);
		DDRegistry.registerWeatheringDoorBlockAndItem(DDNames.TALL_WEATHERED_COPPER, DDNames.SHORT_WEATHERED_COPPER, Properties.ofFullCopy(Blocks.COPPER_DOOR.weathering().weathered()), BlockSetType.COPPER, true, WeatherState.WEATHERED);
		DDRegistry.registerWeatheringDoorBlockAndItem(DDNames.TALL_OXIDIZED_COPPER, DDNames.SHORT_OXIDIZED_COPPER, Properties.ofFullCopy(Blocks.COPPER_DOOR.weathering().oxidized()), BlockSetType.COPPER, true, WeatherState.OXIDIZED);
		DDRegistry.registerDoorBlockAndItem(DDNames.TALL_WAXED_COPPER, DDNames.SHORT_WAXED_COPPER, Properties.ofFullCopy(Blocks.COPPER_DOOR.waxed().unaffected()), BlockSetType.COPPER, true);
		DDRegistry.registerDoorBlockAndItem(DDNames.TALL_WAXED_EXPOSED_COPPER, DDNames.SHORT_WAXED_EXPOSED_COPPER, Properties.ofFullCopy(Blocks.COPPER_DOOR.waxed().exposed()), BlockSetType.COPPER, true);
		DDRegistry.registerDoorBlockAndItem(DDNames.TALL_WAXED_WEATHERED_COPPER, DDNames.SHORT_WAXED_WEATHERED_COPPER, Properties.ofFullCopy(Blocks.COPPER_DOOR.waxed().weathered()), BlockSetType.COPPER, true);
		DDRegistry.registerDoorBlockAndItem(DDNames.TALL_WAXED_OXIDIZED_COPPER, DDNames.SHORT_WAXED_OXIDIZED_COPPER, Properties.ofFullCopy(Blocks.COPPER_DOOR.waxed().oxidized()), BlockSetType.COPPER, true);
	}
	
	// Register methods.
	public static void registerDoorBlockAndItem(String tallname, @Nullable String shortname, Block block, BlockSetType blocksettype, boolean includeShort) {
		registerDoorBlockAndItem(tallname, shortname, Properties.ofFullCopy(block), blocksettype, includeShort);
	}
	
	public static void registerDoorBlockAndItem(String tallname, @Nullable String shortname, Properties properties, BlockSetType blocksettype, boolean includeShort) {
		if (includeShort) {
			addDoor(shortname, () -> new ShortDoorBlock(blocksettype, withId(shortname, properties)));
		}
		addDoor(tallname, () -> new TallDoorBlock(blocksettype, withId(tallname, properties)));
	}
	
	public static void registerWeatheringDoorBlockAndItem(String tallname, @Nullable String shortname, Properties properties, BlockSetType blocksettype, boolean includeShort, WeatheringCopper.WeatherState state) {
		if (includeShort) {
			addDoor(shortname, () -> new ShortWeatheringDoorBlock(blocksettype, state, withId(shortname, properties)));
		}
		addDoor(tallname, () -> new TallWeatheringDoorBlock(blocksettype, state, withId(tallname, properties)));
	}
	
	public static void registerSlidingDoorBlockAndItem(String tallname, @Nullable String shortname, Block block, BlockSetType blocksettype, boolean includeShort) {
		if (includeShort) {
			throw new IllegalArgumentException("Short version of Macaw sliding doors are currently not supported.");
		}
		addDoor(tallname, () -> new TallSlidingDoorBlock(blocksettype, props(tallname, block)));
	}
	
	public static void registerStableDoorBlockAndItem(String tallname, @Nullable String shortname, Block block, BlockSetType blocksettype, boolean includeShort) {
		if (includeShort) {
			throw new IllegalArgumentException("Short version of Macaw stable doors are currently not supported.");
		}
		addDoor(tallname, () -> new TallStableDoorBlock(blocksettype, props(tallname, block)));
	}
	
	/**
	 * A door is only added once, whoever adds it first.
	 */
	private static void addDoor(String name, Supplier<Block> block) {
		if (DOOR_BLOCKS.stream().noneMatch(pair -> pair.getA().equals(name))) {
			DOOR_BLOCKS.add(new Pair<String, Block>(name, block.get()));
		}
	}
	
	/**
	 * The properties of another door, for the door of this name.
	 */
	public static Properties props(String name, Block from) {
		return withId(name, Properties.ofFullCopy(from));
	}
	
	private static Properties withId(String name, Properties properties) {
		return properties.setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(DramaticDoors.MOD_ID, name)));
	}
	
	/**
	 * The items are created when the items are registered, from the doors.
	 */
	public static void createItems() {
		if (!DOOR_ITEMS.isEmpty()) {
			return;
		}
		for (Pair<String, Block> pair : DOOR_BLOCKS) {
			Item.Properties properties = new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(DramaticDoors.MOD_ID, pair.getA()))).useBlockDescriptionPrefix();
			if (pair.getA().contains("netherite")) {
				properties.fireResistant();
			}
			// What the data map "furnace_fuels" did : wooden doors burn, except the nether ones.
			boolean tall = pair.getB() instanceof TallDoorBlock;
			BlockSetType type = tall ? ((TallDoorBlock)pair.getB()).type() : pair.getB() instanceof ShortDoorBlock door ? door.type() : null;
			if (type == BlockSetType.DEFAULT_WOOD || type == BlockSetType.CHERRY || type == BlockSetType.BAMBOO) {
				properties.cookingFuel(tall ? ContextIntProviders.COOKING_TIME_WOOD_BLOCKS : ContextIntProviders.COOKING_TIME_WOOD_ITEMS_EXTRA_SMALL);
			}
			DOOR_ITEMS.add(new Pair<String, Item>(pair.getA(), new BlockItem(pair.getB(), properties)));
		}
	}
	
	/* Utility functions for getting blocks by key. */
	public static Block getBlockByKey(Identifier loc) {
    	return getBlockByKey(loc, Blocks.OAK_DOOR);
    }
	
	public static Block getBlockByKey(Identifier loc, Block fallback) {
    	if (BuiltInRegistries.BLOCK.containsKey(loc)) {
    		return BuiltInRegistries.BLOCK.getValue(loc);
    	}
    	else {
    		return fallback; // Fallback
    	}
    }
    
    public static Block getBlockFromResourceLocation(Identifier resource) {
    	return getBlockFromResourceLocation(resource, Blocks.OAK_DOOR);
    }
    
    public static Block getBlockFromResourceLocation(Identifier resource, Block fallback) {
    	return BuiltInRegistries.BLOCK.getOptional(resource).orElse(fallback);
    }
}
