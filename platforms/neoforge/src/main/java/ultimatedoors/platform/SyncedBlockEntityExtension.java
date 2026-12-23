package ultimatedoors.platform;

import net.minecraft.network.Connection;
import net.minecraft.world.level.storage.ValueInput;
import net.neoforged.neoforge.common.extensions.IBlockEntityExtension;

/**
 * A block entity which does not read the packets of the server like its saved data.
 */
public interface SyncedBlockEntityExtension extends IBlockEntityExtension
{
	void onSyncPacket(ValueInput input);

	@Override
	default void onDataPacket(Connection connection, ValueInput input)
	{
		onSyncPacket(input);
	}
}
