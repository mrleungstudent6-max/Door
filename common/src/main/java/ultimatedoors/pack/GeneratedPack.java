package ultimatedoors.pack;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.jspecify.annotations.Nullable;

import com.google.gson.JsonElement;

import net.minecraft.SharedConstants;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackMetadataResources;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PackSelectionConfig;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.metadata.MetadataSectionType;
import net.minecraft.server.packs.metadata.pack.PackMetadataSection;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.server.packs.resources.IoSupplier;
import net.minecraft.util.InclusiveRange;
import net.neoforged.neoforge.event.AddPackFindersEvent;

/**
 * A built-in pack whose json files only exist in memory. It is at the bottom of the list, so that any other pack can replace its files.
 */
public class GeneratedPack implements PackResources
{
	private final PackLocationInfo location;
	private final PackType type;
	private final Supplier<Map<Identifier, JsonElement>> generator;
	private @Nullable Map<Identifier, byte[]> files;

	private GeneratedPack(PackLocationInfo location, PackType type, Supplier<Map<Identifier, JsonElement>> generator)
	{
		this.location = location;
		this.type = type;
		this.generator = generator;
	}

	/**
	 * @param generator gives the files, by full path (<code>namespace:recipe/name.json</code>). Called when the pack is first read.
	 */
	public static void add(AddPackFindersEvent event, PackType type, String id, String title, Supplier<Map<Identifier, JsonElement>> generator)
	{
		if (event.getPackType() != type)
			return;
		PackLocationInfo location = new PackLocationInfo(id, Component.literal(title), PackSource.BUILT_IN, Optional.empty());
		Pack.ResourcesSupplier supplier = new Pack.ResourcesSupplier()
		{
			@Override
			public PackMetadataResources openMetadata(PackLocationInfo info)
			{
				return new GeneratedPack(info, type, generator);
			}

			@Override
			public Stream<PackResources> openResources(PackLocationInfo info, Pack.Metadata metadata)
			{
				return Stream.of(new GeneratedPack(info, type, generator));
			}
		};
		Pack pack = Pack.readMetaAndCreate(location, supplier, type, new PackSelectionConfig(true, Pack.Position.BOTTOM, true));
		if (pack != null)
			event.addRepositorySource(consumer -> consumer.accept(pack));
	}

	private synchronized Map<Identifier, byte[]> files()
	{
		if (files == null)
		{
			Map<Identifier, byte[]> map = new LinkedHashMap<>();
			generator.get().forEach((path, json) -> map.put(path, json.toString().getBytes(StandardCharsets.UTF_8)));
			files = map;
		}
		return files;
	}

	@Override
	public @Nullable IoSupplier<InputStream> getRootResource(String... elements)
	{
		return null;
	}

	@Override
	public @Nullable IoSupplier<InputStream> getResource(PackType type, Identifier location)
	{
		byte[] bytes = type == this.type ? files().get(location) : null;
		return bytes != null ? () -> new ByteArrayInputStream(bytes) : null;
	}

	@Override
	public void listResources(PackType type, String namespace, String path, ResourceOutput output)
	{
		if (type != this.type)
			return;
		files().forEach((location, bytes) -> {
			if (location.getNamespace().equals(namespace) && location.getPath().startsWith(path + "/"))
				output.accept(location, () -> new ByteArrayInputStream(bytes));
		});
	}

	@Override
	public Set<String> getNamespaces(PackType type)
	{
		return type == this.type ? files().keySet().stream().map(Identifier::getNamespace).collect(Collectors.toSet()) : Set.of();
	}

	@Override
	@SuppressWarnings("unchecked")
	public <T> @Nullable T getMetadataSection(MetadataSectionType<T> section)
	{
		if (!"pack".equals(section.name()))
			return null;
		return (T) new PackMetadataSection(location.title(), new InclusiveRange<>(SharedConstants.getCurrentVersion().packVersion(type)));
	}

	@Override
	public PackLocationInfo location()
	{
		return location;
	}

	@Override
	public void close()
	{}
}
