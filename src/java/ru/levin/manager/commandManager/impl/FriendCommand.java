/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.Command
 *  com.mojang.brigadier.builder.ArgumentBuilder
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 *  java.util.Optional
 *  java.util.function.BinaryOperator
 *  java.util.function.Function
 *  java.util.stream.Stream
 *  net.minecraft.class_2172
 */
package ru.levin.manager.commandManager.impl;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.List;
import java.util.Optional;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Stream;
import net.minecraft.class_2172;
import ru.levin.manager.ClientManager;
import ru.levin.manager.Manager;
import ru.levin.manager.commandManager.Command;
import ru.levin.manager.commandManager.impl.args.FriendArgumentType;
import ru.levin.manager.commandManager.impl.args.PlayerArgumentType;
import ru.levin.manager.friendManager.Friend;
import ru.levin.manager.friendManager.FriendManager;

public class FriendCommand
extends Command {
    public FriendCommand() {
        super("friend");
    }

    @Override
    public void execute(LiteralArgumentBuilder<class_2172> builder) {
        builder.then(FriendCommand.literal("add").then(FriendCommand.arg("player", PlayerArgumentType.create()).executes(context -> {
            String name = (String)context.getArgument("player", String.class);
            if (Manager.FRIEND_MANAGER.isFriend(name)) {
                ClientManager.message("\u0423\u0436\u0435 \u0434\u043e\u0431\u0430\u0432\u043b\u0435\u043d " + name);
                return 1;
            }
            Manager.FRIEND_MANAGER.addFriend(name);
            ClientManager.message(name + " \u0434\u043e\u0431\u0430\u0432\u043b\u0435\u043d \u0432 \u0434\u0440\u0443\u0437\u044c\u044f");
            return 1;
        })));
        builder.then(FriendCommand.literal("remove").then(FriendCommand.arg("player", FriendArgumentType.create()).executes(context -> {
            String name = (String)context.getArgument("player", String.class);
            Manager.FRIEND_MANAGER.removeFriend(name);
            ClientManager.message(name + " \u0443\u0434\u0430\u043b\u0435\u043d \u0438\u0437 \u0434\u0440\u0443\u0437\u0435\u0439");
            return 1;
        })));
        builder.then(FriendCommand.literal("clear").executes(context -> {
            this.clearFriendList();
            return 1;
        }));
        builder.then(FriendCommand.literal("list").executes(context -> {
            if (Manager.FRIEND_MANAGER.getFriends().isEmpty()) {
                ClientManager.message("\u0421\u043f\u0438\u0441\u043e\u043a \u0434\u0440\u0443\u0437\u0435\u0439 \u043f\u0443\u0441\u0442");
            } else {
                String friendsList = (String)Manager.FRIEND_MANAGER.getFriends().stream().map(f -> f.getName()).reduce((a, b) -> a + ", " + b).orElse((Object)"");
                ClientManager.message("\u0414\u0440\u0443\u0437\u044c\u044f: " + friendsList);
            }
            return 1;
        }));
    }

    private void clearFriendList() {
        FriendManager friendManager = Manager.FRIEND_MANAGER;
        if (friendManager.getFriends().isEmpty()) {
            ClientManager.message("\u0421\u043f\u0438\u0441\u043e\u043a \u0434\u0440\u0443\u0437\u0435\u0439 \u043f\u0443\u0441\u0442");
            return;
        }
        friendManager.clearFriends();
        ClientManager.message("\u0421\u043f\u0438\u0441\u043e\u043a \u0434\u0440\u0443\u0437\u0435\u0439 \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u043e\u0447\u0438\u0449\u0435\u043d");
    }
}

