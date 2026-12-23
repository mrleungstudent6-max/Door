package nadiendev.malisisdoorsrevived.client;

import nadiendev.malisisdoorsrevived.menu.DoorFactoryMenu;
import net.minecraft.core.registries.BuiltInRegistries;
import java.util.function.Supplier;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.RegisterEvent;
import nadiendev.malisisdoorsrevived.MalisisDoors;
import nadiendev.malisisdoorsrevived.animated.AnimatedCopiesClient;
import nadiendev.malisisdoorsrevived.client.item.ForcefieldStateProperty;
import nadiendev.malisisdoorsrevived.client.item.MalisisItemSpecialRenderer;
import nadiendev.malisisdoorsrevived.client.renderer.DoorRenderer;
import nadiendev.malisisdoorsrevived.client.renderer.FenceGateRenderer;
import nadiendev.malisisdoorsrevived.client.renderer.ForcefieldRenderer;
import nadiendev.malisisdoorsrevived.client.renderer.GarageDoorRenderer;
import nadiendev.malisisdoorsrevived.client.renderer.MultiBlockDoorRenderer;
import nadiendev.malisisdoorsrevived.client.renderer.TrapDoorRenderer;
import nadiendev.malisisdoorsrevived.client.screen.DoorFactoryScreen;
import nadiendev.malisisdoorsrevived.registry.ModBlockEntities;
import nadiendev.malisisdoorsrevived.registry.ModMenus;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

/**
 * Client entry point of MalisisDoors.
 *
 * @author Ordinastie
 */
@Mod(value = MalisisDoors.MODID, dist = Dist.CLIENT)
public class MalisisDoorsClient
{
	public MalisisDoorsClient(IEventBus modEventBus, ModContainer container)
	{
		container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
		modEventBus.addListener(MalisisDoorsClient::registerClientRegistries);
		AnimatedCopiesClient.init(modEventBus);
	}

	/** Since 26.4 the renderers, screens and item model types live in client registries, filled like any other registry. */
	private static void registerClientRegistries(RegisterEvent event)
	{
		event.register(ClientRegistries.BLOCK_ENTITY_RENDERER, helper -> {
			registerRenderer(helper, ModBlockEntities.DOOR, DoorRenderer::new);
			registerRenderer(helper, ModBlockEntities.SALOON_DOOR, DoorRenderer::new);
			registerRenderer(helper, ModBlockEntities.CUSTOM_DOOR, DoorRenderer::new);
			registerRenderer(helper, ModBlockEntities.TRAPDOOR, TrapDoorRenderer::new);
			registerRenderer(helper, ModBlockEntities.FENCE_GATE, FenceGateRenderer::new);
			registerRenderer(helper, ModBlockEntities.GARAGE_DOOR, GarageDoorRenderer::new);
			registerRenderer(helper, ModBlockEntities.MULTIBLOCK_DOOR, MultiBlockDoorRenderer::new);
			registerRenderer(helper, ModBlockEntities.FORCEFIELD, ForcefieldRenderer::new);
		});
		event.register(ClientRegistries.MENU_SCREEN, helper -> {
			MenuScreens.ScreenConstructor<DoorFactoryMenu, DoorFactoryScreen> factory = DoorFactoryScreen::new;
			helper.register(BuiltInRegistries.MENU.getKey(ModMenus.DOOR_FACTORY.get()), factory);
		});
		event.register(ClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, helper -> helper.register(MalisisDoors.id("item"), MalisisItemSpecialRenderer.Unbaked.CODEC));
		event.register(ClientRegistries.RANGE_SELECT_ITEM_MODEL_PROPERTY_TYPE, helper -> helper.register(MalisisDoors.id("forcefield_state"), ForcefieldStateProperty.CODEC));
	}

	private static <T extends BlockEntity, R extends BlockEntity, S extends BlockEntityRenderState> void registerRenderer(RegisterEvent.RegisterHelper<BlockEntityRendererProvider<?, ?>> helper, Supplier<BlockEntityType<T>> type, BlockEntityRendererProvider<R, S> renderer)
	{
		helper.register(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(type.get()), renderer);
	}
}
