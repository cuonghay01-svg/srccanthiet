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
 *  java.io.File
 *  java.io.IOException
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.Process
 *  java.lang.Runtime
 *  java.lang.String
 *  java.util.List
 *  java.util.concurrent.CompletableFuture
 *  java.util.function.Consumer
 *  java.util.function.Predicate
 *  java.util.stream.Stream
 *  net.minecraft.class_2172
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
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.class_2172;
import ru.levin.manager.ClientManager;
import ru.levin.manager.Manager;
import ru.levin.manager.commandManager.Command;
import ru.levin.manager.configManager.ConfigManager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionManager;

public class ConfigCommand
extends Command {
    public ConfigCommand() {
        super("cfg");
    }

    @Override
    public void execute(LiteralArgumentBuilder<class_2172> root) {
        root.then(ConfigCommand.literal("save").then(ConfigCommand.arg("name", StringArgumentType.word()).suggests((ctx, builder) -> {
            Manager.CONFIG_MANAGER.getAllConfigurations().forEach(s -> builder.suggest(s.replace((CharSequence)".json", (CharSequence)"")));
            return builder.buildFuture();
        }).executes(ctx -> {
            String name = StringArgumentType.getString((CommandContext)ctx, (String)"name").toUpperCase();
            Manager.CONFIG_MANAGER.saveConfiguration(name);
            ClientManager.message("\u041a\u043e\u043d\u0444\u0438\u0433 \u0441 \u0438\u043c\u0435\u043d\u0435\u043c " + name + " \u0441\u043e\u0445\u0440\u0430\u043d\u0451\u043d");
            return 1;
        })));
        root.then(ConfigCommand.literal("load").then(ConfigCommand.arg("name", StringArgumentType.word()).suggests((ctx, builder) -> {
            Manager.CONFIG_MANAGER.getAllConfigurations().forEach(s -> builder.suggest(s.replace((CharSequence)".json", (CharSequence)"")));
            return builder.buildFuture();
        }).executes(ctx -> {
            String name = StringArgumentType.getString((CommandContext)ctx, (String)"name").toUpperCase();
            Manager.CONFIG_MANAGER.loadConfiguration(name, false);
            return 1;
        })));
        root.then(ConfigCommand.literal("remove").then(ConfigCommand.arg("name", StringArgumentType.word()).suggests((ctx, builder) -> {
            Manager.CONFIG_MANAGER.getAllConfigurations().forEach(s -> builder.suggest(s.replace((CharSequence)".json", (CharSequence)"")));
            return builder.buildFuture();
        }).executes(ctx -> {
            String name = StringArgumentType.getString((CommandContext)ctx, (String)"name").toUpperCase();
            Manager.CONFIG_MANAGER.deleteConfig(name);
            ClientManager.message("\u041a\u043e\u043d\u0444\u0438\u0433 " + name + " \u0443\u0434\u0430\u043b\u0451\u043d");
            return 1;
        })));
        root.then(ConfigCommand.literal("list").executes(ctx -> {
            List<String> configs = Manager.CONFIG_MANAGER.getAllConfigurations();
            if (configs.isEmpty()) {
                ClientManager.message("\u0421\u043f\u0438\u0441\u043e\u043a \u043a\u043e\u043d\u0444\u0438\u0433\u043e\u0432 \u043f\u0443\u0441\u0442");
            } else {
                ClientManager.message("\u0421\u043f\u0438\u0441\u043e\u043a \u043a\u043e\u043d\u0444\u0438\u0433\u043e\u0432:");
                configs.forEach(s -> ClientManager.message(s.replace((CharSequence)".json", (CharSequence)"")));
            }
            return 1;
        }));
        root.then(ConfigCommand.literal("reset").executes(ctx -> {
            Manager.FUNCTION_MANAGER.getFunctions().stream().filter(f -> f.state).forEach(f -> f.setState(false));
            ClientManager.message("\u041a\u043e\u043d\u0444\u0438\u0433 \u0441\u0431\u0440\u043e\u0448\u0435\u043d");
            return 1;
        }));
        root.then(ConfigCommand.literal("dir").executes(ctx -> {
            try {
                Runtime.getRuntime().exec("explorer " + Manager.CONFIG_MANAGER.CONFIG_DIR.getAbsolutePath());
            }
            catch (IOException e) {
                ClientManager.message("\u041e\u0448\u0438\u0431\u043a\u0430 \u043f\u0440\u0438 \u043e\u0442\u043a\u0440\u044b\u0442\u0438\u0438 \u043f\u0430\u043f\u043a\u0438: " + e.getMessage());
            }
            return 1;
        }));
        root.then(ConfigCommand.literal("clear").executes(ctx -> {
            List<String> configs = Manager.CONFIG_MANAGER.getAllConfigurations();
            if (configs.isEmpty()) {
                ClientManager.message("\u0421\u043f\u0438\u0441\u043e\u043a \u043a\u043e\u043d\u0444\u0438\u0433\u043e\u0432 \u043f\u0443\u0441\u0442");
                return 1;
            }
            configs.forEach(Manager.CONFIG_MANAGER::deleteConfig);
            ClientManager.message("\u0412\u0441\u0435 \u043a\u043e\u043d\u0444\u0438\u0433\u0438 \u0443\u0434\u0430\u043b\u0435\u043d\u044b");
            return 1;
        }));
    }
}

