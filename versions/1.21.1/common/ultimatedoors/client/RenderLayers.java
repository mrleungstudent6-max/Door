package ultimatedoors.client;

import java.util.Set;
import java.util.function.BiConsumer;
import java.util.regex.Pattern;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.Block;

/**
 * How the blocks are drawn in the chunks. The game did not find it from the textures : without this, what is transparent is black.
 */
public final class RenderLayers
{
	private static final Set<String> NAMESPACES = Set.of("mcwdoors", "malisisdoors", "malisiscore", "dramaticdoors", "extradoors");
	/** The ones of the original Dramatic Doors. */
	private static final Pattern TRANSLUCENT = Pattern.compile("(short|tall)_(.*glass|bwg_(embur|ether|maple|redwood|skyris)|bop_magic|bubble|metallic|festive|stone|shadewood|mind_aspect)_door");

	public static boolean isTranslucent(Block block)
	{
		var id = BuiltInRegistries.BLOCK.getKey(block);
		return id.getNamespace().equals("dramaticdoors") && TRANSLUCENT.matcher(id.getPath()).matches();
	}

	/** Called when the blocks are registered. */
	public static void register(BiConsumer<Block, RenderType> layers)
	{
		for (Block block : BuiltInRegistries.BLOCK)
		{
			if (NAMESPACES.contains(BuiltInRegistries.BLOCK.getKey(block).getNamespace()))
				layers.accept(block, isTranslucent(block) ? RenderType.translucent() : RenderType.cutout());
		}
	}

	private RenderLayers()
	{}
}
