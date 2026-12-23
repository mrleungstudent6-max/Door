package com.mcwdoors.kikoz.init;

import java.util.function.Function;
import java.util.function.Supplier;

import com.mcwdoors.kikoz.MacawsDoors;
import com.mcwdoors.kikoz.objects.GarageDoor;
import com.mcwdoors.kikoz.objects.JapaneseDoors;
import com.mcwdoors.kikoz.objects.StableDoor;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

/**
 * Every block of Macaw's Doors, with its original registry name.
 */
public class BlockInit
{
	public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(MacawsDoors.MOD_ID);

	public static final DeferredBlock<Block> OAK_JAPANESE_DOOR = sliding("oak_japanese_door", paper(MapColor.WOOD), BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> SPRUCE_JAPANESE_DOOR = sliding("spruce_japanese_door", paper(MapColor.WOOD), BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BIRCH_JAPANESE_DOOR = sliding("birch_japanese_door", paper(MapColor.WOOD), BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> JUNGLE_JAPANESE_DOOR = sliding("jungle_japanese_door", paper(MapColor.WOOD), BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> ACACIA_JAPANESE_DOOR = sliding("acacia_japanese_door", paper(MapColor.WOOD), BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> DARK_OAK_JAPANESE_DOOR = sliding("dark_oak_japanese_door", paper(MapColor.WOOD), BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> CRIMSON_JAPANESE_DOOR = sliding("crimson_japanese_door", paper(MapColor.CRIMSON_STEM), BlockSetType.CRIMSON);
	public static final DeferredBlock<Block> WARPED_JAPANESE_DOOR = sliding("warped_japanese_door", paper(MapColor.WARPED_STEM), BlockSetType.WARPED);
	public static final DeferredBlock<Block> MANGROVE_JAPANESE_DOOR = sliding("mangrove_japanese_door", paper(MapColor.TERRACOTTA_RED), BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BAMBOO_JAPANESE_DOOR = sliding("bamboo_japanese_door", paper(MapColor.TERRACOTTA_RED), BlockSetType.BAMBOO);
	public static final DeferredBlock<Block> OAK_JAPANESE2_DOOR = sliding("oak_japanese2_door", paper(MapColor.WOOD), BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> SPRUCE_JAPANESE2_DOOR = sliding("spruce_japanese2_door", paper(MapColor.WOOD), BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BIRCH_JAPANESE2_DOOR = sliding("birch_japanese2_door", paper(MapColor.WOOD), BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> JUNGLE_JAPANESE2_DOOR = sliding("jungle_japanese2_door", paper(MapColor.WOOD), BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> ACACIA_JAPANESE2_DOOR = sliding("acacia_japanese2_door", paper(MapColor.WOOD), BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> DARK_OAK_JAPANESE2_DOOR = sliding("dark_oak_japanese2_door", paper(MapColor.WOOD), BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> CRIMSON_JAPANESE2_DOOR = sliding("crimson_japanese2_door", paper(MapColor.CRIMSON_STEM), BlockSetType.CRIMSON);
	public static final DeferredBlock<Block> WARPED_JAPANESE2_DOOR = sliding("warped_japanese2_door", paper(MapColor.WARPED_STEM), BlockSetType.WARPED);
	public static final DeferredBlock<Block> MANGROVE_JAPANESE2_DOOR = sliding("mangrove_japanese2_door", paper(MapColor.TERRACOTTA_RED), BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BAMBOO_JAPANESE2_DOOR = sliding("bamboo_japanese2_door", paper(MapColor.TERRACOTTA_RED), BlockSetType.BAMBOO);
	public static final DeferredBlock<Block> OAK_BARN_DOOR = door("oak_barn_door", () -> Blocks.OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> SPRUCE_BARN_DOOR = door("spruce_barn_door", () -> Blocks.SPRUCE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BIRCH_BARN_DOOR = door("birch_barn_door", () -> Blocks.BIRCH_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> JUNGLE_BARN_DOOR = door("jungle_barn_door", () -> Blocks.JUNGLE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> ACACIA_BARN_DOOR = door("acacia_barn_door", () -> Blocks.ACACIA_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> DARK_OAK_BARN_DOOR = door("dark_oak_barn_door", () -> Blocks.DARK_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> CRIMSON_BARN_DOOR = door("crimson_barn_door", () -> Blocks.CRIMSON_DOOR, BlockSetType.CRIMSON);
	public static final DeferredBlock<Block> WARPED_BARN_DOOR = door("warped_barn_door", () -> Blocks.WARPED_DOOR, BlockSetType.WARPED);
	public static final DeferredBlock<Block> MANGROVE_BARN_DOOR = door("mangrove_barn_door", () -> Blocks.MANGROVE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BAMBOO_BARN_DOOR = door("bamboo_barn_door", () -> Blocks.BAMBOO_DOOR, BlockSetType.BAMBOO);
	public static final DeferredBlock<Block> OAK_BARN_GLASS_DOOR = door("oak_barn_glass_door", () -> Blocks.OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> SPRUCE_BARN_GLASS_DOOR = door("spruce_barn_glass_door", () -> Blocks.SPRUCE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BIRCH_BARN_GLASS_DOOR = door("birch_barn_glass_door", () -> Blocks.BIRCH_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> JUNGLE_BARN_GLASS_DOOR = door("jungle_barn_glass_door", () -> Blocks.JUNGLE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> ACACIA_BARN_GLASS_DOOR = door("acacia_barn_glass_door", () -> Blocks.ACACIA_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> DARK_OAK_BARN_GLASS_DOOR = door("dark_oak_barn_glass_door", () -> Blocks.DARK_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> CRIMSON_BARN_GLASS_DOOR = door("crimson_barn_glass_door", () -> Blocks.CRIMSON_DOOR, BlockSetType.CRIMSON);
	public static final DeferredBlock<Block> WARPED_BARN_GLASS_DOOR = door("warped_barn_glass_door", () -> Blocks.WARPED_DOOR, BlockSetType.WARPED);
	public static final DeferredBlock<Block> MANGROVE_BARN_GLASS_DOOR = door("mangrove_barn_glass_door", () -> Blocks.MANGROVE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BAMBOO_BARN_GLASS_DOOR = door("bamboo_barn_glass_door", () -> Blocks.BAMBOO_DOOR, BlockSetType.BAMBOO);
	public static final DeferredBlock<Block> OAK_MODERN_DOOR = door("oak_modern_door", () -> Blocks.OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> SPRUCE_MODERN_DOOR = door("spruce_modern_door", () -> Blocks.SPRUCE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BIRCH_MODERN_DOOR = door("birch_modern_door", () -> Blocks.BIRCH_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> JUNGLE_MODERN_DOOR = door("jungle_modern_door", () -> Blocks.JUNGLE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> ACACIA_MODERN_DOOR = door("acacia_modern_door", () -> Blocks.ACACIA_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> DARK_OAK_MODERN_DOOR = door("dark_oak_modern_door", () -> Blocks.DARK_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> CRIMSON_MODERN_DOOR = door("crimson_modern_door", () -> Blocks.CRIMSON_DOOR, BlockSetType.CRIMSON);
	public static final DeferredBlock<Block> WARPED_MODERN_DOOR = door("warped_modern_door", () -> Blocks.WARPED_DOOR, BlockSetType.WARPED);
	public static final DeferredBlock<Block> MANGROVE_MODERN_DOOR = door("mangrove_modern_door", () -> Blocks.MANGROVE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BAMBOO_MODERN_DOOR = door("bamboo_modern_door", () -> Blocks.BAMBOO_DOOR, BlockSetType.BAMBOO);
	public static final DeferredBlock<Block> OAK_COTTAGE_DOOR = door("oak_cottage_door", () -> Blocks.OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BIRCH_COTTAGE_DOOR = door("birch_cottage_door", () -> Blocks.BIRCH_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> JUNGLE_COTTAGE_DOOR = door("jungle_cottage_door", () -> Blocks.JUNGLE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> ACACIA_COTTAGE_DOOR = door("acacia_cottage_door", () -> Blocks.ACACIA_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> DARK_OAK_COTTAGE_DOOR = door("dark_oak_cottage_door", () -> Blocks.DARK_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> CRIMSON_COTTAGE_DOOR = door("crimson_cottage_door", () -> Blocks.CRIMSON_DOOR, BlockSetType.CRIMSON);
	public static final DeferredBlock<Block> WARPED_COTTAGE_DOOR = door("warped_cottage_door", () -> Blocks.WARPED_DOOR, BlockSetType.WARPED);
	public static final DeferredBlock<Block> MANGROVE_COTTAGE_DOOR = door("mangrove_cottage_door", () -> Blocks.MANGROVE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BAMBOO_COTTAGE_DOOR = door("bamboo_cottage_door", () -> Blocks.BAMBOO_DOOR, BlockSetType.BAMBOO);
	public static final DeferredBlock<Block> SPRUCE_CLASSIC_DOOR = door("spruce_classic_door", () -> Blocks.SPRUCE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BIRCH_CLASSIC_DOOR = door("birch_classic_door", () -> Blocks.BIRCH_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> JUNGLE_CLASSIC_DOOR = door("jungle_classic_door", () -> Blocks.JUNGLE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> ACACIA_CLASSIC_DOOR = door("acacia_classic_door", () -> Blocks.ACACIA_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> DARK_OAK_CLASSIC_DOOR = door("dark_oak_classic_door", () -> Blocks.DARK_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> CRIMSON_CLASSIC_DOOR = door("crimson_classic_door", () -> Blocks.CRIMSON_DOOR, BlockSetType.CRIMSON);
	public static final DeferredBlock<Block> WARPED_CLASSIC_DOOR = door("warped_classic_door", () -> Blocks.WARPED_DOOR, BlockSetType.WARPED);
	public static final DeferredBlock<Block> MANGROVE_CLASSIC_DOOR = door("mangrove_classic_door", () -> Blocks.MANGROVE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BAMBOO_CLASSIC_DOOR = door("bamboo_classic_door", () -> Blocks.BAMBOO_DOOR, BlockSetType.BAMBOO);
	public static final DeferredBlock<Block> OAK_BEACH_DOOR = door("oak_beach_door", () -> Blocks.OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> SPRUCE_BEACH_DOOR = door("spruce_beach_door", () -> Blocks.SPRUCE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BIRCH_BEACH_DOOR = door("birch_beach_door", () -> Blocks.BIRCH_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> ACACIA_BEACH_DOOR = door("acacia_beach_door", () -> Blocks.ACACIA_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> DARK_OAK_BEACH_DOOR = door("dark_oak_beach_door", () -> Blocks.DARK_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> CRIMSON_BEACH_DOOR = door("crimson_beach_door", () -> Blocks.CRIMSON_DOOR, BlockSetType.CRIMSON);
	public static final DeferredBlock<Block> WARPED_BEACH_DOOR = door("warped_beach_door", () -> Blocks.WARPED_DOOR, BlockSetType.WARPED);
	public static final DeferredBlock<Block> MANGROVE_BEACH_DOOR = door("mangrove_beach_door", () -> Blocks.MANGROVE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BAMBOO_BEACH_DOOR = door("bamboo_beach_door", () -> Blocks.BAMBOO_DOOR, BlockSetType.BAMBOO);
	public static final DeferredBlock<Block> OAK_PAPER_DOOR = door("oak_paper_door", () -> Blocks.OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> SPRUCE_PAPER_DOOR = door("spruce_paper_door", () -> Blocks.SPRUCE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> JUNGLE_PAPER_DOOR = door("jungle_paper_door", () -> Blocks.JUNGLE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> ACACIA_PAPER_DOOR = door("acacia_paper_door", () -> Blocks.ACACIA_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> DARK_OAK_PAPER_DOOR = door("dark_oak_paper_door", () -> Blocks.DARK_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> CRIMSON_PAPER_DOOR = door("crimson_paper_door", () -> Blocks.CRIMSON_DOOR, BlockSetType.CRIMSON);
	public static final DeferredBlock<Block> WARPED_PAPER_DOOR = door("warped_paper_door", () -> Blocks.WARPED_DOOR, BlockSetType.WARPED);
	public static final DeferredBlock<Block> MANGROVE_PAPER_DOOR = door("mangrove_paper_door", () -> Blocks.MANGROVE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BAMBOO_PAPER_DOOR = door("bamboo_paper_door", () -> Blocks.BAMBOO_DOOR, BlockSetType.BAMBOO);
	public static final DeferredBlock<Block> OAK_FOUR_PANEL_DOOR = door("oak_four_panel_door", () -> Blocks.OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> SPRUCE_FOUR_PANEL_DOOR = door("spruce_four_panel_door", () -> Blocks.SPRUCE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BIRCH_FOUR_PANEL_DOOR = door("birch_four_panel_door", () -> Blocks.BIRCH_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> JUNGLE_FOUR_PANEL_DOOR = door("jungle_four_panel_door", () -> Blocks.JUNGLE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> ACACIA_FOUR_PANEL_DOOR = door("acacia_four_panel_door", () -> Blocks.ACACIA_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> CRIMSON_FOUR_PANEL_DOOR = door("crimson_four_panel_door", () -> Blocks.CRIMSON_DOOR, BlockSetType.CRIMSON);
	public static final DeferredBlock<Block> WARPED_FOUR_PANEL_DOOR = door("warped_four_panel_door", () -> Blocks.WARPED_DOOR, BlockSetType.WARPED);
	public static final DeferredBlock<Block> MANGROVE_FOUR_PANEL_DOOR = door("mangrove_four_panel_door", () -> Blocks.MANGROVE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BAMBOO_FOUR_PANEL_DOOR = door("bamboo_four_panel_door", () -> Blocks.BAMBOO_DOOR, BlockSetType.BAMBOO);
	public static final DeferredBlock<Block> OAK_TROPICAL_DOOR = door("oak_tropical_door", () -> Blocks.OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> SPRUCE_TROPICAL_DOOR = door("spruce_tropical_door", () -> Blocks.SPRUCE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BIRCH_TROPICAL_DOOR = door("birch_tropical_door", () -> Blocks.BIRCH_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> JUNGLE_TROPICAL_DOOR = door("jungle_tropical_door", () -> Blocks.JUNGLE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> DARK_OAK_TROPICAL_DOOR = door("dark_oak_tropical_door", () -> Blocks.DARK_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> CRIMSON_TROPICAL_DOOR = door("crimson_tropical_door", () -> Blocks.CRIMSON_DOOR, BlockSetType.CRIMSON);
	public static final DeferredBlock<Block> WARPED_TROPICAL_DOOR = door("warped_tropical_door", () -> Blocks.WARPED_DOOR, BlockSetType.WARPED);
	public static final DeferredBlock<Block> MANGROVE_TROPICAL_DOOR = door("mangrove_tropical_door", () -> Blocks.MANGROVE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BAMBOO_TROPICAL_DOOR = door("bamboo_tropical_door", () -> Blocks.BAMBOO_DOOR, BlockSetType.BAMBOO);
	public static final DeferredBlock<Block> METAL_DOOR = door("metal_door", () -> Blocks.IRON_DOOR, BlockSetType.IRON);
	public static final DeferredBlock<Block> METAL_WARNING_DOOR = door("metal_warning_door", () -> Blocks.IRON_DOOR, BlockSetType.IRON);
	public static final DeferredBlock<Block> METAL_HOSPITAL_DOOR = door("metal_hospital_door", () -> Blocks.IRON_DOOR, BlockSetType.IRON);
	public static final DeferredBlock<Block> METAL_REINFORCED_DOOR = door("metal_reinforced_door", () -> Blocks.IRON_DOOR, BlockSetType.IRON);
	public static final DeferredBlock<Block> METAL_WINDOWED_DOOR = door("metal_windowed_door", () -> Blocks.IRON_DOOR, BlockSetType.IRON);
	public static final DeferredBlock<Block> JAIL_DOOR = sliding("jail_door", metal(2.5F, 3.0F), BlockSetType.IRON);
	public static final DeferredBlock<Block> OAK_GLASS_DOOR = door("oak_glass_door", () -> Blocks.OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> SPRUCE_GLASS_DOOR = door("spruce_glass_door", () -> Blocks.SPRUCE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BIRCH_GLASS_DOOR = door("birch_glass_door", () -> Blocks.BIRCH_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> JUNGLE_GLASS_DOOR = door("jungle_glass_door", () -> Blocks.JUNGLE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> ACACIA_GLASS_DOOR = door("acacia_glass_door", () -> Blocks.ACACIA_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> DARK_OAK_GLASS_DOOR = door("dark_oak_glass_door", () -> Blocks.DARK_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> CRIMSON_GLASS_DOOR = door("crimson_glass_door", () -> Blocks.CRIMSON_DOOR, BlockSetType.CRIMSON);
	public static final DeferredBlock<Block> WARPED_GLASS_DOOR = door("warped_glass_door", () -> Blocks.WARPED_DOOR, BlockSetType.WARPED);
	public static final DeferredBlock<Block> MANGROVE_GLASS_DOOR = door("mangrove_glass_door", () -> Blocks.MANGROVE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BAMBOO_GLASS_DOOR = door("bamboo_glass_door", () -> Blocks.BAMBOO_DOOR, BlockSetType.BAMBOO);
	public static final DeferredBlock<Block> OAK_STABLE_DOOR = stable("oak_stable_door", () -> Blocks.OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> SPRUCE_STABLE_DOOR = stable("spruce_stable_door", () -> Blocks.SPRUCE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BIRCH_STABLE_DOOR = stable("birch_stable_door", () -> Blocks.BIRCH_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> JUNGLE_STABLE_DOOR = stable("jungle_stable_door", () -> Blocks.JUNGLE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> ACACIA_STABLE_DOOR = stable("acacia_stable_door", () -> Blocks.ACACIA_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> DARK_OAK_STABLE_DOOR = stable("dark_oak_stable_door", () -> Blocks.DARK_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> CRIMSON_STABLE_DOOR = stable("crimson_stable_door", () -> Blocks.CRIMSON_DOOR, BlockSetType.CRIMSON);
	public static final DeferredBlock<Block> WARPED_STABLE_DOOR = stable("warped_stable_door", () -> Blocks.WARPED_DOOR, BlockSetType.WARPED);
	public static final DeferredBlock<Block> MANGROVE_STABLE_DOOR = stable("mangrove_stable_door", () -> Blocks.MANGROVE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BAMBOO_STABLE_DOOR = stable("bamboo_stable_door", () -> Blocks.BAMBOO_DOOR, BlockSetType.BAMBOO);
	public static final DeferredBlock<Block> OAK_STABLE_HEAD_DOOR = stable("oak_stable_head_door", () -> Blocks.OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> SPRUCE_STABLE_HEAD_DOOR = stable("spruce_stable_head_door", () -> Blocks.SPRUCE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BIRCH_STABLE_HEAD_DOOR = stable("birch_stable_head_door", () -> Blocks.BIRCH_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> JUNGLE_STABLE_HEAD_DOOR = stable("jungle_stable_head_door", () -> Blocks.JUNGLE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> ACACIA_STABLE_HEAD_DOOR = stable("acacia_stable_head_door", () -> Blocks.ACACIA_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> DARK_OAK_STABLE_HEAD_DOOR = stable("dark_oak_stable_head_door", () -> Blocks.DARK_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> CRIMSON_STABLE_HEAD_DOOR = stable("crimson_stable_head_door", () -> Blocks.CRIMSON_DOOR, BlockSetType.CRIMSON);
	public static final DeferredBlock<Block> WARPED_STABLE_HEAD_DOOR = stable("warped_stable_head_door", () -> Blocks.WARPED_DOOR, BlockSetType.WARPED);
	public static final DeferredBlock<Block> MANGROVE_STABLE_HEAD_DOOR = stable("mangrove_stable_head_door", () -> Blocks.MANGROVE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BAMBOO_STABLE_HEAD_DOOR = stable("bamboo_stable_head_door", () -> Blocks.BAMBOO_DOOR, BlockSetType.BAMBOO);
	public static final DeferredBlock<Block> OAK_WESTERN_DOOR = door("oak_western_door", () -> Blocks.OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> SPRUCE_WESTERN_DOOR = door("spruce_western_door", () -> Blocks.SPRUCE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BIRCH_WESTERN_DOOR = door("birch_western_door", () -> Blocks.BIRCH_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> JUNGLE_WESTERN_DOOR = door("jungle_western_door", () -> Blocks.JUNGLE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> ACACIA_WESTERN_DOOR = door("acacia_western_door", () -> Blocks.ACACIA_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> DARK_OAK_WESTERN_DOOR = door("dark_oak_western_door", () -> Blocks.DARK_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> CRIMSON_WESTERN_DOOR = door("crimson_western_door", () -> Blocks.CRIMSON_DOOR, BlockSetType.CRIMSON);
	public static final DeferredBlock<Block> WARPED_WESTERN_DOOR = door("warped_western_door", () -> Blocks.WARPED_DOOR, BlockSetType.WARPED);
	public static final DeferredBlock<Block> MANGROVE_WESTERN_DOOR = door("mangrove_western_door", () -> Blocks.MANGROVE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BAMBOO_WESTERN_DOOR = door("bamboo_western_door", () -> Blocks.BAMBOO_DOOR, BlockSetType.BAMBOO);
	public static final DeferredBlock<Block> OAK_MYSTIC_DOOR = door("oak_mystic_door", () -> Blocks.OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> SPRUCE_MYSTIC_DOOR = door("spruce_mystic_door", () -> Blocks.SPRUCE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BIRCH_MYSTIC_DOOR = door("birch_mystic_door", () -> Blocks.BIRCH_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> JUNGLE_MYSTIC_DOOR = door("jungle_mystic_door", () -> Blocks.JUNGLE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> ACACIA_MYSTIC_DOOR = door("acacia_mystic_door", () -> Blocks.ACACIA_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> DARK_OAK_MYSTIC_DOOR = door("dark_oak_mystic_door", () -> Blocks.DARK_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> CRIMSON_MYSTIC_DOOR = door("crimson_mystic_door", () -> Blocks.CRIMSON_DOOR, BlockSetType.CRIMSON);
	public static final DeferredBlock<Block> MANGROVE_MYSTIC_DOOR = door("mangrove_mystic_door", () -> Blocks.MANGROVE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BAMBOO_MYSTIC_DOOR = door("bamboo_mystic_door", () -> Blocks.BAMBOO_DOOR, BlockSetType.BAMBOO);
	public static final DeferredBlock<Block> OAK_NETHER_DOOR = door("oak_nether_door", () -> Blocks.OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> SPRUCE_NETHER_DOOR = door("spruce_nether_door", () -> Blocks.SPRUCE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BIRCH_NETHER_DOOR = door("birch_nether_door", () -> Blocks.BIRCH_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> JUNGLE_NETHER_DOOR = door("jungle_nether_door", () -> Blocks.JUNGLE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> ACACIA_NETHER_DOOR = door("acacia_nether_door", () -> Blocks.ACACIA_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> DARK_OAK_NETHER_DOOR = door("dark_oak_nether_door", () -> Blocks.DARK_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> WARPED_NETHER_DOOR = door("warped_nether_door", () -> Blocks.WARPED_DOOR, BlockSetType.WARPED);
	public static final DeferredBlock<Block> MANGROVE_NETHER_DOOR = door("mangrove_nether_door", () -> Blocks.MANGROVE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BAMBOO_NETHER_DOOR = door("bamboo_nether_door", () -> Blocks.BAMBOO_DOOR, BlockSetType.BAMBOO);
	public static final DeferredBlock<Block> OAK_SWAMP_DOOR = door("oak_swamp_door", () -> Blocks.OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> SPRUCE_SWAMP_DOOR = door("spruce_swamp_door", () -> Blocks.SPRUCE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BIRCH_SWAMP_DOOR = door("birch_swamp_door", () -> Blocks.BIRCH_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> JUNGLE_SWAMP_DOOR = door("jungle_swamp_door", () -> Blocks.JUNGLE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> ACACIA_SWAMP_DOOR = door("acacia_swamp_door", () -> Blocks.ACACIA_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> DARK_OAK_SWAMP_DOOR = door("dark_oak_swamp_door", () -> Blocks.DARK_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> CRIMSON_SWAMP_DOOR = door("crimson_swamp_door", () -> Blocks.CRIMSON_DOOR, BlockSetType.CRIMSON);
	public static final DeferredBlock<Block> WARPED_SWAMP_DOOR = door("warped_swamp_door", () -> Blocks.WARPED_DOOR, BlockSetType.WARPED);
	public static final DeferredBlock<Block> BAMBOO_SWAMP_DOOR = door("bamboo_swamp_door", () -> Blocks.BAMBOO_DOOR, BlockSetType.BAMBOO);
	public static final DeferredBlock<Block> OAK_BAMBOO_DOOR = door("oak_bamboo_door", () -> Blocks.OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> SPRUCE_BAMBOO_DOOR = door("spruce_bamboo_door", () -> Blocks.SPRUCE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BIRCH_BAMBOO_DOOR = door("birch_bamboo_door", () -> Blocks.BIRCH_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> JUNGLE_BAMBOO_DOOR = door("jungle_bamboo_door", () -> Blocks.JUNGLE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> ACACIA_BAMBOO_DOOR = door("acacia_bamboo_door", () -> Blocks.ACACIA_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> DARK_OAK_BAMBOO_DOOR = door("dark_oak_bamboo_door", () -> Blocks.DARK_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> CRIMSON_BAMBOO_DOOR = door("crimson_bamboo_door", () -> Blocks.CRIMSON_DOOR, BlockSetType.CRIMSON);
	public static final DeferredBlock<Block> WARPED_BAMBOO_DOOR = door("warped_bamboo_door", () -> Blocks.WARPED_DOOR, BlockSetType.WARPED);
	public static final DeferredBlock<Block> MANGROVE_BAMBOO_DOOR = door("mangrove_bamboo_door", () -> Blocks.MANGROVE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> OAK_BARK_GLASS_DOOR = door("oak_bark_glass_door", () -> Blocks.OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> SPRUCE_BARK_GLASS_DOOR = door("spruce_bark_glass_door", () -> Blocks.SPRUCE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BIRCH_BARK_GLASS_DOOR = door("birch_bark_glass_door", () -> Blocks.BIRCH_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> JUNGLE_BARK_GLASS_DOOR = door("jungle_bark_glass_door", () -> Blocks.JUNGLE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> ACACIA_BARK_GLASS_DOOR = door("acacia_bark_glass_door", () -> Blocks.ACACIA_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> DARK_OAK_BARK_GLASS_DOOR = door("dark_oak_bark_glass_door", () -> Blocks.DARK_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> CRIMSON_STEM_GLASS_DOOR = door("crimson_stem_glass_door", () -> Blocks.CRIMSON_DOOR, BlockSetType.CRIMSON);
	public static final DeferredBlock<Block> WARPED_STEM_GLASS_DOOR = door("warped_stem_glass_door", () -> Blocks.WARPED_DOOR, BlockSetType.WARPED);
	public static final DeferredBlock<Block> MANGROVE_BARK_GLASS_DOOR = door("mangrove_bark_glass_door", () -> Blocks.MANGROVE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BAMBOO_BARK_GLASS_DOOR = door("bamboo_bark_glass_door", () -> Blocks.BAMBOO_DOOR, BlockSetType.BAMBOO);
	public static final DeferredBlock<Block> GARAGE_WHITE_DOOR = garage("garage_white_door", metal(3.0F, 5.0F));
	public static final DeferredBlock<Block> GARAGE_SILVER_DOOR = garage("garage_silver_door", metal(3.0F, 5.0F));
	public static final DeferredBlock<Block> GARAGE_GRAY_DOOR = garage("garage_gray_door", metal(3.0F, 5.0F));
	public static final DeferredBlock<Block> GARAGE_BLACK_DOOR = garage("garage_black_door", metal(3.0F, 5.0F));
	public static final DeferredBlock<Block> WOODEN_PORTCULLIS = garage("wooden_portcullis", BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).noOcclusion().strength(2.0F, 3.0F).sound(BlockSoundSets.WOOD));
	public static final DeferredBlock<Block> IRON_PORTCULLIS = garage("iron_portcullis", metal(3.0F, 5.0F));
	public static final DeferredBlock<Block> STORE_DOOR = plain("store_door", metal(2.0F, 3.0F), BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> SLIDING_GLASS_DOOR = sliding("sliding_glass_door", metal(2.0F, 3.0F), BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> OAK_WAFFLE_DOOR = door("oak_waffle_door", () -> Blocks.OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> SPRUCE_WAFFLE_DOOR = door("spruce_waffle_door", () -> Blocks.SPRUCE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BIRCH_WAFFLE_DOOR = door("birch_waffle_door", () -> Blocks.BIRCH_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> JUNGLE_WAFFLE_DOOR = door("jungle_waffle_door", () -> Blocks.JUNGLE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> ACACIA_WAFFLE_DOOR = door("acacia_waffle_door", () -> Blocks.ACACIA_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> DARK_OAK_WAFFLE_DOOR = door("dark_oak_waffle_door", () -> Blocks.DARK_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> CRIMSON_WAFFLE_DOOR = door("crimson_waffle_door", () -> Blocks.CRIMSON_DOOR, BlockSetType.CRIMSON);
	public static final DeferredBlock<Block> WARPED_WAFFLE_DOOR = door("warped_waffle_door", () -> Blocks.WARPED_DOOR, BlockSetType.WARPED);
	public static final DeferredBlock<Block> BAMBOO_WAFFLE_DOOR = door("bamboo_waffle_door", () -> Blocks.BAMBOO_DOOR, BlockSetType.BAMBOO);
	public static final DeferredBlock<Block> MANGROVE_WAFFLE_DOOR = door("mangrove_waffle_door", () -> Blocks.MANGROVE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> CHERRY_JAPANESE_DOOR = sliding("cherry_japanese_door", paper(MapColor.COLOR_PINK), BlockSetType.CHERRY);
	public static final DeferredBlock<Block> CHERRY_JAPANESE2_DOOR = sliding("cherry_japanese2_door", paper(MapColor.COLOR_PINK), BlockSetType.CHERRY);
	public static final DeferredBlock<Block> CHERRY_BARN_DOOR = door("cherry_barn_door", () -> Blocks.CHERRY_DOOR, BlockSetType.CHERRY);
	public static final DeferredBlock<Block> CHERRY_BARN_GLASS_DOOR = door("cherry_barn_glass_door", () -> Blocks.CHERRY_DOOR, BlockSetType.CHERRY);
	public static final DeferredBlock<Block> CHERRY_MODERN_DOOR = door("cherry_modern_door", () -> Blocks.CHERRY_DOOR, BlockSetType.CHERRY);
	public static final DeferredBlock<Block> CHERRY_COTTAGE_DOOR = door("cherry_cottage_door", () -> Blocks.CHERRY_DOOR, BlockSetType.CHERRY);
	public static final DeferredBlock<Block> CHERRY_CLASSIC_DOOR = door("cherry_classic_door", () -> Blocks.CHERRY_DOOR, BlockSetType.CHERRY);
	public static final DeferredBlock<Block> CHERRY_BEACH_DOOR = door("cherry_beach_door", () -> Blocks.CHERRY_DOOR, BlockSetType.CHERRY);
	public static final DeferredBlock<Block> CHERRY_PAPER_DOOR = door("cherry_paper_door", () -> Blocks.CHERRY_DOOR, BlockSetType.CHERRY);
	public static final DeferredBlock<Block> CHERRY_FOUR_PANEL_DOOR = door("cherry_four_panel_door", () -> Blocks.CHERRY_DOOR, BlockSetType.CHERRY);
	public static final DeferredBlock<Block> CHERRY_TROPICAL_DOOR = door("cherry_tropical_door", () -> Blocks.CHERRY_DOOR, BlockSetType.CHERRY);
	public static final DeferredBlock<Block> CHERRY_GLASS_DOOR = door("cherry_glass_door", () -> Blocks.CHERRY_DOOR, BlockSetType.CHERRY);
	public static final DeferredBlock<Block> CHERRY_STABLE_DOOR = stable("cherry_stable_door", () -> Blocks.CHERRY_DOOR, BlockSetType.CHERRY);
	public static final DeferredBlock<Block> CHERRY_STABLE_HEAD_DOOR = stable("cherry_stable_head_door", () -> Blocks.CHERRY_DOOR, BlockSetType.CHERRY);
	public static final DeferredBlock<Block> CHERRY_WESTERN_DOOR = door("cherry_western_door", () -> Blocks.CHERRY_DOOR, BlockSetType.CHERRY);
	public static final DeferredBlock<Block> CHERRY_MYSTIC_DOOR = door("cherry_mystic_door", () -> Blocks.CHERRY_DOOR, BlockSetType.CHERRY);
	public static final DeferredBlock<Block> CHERRY_NETHER_DOOR = door("cherry_nether_door", () -> Blocks.CHERRY_DOOR, BlockSetType.CHERRY);
	public static final DeferredBlock<Block> CHERRY_SWAMP_DOOR = door("cherry_swamp_door", () -> Blocks.CHERRY_DOOR, BlockSetType.CHERRY);
	public static final DeferredBlock<Block> CHERRY_BAMBOO_DOOR = door("cherry_bamboo_door", () -> Blocks.CHERRY_DOOR, BlockSetType.CHERRY);
	public static final DeferredBlock<Block> CHERRY_BARK_GLASS_DOOR = door("cherry_bark_glass_door", () -> Blocks.CHERRY_DOOR, BlockSetType.CHERRY);
	public static final DeferredBlock<Block> OAK_WHISPERING_DOOR = door("oak_whispering_door", () -> Blocks.OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> SPRUCE_WHISPERING_DOOR = door("spruce_whispering_door", () -> Blocks.SPRUCE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BIRCH_WHISPERING_DOOR = door("birch_whispering_door", () -> Blocks.BIRCH_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> JUNGLE_WHISPERING_DOOR = door("jungle_whispering_door", () -> Blocks.JUNGLE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> ACACIA_WHISPERING_DOOR = door("acacia_whispering_door", () -> Blocks.ACACIA_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> DARK_OAK_WHISPERING_DOOR = door("dark_oak_whispering_door", () -> Blocks.DARK_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> CRIMSON_WHISPERING_DOOR = door("crimson_whispering_door", () -> Blocks.CRIMSON_DOOR, BlockSetType.CRIMSON);
	public static final DeferredBlock<Block> WARPED_WHISPERING_DOOR = door("warped_whispering_door", () -> Blocks.WARPED_DOOR, BlockSetType.WARPED);
	public static final DeferredBlock<Block> BAMBOO_WHISPERING_DOOR = door("bamboo_whispering_door", () -> Blocks.BAMBOO_DOOR, BlockSetType.BAMBOO);
	public static final DeferredBlock<Block> MANGROVE_WHISPERING_DOOR = door("mangrove_whispering_door", () -> Blocks.MANGROVE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> CHERRY_WHISPERING_DOOR = door("cherry_whispering_door", () -> Blocks.CHERRY_DOOR, BlockSetType.CHERRY);
	public static final DeferredBlock<Block> PALE_OAK_JAPANESE_DOOR = sliding("pale_oak_japanese_door", paper(MapColor.COLOR_PINK), BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> PALE_OAK_JAPANESE2_DOOR = sliding("pale_oak_japanese2_door", paper(MapColor.COLOR_PINK), BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> PALE_OAK_BARN_DOOR = door("pale_oak_barn_door", () -> Blocks.PALE_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> PALE_OAK_BARN_GLASS_DOOR = door("pale_oak_barn_glass_door", () -> Blocks.PALE_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> PALE_OAK_MODERN_DOOR = door("pale_oak_modern_door", () -> Blocks.PALE_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> PALE_OAK_COTTAGE_DOOR = door("pale_oak_cottage_door", () -> Blocks.PALE_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> PALE_OAK_CLASSIC_DOOR = door("pale_oak_classic_door", () -> Blocks.PALE_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> PALE_OAK_BEACH_DOOR = door("pale_oak_beach_door", () -> Blocks.PALE_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> PALE_OAK_PAPER_DOOR = door("pale_oak_paper_door", () -> Blocks.PALE_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> PALE_OAK_FOUR_PANEL_DOOR = door("pale_oak_four_panel_door", () -> Blocks.PALE_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> PALE_OAK_TROPICAL_DOOR = door("pale_oak_tropical_door", () -> Blocks.PALE_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> PALE_OAK_GLASS_DOOR = door("pale_oak_glass_door", () -> Blocks.PALE_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> PALE_OAK_STABLE_DOOR = stable("pale_oak_stable_door", () -> Blocks.PALE_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> PALE_OAK_STABLE_HEAD_DOOR = stable("pale_oak_stable_head_door", () -> Blocks.PALE_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> PALE_OAK_WESTERN_DOOR = door("pale_oak_western_door", () -> Blocks.PALE_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> PALE_OAK_MYSTIC_DOOR = door("pale_oak_mystic_door", () -> Blocks.PALE_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> PALE_OAK_NETHER_DOOR = door("pale_oak_nether_door", () -> Blocks.PALE_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> PALE_OAK_SWAMP_DOOR = door("pale_oak_swamp_door", () -> Blocks.PALE_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> PALE_OAK_BAMBOO_DOOR = door("pale_oak_bamboo_door", () -> Blocks.PALE_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> PALE_OAK_BARK_GLASS_DOOR = door("pale_oak_bark_glass_door", () -> Blocks.PALE_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> PALE_OAK_WAFFLE_DOOR = door("pale_oak_waffle_door", () -> Blocks.PALE_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> OAK_CHEVRON_DOOR = door("oak_chevron_door", () -> Blocks.OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> SPRUCE_CHEVRON_DOOR = door("spruce_chevron_door", () -> Blocks.SPRUCE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> BIRCH_CHEVRON_DOOR = door("birch_chevron_door", () -> Blocks.BIRCH_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> JUNGLE_CHEVRON_DOOR = door("jungle_chevron_door", () -> Blocks.JUNGLE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> ACACIA_CHEVRON_DOOR = door("acacia_chevron_door", () -> Blocks.ACACIA_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> DARK_OAK_CHEVRON_DOOR = door("dark_oak_chevron_door", () -> Blocks.DARK_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> CRIMSON_CHEVRON_DOOR = door("crimson_chevron_door", () -> Blocks.CRIMSON_DOOR, BlockSetType.CRIMSON);
	public static final DeferredBlock<Block> WARPED_CHEVRON_DOOR = door("warped_chevron_door", () -> Blocks.WARPED_DOOR, BlockSetType.WARPED);
	public static final DeferredBlock<Block> BAMBOO_CHEVRON_DOOR = door("bamboo_chevron_door", () -> Blocks.BAMBOO_DOOR, BlockSetType.BAMBOO);
	public static final DeferredBlock<Block> MANGROVE_CHEVRON_DOOR = door("mangrove_chevron_door", () -> Blocks.MANGROVE_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> CHERRY_CHEVRON_DOOR = door("cherry_chevron_door", () -> Blocks.CHERRY_DOOR, BlockSetType.CHERRY);
	public static final DeferredBlock<Block> PALE_OAK_CHEVRON_DOOR = door("pale_oak_chevron_door", () -> Blocks.PALE_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> POPLAR_JAPANESE_DOOR = sliding("poplar_japanese_door", paper(MapColor.COLOR_PINK), BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> POPLAR_JAPANESE2_DOOR = sliding("poplar_japanese2_door", paper(MapColor.COLOR_PINK), BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> POPLAR_BARN_DOOR = door("poplar_barn_door", () -> Blocks.POPLAR_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> POPLAR_BARN_GLASS_DOOR = door("poplar_barn_glass_door", () -> Blocks.POPLAR_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> POPLAR_MODERN_DOOR = door("poplar_modern_door", () -> Blocks.POPLAR_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> POPLAR_COTTAGE_DOOR = door("poplar_cottage_door", () -> Blocks.POPLAR_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> POPLAR_CLASSIC_DOOR = door("poplar_classic_door", () -> Blocks.POPLAR_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> POPLAR_BEACH_DOOR = door("poplar_beach_door", () -> Blocks.POPLAR_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> POPLAR_PAPER_DOOR = door("poplar_paper_door", () -> Blocks.POPLAR_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> POPLAR_FOUR_PANEL_DOOR = door("poplar_four_panel_door", () -> Blocks.POPLAR_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> POPLAR_TROPICAL_DOOR = door("poplar_tropical_door", () -> Blocks.POPLAR_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> POPLAR_GLASS_DOOR = door("poplar_glass_door", () -> Blocks.POPLAR_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> POPLAR_STABLE_DOOR = stable("poplar_stable_door", () -> Blocks.POPLAR_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> POPLAR_STABLE_HEAD_DOOR = stable("poplar_stable_head_door", () -> Blocks.POPLAR_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> POPLAR_WESTERN_DOOR = door("poplar_western_door", () -> Blocks.POPLAR_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> POPLAR_MYSTIC_DOOR = door("poplar_mystic_door", () -> Blocks.POPLAR_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> POPLAR_NETHER_DOOR = door("poplar_nether_door", () -> Blocks.POPLAR_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> POPLAR_SWAMP_DOOR = door("poplar_swamp_door", () -> Blocks.POPLAR_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> POPLAR_BAMBOO_DOOR = door("poplar_bamboo_door", () -> Blocks.POPLAR_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> POPLAR_BARK_GLASS_DOOR = door("poplar_bark_glass_door", () -> Blocks.POPLAR_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> POPLAR_WAFFLE_DOOR = door("poplar_waffle_door", () -> Blocks.POPLAR_DOOR, BlockSetType.DEFAULT_WOOD);
	public static final DeferredBlock<Block> POPLAR_WHISPERING_DOOR = door("poplar_whispering_door", () -> Blocks.POPLAR_DOOR, BlockSetType.DEFAULT_WOOD);

	/** A swinging door with the properties of a vanilla door. */
	private static DeferredBlock<Block> door(String name, Supplier<Block> vanilla, BlockSetType type)
	{
		return register(name, () -> BlockBehaviour.Properties.ofFullCopy(vanilla.get()), properties -> new DoorBlock(type, properties));
	}

	private static DeferredBlock<Block> stable(String name, Supplier<Block> vanilla, BlockSetType type)
	{
		return register(name, () -> BlockBehaviour.Properties.ofFullCopy(vanilla.get()), properties -> new StableDoor(properties, type));
	}

	private static DeferredBlock<Block> plain(String name, BlockBehaviour.Properties base, BlockSetType type)
	{
		return register(name, () -> base.pushReaction(PushReaction.POPPED), properties -> new DoorBlock(type, properties));
	}

	private static DeferredBlock<Block> sliding(String name, BlockBehaviour.Properties base, BlockSetType type)
	{
		return register(name, () -> base.pushReaction(PushReaction.POPPED), properties -> new JapaneseDoors(properties, type));
	}

	private static DeferredBlock<Block> garage(String name, BlockBehaviour.Properties base)
	{
		return register(name, () -> base.pushReaction(PushReaction.IMMOVEABLE), GarageDoor::new);
	}

	private static BlockBehaviour.Properties metal(float hardness, float resistance)
	{
		return BlockBehaviour.Properties.of().mapColor(MapColor.METAL).noOcclusion().strength(hardness, resistance).sound(BlockSoundSets.METAL);
	}

	private static BlockBehaviour.Properties paper(MapColor color)
	{
		return BlockBehaviour.Properties.of().mapColor(color).noOcclusion().strength(1.5F, 1.0F).sound(BlockSoundSets.SCAFFOLDING);
	}

	private static DeferredBlock<Block> register(String name, Supplier<BlockBehaviour.Properties> properties, Function<BlockBehaviour.Properties, Block> factory)
	{
		return BLOCKS.register(name, id -> factory.apply(properties	.get()
																						.setId(ResourceKey.create(Registries.BLOCK, id))
																						//the language files only have the names of the items
																						.overrideDescription("item." + id.getNamespace() + "." + id.getPath())));
	}
}
