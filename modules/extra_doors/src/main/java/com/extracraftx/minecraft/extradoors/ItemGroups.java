package com.extracraftx.minecraft.extradoors;

import java.util.List;

import com.extracraftx.minecraft.extradoors.block.Blocks;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import ultimatedoors.platform.Platform;
import ultimatedoors.registry.Registrar;
import ultimatedoors.registry.RegistryEntry;

public class ItemGroups
{
	public static final Registrar<CreativeModeTab> TABS = Registrar.create(Registries.CREATIVE_MODE_TAB, ExtraDoors.MOD_ID);

	public static final RegistryEntry<CreativeModeTab> DOORS = TABS.register(	"doors",
																				() -> Platform.creativeTab()
																								.title(Component.translatable("itemGroup.extradoors.doors"))
																								.icon(() -> Items.OAK_DOOR.getDefaultInstance())
																								.displayItems((parameters, output) -> {
																									for (Item item : List.of(	Items.IRON_DOOR, Items.OAK_DOOR, Items.SPRUCE_DOOR,
																																Items.BIRCH_DOOR, Items.JUNGLE_DOOR, Items.ACACIA_DOOR,
																																Items.DARK_OAK_DOOR, Items.CRIMSON_DOOR, Items.WARPED_DOOR))
																										output.accept(item);
																									Blocks.items("_door").forEach(item -> output.accept(item));
																								})
																								.build());

	public static final RegistryEntry<CreativeModeTab> TRAPDOORS = TABS.register(	"trapdoors",
																					() -> Platform.creativeTab()
																									.title(Component.translatable("itemGroup.extradoors.trapdoors"))
																									.icon(() -> Items.OAK_TRAPDOOR.getDefaultInstance())
																									.displayItems((parameters, output) -> {
																										for (Item item : List.of(	Items.OAK_TRAPDOOR, Items.SPRUCE_TRAPDOOR,
																																	Items.BIRCH_TRAPDOOR, Items.JUNGLE_TRAPDOOR,
																																	Items.ACACIA_TRAPDOOR, Items.DARK_OAK_TRAPDOOR,
																																	Items.CRIMSON_TRAPDOOR, Items.WARPED_TRAPDOOR,
																																	Items.IRON_TRAPDOOR))
																											output.accept(item);
																										Blocks.items("_trapdoor").forEach(item -> output.accept(item));
																									})
																									.build());
}
