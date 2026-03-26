/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.Command
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.ArgumentBuilder
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  java.lang.CharSequence
 *  java.lang.String
 *  java.util.Set
 *  net.minecraft.class_2172
 */
package ru.levin.manager.commandManager.impl;

import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.Set;
import net.minecraft.class_2172;
import ru.levin.manager.Manager;
import ru.levin.manager.commandManager.Command;
import ru.levin.manager.ircManager.IrcManager;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.misc.IRC;

public class IrcCommand
extends Command {
    public IrcCommand() {
        super("irc");
    }

    @Override
    public void execute(LiteralArgumentBuilder<class_2172> builder) {
        RequiredArgumentBuilder ignoreArg = (RequiredArgumentBuilder)RequiredArgumentBuilder.argument((String)"nick", (ArgumentType)StringArgumentType.word()).executes(context -> {
            String nick = StringArgumentType.getString((CommandContext)context, (String)"nick");
            Manager.IRC_MANAGER.ignoreNick(nick);
            Manager.IRC_MANAGER.messageClient(nick + " \u0434\u043e\u0431\u0430\u0432\u043b\u0435\u043d \u0432 \u0438\u0433\u043d\u043e\u0440");
            return 1;
        });
        builder.then(IrcCommand.literal("ignore").then((ArgumentBuilder)ignoreArg));
        RequiredArgumentBuilder unignoreArg = (RequiredArgumentBuilder)RequiredArgumentBuilder.argument((String)"nick", (ArgumentType)StringArgumentType.word()).executes(context -> {
            String nick = StringArgumentType.getString((CommandContext)context, (String)"nick");
            Manager.IRC_MANAGER.unignoreNick(nick);
            Manager.IRC_MANAGER.messageClient(nick + " \u0443\u0434\u0430\u043b\u0451\u043d \u0438\u0437 \u0438\u0433\u043d\u043e\u0440\u0430");
            return 1;
        });
        builder.then(IrcCommand.literal("unignore").then((ArgumentBuilder)unignoreArg));
        builder.then(IrcCommand.literal("ignorelist").executes(context -> {
            if (Manager.IRC_MANAGER.getIgnoredNicks().isEmpty()) {
                Manager.IRC_MANAGER.messageClient("\u0421\u043f\u0438\u0441\u043e\u043a \u0438\u0433\u043d\u043e\u0440\u0430 \u043f\u0443\u0441\u0442");
            } else {
                Manager.IRC_MANAGER.messageClient("\u0418\u0433\u043d\u043e\u0440-\u043b\u0438\u0441\u0442: " + String.join((CharSequence)", ", Manager.IRC_MANAGER.getIgnoredNicks()));
            }
            return 1;
        }));
        RequiredArgumentBuilder msgArg = (RequiredArgumentBuilder)RequiredArgumentBuilder.argument((String)"message", (ArgumentType)StringArgumentType.greedyString()).executes(context -> {
            String message = StringArgumentType.getString((CommandContext)context, (String)"message");
            if (message.matches("(https?://|www\\.)\\S+")) {
                Manager.IRC_MANAGER.messageClient("\u0412\u0430\u0448\u0435 \u0441\u043e\u043e\u0431\u0449\u0435\u043d\u0438\u0435 \u0441\u043e\u0434\u0435\u0440\u0436\u0438\u0442 \u0441\u0441\u044b\u043b\u043a\u0443.");
                return 1;
            }
            if (Manager.FUNCTION_MANAGER.irc.state) {
                Manager.IRC_MANAGER.messageHost(message);
            } else {
                Manager.IRC_MANAGER.messageClient("\u041f\u043e\u0436\u0430\u043b\u0443\u0439\u0441\u0442\u0430 \u0432\u043a\u043b\u044e\u0447\u0438\u0442\u0435 \u043c\u043e\u0434\u0443\u043b\u044c IRC");
            }
            return 1;
        });
        builder.then((ArgumentBuilder)msgArg);
    }
}

