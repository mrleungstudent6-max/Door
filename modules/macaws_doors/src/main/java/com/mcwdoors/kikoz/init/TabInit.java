package com.mcwdoors.kikoz.init;

import java.util.List;

import com.mcwdoors.kikoz.MacawsDoors;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class TabInit
{
	public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MacawsDoors.MOD_ID);

	/** The items in the order of the original creative tab. */
	public static final List<String> ORDER = List.of(new String[] {
			"print_oak", "print_spruce", "print_birch", "print_jungle",
			"print_acacia", "print_dark_oak", "print_mystic", "print_nether",
			"print_swamp", "print_bamboo", "print_waffle", "print_whispering",
			"print_chevron", "oak_japanese_door", "spruce_japanese_door", "birch_japanese_door",
			"jungle_japanese_door", "acacia_japanese_door", "dark_oak_japanese_door", "crimson_japanese_door",
			"warped_japanese_door", "mangrove_japanese_door", "bamboo_japanese_door", "oak_japanese2_door",
			"spruce_japanese2_door", "birch_japanese2_door", "jungle_japanese2_door", "acacia_japanese2_door",
			"dark_oak_japanese2_door", "crimson_japanese2_door", "warped_japanese2_door", "mangrove_japanese2_door",
			"bamboo_japanese2_door", "oak_barn_door", "spruce_barn_door", "birch_barn_door",
			"jungle_barn_door", "acacia_barn_door", "dark_oak_barn_door", "crimson_barn_door",
			"warped_barn_door", "mangrove_barn_door", "bamboo_barn_door", "oak_barn_glass_door",
			"spruce_barn_glass_door", "birch_barn_glass_door", "jungle_barn_glass_door", "acacia_barn_glass_door",
			"dark_oak_barn_glass_door", "crimson_barn_glass_door", "warped_barn_glass_door", "mangrove_barn_glass_door",
			"bamboo_barn_glass_door", "oak_modern_door", "spruce_modern_door", "birch_modern_door",
			"jungle_modern_door", "acacia_modern_door", "dark_oak_modern_door", "crimson_modern_door",
			"warped_modern_door", "mangrove_modern_door", "bamboo_modern_door", "oak_cottage_door",
			"birch_cottage_door", "jungle_cottage_door", "acacia_cottage_door", "dark_oak_cottage_door",
			"crimson_cottage_door", "warped_cottage_door", "mangrove_cottage_door", "bamboo_cottage_door",
			"spruce_classic_door", "birch_classic_door", "jungle_classic_door", "acacia_classic_door",
			"dark_oak_classic_door", "crimson_classic_door", "warped_classic_door", "mangrove_classic_door",
			"bamboo_classic_door", "oak_beach_door", "spruce_beach_door", "birch_beach_door",
			"acacia_beach_door", "dark_oak_beach_door", "crimson_beach_door", "warped_beach_door",
			"mangrove_beach_door", "bamboo_beach_door", "oak_paper_door", "spruce_paper_door",
			"jungle_paper_door", "acacia_paper_door", "dark_oak_paper_door", "crimson_paper_door",
			"warped_paper_door", "mangrove_paper_door", "bamboo_paper_door", "oak_four_panel_door",
			"spruce_four_panel_door", "birch_four_panel_door", "jungle_four_panel_door", "acacia_four_panel_door",
			"crimson_four_panel_door", "warped_four_panel_door", "mangrove_four_panel_door", "bamboo_four_panel_door",
			"oak_tropical_door", "spruce_tropical_door", "birch_tropical_door", "jungle_tropical_door",
			"dark_oak_tropical_door", "crimson_tropical_door", "warped_tropical_door", "mangrove_tropical_door",
			"bamboo_tropical_door", "metal_door", "metal_warning_door", "metal_hospital_door",
			"metal_reinforced_door", "metal_windowed_door", "jail_door", "oak_glass_door",
			"spruce_glass_door", "birch_glass_door", "jungle_glass_door", "acacia_glass_door",
			"dark_oak_glass_door", "crimson_glass_door", "warped_glass_door", "mangrove_glass_door",
			"bamboo_glass_door", "oak_stable_door", "spruce_stable_door", "birch_stable_door",
			"jungle_stable_door", "acacia_stable_door", "dark_oak_stable_door", "crimson_stable_door",
			"warped_stable_door", "mangrove_stable_door", "bamboo_stable_door", "oak_stable_head_door",
			"spruce_stable_head_door", "birch_stable_head_door", "jungle_stable_head_door", "acacia_stable_head_door",
			"dark_oak_stable_head_door", "crimson_stable_head_door", "warped_stable_head_door", "mangrove_stable_head_door",
			"bamboo_stable_head_door", "oak_western_door", "spruce_western_door", "birch_western_door",
			"jungle_western_door", "acacia_western_door", "dark_oak_western_door", "crimson_western_door",
			"warped_western_door", "mangrove_western_door", "bamboo_western_door", "oak_mystic_door",
			"spruce_mystic_door", "birch_mystic_door", "jungle_mystic_door", "acacia_mystic_door",
			"dark_oak_mystic_door", "crimson_mystic_door", "mangrove_mystic_door", "bamboo_mystic_door",
			"oak_nether_door", "spruce_nether_door", "birch_nether_door", "jungle_nether_door",
			"acacia_nether_door", "dark_oak_nether_door", "warped_nether_door", "mangrove_nether_door",
			"bamboo_nether_door", "oak_swamp_door", "spruce_swamp_door", "birch_swamp_door",
			"jungle_swamp_door", "acacia_swamp_door", "dark_oak_swamp_door", "crimson_swamp_door",
			"warped_swamp_door", "bamboo_swamp_door", "oak_bamboo_door", "spruce_bamboo_door",
			"birch_bamboo_door", "jungle_bamboo_door", "acacia_bamboo_door", "dark_oak_bamboo_door",
			"crimson_bamboo_door", "warped_bamboo_door", "mangrove_bamboo_door", "oak_bark_glass_door",
			"spruce_bark_glass_door", "birch_bark_glass_door", "jungle_bark_glass_door", "acacia_bark_glass_door",
			"dark_oak_bark_glass_door", "crimson_stem_glass_door", "warped_stem_glass_door", "mangrove_bark_glass_door",
			"bamboo_bark_glass_door", "garage_white_door", "garage_silver_door", "garage_gray_door",
			"garage_black_door", "wooden_portcullis", "iron_portcullis", "store_door",
			"sliding_glass_door", "oak_waffle_door", "spruce_waffle_door", "birch_waffle_door",
			"jungle_waffle_door", "acacia_waffle_door", "dark_oak_waffle_door", "crimson_waffle_door",
			"warped_waffle_door", "bamboo_waffle_door", "mangrove_waffle_door", "cherry_japanese_door",
			"cherry_japanese2_door", "cherry_barn_door", "cherry_barn_glass_door", "cherry_modern_door",
			"cherry_cottage_door", "cherry_classic_door", "cherry_beach_door", "cherry_paper_door",
			"cherry_four_panel_door", "cherry_tropical_door", "cherry_glass_door", "cherry_stable_door",
			"cherry_stable_head_door", "cherry_western_door", "cherry_mystic_door", "cherry_nether_door",
			"cherry_swamp_door", "cherry_bamboo_door", "cherry_bark_glass_door", "oak_whispering_door",
			"spruce_whispering_door", "birch_whispering_door", "jungle_whispering_door", "acacia_whispering_door",
			"dark_oak_whispering_door", "crimson_whispering_door", "warped_whispering_door", "bamboo_whispering_door",
			"cherry_whispering_door", "mangrove_whispering_door", "pale_oak_japanese_door", "pale_oak_japanese2_door",
			"pale_oak_barn_door", "pale_oak_barn_glass_door", "pale_oak_modern_door", "pale_oak_cottage_door",
			"pale_oak_classic_door", "pale_oak_beach_door", "pale_oak_paper_door", "pale_oak_four_panel_door",
			"pale_oak_tropical_door", "pale_oak_glass_door", "pale_oak_stable_door", "pale_oak_stable_head_door",
			"pale_oak_western_door", "pale_oak_mystic_door", "pale_oak_nether_door", "pale_oak_swamp_door",
			"pale_oak_bamboo_door", "pale_oak_bark_glass_door", "pale_oak_waffle_door", "oak_chevron_door",
			"spruce_chevron_door", "birch_chevron_door", "jungle_chevron_door", "acacia_chevron_door",
			"dark_oak_chevron_door", "crimson_chevron_door", "warped_chevron_door", "bamboo_chevron_door",
			"cherry_chevron_door", "mangrove_chevron_door", "pale_oak_chevron_door", "poplar_japanese_door",
			"poplar_japanese2_door", "poplar_barn_door", "poplar_barn_glass_door", "poplar_modern_door",
			"poplar_cottage_door", "poplar_classic_door", "poplar_beach_door", "poplar_paper_door",
			"poplar_four_panel_door", "poplar_tropical_door", "poplar_glass_door", "poplar_stable_door",
			"poplar_stable_head_door", "poplar_western_door", "poplar_mystic_door", "poplar_nether_door",
			"poplar_swamp_door", "poplar_bamboo_door", "poplar_bark_glass_door", "poplar_waffle_door",
			"poplar_whispering_door" });

	public static final DeferredHolder<CreativeModeTab, CreativeModeTab> TAB = TABS.register(	MacawsDoors.MOD_ID,
																								() -> CreativeModeTab	.builder()
																														.title(Component.translatable("itemGroup.mcwdoors"))
																														.icon(() -> BlockInit.OAK_MODERN_DOOR.asItem().getDefaultInstance())
																														.displayItems((parameters, output) -> ORDER.forEach(name -> output.accept(BuiltInRegistries.ITEM.getValue(Identifier.fromNamespaceAndPath(MacawsDoors.MOD_ID, name)))))
																														.build());
}
