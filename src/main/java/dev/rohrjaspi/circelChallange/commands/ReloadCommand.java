package dev.rohrjaspi.circelChallange.commands;

import com.mojang.brigadier.tree.LiteralCommandNode;
import dev.rohrjaspi.circelChallange.CircelChallange;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;

public class ReloadCommand {

    public static LiteralCommandNode<CommandSourceStack> create() {
        return Commands.literal("reload")
                .requires(ctx -> ctx.getSender().hasPermission("circleChallange.reload"))
                .executes(ctx -> {
                    var manager = CircelChallange.getCircleManager();

                    if (manager == null) {
                        ctx.getSource().getSender().sendPlainMessage("§cCircleManager ist noch nicht initialisiert.");
                        return 0;
                    }

                    boolean success = manager.loadFromFile();

                    String msg = success
                            ? "§aKreis erfolgreich neu geladen."
                            : "§cKreis konnte nicht geladen werden (Datei fehlt oder ungültig).";

                    ctx.getSource().getSender().sendPlainMessage(msg);
                    return success ? 1 : 0;
                })
                .build();
    }
}


