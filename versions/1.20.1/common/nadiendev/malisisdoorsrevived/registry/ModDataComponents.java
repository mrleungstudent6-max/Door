package nadiendev.malisisdoorsrevived.registry;

import com.mojang.serialization.Codec;

import nadiendev.malisisdoorsrevived.MalisisDoors;
import nadiendev.malisisdoorsrevived.door.DoorMaterials;
import nadiendev.malisisdoorsrevived.door.DoorSettings;
import nadiendev.malisisdoorsrevived.item.ForcefieldItem;
import net.minecraft.world.level.block.state.BlockState;
import ultimatedoors.platform.ItemData;

public class ModDataComponents
{
	/** Behavior of a door edited in the Door Factory. */
	public static final ItemData<DoorSettings> DOOR_SETTINGS = create("door_settings", DoorSettings.CODEC);

	/** Blocks used to make a custom door. */
	public static final ItemData<DoorMaterials> DOOR_MATERIALS = create("door_materials", DoorMaterials.CODEC);

	/** Block used for the frame of the big doors. */
	public static final ItemData<BlockState> FRAME_STATE = create("frame_state", BlockState.CODEC);

	/** Energy of the forcefield controller. */
	public static final ItemData<Integer> ENERGY = create("energy", Codec.INT);

	/** First corner selected with the forcefield controller. */
	public static final ItemData<ForcefieldItem.Selection> FORCEFIELD_SELECTION = create("forcefield_selection", ForcefieldItem.Selection.CODEC);

	private static <T> ItemData<T> create(String name, Codec<T> codec)
	{
		return new ItemData<>(MalisisDoors.MODID + ":" + name, codec);
	}
}
