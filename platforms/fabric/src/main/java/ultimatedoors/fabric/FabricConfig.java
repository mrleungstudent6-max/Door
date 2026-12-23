package ultimatedoors.fabric;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

import org.jspecify.annotations.Nullable;

import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;

import nadiendev.malisisdoorsrevived.MalisisDoors;
import nadiendev.malisisdoorsrevived.config.MalisisDoorsConfig;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import ultimatedoors.UltimateDoors;
import ultimatedoors.config.ConfigOption;
import ultimatedoors.config.ConfigSpec;

/**
 * Fabric has no configurations : the options are in <code>config/malisisdoors.json</code>, and the server sends its own to the clients.
 */
public final class FabricConfig
{
	/** The options of the server. */
	public record Sync(Map<String, Boolean> values) implements CustomPacketPayload
	{
		public static final Type<Sync> TYPE = new Type<>(MalisisDoors.id("config"));
		public static final StreamCodec<FriendlyByteBuf, Sync> CODEC = StreamCodec.composite(	ByteBufCodecs.map(HashMap::new, ByteBufCodecs.STRING_UTF8, ByteBufCodecs.BOOL),
																								sync -> new HashMap<>(sync.values),
																								Sync::new);

		@Override
		public Type<Sync> type()
		{
			return TYPE;
		}
	}

	private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("malisisdoors.json");
	private static volatile Map<String, Boolean> local = Map.of();
	/** The options of the server this client is connected to. */
	private static volatile @Nullable Map<String, Boolean> remote;

	static void init()
	{
		ConfigSpec spec = MalisisDoorsConfig.SERVER_SPEC;
		local = load(spec);
		for (ConfigOption option : spec.options())
		{
			String key = key(option);
			option.bind(() -> {
				Map<String, Boolean> values = remote;
				return (values != null ? values : local).getOrDefault(key, option.defaultValue());
			});
		}
		spec.bind(() -> true);
		PayloadTypeRegistry.clientboundPlay().register(Sync.TYPE, Sync.CODEC);
		ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> sender.sendPacket(new Sync(local)));
	}

	static void setRemote(@Nullable Map<String, Boolean> values)
	{
		remote = values;
	}

	private static String key(ConfigOption option)
	{
		return option.section() + "." + option.name();
	}

	private static Map<String, Boolean> load(ConfigSpec spec)
	{
		JsonObject file = new JsonObject();
		if (Files.exists(FILE))
		{
			try
			{
				file = JsonParser.parseString(Files.readString(FILE)).getAsJsonObject();
			}
			catch (IOException | JsonParseException | IllegalStateException e)
			{
				//the player can fix the file : it's not overwritten
				UltimateDoors.LOGGER.error("Can't read {}, using the default options", FILE, e);
				return Map.of();
			}
		}
		Map<String, Boolean> values = new HashMap<>();
		JsonObject complete = new JsonObject();
		spec.sections().keySet().forEach(section -> complete.add(section, new JsonObject()));
		for (ConfigOption option : spec.options())
		{
			boolean value = option.defaultValue();
			if (file.get(option.section()) instanceof JsonObject section)
			{
				JsonElement json = section.get(option.name());
				if (json != null && json.isJsonPrimitive() && json.getAsJsonPrimitive().isBoolean())
					value = json.getAsBoolean();
			}
			values.put(key(option), value);
			complete.getAsJsonObject(option.section()).addProperty(option.name(), value);
		}
		if (!complete.equals(file))
		{
			try
			{
				Files.createDirectories(FILE.getParent());
				Files.writeString(FILE, new GsonBuilder().setPrettyPrinting().create().toJson(complete));
			}
			catch (IOException e)
			{
				UltimateDoors.LOGGER.warn("Can't write {}", FILE, e);
			}
		}
		return Map.copyOf(values);
	}

	private FabricConfig()
	{}
}
