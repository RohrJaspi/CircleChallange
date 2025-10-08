package dev.rohrjaspi.circelChallange.commands;

import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.tree.LiteralCommandNode;
import dev.rohrjaspi.circelChallange.CircelChallange;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;

public class PvpCommand {

    public static LiteralCommandNode<CommandSourceStack> create() {
        return Commands.literal("pvp")
                .requires(ctx -> ctx.getSender().hasPermission("circle.pvp.toggle"))
                .then(Commands.argument("status", BoolArgumentType.bool())
                        .executes(ctx -> {
                            boolean enable = BoolArgumentType.getBool(ctx, "status");

                            CircelChallange.setPvpEnabled(enable);

                            String message = "§7PvP ist nun " + (enable ? "§aAKTIVIERT" : "§cDEAKTIVIERT") + ".\n"
                                    + "§7Spieler mit §ecircle.pvp.bypass §7dürfen trotzdem PvP.";

                            Bukkit.broadcast(Component.text(message));
                            return 1;
                        }))
                .build();
    }
}

