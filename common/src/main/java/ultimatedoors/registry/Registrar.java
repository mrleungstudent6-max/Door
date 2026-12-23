package ultimatedoors.registry;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

/**
 * The objects of one mod for one registry. They are created when the registry is filled, in the order they were declared.
 */
public class Registrar<T>
{
	private record Pending<T, I extends T>(RegistryEntry<I> entry, Function<Identifier, ? extends I> factory)
	{
		void register(Registration.Helper<T> helper)
		{
			I value = factory.apply(entry.getId());
			helper.register(entry.getId(), value);
			entry.set(value);
		}
	}

	protected final ResourceKey<? extends Registry<T>> registry;
	private final String modId;
	private final List<Pending<T, ? extends T>> pending = new ArrayList<>();

	protected Registrar(ResourceKey<? extends Registry<T>> registry, String modId)
	{
		this.registry = registry;
		this.modId = modId;
	}

	public static <T> Registrar<T> create(ResourceKey<? extends Registry<T>> registry, String modId)
	{
		return new Registrar<>(registry, modId);
	}

	public static Blocks createBlocks(String modId)
	{
		return new Blocks(modId);
	}

	public static Items createItems(String modId)
	{
		return new Items(modId);
	}

	protected Identifier id(String name)
	{
		return Identifier.fromNamespaceAndPath(modId, name);
	}

	protected <I extends T, E extends RegistryEntry<I>> E add(E entry, Function<Identifier, ? extends I> factory)
	{
		pending.add(new Pending<>(entry, factory));
		return entry;
	}

	public <I extends T> RegistryEntry<I> register(String name, Supplier<? extends I> factory)
	{
		return add(new RegistryEntry<>(id(name)), id -> factory.get());
	}

	public <I extends T> RegistryEntry<I> register(String name, Function<Identifier, ? extends I> factory)
	{
		return add(new RegistryEntry<>(id(name)), factory);
	}

	public List<RegistryEntry<? extends T>> getEntries()
	{
		List<RegistryEntry<? extends T>> entries = new ArrayList<>();
		pending.forEach(p -> entries.add(p.entry));
		return Collections.unmodifiableList(entries);
	}

	/** Called once, when the mod is loaded. */
	public void register()
	{
		Registration.on(registry, Registration.NORMAL, helper -> pending.forEach(p -> p.register(helper)));
	}

	public static class Blocks extends Registrar<Block>
	{
		private Blocks(String modId)
		{
			super(Registries.BLOCK, modId);
		}

		@Override
		public <B extends Block> BlockEntry<B> register(String name, Function<Identifier, ? extends B> factory)
		{
			return add(new BlockEntry<B>(id(name)), factory);
		}

		public <B extends Block> BlockEntry<B> registerBlock(String name, Function<BlockBehaviour.Properties, ? extends B> factory, UnaryOperator<BlockBehaviour.Properties> properties)
		{
			return registerBlock(name, factory, () -> properties.apply(BlockBehaviour.Properties.of()));
		}

		public <B extends Block> BlockEntry<B> registerBlock(String name, Function<BlockBehaviour.Properties, ? extends B> factory, Supplier<BlockBehaviour.Properties> properties)
		{
			return add(new BlockEntry<B>(id(name)), id -> factory.apply(properties.get().setId(ResourceKey.create(Registries.BLOCK, id))));
		}
	}

	public static class Items extends Registrar<Item>
	{
		private Items(String modId)
		{
			super(Registries.ITEM, modId);
		}

		public <I extends Item> ItemEntry<I> registerItem(String name, Function<Item.Properties, ? extends I> factory)
		{
			return registerItem(name, factory, UnaryOperator.identity());
		}

		public <I extends Item> ItemEntry<I> registerItem(String name, Function<Item.Properties, ? extends I> factory, UnaryOperator<Item.Properties> properties)
		{
			return add(new ItemEntry<I>(id(name)), id -> factory.apply(properties.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id)))));
		}
	}
}
