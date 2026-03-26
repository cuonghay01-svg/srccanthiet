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
 *  java.awt.Color
 *  java.lang.CharSequence
 *  java.lang.Iterable
 *  java.lang.NumberFormatException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.CompletableFuture
 *  java.util.function.Function
 *  java.util.stream.Stream
 *  net.minecraft.class_124
 *  net.minecraft.class_2172
 *  net.minecraft.class_2248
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
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.awt.Color;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.stream.Stream;
import net.minecraft.class_124;
import net.minecraft.class_2172;
import net.minecraft.class_2248;
import net.minecraft.class_2960;
import net.minecraft.class_7922;
import net.minecraft.class_7923;
import ru.levin.manager.ClientManager;
import ru.levin.manager.Manager;
import ru.levin.manager.commandManager.Command;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.render.BlockESP;

public class BlockESPCommand
extends Command {
    private static final Map<String, Color> COLOR_NAMES = Map.ofEntries((Map.Entry[])new Map.Entry[]{Map.entry((Object)"white", (Object)Color.WHITE), Map.entry((Object)"black", (Object)Color.BLACK), Map.entry((Object)"red", (Object)Color.RED), Map.entry((Object)"green", (Object)Color.GREEN), Map.entry((Object)"blue", (Object)Color.BLUE), Map.entry((Object)"yellow", (Object)Color.YELLOW), Map.entry((Object)"cyan", (Object)Color.CYAN), Map.entry((Object)"magenta", (Object)Color.MAGENTA), Map.entry((Object)"gray", (Object)Color.GRAY), Map.entry((Object)"darkgray", (Object)Color.DARK_GRAY), Map.entry((Object)"lightgray", (Object)Color.LIGHT_GRAY), Map.entry((Object)"orange", (Object)Color.ORANGE), Map.entry((Object)"pink", (Object)Color.PINK), Map.entry((Object)"\u0431\u0435\u043b\u044b\u0439", (Object)Color.WHITE), Map.entry((Object)"\u0447\u0451\u0440\u043d\u044b\u0439", (Object)Color.BLACK), Map.entry((Object)"\u0447\u0435\u0440\u043d\u044b\u0439", (Object)Color.BLACK), Map.entry((Object)"\u043a\u0440\u0430\u0441\u043d\u044b\u0439", (Object)Color.RED), Map.entry((Object)"\u0437\u0435\u043b\u0451\u043d\u044b\u0439", (Object)Color.GREEN), Map.entry((Object)"\u0437\u0435\u043b\u0435\u043d\u044b\u0439", (Object)Color.GREEN), Map.entry((Object)"\u0441\u0438\u043d\u0438\u0439", (Object)Color.BLUE), Map.entry((Object)"\u0436\u0451\u043b\u0442\u044b\u0439", (Object)Color.YELLOW), Map.entry((Object)"\u0436\u0435\u043b\u0442\u044b\u0439", (Object)Color.YELLOW), Map.entry((Object)"\u0433\u043e\u043b\u0443\u0431\u043e\u0439", (Object)Color.CYAN), Map.entry((Object)"\u043f\u0443\u0440\u043f\u0443\u0440\u043d\u044b\u0439", (Object)Color.MAGENTA), Map.entry((Object)"\u0441\u0435\u0440\u044b\u0439", (Object)Color.GRAY), Map.entry((Object)"\u0442\u0451\u043c\u043d\u043e-\u0441\u0435\u0440\u044b\u0439", (Object)Color.DARK_GRAY), Map.entry((Object)"\u0442\u0435\u043c\u043d\u043e-\u0441\u0435\u0440\u044b\u0439", (Object)Color.DARK_GRAY), Map.entry((Object)"\u0441\u0432\u0435\u0442\u043b\u043e-\u0441\u0435\u0440\u044b\u0439", (Object)Color.LIGHT_GRAY), Map.entry((Object)"\u043e\u0440\u0430\u043d\u0436\u0435\u0432\u044b\u0439", (Object)Color.ORANGE), Map.entry((Object)"\u0440\u043e\u0437\u043e\u0432\u044b\u0439", (Object)Color.PINK)});

    public BlockESPCommand() {
        super("blockesp");
    }

    @Override
    public void execute(LiteralArgumentBuilder<class_2172> root) {
        root.then(BlockESPCommand.literal("add").then(BlockESPCommand.arg("block", StringArgumentType.word()).suggests((arg_0, arg_1) -> this.suggestBlocks(arg_0, arg_1)).then(BlockESPCommand.arg("color", StringArgumentType.word()).suggests((arg_0, arg_1) -> this.suggestColors(arg_0, arg_1)).executes(ctx -> this.addBlock((CommandContext<class_2172>)ctx)))));
        root.then(BlockESPCommand.literal("remove").then(BlockESPCommand.arg("block", StringArgumentType.word()).suggests((arg_0, arg_1) -> this.suggestBlocks(arg_0, arg_1)).executes(ctx -> this.removeBlock((CommandContext<class_2172>)ctx))));
    }

    private int addBlock(CommandContext<class_2172> ctx) {
        Color color;
        String blockName = StringArgumentType.getString(ctx, (String)"block");
        String colorStr = StringArgumentType.getString(ctx, (String)"color").toLowerCase();
        if (!blockName.contains((CharSequence)":")) {
            blockName = "minecraft:" + blockName;
        }
        if ((color = (Color)COLOR_NAMES.get((Object)colorStr)) == null) {
            try {
                if (!colorStr.startsWith("#")) {
                    colorStr = "#" + colorStr;
                }
                color = Color.decode((String)colorStr);
            }
            catch (NumberFormatException ex) {
                ClientManager.message(String.valueOf((Object)class_124.field_1061) + "\u041d\u0435\u0432\u0435\u0440\u043d\u044b\u0439 \u0446\u0432\u0435\u0442. \u0418\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0439 \u043d\u0430\u0437\u0432\u0430\u043d\u0438\u0435 \u0446\u0432\u0435\u0442\u0430 \u0438\u043b\u0438 HEX (\u043d\u0430\u043f\u0440\u0438\u043c\u0435\u0440, ff00ff)");
                return 1;
            }
        }
        color = new Color(color.getRed(), color.getGreen(), color.getBlue(), 150);
        Manager.FUNCTION_MANAGER.blockESP.addCustomBlock(blockName, color);
        ClientManager.message(String.valueOf((Object)class_124.field_1060) + "\u0414\u043e\u0431\u0430\u0432\u043b\u0435\u043d \u0431\u043b\u043e\u043a " + blockName + " \u0441 \u0446\u0432\u0435\u0442\u043e\u043c " + colorStr);
        return 1;
    }

    private int removeBlock(CommandContext<class_2172> ctx) {
        String blockName = StringArgumentType.getString(ctx, (String)"block");
        if (!blockName.contains((CharSequence)":")) {
            blockName = "minecraft:" + blockName;
        }
        Manager.FUNCTION_MANAGER.blockESP.removeCustomBlock(blockName);
        ClientManager.message(String.valueOf((Object)class_124.field_1060) + "\u0423\u0434\u0430\u043b\u0451\u043d \u0431\u043b\u043e\u043a " + blockName + " \u0438\u0437 \u043f\u043e\u0434\u0441\u0432\u0435\u0442\u043a\u0438");
        return 1;
    }

    private CompletableFuture<Suggestions> suggestColors(CommandContext<class_2172> ctx, SuggestionsBuilder builder) {
        return class_2172.method_9265((Iterable)COLOR_NAMES.keySet(), (SuggestionsBuilder)builder);
    }

    private CompletableFuture<Suggestions> suggestBlocks(CommandContext<class_2172> ctx, SuggestionsBuilder builder) {
        return class_2172.method_9265((Iterable)class_7923.field_41175.method_10220().map(b -> class_7923.field_41175.method_10221(b).method_12832()).toList(), (SuggestionsBuilder)builder);
    }
}

