/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Math
 *  java.lang.Number
 *  java.lang.Object
 *  net.minecraft.class_1297
 *  net.minecraft.class_1309
 *  net.minecraft.class_1324
 *  net.minecraft.class_1657
 *  net.minecraft.class_243
 *  net.minecraft.class_310
 *  net.minecraft.class_5134
 *  net.minecraft.class_6880
 *  net.minecraft.class_746
 *  org.joml.Vector3d
 */
package ru.levin.util.player;

import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1324;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_5134;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import org.joml.Vector3d;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.Manager;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.combat.TargetStrafe;
import ru.levin.modules.setting.SliderSetting;

public class AuraUtil
implements IMinecraft {
    public static class_243 getVelocityTowards(class_1297 target, double speed, boolean defaultSpeed, boolean predict) {
        double dz;
        if (target == null || AuraUtil.mc.field_1724 == null) {
            return class_243.field_1353;
        }
        double finalSpeed = defaultSpeed ? AuraUtil.mc.field_1724.method_5996(class_5134.field_23719).method_6194() : speed;
        class_243 look = target.method_5720();
        double predictDistance = predict ? (double)Manager.FUNCTION_MANAGER.targetStrafe.predict.get().floatValue() : 0.0;
        double dx = target.method_23317() + look.field_1352 * predictDistance - AuraUtil.mc.field_1724.method_23317();
        double distance = Math.sqrt((double)(dx * dx + (dz = target.method_23321() + look.field_1350 * predictDistance - AuraUtil.mc.field_1724.method_23321()) * dz));
        if (distance == 0.0) {
            return class_243.field_1353;
        }
        double vx = dx / distance * finalSpeed;
        double vz = dz / distance * finalSpeed;
        return new class_243(vx, 0.0, vz);
    }

    public static float getArmor(class_1309 entity) {
        if (entity instanceof class_1657) {
            class_1657 player = (class_1657)entity;
            return player.method_6096();
        }
        return 0.0f;
    }

    public static double getDistance(class_1309 entity) {
        return AuraUtil.getVector(entity).length();
    }

    public static Vector3d getVector(class_1309 target) {
        class_243 basePos = target.method_19538();
        double wHalf = (double)target.method_17681() / 2.0;
        double yMin = basePos.field_1351;
        double yMax = basePos.field_1351 + (double)target.method_17682();
        double playerEyeY = AuraUtil.mc.field_1724.method_23320();
        int steps = 10;
        Vector3d bestVector = null;
        double bestDistance = Double.MAX_VALUE;
        for (int i = 0; i <= steps; ++i) {
            double y = yMin + (yMax - yMin) * ((double)i / (double)steps);
            double xOffset = Math.clamp((double)(AuraUtil.mc.field_1724.method_23317() - basePos.field_1352), (double)(-wHalf), (double)wHalf);
            double zOffset = Math.clamp((double)(AuraUtil.mc.field_1724.method_23321() - basePos.field_1350), (double)(-wHalf), (double)wHalf);
            Vector3d currentVector = new Vector3d(basePos.field_1352 - AuraUtil.mc.field_1724.method_23317() + xOffset, y - playerEyeY, basePos.field_1350 - AuraUtil.mc.field_1724.method_23321() + zOffset);
            double distance = currentVector.length();
            if (!(distance < bestDistance)) continue;
            bestDistance = distance;
            bestVector = currentVector;
        }
        if (bestVector == null) {
            bestVector = new Vector3d(basePos.field_1352 - AuraUtil.mc.field_1724.method_23317(), (yMin + yMax) / 2.0 - playerEyeY, basePos.field_1350 - AuraUtil.mc.field_1724.method_23321());
        }
        return bestVector;
    }
}

