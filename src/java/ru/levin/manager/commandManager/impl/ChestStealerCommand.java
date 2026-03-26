/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.Command
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.ArgumentBuilder
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.suggestion.SuggestionProvider
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Set
 *  java.util.concurrent.CompletableFuture
 *  net.minecraft.class_124
 *  net.minecraft.class_1792
 *  net.minecraft.class_2172
 *  net.minecraft.class_2960
 *  net.minecraft.class_7922
 *  net.minecraft.class_7923
 */
package ru.levin.manager.commandManager.impl;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import net.minecraft.class_124;
import net.minecraft.class_1792;
import net.minecraft.class_2172;
import net.minecraft.class_2960;
import net.minecraft.class_7922;
import net.minecraft.class_7923;
import ru.levin.manager.ClientManager;
import ru.levin.manager.Manager;
import ru.levin.manager.commandManager.Command;
import ru.levin.manager.modulesManager.ChestStealerManager;

public class ChestStealerCommand
extends Command {
    public ChestStealerCommand() {
        super("cheststealer");
    }

    @Override
    public void execute(LiteralArgumentBuilder<class_2172> root) {
        root.then(ChestStealerCommand.literal("add").then(ChestStealerCommand.arg("item", StringArgumentType.word()).suggests((ctx, builder) -> {
            for (class_1792 item : class_7923.field_41178) {
                String id = class_7923.field_41178.method_10221((Object)item).toString();
                builder.suggest(id.replace((CharSequence)"minecraft:", (CharSequence)""));
            }
            return builder.buildFuture();
        }).executes(ctx -> {
            String itemName;
            String input = StringArgumentType.getString((CommandContext)ctx, (String)"item");
            String string = itemName = input.contains((CharSequence)":") ? input : "minecraft:" + input;
            if (Manager.CHESTSTEALER_MANAGER.addItem(itemName)) {
                ClientManager.message(String.valueOf((Object)class_124.field_1060) + "\u0414\u043e\u0431\u0430\u0432\u043b\u0435\u043d \u043f\u0440\u0435\u0434\u043c\u0435\u0442 " + itemName + " \u0432 \u0441\u043f\u0438\u0441\u043e\u043a ChestStealer");
            } else {
                ClientManager.message(String.valueOf((Object)class_124.field_1061) + "\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0434\u043e\u0431\u0430\u0432\u0438\u0442\u044c \u043f\u0440\u0435\u0434\u043c\u0435\u0442: " + itemName);
            }
            return 1;
        })));
        root.then(ChestStealerCommand.literal("remove").then(ChestStealerCommand.arg("item", StringArgumentType.word()).suggests((ctx, builder) -> {
            for (class_1792 item : Manager.CHESTSTEALER_MANAGER.getWhitelist()) {
                String id = class_7923.field_41178.method_10221((Object)item).toString();
                builder.suggest(id.replace((CharSequence)"minecraft:", (CharSequence)""));
            }
            return builder.buildFuture();
        }).executes(ctx -> {
            String itemName;
            String input = StringArgumentType.getString((CommandContext)ctx, (String)"item");
            String string = itemName = input.contains((CharSequence)":") ? input : "minecraft:" + input;
            if (Manager.CHESTSTEALER_MANAGER.removeItem(itemName)) {
                ClientManager.message(String.valueOf((Object)class_124.field_1060) + "\u0423\u0434\u0430\u043b\u0451\u043d \u043f\u0440\u0435\u0434\u043c\u0435\u0442 " + itemName + " \u0438\u0437 \u0441\u043f\u0438\u0441\u043a\u0430 ChestStealer");
            } else {
                ClientManager.message(String.valueOf((Object)class_124.field_1061) + "\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0443\u0434\u0430\u043b\u0438\u0442\u044c \u043f\u0440\u0435\u0434\u043c\u0435\u0442: " + itemName);
            }
            return 1;
        })));
        root.then(ChestStealerCommand.literal("list").executes(ctx -> {
            if (Manager.CHESTSTEALER_MANAGER.getWhitelist().isEmpty()) {
                ClientManager.message(String.valueOf((Object)class_124.field_1061) + "\u0414\u043e\u0431\u0430\u0432\u043b\u0435\u043d\u043d\u044b\u0445 \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u043e\u0432 \u043d\u0435\u0442!");
            } else {
                ClientManager.message(String.valueOf((Object)class_124.field_1060) + "\u0421\u043f\u0438\u0441\u043e\u043a whitelisted \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u043e\u0432:");
                for (class_1792 item : Manager.CHESTSTEALER_MANAGER.getWhitelist()) {
                    ClientManager.message(String.valueOf((Object)class_124.field_1080) + "- " + String.valueOf((Object)class_124.field_1068) + class_7923.field_41178.method_10221((Object)item).toString());
                }
            }
            return 1;
        }));
    }
}

