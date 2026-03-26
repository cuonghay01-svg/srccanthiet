/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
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
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.List
 *  java.util.concurrent.CompletableFuture
 *  java.util.function.Function
 *  java.util.stream.Collector
 *  java.util.stream.Collectors
 *  java.util.stream.Stream
 *  net.minecraft.class_124
 *  net.minecraft.class_2172
 *  net.minecraft.class_310
 *  net.minecraft.class_634
 *  net.minecraft.class_640
 *  net.minecraft.class_746
 */
package ru.levin.manager.commandManager.impl;

import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.class_124;
import net.minecraft.class_2172;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_640;
import net.minecraft.class_746;
import ru.levin.manager.ClientManager;
import ru.levin.manager.Manager;
import ru.levin.manager.commandManager.Command;
import ru.levin.manager.staffManager.StaffManager;

public class StaffCommand
extends Command {
    public StaffCommand() {
        super("staff");
    }

    @Override
    public void execute(LiteralArgumentBuilder<class_2172> root) {
        root.then(StaffCommand.literal("add").then(StaffCommand.arg("name", StringArgumentType.word()).suggests((arg_0, arg_1) -> this.suggestOnlinePlayers(arg_0, arg_1)).executes(ctx -> {
            String name = StringArgumentType.getString((CommandContext)ctx, (String)"name");
            if (Manager.STAFF_MANAGER.getStaffNames().contains((Object)name)) {
                ClientManager.message(String.valueOf((Object)class_124.field_1061) + "\u042d\u0442\u043e\u0442 \u0438\u0433\u0440\u043e\u043a \u0443\u0436\u0435 \u0432 Staff List!");
            } else {
                Manager.STAFF_MANAGER.addStaff(name);
                ClientManager.message(String.valueOf((Object)class_124.field_1060) + "\u041d\u0438\u043a " + String.valueOf((Object)class_124.field_1068) + name + String.valueOf((Object)class_124.field_1060) + " \u0434\u043e\u0431\u0430\u0432\u043b\u0435\u043d \u0432 Staff List");
            }
            return 1;
        })));
        root.then(StaffCommand.literal("remove").then(StaffCommand.arg("name", StringArgumentType.word()).suggests((arg_0, arg_1) -> this.suggestExistingStaff(arg_0, arg_1)).executes(ctx -> {
            String name = StringArgumentType.getString((CommandContext)ctx, (String)"name");
            if (Manager.STAFF_MANAGER.getStaffNames().contains((Object)name)) {
                Manager.STAFF_MANAGER.removeStaff(name);
                ClientManager.message(String.valueOf((Object)class_124.field_1060) + "\u041d\u0438\u043a " + String.valueOf((Object)class_124.field_1068) + name + String.valueOf((Object)class_124.field_1060) + " \u0443\u0434\u0430\u043b\u0435\u043d \u0438\u0437 Staff List");
            } else {
                ClientManager.message(String.valueOf((Object)class_124.field_1061) + "\u042d\u0442\u043e\u0433\u043e \u0438\u0433\u0440\u043e\u043a\u0430 \u043d\u0435\u0442 \u0432 Staff List!");
            }
            return 1;
        })));
        root.then(StaffCommand.literal("clear").executes(ctx -> {
            if (Manager.STAFF_MANAGER.getStaffNames().isEmpty()) {
                ClientManager.message(String.valueOf((Object)class_124.field_1061) + "Staff List \u043f\u0443\u0441\u0442!");
            } else {
                Manager.STAFF_MANAGER.clearStaffs();
                ClientManager.message(String.valueOf((Object)class_124.field_1060) + "Staff List \u043e\u0447\u0438\u0449\u0435\u043d");
            }
            return 1;
        }));
        root.then(StaffCommand.literal("list").executes(ctx -> {
            ClientManager.message(String.valueOf((Object)class_124.field_1080) + "\u0421\u043f\u0438\u0441\u043e\u043a Staff:");
            for (String name : Manager.STAFF_MANAGER.getStaffNames()) {
                ClientManager.message(String.valueOf((Object)class_124.field_1068) + name);
            }
            return 1;
        }));
        root.then(StaffCommand.literal("reload").executes(ctx -> {
            Manager.STAFF_MANAGER.reload();
            ClientManager.message(String.valueOf((Object)class_124.field_1060) + "\u0421\u043f\u0438\u0441\u043e\u043a \u0431\u044b\u043b \u043f\u0435\u0440\u0435\u0437\u0430\u0433\u0440\u0443\u0436\u0435\u043d");
            return 1;
        }));
    }

    private CompletableFuture<Suggestions> suggestExistingStaff(CommandContext<class_2172> context, SuggestionsBuilder builder) {
        List<String> staffNames = Manager.STAFF_MANAGER.getStaffNames();
        return class_2172.method_9265(staffNames, (SuggestionsBuilder)builder);
    }

    private CompletableFuture<Suggestions> suggestOnlinePlayers(CommandContext<class_2172> context, SuggestionsBuilder builder) {
        if (StaffCommand.mc.field_1724.field_3944 == null) {
            return builder.buildFuture();
        }
        List playerNames = (List)StaffCommand.mc.field_1724.field_3944.method_2880().stream().map(p -> p.method_2966().getName()).collect(Collectors.toList());
        return class_2172.method_9265((Iterable)playerNames, (SuggestionsBuilder)builder);
    }
}

