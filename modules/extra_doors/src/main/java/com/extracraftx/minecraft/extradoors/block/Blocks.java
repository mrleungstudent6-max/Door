package com.extracraftx.minecraft.extradoors.block;

import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

import com.extracraftx.minecraft.extradoors.ExtraDoors;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import ultimatedoors.registry.Registrar;
import ultimatedoors.registry.RegistryEntry;

public class Blocks
{
	public static final Registrar.Blocks BLOCKS = Registrar.createBlocks(ExtraDoors.MOD_ID);
	public static final Registrar.Items ITEMS = Registrar.createItems(ExtraDoors.MOD_ID);

	static
	{
		register("gold_door", Blocks::gold, GoldDoorBlock::new);
		register("bamboo_door", Blocks::bamboo, BambooDoorBlock::new);
		register("glass_door", Blocks::glass, GlassDoorBlock::new);
		register("purpur_door", Blocks::purpur, PurpurDoorBlock::new);
		glassDoor("iron", () -> net.minecraft.world.level.block.Blocks.IRON_DOOR, BlockSetType.IRON);
		glassDoor("oak", () -> net.minecraft.world.level.block.Blocks.OAK_DOOR, BlockSetType.DEFAULT_WOOD);
		glassDoor("spruce", () -> net.minecraft.world.level.block.Blocks.SPRUCE_DOOR, BlockSetType.DEFAULT_WOOD);
		glassDoor("birch", () -> net.minecraft.world.level.block.Blocks.BIRCH_DOOR, BlockSetType.DEFAULT_WOOD);
		glassDoor("jungle", () -> net.minecraft.world.level.block.Blocks.JUNGLE_DOOR, BlockSetType.DEFAULT_WOOD);
		glassDoor("acacia", () -> net.minecraft.world.level.block.Blocks.ACACIA_DOOR, BlockSetType.DEFAULT_WOOD);
		glassDoor("dark_oak", () -> net.minecraft.world.level.block.Blocks.DARK_OAK_DOOR, BlockSetType.DEFAULT_WOOD);
		glassDoor("crimson", () -> net.minecraft.world.level.block.Blocks.CRIMSON_DOOR, BlockSetType.CRIMSON);
		glassDoor("warped", () -> net.minecraft.world.level.block.Blocks.WARPED_DOOR, BlockSetType.WARPED);
		register("gold_glass_door", Blocks::gold, GoldDoorBlock::new);
		register("purpur_glass_door", Blocks::purpur, PurpurDoorBlock::new);

		register("gold_trapdoor", Blocks::gold, GoldTrapdoorBlock::new);
		register("bamboo_trapdoor", Blocks::bamboo, BambooTrapdoorBlock::new);
		register("glass_trapdoor", Blocks::glass, GlassTrapdoorBlock::new);
		register("purpur_trapdoor", Blocks::purpur, PurpurTrapdoorBlock::new);
		glassTrapdoor("oak", () -> net.minecraft.world.level.block.Blocks.OAK_TRAPDOOR, BlockSetType.DEFAULT_WOOD);
		glassTrapdoor("spruce", () -> net.minecraft.world.level.block.Blocks.SPRUCE_TRAPDOOR, BlockSetType.DEFAULT_WOOD);
		glassTrapdoor("birch", () -> net.minecraft.world.level.block.Blocks.BIRCH_TRAPDOOR, BlockSetType.DEFAULT_WOOD);
		glassTrapdoor("jungle", () -> net.minecraft.world.level.block.Blocks.JUNGLE_TRAPDOOR, BlockSetType.DEFAULT_WOOD);
		glassTrapdoor("acacia", () -> net.minecraft.world.level.block.Blocks.ACACIA_TRAPDOOR, BlockSetType.DEFAULT_WOOD);
		glassTrapdoor("dark_oak", () -> net.minecraft.world.level.block.Blocks.DARK_OAK_TRAPDOOR, BlockSetType.DEFAULT_WOOD);
		glassTrapdoor("crimson", () -> net.minecraft.world.level.block.Blocks.CRIMSON_TRAPDOOR, BlockSetType.CRIMSON);
		glassTrapdoor("warped", () -> net.minecraft.world.level.block.Blocks.WARPED_TRAPDOOR, BlockSetType.WARPED);
		glassTrapdoor("iron", () -> net.minecraft.world.level.block.Blocks.IRON_TRAPDOOR, BlockSetType.IRON);
		register("gold_glass_trapdoor", Blocks::gold, GoldTrapdoorBlock::new);
		register("purpur_glass_trapdoor", Blocks::purpur, PurpurTrapdoorBlock::new);
	}

	/** The items of the doors or of the trapdoors, in the order of the creative tabs. */
	public static List<? extends Item> items(String suffix)
	{
		return BLOCKS.getEntries().stream().filter(block -> block.getId().getPath().endsWith(suffix)).map(block -> block.get().asItem()).toList();
	}

	private static BlockBehaviour.Properties gold()
	{
		return BlockBehaviour.Properties.of().mapColor(MapColor.GOLD).strength(4.0F, 4.0F).sound(BlockSoundSets.METAL).noOcclusion().pushReaction(PushReaction.POPPED);
	}

	private static BlockBehaviour.Properties bamboo()
	{
		return BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).strength(1.0F, 1.0F).sound(BlockSoundSets.BAMBOO).noOcclusion().pushReaction(PushReaction.POPPED);
	}

	private static BlockBehaviour.Properties glass()
	{
		return BlockBehaviour.Properties.of().strength(0.3F, 0.3F).sound(BlockSoundSets.GLASS).noOcclusion().pushReaction(PushReaction.POPPED);
	}

	private static BlockBehaviour.Properties purpur()
	{
		return BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_MAGENTA).strength(1.5F, 6.0F).sound(BlockSoundSets.STONE).noOcclusion().pushReaction(PushReaction.POPPED);
	}

	/** A vanilla door with a glass pane. */
	private static void glassDoor(String material, Supplier<Block> vanilla, BlockSetType type)
	{
		register(material + "_glass_door", () -> BlockBehaviour.Properties.ofFullCopy(vanilla.get()).noOcclusion(), properties -> new ExtraDoorBlock(properties, type));
	}

	private static void glassTrapdoor(String material, Supplier<Block> vanilla, BlockSetType type)
	{
		register(material + "_glass_trapdoor", () -> BlockBehaviour.Properties.ofFullCopy(vanilla.get()).noOcclusion(), properties -> new ExtraTrapdoorBlock(properties, type));
	}

	private static void register(String name, Supplier<BlockBehaviour.Properties> properties, Function<BlockBehaviour.Properties, Block> factory)
	{
		RegistryEntry<? extends Block> block = BLOCKS.register(name, id -> factory.apply(properties	.get()
																									.setId(ResourceKey.create(Registries.BLOCK, id))
																									.overrideDescription("block." + id.getNamespace() + "." + id.getPath())));
		ITEMS.registerItem(name, itemProperties -> new BlockItem(block.get(), itemProperties));
	}
}
