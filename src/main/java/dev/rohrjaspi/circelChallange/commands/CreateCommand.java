package dev.rohrjaspi.circelChallange.commands;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.tree.LiteralCommandNode;
import dev.rohrjaspi.circelChallange.CircleChallange;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import org.bukkit.Location;
import org.bukkit.World;
public class CreateCommand {

    public static LiteralCommandNode<CommandSourceStack> create() {
        return Commands.literal("create")
                .requires(ctx -> ctx.getSender().hasPermission("circleChallange.create"))
                .then(Commands.argument("radius", IntegerArgumentType.integer(2, 200))
                        .executes(ctx -> {
                            int radius = IntegerArgumentType.getInteger(ctx, "radius");

                            var sender = ctx.getSource().getSender();
                            if (!(sender instanceof org.bukkit.entity.Player player)) {
                                sender.sendPlainMessage("§cNur Spieler können diesen Befehl ausführen.");
                                return 0;
                            }

                            var world = player.getWorld();
                            var center = player.getLocation();

                            var manager = CircleChallange.getCircleManager();
                            manager.getCreator().clear();
                            manager.init(world, center, radius);
                            manager.createInitialCircle();

                            player.sendPlainMessage("§aKreis erstellt mit einem Radius von §e" + radius + " §aBlöcken.");
                            return 1;
                        }))
                .build();
    }
}

