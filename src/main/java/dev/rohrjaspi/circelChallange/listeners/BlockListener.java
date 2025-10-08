package dev.rohrjaspi.circelChallange.listeners;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.BanList;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

public class BlockListener implements Listener {

    @EventHandler
    public void onMove(PlayerMoveEvent event) {
        Player player = event.getPlayer();

        if (event.getFrom().getBlockX() == event.getTo().getBlockX() &&
                event.getFrom().getBlockY() == event.getTo().getBlockY() &&
                event.getFrom().getBlockZ() == event.getTo().getBlockZ()) {
            return;
        }

        Location under = player.getLocation().clone().subtract(0, 1, 0);
        Block blockBelow = under.getBlock();
        Location blockLoc = blockBelow.getLocation().toBlockLocation();

        if (player.hasPermission("circelchallange.bypass")) return;

        if (blockBelow.getType() == Material.RED_WOOL) {

            player.kick(Component.text("Du hast den Kreis verlassen!", NamedTextColor.RED));
            Bukkit.getBanList(BanList.Type.NAME)
                    .addBan(player.getName(), "Du hast den Kreis verlassen!", null, null);
        }
    }


}

