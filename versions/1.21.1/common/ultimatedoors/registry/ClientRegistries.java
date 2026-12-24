package ultimatedoors.registry;

import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;

/**
 * Before 26.4, the client had no registries for these : each has its own map. The keys only exist here.
 */
public final class ClientRegistries
{
	public static final ResourceKey<Registry<BlockEntityRendererProvider<?>>> BLOCK_ENTITY_RENDERER = key("block_entity_renderer");
	public static final ResourceKey<Registry<MenuScreens.ScreenConstructor<?, ?>>> MENU_SCREEN = key("menu_screen");

	/** Called when the blocks and the menus are registered, before the models are loaded. */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public static void fill()
	{
		run(BLOCK_ENTITY_RENDERER, (id, renderer) -> BlockEntityRenderers.register((net.minecraft.world.level.block.entity.BlockEntityType) BuiltInRegistries.BLOCK_ENTITY_TYPE.get(id), (BlockEntityRendererProvider) renderer));
		run(MENU_SCREEN, (id, screen) -> MenuScreens.register((net.minecraft.world.inventory.MenuType) BuiltInRegistries.MENU.get(id), (MenuScreens.ScreenConstructor) screen));
	}

	private static void run(ResourceKey<?> registry, Registration.Helper<Object> helper)
	{
		for (int phase = Registration.NORMAL; phase <= Registration.LAST; phase++)
			Registration.run(registry, phase, helper);
	}

	private static <T> ResourceKey<Registry<T>> key(String name)
	{
		return ResourceKey.createRegistryKey(ResourceLocation.fromNamespaceAndPath("ultimatedoors", "client/" + name));
	}

	private ClientRegistries()
	{}
}
