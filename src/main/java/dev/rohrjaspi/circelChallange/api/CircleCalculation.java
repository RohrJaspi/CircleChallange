package dev.rohrjaspi.circelChallange.api;

import org.bukkit.Location;
import org.bukkit.World;

import java.util.HashSet;
import java.util.Set;

public class CircleCalculation {
    public Set<Location> calculateCircle(int radius, Location center, World world) {
        Set<Location> border = new HashSet<>();
        int cx = center.getBlockX(), cz = center.getBlockZ(), y = center.getBlockY();
        for (double degree = 0; degree < 360; degree += 0.5) {
            double rad = Math.toRadians(degree);
            int x = (int) Math.floor(cx + radius * Math.cos(rad));
            int z = (int) Math.floor(cz + radius * Math.sin(rad));
            border.add(new Location(world, x, y, z).toBlockLocation());
        }
        return border;
    }

    public Set<Location> calculateFilledCircle(int radius, Location center, World world) {
        Set<Location> inside = new HashSet<>();
        int cx = center.getBlockX(), cz = center.getBlockZ(), y = center.getBlockY();
        for (int x = cx - radius; x <= cx + radius; x++) {
            for (int z = cz - radius; z <= cz + radius; z++) {
                if ((x - cx) * (x - cx) + (z - cz) * (z - cz) <= radius * radius) {
                    inside.add(new Location(world, x, y, z).toBlockLocation());
                }
            }
        }
        return inside;
    }
}
