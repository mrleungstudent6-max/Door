package ultimatedoors.vanilla;

import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.Material;
import net.minecraft.world.level.material.MaterialColor;
import net.minecraft.world.level.material.PushReaction;

import ultimatedoors.mixin.TrapDoorBlockAccessor;
import ultimatedoors.vanilla.mixin.BlockPropertiesAccessor;
import ultimatedoors.vanilla.mixin.DoorBlockAccessor;

/**
 * Before 1.20, what a piston does with a block and whether lava ignites it came from its material.
 */
public final class Materials
{
	/** The start of the properties of a block ; their color is given afterwards. */
	public static BlockBehaviour.Properties of(PushReaction reaction, boolean flammable)
	{
		return BlockBehaviour.Properties.of(create(MaterialColor.NONE, reaction, flammable));
	}

	/** Changes these properties. */
	public static BlockBehaviour.Properties pushReaction(BlockBehaviour.Properties properties, PushReaction reaction)
	{
		BlockPropertiesAccessor accessor = (BlockPropertiesAccessor) properties;
		Material material = accessor.ultimatedoors$getMaterial();
		if (material.getPushReaction() != reaction)
			accessor.ultimatedoors$setMaterial(create(material.getColor(), reaction, material.isFlammable()));
		return properties;
	}

	/** The iron doors were those of this material, whatever their sounds were. */
	public static BlockBehaviour.Properties door(BlockBehaviour.Properties properties, BlockSetType type)
	{
		BlockPropertiesAccessor accessor = (BlockPropertiesAccessor) properties;
		Material material = accessor.ultimatedoors$getMaterial();
		if (!opensByHand(type))
			accessor.ultimatedoors$setMaterial(Material.METAL);
		else if (material == Material.METAL)
			accessor.ultimatedoors$setMaterial(create(material.getColor(), material.getPushReaction(), false));
		return properties;
	}

	public static boolean opensByHand(BlockSetType type)
	{
		return type != BlockSetType.IRON;
	}

	public static BlockSetType type(DoorBlock door)
	{
		return door.defaultBlockState().getMaterial() == Material.METAL ? BlockSetType.IRON : ((DoorBlockAccessor) door).ultimatedoors$getType();
	}

	public static BlockSetType type(TrapDoorBlock trapDoor)
	{
		return trapDoor.defaultBlockState().getMaterial() == Material.METAL ? BlockSetType.IRON : ((TrapDoorBlockAccessor) trapDoor).ultimatedoors$getType();
	}

	private static Material create(MaterialColor color, PushReaction reaction, boolean flammable)
	{
		return new Material(color, false, true, true, true, flammable, false, reaction);
	}

	private Materials()
	{}
}
