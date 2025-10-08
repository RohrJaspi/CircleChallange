package dev.rohrjaspi.circelChallange.listeners;

import dev.rohrjaspi.circelChallange.CircelChallange;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;

public class BuildListener implements Listener {

    @EventHandler
    public void onPlace(BlockPlaceEvent event) {

        if (event.getPlayer().hasPermission("circelchallange.bypass")) { return; }

        if (!CircelChallange.isBuildEnabled() && !event.getPlayer().isOp()) {
            event.setCancelled(true);
            event.getPlayer().sendMessage("§cBauen ist aktuell deaktiviert.");
        }
    }

    @EventHandler
    public void onBreak(BlockBreakEvent event) {
        if (event.getPlayer().hasPermission("circelchallange.bypass")) return;

        if (!CircelChallange.isBuildEnabled() && !event.getPlayer().isOp()) {
            event.setCancelled(true);
            event.getPlayer().sendMessage("§cBauen ist aktuell deaktiviert.");
        }
    }

}
