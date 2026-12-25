package ultimatedoors.vanilla;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;

/**
 * The sounds of the fence gates: the type of the game doesn't have them before 1.19.4.
 */
public record WoodType(String name, SoundEvent fenceGateClose, SoundEvent fenceGateOpen)
{
	public static final WoodType OAK = wood("oak");
	public static final WoodType SPRUCE = wood("spruce");
	public static final WoodType BIRCH = wood("birch");
	public static final WoodType ACACIA = wood("acacia");
	public static final WoodType JUNGLE = wood("jungle");
	public static final WoodType DARK_OAK = wood("dark_oak");
	public static final WoodType MANGROVE = wood("mangrove");
	public static final WoodType CRIMSON = new WoodType("crimson", SoundEvents.NETHER_WOOD_FENCE_GATE_CLOSE, SoundEvents.NETHER_WOOD_FENCE_GATE_OPEN);
	public static final WoodType WARPED = new WoodType("warped", SoundEvents.NETHER_WOOD_FENCE_GATE_CLOSE, SoundEvents.NETHER_WOOD_FENCE_GATE_OPEN);
	public static final WoodType BAMBOO = new WoodType("bamboo", SoundEvents.BAMBOO_WOOD_FENCE_GATE_CLOSE, SoundEvents.BAMBOO_WOOD_FENCE_GATE_OPEN);

	private static WoodType wood(String name)
	{
		return new WoodType(name, SoundEvents.FENCE_GATE_CLOSE, SoundEvents.FENCE_GATE_OPEN);
	}
}
