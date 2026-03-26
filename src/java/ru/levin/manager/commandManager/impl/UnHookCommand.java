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
 *  com.mojang.brigadier.suggestion.Suggestions
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 *  java.io.File
 *  java.io.FileFilter
 *  java.io.FileWriter
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.concurrent.CompletableFuture
 *  net.minecraft.class_124
 *  net.minecraft.class_2172
 *  net.minecraft.class_310
 */
package ru.levin.manager.commandManager.impl;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.io.File;
import java.io.FileFilter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.concurrent.CompletableFuture;
import net.minecraft.class_124;
import net.minecraft.class_2172;
import net.minecraft.class_310;
import ru.levin.manager.ClientManager;
import ru.levin.manager.commandManager.Command;

public class UnHookCommand
extends Command {
    public static final File CUSTOM_PATH_FILE = new File(UnHookCommand.mc.field_1697, "files\\modules\\UnHook.ew");

    public UnHookCommand() {
        super("unhook");
    }

    @Override
    public void execute(LiteralArgumentBuilder<class_2172> builder) {
        builder.then(UnHookCommand.literal("path").then(UnHookCommand.arg("folder", StringArgumentType.greedyString()).suggests((arg_0, arg_1) -> this.suggestFolders(arg_0, arg_1)).executes(context -> {
            String path = StringArgumentType.getString((CommandContext)context, (String)"folder");
            this.savePath(path);
            return 1;
        })));
    }

    private CompletableFuture<Suggestions> suggestFolders(CommandContext<class_2172> context, SuggestionsBuilder builder) {
        File[] files;
        String input = builder.getRemaining();
        File base = new File(input.isEmpty() ? "." : input).getParentFile();
        if (base != null && base.exists() && base.isDirectory() && (files = base.listFiles(File::isDirectory)) != null) {
            for (File f : files) {
                builder.suggest(f.getAbsolutePath());
            }
        }
        return builder.buildFuture();
    }

    private void savePath(String path) {
        try {
            if (!CUSTOM_PATH_FILE.exists()) {
                CUSTOM_PATH_FILE.getParentFile().mkdirs();
                CUSTOM_PATH_FILE.createNewFile();
            }
            FileWriter writer = new FileWriter(CUSTOM_PATH_FILE, false);
            try {
                writer.write(path.trim());
                ClientManager.message(String.valueOf((Object)class_124.field_1060) + "\u041f\u0443\u0442\u044c \u0441\u043e\u0445\u0440\u0430\u043d\u0451\u043d: " + String.valueOf((Object)class_124.field_1068) + path);
            }
            catch (Throwable throwable) {
                try {
                    writer.close();
                }
                catch (Throwable throwable2) {
                    throwable.addSuppressed(throwable2);
                }
                throw throwable;
            }
            writer.close();
        }
        catch (IOException e) {
            ClientManager.message(String.valueOf((Object)class_124.field_1061) + "\u041e\u0448\u0438\u0431\u043a\u0430 \u043f\u0440\u0438 \u0441\u043e\u0445\u0440\u0430\u043d\u0435\u043d\u0438\u0438 \u043f\u0443\u0442\u0438: " + e.getMessage());
        }
    }
}

