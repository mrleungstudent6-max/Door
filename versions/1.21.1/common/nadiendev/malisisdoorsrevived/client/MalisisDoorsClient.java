package nadiendev.malisisdoorsrevived.client;

import java.util.List;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.core.BlockPos;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.client.Minecraft;
import nadiendev.malisisdoorsrevived.registry.ModItems;
import nadiendev.malisisdoorsrevived.registry.ModBlocks;
import nadiendev.malisisdoorsrevived.item.ForcefieldItem;
import nadiendev.malisisdoorsrevived.menu.DoorFactoryMenu;
import net.minecraft.core.registries.BuiltInRegistries;
import java.util.function.Supplier;
import ultimatedoors.registry.ClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import nadiendev.malisisdoorsrevived.MalisisDoors;
import ultimatedoors.registry.Registration;
import nadiendev.malisisdoorsrevived.client.renderer.DoorRenderer;
import nadiendev.malisisdoorsrevived.client.renderer.FenceGateRenderer;
import nadiendev.malisisdoorsrevived.client.renderer.ForcefieldRenderer;
import nadiendev.malisisdoorsrevived.client.renderer.GarageDoorRenderer;
import nadiendev.malisisdoorsrevived.client.renderer.MultiBlockDoorRenderer;
import nadiendev.malisisdoorsrevived.client.renderer.TrapDoorRenderer;
import nadiendev.malisisdoorsrevived.client.screen.DoorFactoryScreen;
import nadiendev.malisisdoorsrevived.registry.ModBlockEntities;
import nadiendev.malisisdoorsrevived.registry.ModMenus;

/**
 * Client entry point of MalisisDoors.
 *
 * @author Ordinastie
 */
public class MalisisDoorsClient
{
	public static void init()
	{
		registerClientRegistries();
	}

	/** See {@link ClientRegistries}. */
	private static void registerClientRegistries()
	{
		Registration.on(ClientRegistries.BLOCK_ENTITY_RENDERER, Registration.NORMAL, helper -> {
			registerRenderer(helper, ModBlockEntities.DOOR, DoorRenderer::new);
			registerRenderer(helper, ModBlockEntities.SALOON_DOOR, DoorRenderer::new);
			registerRenderer(helper, ModBlockEntities.CUSTOM_DOOR, DoorRenderer::new);
			registerRenderer(helper, ModBlockEntities.TRAPDOOR, TrapDoorRenderer::new);
			registerRenderer(helper, ModBlockEntities.FENCE_GATE, FenceGateRenderer::new);
			registerRenderer(helper, ModBlockEntities.GARAGE_DOOR, GarageDoorRenderer::new);
			registerRenderer(helper, ModBlockEntities.MULTIBLOCK_DOOR, MultiBlockDoorRenderer::new);
			registerRenderer(helper, ModBlockEntities.FORCEFIELD, ForcefieldRenderer::new);
		});
		Registration.on(ClientRegistries.MENU_SCREEN, Registration.NORMAL, helper -> {
			MenuScreens.ScreenConstructor<DoorFactoryMenu, DoorFactoryScreen> factory = DoorFactoryScreen::new;
			helper.register(BuiltInRegistries.MENU.getKey(ModMenus.DOOR_FACTORY.get()), factory);
		});
	}

	private static <T extends BlockEntity, R extends BlockEntity> void registerRenderer(Registration.Helper<BlockEntityRendererProvider<?>> helper, Supplier<BlockEntityType<T>> type, BlockEntityRendererProvider<R> renderer)
	{
		helper.register(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(type.get()), renderer);
	}

	/** Once the items are registered : the model of the controller changes with the selection. */
	public static void registerItemProperties()
	{
		ItemProperties.register(ModItems.FORCEFIELD_CONTROLLER.get(), MalisisDoors.id("state"), (stack, level, entity, seed) -> getForcefieldState(stack));
	}

	/** The items drawn by {@link MalisisItemRenderer}. */
	public static List<Item> itemsWithRenderer()
	{
		return List.of(ModItems.CUSTOM_DOOR.get(), ModBlocks.VERTICAL_HATCH.get().asItem(), ModItems.HITECH_DOOR.get(), ModItems.RUSTY_HANDLE.get());
	}

	/**
	 * State of the forcefield controller, used by the item model : 0 idle, 0.25 first corner selected, 0.5 invalid, 0.75 valid.
	 */
	private static float getForcefieldState(ItemStack stack)
	{
		ForcefieldItem.Selection selection = ForcefieldItem.getSelection(stack);
		if (selection == null)
			return 0;
		Minecraft mc = Minecraft.getInstance();
		if (!(mc.hitResult instanceof BlockHitResult hit) || hit.getType() != HitResult.Type.BLOCK)
			return 0.25F;
		BlockPos pos = hit.getBlockPos().relative(hit.getDirection());
		boolean creative = mc.player != null && mc.player.isCreative();
		return ForcefieldItem.isValid(stack, selection.pos(), pos, creative) ? 0.75F : 0.5F;
	}
}
