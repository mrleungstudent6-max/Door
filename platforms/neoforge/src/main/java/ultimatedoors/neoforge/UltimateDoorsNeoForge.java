package ultimatedoors.neoforge;

import com.extracraftx.minecraft.extradoors.ExtraDoors;
import com.fizzware.dramaticdoors.DramaticDoors;
import com.fizzware.dramaticdoors.setup.DDContent;
import com.mcwdoors.kikoz.MacawsDoors;

import io.blodhgarm.door_knocking.DoorKnocking;
import nadiendev.malisiscorerevived.MalisisCore;
import nadiendev.malisisdoorsrevived.MalisisDoors;
import nadiendev.malisisdoorsrevived.config.MalisisDoorsConfig;
import nadiendev.malisisdoorsrevived.event.VanillaDoorReplacer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.CreativeModeTab.TabVisibility;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.AddPackFindersEvent;
import net.neoforged.neoforge.event.AddServerReloadListenersEvent;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.neoforge.registries.RegisterEvent;
import ultimatedoors.UltimateDoors;
import ultimatedoors.config.ConfigOption;
import ultimatedoors.config.ConfigSpec;
import ultimatedoors.platform.Platform;
import ultimatedoors.registry.CreativeTabContents;
import ultimatedoors.registry.Registration;

/**
 * The entry points of the seven mods of the bundle on NeoForge.
 */
@Mod(UltimateDoors.MOD_ID)
public class UltimateDoorsNeoForge
{
	public UltimateDoorsNeoForge(IEventBus modEventBus)
	{
		UltimateDoors.init();
		modEventBus.addListener(EventPriority.NORMAL, (RegisterEvent event) -> register(event, Registration.NORMAL));
		modEventBus.addListener(EventPriority.LOW, (RegisterEvent event) -> register(event, Registration.AFTER_OTHER_MODS));
		modEventBus.addListener(EventPriority.LOWEST, (RegisterEvent event) -> register(event, Registration.LAST));
		modEventBus.addListener((AddPackFindersEvent event) -> Platform.PACKS.stream().filter(pack -> pack.type() == event.getPackType()).forEach(pack -> event.addRepositorySource(pack.source())));
		modEventBus.addListener((BuildCreativeModeTabContentsEvent event) -> DDContent.assignItemsToTabs(event.getTabKey(), new TabContents(event)));

		NeoForge.EVENT_BUS.addListener((AddServerReloadListenersEvent event) -> event.addListener(DoorKnocking.CONFIG_HOLDER.getId(), DoorKnocking.CONFIG_HOLDER));
		NeoForge.EVENT_BUS.addListener(UltimateDoorsNeoForge::onLeftClick);
		NeoForge.EVENT_BUS.addListener(UltimateDoorsNeoForge::onRightClick);
		NeoForge.EVENT_BUS.addListener((BlockEvent.EntityPlaceEvent event) -> VanillaDoorReplacer.onBlockPlaced(event.getLevel(), event.getPos()));
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	private static void register(RegisterEvent event, int phase)
	{
		Registration.run(event.getRegistryKey(), phase, (id, value) -> event.register((net.minecraft.resources.ResourceKey) event.getRegistryKey(), id, () -> value));
	}

	//only when the click starts, not while the player keeps mining ; the server plays the sound for everyone
	private static void onLeftClick(PlayerInteractEvent.LeftClickBlock event)
	{
		if (!event.getLevel().isClientSide() && event.getAction() == PlayerInteractEvent.LeftClickBlock.Action.START)
			DoorKnocking.attemptDoorInteraction(event.getEntity(), event.getLevel(), event.getPos());
	}

	private static void onRightClick(PlayerInteractEvent.RightClickBlock event)
	{
		InteractionResult result = VanillaDoorReplacer.onRightClickBlock(event.getEntity(), event.getLevel(), event.getHand(), event.getHitVec());
		if (result == InteractionResult.PASS)
			return;
		event.setCanceled(true);
		event.setCancellationResult(result);
	}

	private record TabContents(BuildCreativeModeTabContentsEvent event) implements CreativeTabContents
	{
		@Override
		public boolean contains(ItemStack stack)
		{
			return event.getParentEntries().contains(stack);
		}

		@Override
		public void add(ItemStack stack)
		{
			event.accept(stack, TabVisibility.PARENT_AND_SEARCH_TABS);
		}

		@Override
		public void insertBefore(ItemStack existing, ItemStack stack)
		{
			event.insertBefore(existing, stack, TabVisibility.PARENT_TAB_ONLY);
		}

		@Override
		public void insertAfter(ItemStack existing, ItemStack stack)
		{
			event.insertAfter(existing, stack, TabVisibility.PARENT_TAB_ONLY);
		}
	}

	@Mod(MalisisCore.MODID)
	public static class Core
	{
		public Core()
		{
			MalisisCore.init();
		}
	}

	@Mod(MalisisDoors.MODID)
	public static class Malisis
	{
		public Malisis(ModContainer container)
		{
			MalisisDoors.init();
			container.registerConfig(ModConfig.Type.SYNCED, createConfig(MalisisDoorsConfig.SERVER_SPEC));
		}

		private static ModConfigSpec createConfig(ConfigSpec spec)
		{
			ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
			spec.sections().forEach((section, comment) -> {
				builder.comment(comment).push(section);
				for (ConfigOption option : spec.options())
				{
					if (option.section().equals(section))
						option.bind(builder.comment(option.comment()).translation(option.translation()).define(option.name(), option.defaultValue()));
				}
				builder.pop();
			});
			ModConfigSpec config = builder.build();
			spec.bind(config::isLoaded);
			return config;
		}
	}

	@Mod(MacawsDoors.MOD_ID)
	public static class Macaw
	{
		public Macaw()
		{
			MacawsDoors.init();
		}
	}

	@Mod(DramaticDoors.MOD_ID)
	public static class Dramatic
	{
		public Dramatic()
		{
			DDContent.init();
		}
	}

	@Mod(ExtraDoors.MOD_ID)
	public static class Extra
	{
		public Extra()
		{
			ExtraDoors.init();
		}
	}

	@Mod(DoorKnocking.MODID)
	public static class Knocking
	{
		public Knocking()
		{
			DoorKnocking.onInitialize(FMLPaths.CONFIGDIR::get);
		}
	}
}
