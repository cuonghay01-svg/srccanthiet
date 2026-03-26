/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.tree.LiteralCommandNode
 *  java.lang.Object
 *  java.lang.String
 *  net.minecraft.class_2172
 *  org.jetbrains.annotations.NotNull
 */
package ru.levin.manager.commandManager;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.tree.LiteralCommandNode;
import net.minecraft.class_2172;
import org.jetbrains.annotations.NotNull;
import ru.levin.manager.IMinecraft;

public abstract class Command
implements IMinecraft {
    private final String command;

    protected Command(String command) {
        this.command = command;
    }

    public void register(CommandDispatcher<class_2172> dispatcher) {
        LiteralArgumentBuilder builder = LiteralArgumentBuilder.literal((String)this.command);
        this.execute((LiteralArgumentBuilder<class_2172>)builder);
        dispatcher.register(builder);
    }

    public abstract void execute(LiteralArgumentBuilder<class_2172> var1);

    @NotNull
    protected static <T> RequiredArgumentBuilder<class_2172, T> arg(String name, ArgumentType<T> type) {
        return RequiredArgumentBuilder.argument((String)name, type);
    }

    @NotNull
    protected static LiteralArgumentBuilder<class_2172> literal(String name) {
        return LiteralArgumentBuilder.literal((String)name);
    }
}

