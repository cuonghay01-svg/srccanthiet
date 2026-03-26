/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.Command
 *  com.mojang.brigadier.arguments.IntegerArgumentType
 *  com.mojang.brigadier.builder.ArgumentBuilder
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  java.awt.Color
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  net.minecraft.class_1041
 *  net.minecraft.class_124
 *  net.minecraft.class_2172
 *  net.minecraft.class_2338
 *  net.minecraft.class_310
 *  net.minecraft.class_3532
 *  net.minecraft.class_4587
 *  net.minecraft.class_746
 *  net.minecraft.class_7833
 *  org.joml.Quaternionf
 *  org.joml.Vector2f
 */
package ru.levin.manager.commandManager.impl;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.awt.Color;
import net.minecraft.class_1041;
import net.minecraft.class_124;
import net.minecraft.class_2172;
import net.minecraft.class_2338;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import net.minecraft.class_7833;
import org.joml.Quaternionf;
import org.joml.Vector2f;
import ru.levin.manager.ClientManager;
import ru.levin.manager.commandManager.Command;
import ru.levin.manager.fontManager.FontUtils;
import ru.levin.manager.fontManager.RenderFonts;
import ru.levin.util.render.RenderUtil;

public class GpsCommand
extends Command {
    private static boolean enabled;
    private static class_2338 GPS_POSITION;
    private static float smoothYaw;

    public GpsCommand() {
        super("gps");
    }

    @Override
    public void execute(LiteralArgumentBuilder<class_2172> builder) {
        RequiredArgumentBuilder xArg = GpsCommand.arg("x", IntegerArgumentType.integer());
        RequiredArgumentBuilder zArg = GpsCommand.arg("z", IntegerArgumentType.integer());
        zArg.executes(context -> {
            int x = IntegerArgumentType.getInteger((CommandContext)context, (String)"x");
            int z = IntegerArgumentType.getInteger((CommandContext)context, (String)"z");
            GpsCommand.setGps(x, z);
            return 1;
        });
        xArg.then(zArg);
        builder.then(xArg);
        builder.then(GpsCommand.literal("set").then(GpsCommand.arg("x", IntegerArgumentType.integer()).then(GpsCommand.arg("z", IntegerArgumentType.integer()).executes(context -> {
            int x = IntegerArgumentType.getInteger((CommandContext)context, (String)"x");
            int z = IntegerArgumentType.getInteger((CommandContext)context, (String)"z");
            GpsCommand.setGps(x, z);
            return 1;
        }))));
        builder.then(GpsCommand.literal("off").executes(context -> {
            enabled = false;
            GPS_POSITION = null;
            ClientManager.message(String.valueOf((Object)class_124.field_1080) + "GPS \u0432\u044b\u043a\u043b\u044e\u0447\u0435\u043d!");
            return 1;
        }));
    }

    private static void setGps(int x, int z) {
        GPS_POSITION = new class_2338(x, (int)GpsCommand.mc.field_1724.method_23318(), z);
        enabled = true;
        ClientManager.message(String.valueOf((Object)class_124.field_1080) + "GPS \u043d\u0430 \u043a\u043e\u043e\u0440\u0434\u0438\u043d\u0430\u0442\u044b X: " + x + ", Y: " + GpsCommand.mc.field_1724.method_23318() + ", Z: " + z);
    }

    private static int getDistance(class_2338 pos) {
        double dx = GpsCommand.mc.field_1724.method_23317() - (double)pos.method_10263();
        double dz = GpsCommand.mc.field_1724.method_23321() - (double)pos.method_10260();
        return (int)class_3532.method_15355((float)((float)(dx * dx + dz * dz)));
    }

    private static float getYaw(Vector2f target) {
        double dx = (double)target.x - GpsCommand.mc.field_1724.method_23317();
        double dz = (double)target.y - GpsCommand.mc.field_1724.method_23321();
        return (float)(-(Math.atan2((double)dx, (double)dz) * 57.29577951308232));
    }

    public static void render(class_4587 matrixStack) {
        if (!enabled || GPS_POSITION == null || GpsCommand.mc.field_1724 == null) {
            return;
        }
        float screenWidth = (float)mc.method_22683().method_4486() / 2.0f;
        float screenHeight = (float)mc.method_22683().method_4502() / 2.0f;
        float targetYaw = GpsCommand.getYaw(new Vector2f((float)GPS_POSITION.method_10263(), (float)GPS_POSITION.method_10260())) - GpsCommand.mc.field_1724.method_36454();
        targetYaw = class_3532.method_15393((float)targetYaw);
        float maxStep = 4.0f;
        float delta = class_3532.method_15393((float)(targetYaw - smoothYaw));
        smoothYaw += class_3532.method_15363((float)delta, (float)(-maxStep), (float)maxStep);
        int distance = GpsCommand.getDistance(GPS_POSITION);
        if (distance < 1) {
            FontUtils.durman[15].centeredDraw(matrixStack, "\u0412\u044b \u043d\u0430 \u043c\u0435\u0441\u0442\u0435!", screenWidth, screenHeight - 105.0f, -1);
            return;
        }
        matrixStack.method_22903();
        matrixStack.method_46416(screenWidth, screenHeight - 120.0f, 0.0f);
        matrixStack.method_22907(class_7833.field_40718.rotationDegrees(smoothYaw));
        RenderUtil.drawTexture(matrixStack, "images/triangle2.png", -12.0f, -12.0f, 25.0f, 25.0f, 0.0f, Color.white.getRGB());
        matrixStack.method_22909();
        FontUtils.durman[15].centeredDraw(matrixStack, distance + "m", screenWidth, screenHeight - 105.0f, -1);
    }

    static {
        smoothYaw = 0.0f;
    }
}

