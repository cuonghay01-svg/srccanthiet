/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.Command
 *  com.mojang.brigadier.arguments.DoubleArgumentType
 *  com.mojang.brigadier.builder.ArgumentBuilder
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  java.lang.Object
 *  java.lang.String
 *  net.minecraft.class_124
 *  net.minecraft.class_2172
 *  net.minecraft.class_2338
 *  net.minecraft.class_2596
 *  net.minecraft.class_2828
 *  net.minecraft.class_2828$class_2829
 *  net.minecraft.class_310
 *  net.minecraft.class_634
 *  net.minecraft.class_638
 *  net.minecraft.class_746
 */
package ru.levin.manager.commandManager.impl;

import com.mojang.brigadier.arguments.DoubleArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.class_124;
import net.minecraft.class_2172;
import net.minecraft.class_2338;
import net.minecraft.class_2596;
import net.minecraft.class_2828;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_746;
import ru.levin.manager.ClientManager;
import ru.levin.manager.commandManager.Command;

public class VclipCommand
extends Command {
    public VclipCommand() {
        super("vclip");
    }

    @Override
    public void execute(LiteralArgumentBuilder<class_2172> builder) {
        builder.then(VclipCommand.literal("up").executes(context -> {
            double offset = this.findFreeSpace(true);
            this.teleport(offset);
            return 1;
        }));
        builder.then(VclipCommand.literal("down").executes(context -> {
            double offset = this.findFreeSpace(false);
            this.teleport(offset);
            return 1;
        }));
        builder.then(VclipCommand.arg("offset", DoubleArgumentType.doubleArg()).executes(context -> {
            double offset = DoubleArgumentType.getDouble((CommandContext)context, (String)"offset");
            this.teleport(offset);
            return 1;
        }));
    }

    private void teleport(double offset) {
        int i;
        if (offset == 0.0) {
            ClientManager.message(String.valueOf((Object)class_124.field_1061) + "\u0421\u0432\u043e\u0431\u043e\u0434\u043d\u043e\u0435 \u043c\u0435\u0441\u0442\u043e \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d\u043e!");
            return;
        }
        double startY = VclipCommand.mc.field_1724.method_23318();
        double endY = startY + offset;
        for (i = 0; i < 19; ++i) {
            VclipCommand.mc.field_1724.field_3944.method_52787((class_2596)new class_2828.class_2829(VclipCommand.mc.field_1724.method_23317(), startY, VclipCommand.mc.field_1724.method_23321(), false, true));
        }
        for (i = 0; i < 19; ++i) {
            VclipCommand.mc.field_1724.field_3944.method_52787((class_2596)new class_2828.class_2829(VclipCommand.mc.field_1724.method_23317(), endY, VclipCommand.mc.field_1724.method_23321(), false, true));
        }
        VclipCommand.mc.field_1724.method_5814(VclipCommand.mc.field_1724.method_23317(), endY, VclipCommand.mc.field_1724.method_23321());
        ClientManager.message(String.valueOf((Object)class_124.field_1060) + "\u0412\u044b \u0442\u0435\u043b\u0435\u043f\u043e\u0440\u0442\u0438\u0440\u043e\u0432\u0430\u043b\u0438\u0441\u044c \u043d\u0430 " + (offset > 0.0 ? "\u0432\u0432\u0435\u0440\u0445" : "\u0432\u043d\u0438\u0437") + " (" + (int)offset + " \u0431\u043b\u043e\u043a\u043e\u0432).");
    }

    private double findFreeSpace(boolean up) {
        class_2338 start = VclipCommand.mc.field_1724.method_24515();
        int step = up ? 1 : -1;
        for (int i = 1; i < 256; ++i) {
            class_2338 checkPos = start.method_10069(0, i * step, 0);
            class_2338 checkPosAbove = checkPos.method_10084();
            if (!VclipCommand.mc.field_1687.method_22347(checkPos) || !VclipCommand.mc.field_1687.method_22347(checkPosAbove)) continue;
            return i * step;
        }
        return 0.0;
    }
}

