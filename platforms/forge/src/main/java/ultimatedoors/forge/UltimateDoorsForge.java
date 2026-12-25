package ultimatedoors.forge;

import com.extracraftx.minecraft.extradoors.ExtraDoors;
import com.fizzware.dramaticdoors.DramaticDoors;
import com.fizzware.dramaticdoors.setup.DDContent;
import com.mcwdoors.kikoz.MacawsDoors;

import io.blodhgarm.door_knocking.DoorKnocking;
import nadiendev.malisiscorerevived.MalisisCore;
import nadiendev.malisisdoorsrevived.MalisisDoors;
import nadiendev.malisisdoorsrevived.config.MalisisDoorsConfig;
import nadiendev.malisisdoorsrevived.event.VanillaDoorReplacer;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.CreativeModeTab.TabVisibility;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.event.AddPackFindersEvent;
import net.minecraftforge.event.AddReloadListenerEvent;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.bus.EventBus;
import net.minecraftforge.eventbus.api.listener.Priority;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.fml.loading.FMLPaths;
import net.minecraftforge.registries.RegisterEvent;
import ultimatedoors.UltimateDoors;
import ultimatedoors.config.ConfigOption;
import ultimatedoors.config.ConfigSpec;
import ultimatedoors.platform.Platform;
import ultimatedoors.registry.CreativeTabContents;
import ultimatedoors.registry.Registration;

/**
 * The entry points of the seven mods of the bundle on Forge.
 */
@Mod(UltimateDoors.MOD_ID)
public class UltimateDoorsForge
{
	public UltimateDoorsForge(FMLJavaModLoadingContext context)
	{
		UltimateDoors.init();
		EventBus<RegisterEvent> registerBus = RegisterEvent.getBus(context.getModBusGroup());
		registerBus.addListener(Priority.NORMAL, event -> register(event, Registration.NORMAL));
		registerBus.addListener(Priority.LOW, event -> register(event, Registration.AFTER_OTHER_MODS));
		registerBus.addListener(Priority.LOWEST, event -> register(event, Registration.LAST));

		AddPackFindersEvent.BUS.addListener(event -> Platform.PACKS.stream().filter(pack -> pack.type() == event.getPackType()).forEach(pack -> event.addRepositorySource(pack.source())));
		BuildCreativeModeTabContentsEvent.BUS.addListener(event -> DDContent.assignItemsToTabs(event.getTabKey(), new TabContents(event)));
		AddReloadListenerEvent.BUS.addListener(event -> event.addListener(DoorKnocking.CONFIG_HOLDER));
		PlayerInteractEvent.LeftClickBlock.BUS.addListener(UltimateDoorsForge::onLeftClick);
		PlayerInteractEvent.RightClickBlock.BUS.addListener(UltimateDoorsForge::onRightClick);
		BlockEvent.EntityPlaceEvent.BUS.addListener(event -> {
			VanillaDoorReplacer.onBlockPlaced(event.getLevel(), event.getPos());
		});

		//the blocks which place several blocks, like the doors, have their own event
		BlockEvent.EntityMultiPlaceEvent.BUS.addListener(event -> {
			VanillaDoorReplacer.onBlockPlaced(event.getLevel(), event.getPos());
		});

		if (FMLEnvironment.dist == Dist.CLIENT)
			UltimateDoorsForgeClient.init();
	}

	@SuppressWarnings({ "unchecked", "rawtypes" })
	private static void register(RegisterEvent event, int phase)
	{
		Registration.run(event.getRegistryKey(), phase, (id, value) -> event.register((ResourceKey) event.getRegistryKey(), id, () -> value));
	}

	//only when the click starts, not while the player keeps mining ; the server plays the sound for everyone
	private static void onLeftClick(PlayerInteractEvent.LeftClickBlock event)
	{
		if (!event.getLevel().isClientSide() && event.getAction() == PlayerInteractEvent.LeftClickBlock.Action.START)
			DoorKnocking.attemptDoorInteraction(event.getEntity(), event.getLevel(), event.getPos());
	}

	/** @return true to cancel the event */
	private static boolean onRightClick(PlayerInteractEvent.RightClickBlock event)
	{
		InteractionResult result = VanillaDoorReplacer.onRightClickBlock(event.getEntity(), event.getLevel(), event.getHand(), event.getHitVec());
		if (result == InteractionResult.PASS)
			return false;
		event.setCancellationResult(result);
		return true;
	}

	private record TabContents(BuildCreativeModeTabContentsEvent event) implements CreativeTabContents
	{
		@Override
		public boolean contains(ItemStack stack)
		{
			return event.getEntries().contains(stack);
		}

		@Override
		public void add(ItemStack stack)
		{
			event.accept(stack, TabVisibility.PARENT_AND_SEARCH_TABS);
		}

		@Override
		public void insertBefore(ItemStack existing, ItemStack stack)
		{
			event.getEntries().putBefore(existing, stack, TabVisibility.PARENT_TAB_ONLY);
		}

		@Override
		public void insertAfter(ItemStack existing, ItemStack stack)
		{
			event.getEntries().putAfter(existing, stack, TabVisibility.PARENT_TAB_ONLY);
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
		public Malisis(FMLJavaModLoadingContext context)
		{
			MalisisDoors.init();
			context.registerConfig(ModConfig.Type.SERVER, createConfig(MalisisDoorsConfig.SERVER_SPEC));
			if (FMLEnvironment.dist == Dist.CLIENT)
				UltimateDoorsForgeClient.initMalisis();
		}

		private static ForgeConfigSpec createConfig(ConfigSpec spec)
		{
			ForgeConfigSpec.Builder builder = new ForgeConfigSpec.Builder();
			spec.sections().forEach((section, comment) -> {
				builder.comment(comment).push(section);
				for (ConfigOption option : spec.options())
				{
					if (!option.section().equals(section))
						continue;
					ForgeConfigSpec.BooleanValue value = builder.comment(option.comment()).translation(option.translation()).define(option.name(), option.defaultValue());
					option.bind(value::get);
				}
				builder.pop();
			});
			ForgeConfigSpec config = builder.build();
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
