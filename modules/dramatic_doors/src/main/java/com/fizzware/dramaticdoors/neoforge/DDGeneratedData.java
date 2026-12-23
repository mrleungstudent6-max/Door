package com.fizzware.dramaticdoors.neoforge;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.fizzware.dramaticdoors.DramaticDoors;
import com.fizzware.dramaticdoors.blocks.TallDoorBlock;
import com.fizzware.dramaticdoors.compat.DDCompatAdvancement;
import com.fizzware.dramaticdoors.compat.DDCompatRecipe;
import com.fizzware.dramaticdoors.registry.DDRegistry;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.event.AddPackFindersEvent;
import oshi.util.tuples.Pair;
import ultimatedoors.pack.GeneratedPack;

/**
 * The recipes, their advancements and the loot tables of the doors which are only registered when another mod is present.<br>
 * They were injected into the managers with mixins before 26.4 ; a data pack does it without touching the game.
 */
public class DDGeneratedData
{
	public static void addPack(AddPackFindersEvent event) {
		GeneratedPack.add(event, PackType.SERVER_DATA, DramaticDoors.MOD_ID + ":generated_data", "Dramatic Doors generated data", DDGeneratedData::files);
	}

	private static Map<Identifier, JsonElement> files() {
		Map<Identifier, JsonElement> files = new LinkedHashMap<>();
		for (List<JsonObject> recipes : List.of(DDCompatRecipe.SHORT_DOOR_RECIPES, DDCompatRecipe.TALL_DOOR_RECIPES)) {
			for (JsonObject recipe : recipes) {
				files.put(id("recipe/" + path(recipe.getAsJsonObject("result").get("id").getAsString())), recipe);
			}
		}
		for (JsonObject advancement : DDCompatAdvancement.RECIPE_ADVANCEMENTS) {
			String recipe = path(advancement.getAsJsonObject("rewards").getAsJsonArray("recipes").get(0).getAsString());
			// An advancement cannot unlock a recipe which does not exist.
			if (files.containsKey(id("recipe/" + recipe))) {
				files.put(id("advancement/recipes/redstone/" + recipe), advancement);
			}
		}
		for (Pair<String, Block> pair : DDRegistry.DOOR_BLOCKS) {
			files.put(id("loot_table/blocks/" + pair.getA()), lootTable(pair.getA(), pair.getB() instanceof TallDoorBlock));
		}
		return files;
	}

	private static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(DramaticDoors.MOD_ID, path + ".json");
	}

	private static String path(String id) {
		return Identifier.parse(id).getPath();
	}

	// A tall door is dropped by its lower third.
	private static JsonElement lootTable(String name, boolean tall) {
		String id = DramaticDoors.MOD_ID + ":" + name;
		String condition = tall ? "\"condition\":{\"type\":\"minecraft:match_block\",\"blocks\":\"" + id + "\",\"state\":{\"third\":\"lower\"}}," : "";
		return JsonParser.parseString("{\"type\":\"minecraft:block\",\"pools\":[{\"rolls\":1,\"entries\":[{\"type\":\"minecraft:item\"," + condition + "\"name\":\"" + id + "\"}],\"condition\":{\"type\":\"minecraft:survives_explosion\"}}]}");
	}
}
