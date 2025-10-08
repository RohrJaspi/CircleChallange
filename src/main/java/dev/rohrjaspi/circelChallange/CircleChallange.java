package dev.rohrjaspi.circelChallange;

import dev.rohrjaspi.circelChallange.api.CircleCalculation;
import dev.rohrjaspi.circelChallange.api.CircleCreator;
import dev.rohrjaspi.circelChallange.api.CircleManager;
import dev.rohrjaspi.circelChallange.listeners.BlockListener;
import dev.rohrjaspi.circelChallange.listeners.BuildListener;
import dev.rohrjaspi.circelChallange.listeners.PvpListener;
import lombok.Getter;
import lombok.Setter;
import org.bukkit.Bukkit;
import org.bukkit.plugin.PluginManager;
import org.bukkit.plugin.java.JavaPlugin;

public final class CircleChallange extends JavaPlugin {

    @Getter private static CircleChallange instance;
    @Getter private static CircleManager circleManager;
    @Getter private static CircleCalculation circleCalculation;

    @Getter @Setter
    private static boolean buildEnabled = false;

    @Getter @Setter
    private static boolean pvpEnabled = false;



    @Override
    public void onEnable() {
       instance = this;

       CircleCreator circleCreator = new CircleCreator();
       circleCalculation = new CircleCalculation();
       circleManager = new CircleManager(circleCreator);

        Bukkit.getScheduler().runTask(this, () -> {
            if (circleManager.loadFromFile()) {
                getLogger().info("Kreis erfolgreich aus Datei geladen.");
            } else {
                getLogger().info("Kein gespeicherter Kreis gefunden.");
            }
        });

       PluginManager pluginManager = getServer().getPluginManager();
       pluginManager.registerEvents(new BlockListener(), this);
       pluginManager.registerEvents(new BuildListener(), this);
       pluginManager.registerEvents(new PvpListener(), this);

    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
