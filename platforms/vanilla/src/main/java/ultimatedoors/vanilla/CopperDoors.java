package ultimatedoors.vanilla;

import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

import com.fizzware.dramaticdoors.blocks.ShortWeatheringDoorBlock;
import com.fizzware.dramaticdoors.blocks.TallWeatheringDoorBlock;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.mojang.serialization.JsonOps;

import net.minecraft.core.RegistryAccess;
import net.minecraft.core.component.BlockTransformer.BlockTransformData;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.block.Block;

/**
 * What NeoForge does with data maps : the tall and the short copper doors can be waxed and scraped.<br>
 * The three blocks of a door have to change together, which the general mechanisms of the other mod loaders don't do.
 */
public final class CopperDoors
{
	/** The same file as the data map of the NeoForge version. */
	private static final String FILE = "/ultimatedoors/block_transforms.json";
	private static final Map<RegistryAccess, List<BlockTransformData>> SCRAPING = new WeakHashMap<>();

	/** What axes do, in addition to the vanilla transformations. */
	public static synchronized List<BlockTransformData> getScraping(RegistryAccess registries)
	{
		return SCRAPING.computeIfAbsent(registries, CopperDoors::load);
	}

	private static List<BlockTransformData> load(RegistryAccess registries)
	{
		try (Reader reader = new InputStreamReader(CopperDoors.class.getResourceAsStream(FILE), StandardCharsets.UTF_8))
		{
			var ops = registries.createSerializationContext(JsonOps.INSTANCE);
			List<BlockTransformData> list = new ArrayList<>();
			for (JsonElement json : JsonParser.parseReader(reader).getAsJsonObject().getAsJsonObject("values").getAsJsonArray("minecraft:axe"))
				list.add(BlockTransformData.CODEC.parse(ops, json).getOrThrow());
			return List.copyOf(list);
		}
		catch (java.io.IOException e)
		{
			throw new java.io.UncheckedIOException(e);
		}
	}

	/** The waxed version of a tall or short copper door, null for the other blocks. */
	public static Block getWaxed(Block block)
	{
		if (!(block instanceof TallWeatheringDoorBlock || block instanceof ShortWeatheringDoorBlock))
			return null;
		Identifier id = BuiltInRegistries.BLOCK.getKey(block);
		return BuiltInRegistries.BLOCK.getOptional(id.withPath(id.getPath().replaceFirst("_", "_waxed_"))).orElse(null);
	}

	private CopperDoors()
	{}
}
