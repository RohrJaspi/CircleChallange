package dev.rohrjaspi.circelChallange;

import dev.rohrjaspi.circelChallange.commands.*;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.plugin.bootstrap.BootstrapContext;
import io.papermc.paper.plugin.bootstrap.PluginBootstrap;
import io.papermc.paper.plugin.lifecycle.event.LifecycleEventManager;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import org.bukkit.plugin.Plugin;

@SuppressWarnings("UnstableApiUsage")
public class CircelChallangeBootstrap implements PluginBootstrap {


    @Override
    public void bootstrap(BootstrapContext context) {
        LifecycleEventManager<BootstrapContext> manager = context.getLifecycleManager();
        manager.registerEventHandler(LifecycleEvents.COMMANDS, event -> {
            final Commands commands = event.registrar();

            commands.register(ShrinkCommand.create());
            commands.register(CreateCommand.create());
            commands.register(PvpCommand.create());
            commands.register(BuildCommand.create());
            commands.register(DeleteCommand.create());
            commands.register(ReloadCommand.create());


        });
    }
}
