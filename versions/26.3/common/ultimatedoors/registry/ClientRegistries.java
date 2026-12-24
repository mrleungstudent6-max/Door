package ultimatedoors.registry;

import com.mojang.serialization.MapCodec;

import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperties;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderers;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;

/**
 * Before 26.4, the client had no registries for these : each has its own map. The keys only exist here.
 */
public final class ClientRegistries
{
	public static final ResourceKey<Registry<BlockEntityRendererProvider<?, ?>>> BLOCK_ENTITY_RENDERER = key("block_entity_renderer");
	public static final ResourceKey<Registry<MenuScreens.ScreenConstructor<?, ?>>> MENU_SCREEN = key("menu_screen");
	public static final ResourceKey<Registry<MapCodec<? extends SpecialModelRenderer.Unbaked<?>>>> SPECIAL_MODEL_RENDERER_TYPE = key("special_model_renderer_type");
	public static final ResourceKey<Registry<MapCodec<? extends RangeSelectItemModelProperty>>> RANGE_SELECT_ITEM_MODEL_PROPERTY_TYPE = key("range_select_item_model_property_type");

	/** Called when the blocks and the menus are registered, before the models are loaded. */
	@SuppressWarnings({ "unchecked", "rawtypes" })
	public static void fill()
	{
		run(BLOCK_ENTITY_RENDERER, (id, renderer) -> BlockEntityRenderers.register((net.minecraft.world.level.block.entity.BlockEntityType) BuiltInRegistries.BLOCK_ENTITY_TYPE.getValue(id), (BlockEntityRendererProvider) renderer));
		run(MENU_SCREEN, (id, screen) -> MenuScreens.register((net.minecraft.world.inventory.MenuType) BuiltInRegistries.MENU.getValue(id), (MenuScreens.ScreenConstructor) screen));
		run(SPECIAL_MODEL_RENDERER_TYPE, (id, codec) -> SpecialModelRenderers.ID_MAPPER.put(id, (MapCodec) codec));
		run(RANGE_SELECT_ITEM_MODEL_PROPERTY_TYPE, (id, codec) -> RangeSelectItemModelProperties.ID_MAPPER.put(id, (MapCodec) codec));
	}

	private static void run(ResourceKey<?> registry, Registration.Helper<Object> helper)
	{
		for (int phase = Registration.NORMAL; phase <= Registration.LAST; phase++)
			Registration.run(registry, phase, helper);
	}

	private static <T> ResourceKey<Registry<T>> key(String name)
	{
		return ResourceKey.createRegistryKey(Identifier.fromNamespaceAndPath("ultimatedoors", "client/" + name));
	}

	private ClientRegistries()
	{}
}
