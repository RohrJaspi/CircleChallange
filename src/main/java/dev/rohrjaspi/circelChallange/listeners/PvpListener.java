package dev.rohrjaspi.circelChallange.listeners;

import dev.rohrjaspi.circelChallange.CircleChallange;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;

public class PvpListener implements Listener {

    @EventHandler
    public void onPvP(EntityDamageByEntityEvent event) {
        if (!CircleChallange.isPvpEnabled()) {
            if (event.getDamager() instanceof Player attacker && event.getEntity() instanceof Player target) {
                if (!attacker.hasPermission("circle.pvp.bypass")) {
                    event.setCancelled(true);
                    attacker.sendMessage("§cPvP ist derzeit deaktiviert.");
                }
            }
        }
    }
}
