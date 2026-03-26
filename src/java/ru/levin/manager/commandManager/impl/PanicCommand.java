/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.Command
 *  com.mojang.brigadier.builder.ArgumentBuilder
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 *  java.util.function.Consumer
 *  java.util.function.Predicate
 *  java.util.stream.Stream
 *  net.minecraft.class_2172
 */
package ru.levin.manager.commandManager.impl;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.class_2172;
import ru.levin.manager.ClientManager;
import ru.levin.manager.Manager;
import ru.levin.manager.commandManager.Command;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionManager;

public class PanicCommand
extends Command {
    public PanicCommand() {
        super("panic");
    }

    @Override
    public void execute(LiteralArgumentBuilder<class_2172> builder) {
        builder.executes(context -> {
            Manager.FUNCTION_MANAGER.getFunctions().stream().filter(function -> function.state).forEach(function -> function.setState(false));
            ClientManager.message("\u0412\u044b\u043a\u043b\u044e\u0447\u0438\u043b \u0432\u0441\u0435 \u043c\u043e\u0434\u0443\u043b\u0438!");
            return 1;
        });
    }
}

