package ultimatedoors.platform;

import net.minecraft.core.HolderLookup;
import net.minecraft.network.Connection;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraftforge.common.extensions.IForgeBlockEntity;

/**
 * A block entity which does not read the packets of the server like its saved data.
 */
public interface SyncedBlockEntityExtension extends IForgeBlockEntity
{
	void onSyncPacket(ValueInput input);

	@Override
	default void onDataPacket(Connection connection, ValueInput input, HolderLookup.Provider lookup)
	{
		onSyncPacket(input);
	}
}
