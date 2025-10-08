package dev.rohrjaspi.circelChallange.commands;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.tree.LiteralCommandNode;
import dev.rohrjaspi.circelChallange.CircleChallange;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;

public class ShrinkCommand {

    public static LiteralCommandNode<CommandSourceStack> create() {
        return Commands.literal("shrink")
                .requires(ctx -> ctx.getSender().hasPermission("circleChallange.shrink"))
                .then(Commands.argument("rings", IntegerArgumentType.integer(1, 20))
                        .executes(ctx -> {
                            int rings = IntegerArgumentType.getInteger(ctx, "rings");

                            CircleChallange.getCircleManager().shrink(rings);

                            ctx.getSource().getSender().sendPlainMessage("§7Kreis um §e" + rings + " §7Ring" + (rings == 1 ? "" : "e") + " verkleinert.");
                            return 1;
                        }))
                .build();
    }
}

