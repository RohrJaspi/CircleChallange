package dev.rohrjaspi.circelChallange.api;

import dev.rohrjaspi.circelChallange.CircleChallange;
import lombok.Getter;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class CircleCreator {
    @Getter
    private final Set<Location> lastFillBlocks = new HashSet<>();
   @Getter private final Set<Location> lastBorderBlocks = new HashSet<>();
    private final Set<Location> allDrawnBorders = new HashSet<>();

    public void createCircle(int radius, World world, Location center) {
        Set<Location> border = CircleChallange.getCircleCalculation().calculateCircle(radius, center, world);
        for (Location loc : border) {
            if (!CircleChallange.getCircleManager().isIgnoredRedWool(loc)) {
                loc.getBlock().setType(Material.RED_WOOL);
                allDrawnBorders.add(loc.toBlockLocation());
            }
        }
        lastBorderBlocks.clear();
        lastBorderBlocks.addAll(border);
    }

    public void fillInitialArea(int radius, World world, Location center) {
        Set<Location> fill = CircleChallange.getCircleCalculation().calculateFilledCircle(radius, center, world);
        for (Location loc : fill) {
            loc.getBlock().setType(Material.WHITE_WOOL);
        }
        lastFillBlocks.clear();
        lastFillBlocks.addAll(fill);
    }

    public void clear() {
        lastFillBlocks.forEach(loc -> loc.getBlock().setType(Material.AIR));
        lastBorderBlocks.forEach(loc -> loc.getBlock().setType(Material.AIR));
        lastFillBlocks.clear();
        lastBorderBlocks.clear();
        allDrawnBorders.clear();
    }

    public void addToDrawnBorders(Location loc) {
        allDrawnBorders.add(loc.toBlockLocation());
    }

    public void clearAllDrawnBorders() {
        allDrawnBorders.clear();
    }

    public Set<Location> getAllDrawnBorders() {
        return Collections.unmodifiableSet(allDrawnBorders);
    }
}

