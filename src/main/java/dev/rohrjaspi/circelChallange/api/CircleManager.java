package dev.rohrjaspi.circelChallange.api;

import dev.rohrjaspi.circelChallange.CircelChallange;
import lombok.Getter;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

public class CircleManager {
    private World world;
    private Location center;
    private int radius;

   @Getter private final CircleCreator creator;

    public CircleManager(CircleCreator creator) {
        this.creator = creator;
    }

    public void init(World world, Location center, int radius) {
        this.world = world;
        this.center = center;
        this.radius = radius;
        saveToFile();
    }

    public void createInitialCircle() {
        creator.fillInitialArea(radius, world, center);
        creator.createCircle(radius, world, center);
        creator.createCircle(radius - 1, world, center);
        saveToFile();
    }

    public void shrink(int rings) {
        if (world == null || center == null || radius <= 0) return;
        for (int i = 1; i <= rings; i++) {
            int next = radius - i;
            if (next < 1) break;
            creator.createCircle(next, world, center);
        }
        radius = Math.max(1, radius - rings);
        saveToFile();
    }

    public void delete() {
        for (Location loc : creator.getLastFillBlocks()) {
            loc.getBlock().setType(Material.AIR);
        }

        creator.clear();
        creator.clearAllDrawnBorders();
        this.center = null;
        this.world = null;
        this.radius = 0;
    }



    public boolean isPartOfCircle(Location loc) {
        return creator.getAllDrawnBorders().contains(loc.toBlockLocation());
    }

    public boolean loadFromFile() {
        File file = new File(CircelChallange.getInstance().getDataFolder(), "circle.yml");
        if (!file.exists()) return false;

        YamlConfiguration config = YamlConfiguration.loadConfiguration(file);
        World w = Bukkit.getWorld(config.getString("world"));
        if (w == null) return false;

        this.world = w;
        this.center = new Location(w,
                config.getInt("center.x"),
                config.getInt("center.y"),
                config.getInt("center.z")
        );
        this.radius = config.getInt("radius");

        creator.clearAllDrawnBorders();
        for (String s : config.getStringList("drawnBorders")) {
            String[] parts = s.split(",");
            creator.addToDrawnBorders(new Location(w, Integer.parseInt(parts[0]), Integer.parseInt(parts[1]), Integer.parseInt(parts[2])));
        }

        return true;
    }

    public void saveToFile() {
        File file = new File(CircelChallange.getInstance().getDataFolder(), "circle.yml");
        YamlConfiguration config = new YamlConfiguration();
        if (world == null || center == null) return;

        config.set("world", world.getName());
        config.set("center.x", center.getBlockX());
        config.set("center.y", center.getBlockY());
        config.set("center.z", center.getBlockZ());
        config.set("radius", radius);

        config.set("drawnBorders", creator.getAllDrawnBorders().stream()
                .map(loc -> loc.getBlockX() + "," + loc.getBlockY() + "," + loc.getBlockZ()).toList());

        try {
            config.save(file);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

