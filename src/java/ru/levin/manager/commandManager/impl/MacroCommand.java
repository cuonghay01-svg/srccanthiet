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
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 *  java.util.concurrent.CompletableFuture
 *  java.util.function.Consumer
 *  net.minecraft.class_124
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
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import net.minecraft.class_124;
import net.minecraft.class_2172;
import ru.levin.manager.ClientManager;
import ru.levin.manager.Manager;
import ru.levin.manager.commandManager.Command;
import ru.levin.manager.macroManager.Macro;
import ru.levin.manager.macroManager.MacroManager;
import ru.levin.util.KeyMappings;

public class MacroCommand
extends Command {
    public MacroCommand() {
        super("macro");
    }

    @Override
    public void execute(LiteralArgumentBuilder<class_2172> builder) {
        SuggestionProvider keySuggestions = (context, builder1) -> {
            for (String key : KeyMappings.getAllKeys()) {
                builder1.suggest(key);
            }
            return builder1.buildFuture();
        };
        SuggestionProvider macroSuggestions = (context, builder1) -> {
            for (Macro macro : Manager.MACROS_MANAGER.getMacros()) {
                String keyName = KeyMappings.keyMappings(macro.getKey());
                if (keyName == null) continue;
                builder1.suggest(keyName);
            }
            return builder1.buildFuture();
        };
        RequiredArgumentBuilder addKeyArg = MacroCommand.arg("key", StringArgumentType.word()).suggests(keySuggestions);
        RequiredArgumentBuilder addMessageArg = (RequiredArgumentBuilder)MacroCommand.arg("message", StringArgumentType.greedyString()).executes(ctx -> {
            String keyName = StringArgumentType.getString((CommandContext)ctx, (String)"key").toUpperCase();
            Integer key = KeyMappings.keyCode(keyName);
            if (key == null) {
                ClientManager.message(String.valueOf((Object)class_124.field_1061) + "\u041d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d\u0430 \u043a\u043d\u043e\u043f\u043a\u0430 " + keyName);
                return 1;
            }
            String message = StringArgumentType.getString((CommandContext)ctx, (String)"message");
            Manager.MACROS_MANAGER.addMacros(new Macro(message, key));
            ClientManager.message(String.valueOf((Object)class_124.field_1060) + "\u0414\u043e\u0431\u0430\u0432\u043b\u0435\u043d \u043c\u0430\u043a\u0440\u043e\u0441 \u0434\u043b\u044f \u043a\u043d\u043e\u043f\u043a\u0438 " + String.valueOf((Object)class_124.field_1061) + keyName + String.valueOf((Object)class_124.field_1068) + " \u0441 \u043a\u043e\u043c\u0430\u043d\u0434\u043e\u0439 " + String.valueOf((Object)class_124.field_1061) + message);
            return 1;
        });
        addKeyArg.then((ArgumentBuilder)addMessageArg);
        builder.then(MacroCommand.literal("add").then((ArgumentBuilder)addKeyArg));
        RequiredArgumentBuilder removeKeyArg = (RequiredArgumentBuilder)MacroCommand.arg("key", StringArgumentType.word()).suggests(macroSuggestions).executes(ctx -> {
            String keyName = StringArgumentType.getString((CommandContext)ctx, (String)"key").toUpperCase();
            Integer key = KeyMappings.keyCode(keyName);
            if (key == null) {
                ClientManager.message(String.valueOf((Object)class_124.field_1061) + "\u041d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d\u0430 \u043a\u043d\u043e\u043f\u043a\u0430 " + keyName);
                return 1;
            }
            Macro macro = Manager.MACROS_MANAGER.getMacroByKey(key);
            if (macro == null) {
                ClientManager.message(String.valueOf((Object)class_124.field_1061) + "\u041d\u0430 \u043a\u043d\u043e\u043f\u043a\u0435 " + keyName + " \u043d\u0435\u0442 \u043c\u0430\u043a\u0440\u043e\u0441\u0430.");
                return 1;
            }
            Manager.MACROS_MANAGER.deleteMacro(key);
            ClientManager.message(String.valueOf((Object)class_124.field_1060) + "\u041c\u0430\u043a\u0440\u043e\u0441 \u0443\u0434\u0430\u043b\u0435\u043d \u0441 \u043a\u043d\u043e\u043f\u043a\u0438 " + String.valueOf((Object)class_124.field_1061) + keyName);
            return 1;
        });
        builder.then(MacroCommand.literal("remove").then((ArgumentBuilder)removeKeyArg));
        builder.then(MacroCommand.literal("list").executes(ctx -> {
            if (Manager.MACROS_MANAGER.getMacros().isEmpty()) {
                ClientManager.message("\u0421\u043f\u0438\u0441\u043e\u043a \u043c\u0430\u043a\u0440\u043e\u0441\u043e\u0432 \u043f\u0443\u0441\u0442");
            } else {
                ClientManager.message(String.valueOf((Object)class_124.field_1060) + "\u0421\u043f\u0438\u0441\u043e\u043a \u043c\u0430\u043a\u0440\u043e\u0441\u043e\u0432:");
                Manager.MACROS_MANAGER.getMacros().forEach(macro -> {
                    String keyName = KeyMappings.keyMappings(macro.getKey());
                    ClientManager.message(String.valueOf((Object)class_124.field_1068) + "\u041a\u043e\u043c\u0430\u043d\u0434\u0430: " + String.valueOf((Object)class_124.field_1061) + macro.getMessage() + String.valueOf((Object)class_124.field_1068) + ", \u041a\u043d\u043e\u043f\u043a\u0430: " + String.valueOf((Object)class_124.field_1061) + keyName);
                });
            }
            return 1;
        }));
        builder.then(MacroCommand.literal("clear").executes(ctx -> {
            if (Manager.MACROS_MANAGER.getMacros().isEmpty()) {
                ClientManager.message(String.valueOf((Object)class_124.field_1061) + "\u0421\u043f\u0438\u0441\u043e\u043a \u043c\u0430\u043a\u0440\u043e\u0441\u043e\u0432 \u043f\u0443\u0441\u0442");
            } else {
                Manager.MACROS_MANAGER.getMacros().clear();
                Manager.MACROS_MANAGER.updateFile();
                ClientManager.message(String.valueOf((Object)class_124.field_1060) + "\u0421\u043f\u0438\u0441\u043e\u043a \u043c\u0430\u043a\u0440\u043e\u0441\u043e\u0432 \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u043e\u0447\u0438\u0449\u0435\u043d");
            }
            return 1;
        }));
    }
}

