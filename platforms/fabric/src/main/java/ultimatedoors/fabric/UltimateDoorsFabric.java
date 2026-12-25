package ultimatedoors.fabric;

import java.util.List;

import com.extracraftx.minecraft.extradoors.ExtraDoors;
import com.fizzware.dramaticdoors.setup.DDContent;
import com.mcwdoors.kikoz.MacawsDoors;

import io.blodhgarm.door_knocking.DoorKnocking;
import nadiendev.malisiscorerevived.MalisisCore;
import nadiendev.malisisdoorsrevived.MalisisDoors;
import nadiendev.malisisdoorsrevived.event.VanillaDoorReplacer;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTabOutput;
import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.registry.LandPathTypeRegistry;
import net.fabricmc.fabric.api.resource.v1.ResourceLoader;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.packs.PackType;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.CreativeModeTab.TabVisibility;
import net.minecraft.world.item.ItemStack;
import ultimatedoors.UltimateDoors;
import ultimatedoors.platform.DoorPathExtension;
import ultimatedoors.registry.CreativeTabContents;
import ultimatedoors.registry.Registration;

public class UltimateDoorsFabric implements ModInitializer
{
	/** In the order of their dependencies. */
	private static final List<ResourceKey<? extends Registry<?>>> REGISTRIES = List.of(	Registries.SOUND_EVENT, Registries.DATA_COMPONENT_TYPE, Registries.BLOCK, Registries.ITEM,
																						Registries.BLOCK_ENTITY_TYPE, Registries.MENU, Registries.RECIPE_SERIALIZER,
																						Registries.CREATIVE_MODE_TAB);

	@Override
	public void onInitialize()
	{
		MalisisCore.init();
		MalisisDoors.init();
		MacawsDoors.init();
		ExtraDoors.init();
		DDContent.init();
		DoorKnocking.onInitialize(FabricLoader.getInstance()::getConfigDir);
		UltimateDoors.init();
		FabricConfig.init();

		ResourceLoader.get(PackType.SERVER_DATA).registerReloadListener(DoorKnocking.CONFIG_HOLDER.getId(), DoorKnocking.CONFIG_HOLDER);
		CreativeModeTabEvents.MODIFY_OUTPUT_ALL.register((tab, output) -> BuiltInRegistries.CREATIVE_MODE_TAB	.getResourceKey(tab)
																												.ifPresent(key -> DDContent.assignItemsToTabs(key, new TabContents(output))));
		UseBlockCallback.EVENT.register((player, level, hand, hit) -> VanillaDoorReplacer.onRightClickBlock(player, level, hand, hit));
		//called when the click starts ; the server plays the sound for everyone
		AttackBlockCallback.EVENT.register((player, level, hand, pos, direction) -> {
			if (!level.isClientSide() && !player.isSpectator())
				DoorKnocking.attemptDoorInteraction(player, level, pos);
			return InteractionResult.PASS;
		});
	}

	/**
	 * Called once the other mods have registered their blocks : some of our doors are copies of theirs.
	 */
	public static void registerContents()
	{
		REGISTRIES.forEach(key -> register(BuiltInRegistries.REGISTRY, key));
		BuiltInRegistries.BLOCK.forEach(block -> {
			if (block instanceof DoorPathExtension door)
				LandPathTypeRegistry.register(block, (state, neighbor) -> neighbor ? null : door.getDoorPathType(state));
		});
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	static void register(Registry<? extends Registry<?>> registries, ResourceKey<? extends Registry<?>> key)
	{
		Registry registry = registries.getValue(key.identifier());
		for (int phase = Registration.NORMAL; phase <= Registration.LAST; phase++)
			Registration.run(key, phase, (id, value) -> Registry.register(registry, id, value));
	}

	private record TabContents(FabricCreativeModeTabOutput output) implements CreativeTabContents
	{
		@Override
		public boolean contains(ItemStack stack)
		{
			return output.getDisplayStacks().stream().anyMatch(other -> ItemStack.isSameItemSameComponents(other, stack));
		}

		@Override
		public void add(ItemStack stack)
		{
			output.accept(stack, TabVisibility.PARENT_AND_SEARCH_TABS);
		}

		@Override
		public void insertBefore(ItemStack existing, ItemStack stack)
		{
			output.insertBefore(existing, List.of(stack), TabVisibility.PARENT_TAB_ONLY);
		}

		@Override
		public void insertAfter(ItemStack existing, ItemStack stack)
		{
			output.insertAfter(existing, List.of(stack), TabVisibility.PARENT_TAB_ONLY);
		}
	}
}
