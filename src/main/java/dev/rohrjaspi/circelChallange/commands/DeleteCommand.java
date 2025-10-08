package dev.rohrjaspi.circelChallange.commands;

import com.mojang.brigadier.tree.LiteralCommandNode;
import dev.rohrjaspi.circelChallange.CircleChallange;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;

public class DeleteCommand {

    public static LiteralCommandNode<CommandSourceStack> create() {
        return Commands.literal("delete")
                .requires(ctx -> ctx.getSender().hasPermission("circleChallange.delete"))
                .executes(ctx -> {
                    CircleChallange.getCircleManager().delete();
                    ctx.getSource().getSender().sendPlainMessage("§cPlattform wurde entfernt.");
                    return 1;
                })
                .build();
    }
}

