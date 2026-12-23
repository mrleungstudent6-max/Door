package io.blodhgarm.door_knocking.neoforge;

import io.blodhgarm.door_knocking.DoorKnocking;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.AddServerReloadListenersEvent;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;

/**
 * Loaded on both sides : the server decides, and plays the sound to everyone around.
 */
@Mod(DoorKnocking.MODID)
public class DoorKnockingForge {

    public DoorKnockingForge() {
        DoorKnocking.onInitialize(FMLPaths.CONFIGDIR::get);

        NeoForge.EVENT_BUS.addListener((AddServerReloadListenersEvent event) -> event.addListener(DoorKnocking.CONFIG_HOLDER.getId(), DoorKnocking.CONFIG_HOLDER));
        NeoForge.EVENT_BUS.addListener(DoorKnockingForge::onLeftClick);
    }

    // Only when the click starts, not while the player keeps mining.
    private static void onLeftClick(PlayerInteractEvent.LeftClickBlock event) {
        if (event.getLevel().isClientSide() || event.getAction() != PlayerInteractEvent.LeftClickBlock.Action.START) return;

        DoorKnocking.attemptDoorInteraction(event.getEntity(), event.getLevel(), event.getPos());
    }
}
