package ultimatedoors.vanilla;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.SoundType;

/**
 * The sounds of the doors: the game has this class since 1.19.4.
 */
public record BlockSetType(String name, SoundType soundType, SoundEvent doorClose, SoundEvent doorOpen, SoundEvent trapdoorClose, SoundEvent trapdoorOpen)
{
	public static final BlockSetType IRON = iron("iron", SoundType.METAL);
	public static final BlockSetType STONE = iron("stone", SoundType.STONE);
	public static final BlockSetType POLISHED_BLACKSTONE = iron("polished_blackstone", SoundType.STONE);
	public static final BlockSetType OAK = wood("oak", SoundType.WOOD);
	public static final BlockSetType CHERRY = wood("cherry", SoundType.WOOD);
	public static final BlockSetType CRIMSON = new BlockSetType("crimson", SoundType.NETHER_WOOD, SoundEvents.NETHER_WOOD_DOOR_CLOSE, SoundEvents.NETHER_WOOD_DOOR_OPEN,
																SoundEvents.NETHER_WOOD_TRAPDOOR_CLOSE, SoundEvents.NETHER_WOOD_TRAPDOOR_OPEN);
	public static final BlockSetType WARPED = new BlockSetType(	"warped", SoundType.NETHER_WOOD, SoundEvents.NETHER_WOOD_DOOR_CLOSE, SoundEvents.NETHER_WOOD_DOOR_OPEN,
																SoundEvents.NETHER_WOOD_TRAPDOOR_CLOSE, SoundEvents.NETHER_WOOD_TRAPDOOR_OPEN);
	public static final BlockSetType BAMBOO = new BlockSetType(	"bamboo", SoundType.BAMBOO_WOOD, SoundEvents.BAMBOO_WOOD_DOOR_CLOSE, SoundEvents.BAMBOO_WOOD_DOOR_OPEN,
																SoundEvents.BAMBOO_WOOD_TRAPDOOR_CLOSE, SoundEvents.BAMBOO_WOOD_TRAPDOOR_OPEN);

	private static BlockSetType wood(String name, SoundType sound)
	{
		return new BlockSetType(name, sound, SoundEvents.WOODEN_DOOR_CLOSE, SoundEvents.WOODEN_DOOR_OPEN, SoundEvents.WOODEN_TRAPDOOR_CLOSE, SoundEvents.WOODEN_TRAPDOOR_OPEN);
	}

	private static BlockSetType iron(String name, SoundType sound)
	{
		return new BlockSetType(name, sound, SoundEvents.IRON_DOOR_CLOSE, SoundEvents.IRON_DOOR_OPEN, SoundEvents.IRON_TRAPDOOR_CLOSE, SoundEvents.IRON_TRAPDOOR_OPEN);
	}

	/** The type of a door of another mod, which has these sounds. */
	static BlockSetType ofDoor(SoundType sound, SoundEvent close, SoundEvent open)
	{
		return new BlockSetType("", sound, close, open, OAK.trapdoorClose, OAK.trapdoorOpen);
	}

	static BlockSetType ofTrapDoor(SoundType sound, SoundEvent close, SoundEvent open)
	{
		return new BlockSetType("", sound, OAK.doorClose, OAK.doorOpen, close, open);
	}
}
