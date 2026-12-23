package ultimatedoors.platform;

import net.minecraft.world.level.storage.ValueInput;

/**
 * A block entity which does not read the packets of the server like its saved data (see ClientPacketListenerMixin).
 */
public interface SyncedBlockEntityExtension
{
	void onSyncPacket(ValueInput input);
}
