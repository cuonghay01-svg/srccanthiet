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
 *  net.minecraft.class_124
 *  net.minecraft.class_2172
 */
package ru.levin.manager.commandManager.impl;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.class_124;
import net.minecraft.class_2172;
import ru.levin.manager.ClientManager;
import ru.levin.manager.Manager;
import ru.levin.manager.commandManager.Command;
import ru.levin.manager.dragManager.DragManager;

public class DragCommand
extends Command {
    public DragCommand() {
        super("drag");
    }

    @Override
    public void execute(LiteralArgumentBuilder<class_2172> root) {
        root.then(DragCommand.literal("reset").executes(ctx -> {
            Manager.DRAG_MANAGER.reset();
            ClientManager.message(String.valueOf((Object)class_124.field_1060) + "\u041f\u043e\u0437\u0438\u0446\u0438\u0438 \u044d\u043b\u0435\u043c\u0435\u043d\u0442\u043e\u0432 \u043d\u0430 \u044d\u043a\u0440\u0430\u043d\u0435 \u0431\u044b\u043b\u0438 \u0441\u0431\u0440\u043e\u0448\u0435\u043d\u044b");
            return 1;
        }));
        root.then(DragCommand.literal("save").executes(ctx -> {
            Manager.DRAG_MANAGER.save();
            ClientManager.message(String.valueOf((Object)class_124.field_1060) + "\u042d\u043b\u0435\u043c\u0435\u043d\u0442\u044b \u043d\u0430 \u044d\u043a\u0440\u0430\u043d\u0435 \u0431\u044b\u043b\u0438 \u0441\u043e\u0445\u0440\u0430\u043d\u0435\u043d\u044b");
            return 1;
        }));
    }
}

