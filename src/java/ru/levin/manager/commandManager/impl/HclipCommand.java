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
 *  net.minecraft.class_243
 *  net.minecraft.class_2596
 *  net.minecraft.class_2828
 *  net.minecraft.class_2828$class_2829
 *  net.minecraft.class_310
 *  net.minecraft.class_634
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
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2828;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_746;
import ru.levin.manager.ClientManager;
import ru.levin.manager.commandManager.Command;

public class HclipCommand
extends Command {
    public HclipCommand() {
        super("hclip");
    }

    @Override
    public void execute(LiteralArgumentBuilder<class_2172> builder) {
        builder.then(HclipCommand.arg("offset", DoubleArgumentType.doubleArg()).executes(context -> {
            double offset = DoubleArgumentType.getDouble((CommandContext)context, (String)"offset");
            this.teleport(offset);
            return 1;
        }));
    }

    private void teleport(double offset) {
        int i;
        if (offset == 0.0) {
            ClientManager.message(String.valueOf((Object)class_124.field_1061) + "\u0421\u043c\u0435\u0449\u0435\u043d\u0438\u0435 \u043d\u0435 \u043c\u043e\u0436\u0435\u0442 \u0431\u044b\u0442\u044c 0!");
            return;
        }
        class_243 look = HclipCommand.mc.field_1724.method_5828(1.0f).method_1029();
        double x = HclipCommand.mc.field_1724.method_23317() + look.field_1352 * offset;
        double z = HclipCommand.mc.field_1724.method_23321() + look.field_1350 * offset;
        double y = HclipCommand.mc.field_1724.method_23318();
        for (i = 0; i < 19; ++i) {
            HclipCommand.mc.field_1724.field_3944.method_52787((class_2596)new class_2828.class_2829(HclipCommand.mc.field_1724.method_23317(), y, HclipCommand.mc.field_1724.method_23321(), false, true));
        }
        for (i = 0; i < 19; ++i) {
            HclipCommand.mc.field_1724.field_3944.method_52787((class_2596)new class_2828.class_2829(x, y, z, false, true));
        }
        HclipCommand.mc.field_1724.method_5814(x, y, z);
        ClientManager.message(String.valueOf((Object)class_124.field_1060) + "\u0412\u044b \u0442\u0435\u043b\u0435\u043f\u043e\u0440\u0442\u0438\u0440\u043e\u0432\u0430\u043b\u0438\u0441\u044c \u043d\u0430 " + String.valueOf((Object)class_124.field_1061) + offset + String.valueOf((Object)class_124.field_1068) + " \u0431\u043b\u043e\u043a\u043e\u0432 \u0432\u043f\u0435\u0440\u0451\u0434.");
    }
}

