package ultimatedoors.vanilla;

import com.fizzware.dramaticdoors.blocks.ShortDoorBlock;
import com.fizzware.dramaticdoors.blocks.TallDoorBlock;

import org.jspecify.annotations.Nullable;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

/**
 * What honeycombs and axes do to the tall and short copper doors.
 */
public final class CopperDoors
{
	/** The waxed version of a tall or short copper door, null for the other blocks. */
	public static @Nullable Block getWaxed(Block block)
	{
		return rename(block, "^(tall|short)_((exposed_|weathered_|oxidized_)?copper_door)$", "$1_waxed_$2");
	}

	public static @Nullable Block getUnwaxed(Block block)
	{
		return rename(block, "^(tall|short)_waxed_((exposed_|weathered_|oxidized_)?copper_door)$", "$1_$2");
	}

	/** The door before it weathered. */
	public static @Nullable Block getPrevious(Block block)
	{
		Block previous = rename(block, "^(tall|short)_exposed_copper_door$", "$1_copper_door");
		if (previous == null)
			previous = rename(block, "^(tall|short)_weathered_copper_door$", "$1_exposed_copper_door");
		return previous != null ? previous : rename(block, "^(tall|short)_oxidized_copper_door$", "$1_weathered_copper_door");
	}

	private static @Nullable Block rename(Block block, String pattern, String replacement)
	{
		if (!(block instanceof TallDoorBlock || block instanceof ShortDoorBlock))
			return null;
		ResourceLocation id = BuiltInRegistries.BLOCK.getKey(block);
		String path = id.getPath().replaceFirst(pattern, replacement);
		if (path.equals(id.getPath()))
			return null;
		Block renamed = BuiltInRegistries.BLOCK.get(id.withPath(path));
		return renamed != Blocks.AIR ? renamed : null;
	}

	private CopperDoors()
	{}
}
