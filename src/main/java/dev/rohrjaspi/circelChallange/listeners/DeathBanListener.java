package dev.rohrjaspi.circelChallange.listeners;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.BanList;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;

import java.util.Date;

public class DeathBanListener implements Listener {

    @EventHandler
    public void onDeath(PlayerDeathEvent event) {
        var player = event.getEntity();

        player.kick(Component.text("Du hast den Kreis verlassen!", NamedTextColor.RED));
        Bukkit.getBanList(BanList.Type.NAME).addBan(player.getName(), "Du hast den Kreis verlassen!", null, null);
    }
}
