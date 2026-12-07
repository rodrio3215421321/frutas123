package com.onepiece.fruits.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.onepiece.fruits.ability.FruitType;
import com.onepiece.fruits.util.FruitPlayerData;
import net.minecraft.command.CommandRegistryAccess;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;

/** /fruit set <gomu_gomu|mera_mera|goro_goro|hie_hie|yami_yami>, /fruit mastery <0-100>, /fruit clear */
public class FruitCommands {
    public static void register(CommandDispatcher<ServerCommandSource> dispatcher, CommandRegistryAccess access,
                                CommandManager.RegistrationEnvironment env) {
        dispatcher.register(CommandManager.literal("fruit")
            .requires(src -> src.hasPermissionLevel(2))
            .then(CommandManager.literal("set")
                .then(CommandManager.argument("fruit", StringArgumentType.word()).executes(ctx -> {
                    ServerPlayerEntity p = ctx.getSource().getPlayerOrThrow();
                    String name = StringArgumentType.getString(ctx, "fruit").toUpperCase();
                    try {
                        FruitPlayerData.clearFruitPower(p);
                        FruitPlayerData.setFruitPower(p, FruitType.valueOf(name));
                        ctx.getSource().sendFeedback(() -> Text.literal("Fruit set to " + name), false);
                        return 1;
                    } catch (IllegalArgumentException e) {
                        ctx.getSource().sendError(Text.literal("Unknown fruit. Use gomu_gomu, mera_mera, goro_goro, hie_hie or yami_yami"));
                        return 0;
                    }
                })))
            .then(CommandManager.literal("mastery")
                .then(CommandManager.argument("level", IntegerArgumentType.integer(0, 100)).executes(ctx -> {
                    ServerPlayerEntity p = ctx.getSource().getPlayerOrThrow();
                    int lvl = IntegerArgumentType.getInteger(ctx, "level");
                    FruitPlayerData.get(p).setMasteryLevel(lvl);
                    FruitPlayerData.syncToClient(p);
                    ctx.getSource().sendFeedback(() -> Text.literal("Mastery set to " + lvl), false);
                    return 1;
                })))
            .then(CommandManager.literal("clear").executes(ctx -> {
                ServerPlayerEntity p = ctx.getSource().getPlayerOrThrow();
                FruitPlayerData.clearFruitPower(p);
                FruitPlayerData.syncToClient(p);
                ctx.getSource().sendFeedback(() -> Text.literal("Devil Fruit power removed"), false);
                return 1;
            })));
    }
}
