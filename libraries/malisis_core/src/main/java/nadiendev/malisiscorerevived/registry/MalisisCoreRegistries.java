package nadiendev.malisiscorerevived.registry;

import java.util.function.Supplier;

import nadiendev.malisiscorerevived.MalisisCore;
import nadiendev.malisiscorerevived.multiblock.MultiBlockPartBlock;
import nadiendev.malisiscorerevived.multiblock.MultiBlockPartBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.sounds.BlockSoundSet;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.material.PushReaction;
import ultimatedoors.registry.BlockEntry;
import ultimatedoors.registry.Registrar;

/**
 * Registry objects owned by MalisisCore itself.
 */
public class MalisisCoreRegistries
{
	public static final Registrar.Blocks BLOCKS = Registrar.createBlocks(MalisisCore.MODID);
	public static final Registrar<BlockEntityType<?>> BLOCK_ENTITIES = Registrar.create(	Registries.BLOCK_ENTITY_TYPE,
																										MalisisCore.MODID);

	public static final BlockEntry<MultiBlockPartBlock> MULTIBLOCK_PART = BLOCKS.registerBlock(	"multiblock_part",
																									MultiBlockPartBlock::new,
																									p -> p	.strength(2.0F)
																											.sound(BlockSoundSets.STONE)
																											.noOcclusion()
																											.noLootTable()
																											.dynamicShape()
																											.pushReaction(PushReaction.IMMOVEABLE));

	public static final Supplier<BlockEntityType<MultiBlockPartBlockEntity>> MULTIBLOCK_PART_ENTITY = BLOCK_ENTITIES.register(	"multiblock_part",
																																() -> new BlockEntityType<>(MultiBlockPartBlockEntity::new, java.util.Set.of(MULTIBLOCK_PART.get())));

	public static void register()
	{
		BLOCKS.register();
		BLOCK_ENTITIES.register();
	}
}
