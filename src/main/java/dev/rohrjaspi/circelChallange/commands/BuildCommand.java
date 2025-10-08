package dev.rohrjaspi.circelChallange.commands;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.tree.LiteralCommandNode;
import dev.rohrjaspi.circelChallange.CircelChallange;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;

public class BuildCommand {

    public static LiteralCommandNode<CommandSourceStack> create() {
        return Commands.literal("build")
                .requires(ctx -> ctx.getSender().hasPermission("circleChallange.build"))
                .then(Commands.argument("mode", StringArgumentType.word())
                        .suggests((c, b) -> {
                            b.suggest("on");
                            b.suggest("off");
                            return b.buildFuture();
                        })
                        .executes(ctx -> {
                            String mode = StringArgumentType.getString(ctx, "mode").toLowerCase();
                            boolean enable = mode.equals("on");


                            CircelChallange.setBuildEnabled(enable);
                            Component message = Component.text("Der Bau-Modus ist nun " + (enable ? "§aAN" : "§cAUS") + ".");
                            Bukkit.broadcast(message);

                            return 1;
                        })
                )
                .build();
    }
}

