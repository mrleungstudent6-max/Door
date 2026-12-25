package ultimatedoors.forge;

import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.eventbus.api.EventPriority;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModContainer;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.IForgeRegistryEntry;
import ultimatedoors.registry.Registration;

/**
 * Before 1.19, each registry of Forge has its event, and the entries know their name.
 */
final class RegistryEvents
{
	static void listen(IEventBus bus)
	{
		listen(bus, Block.class, ForgeRegistries.BLOCKS, Registry.BLOCK_REGISTRY);
		listen(bus, Item.class, ForgeRegistries.ITEMS, Registry.ITEM_REGISTRY);
		listen(bus, BlockEntityType.class, ForgeRegistries.BLOCK_ENTITIES, Registry.BLOCK_ENTITY_TYPE_REGISTRY);
		listen(bus, MenuType.class, ForgeRegistries.CONTAINERS, Registry.MENU_REGISTRY);
		listen(bus, SoundEvent.class, ForgeRegistries.SOUND_EVENTS, Registry.SOUND_EVENT_REGISTRY);
		listen(bus, RecipeSerializer.class, ForgeRegistries.RECIPE_SERIALIZERS, Registry.RECIPE_SERIALIZER_REGISTRY);
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	private static void listen(IEventBus bus, Class type, IForgeRegistry registry, ResourceKey<? extends Registry<?>> key)
	{
		bus.addGenericListener(type, EventPriority.NORMAL, false, RegistryEvent.Register.class, event -> register(registry, key, Registration.NORMAL));
		bus.addGenericListener(type, EventPriority.LOW, false, RegistryEvent.Register.class, event -> register(registry, key, Registration.AFTER_OTHER_MODS));
		bus.addGenericListener(type, EventPriority.LOWEST, false, RegistryEvent.Register.class, event -> register(registry, key, Registration.LAST));
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	private static void register(IForgeRegistry registry, ResourceKey<? extends Registry<?>> key, int phase)
	{
		ModLoadingContext context = ModLoadingContext.get();
		ModContainer active = context.getActiveContainer();
		try
		{
			Registration.run(key, phase, (id, value) -> {
				//Forge warns when a mod registers something for another one
				context.setActiveContainer(ModList.get().getModContainerById(id.getNamespace()).map(ModContainer.class::cast).orElse(active));
				IForgeRegistryEntry entry = (IForgeRegistryEntry) value;
				entry.setRegistryName(id);
				registry.register(entry);
			});
		}
		finally
		{
			context.setActiveContainer(active);
		}
	}

	private RegistryEvents()
	{}
}
