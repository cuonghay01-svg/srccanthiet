/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Double
 *  java.lang.Math
 *  java.lang.Object
 *  java.util.concurrent.ThreadLocalRandom
 *  net.minecraft.class_1297
 *  net.minecraft.class_238
 *  net.minecraft.class_243
 *  net.minecraft.class_310
 *  net.minecraft.class_3532
 *  net.minecraft.class_746
 *  net.minecraft.class_9779
 */
package ru.levin.util.math;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_1297;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_746;
import net.minecraft.class_9779;
import ru.levin.manager.IMinecraft;

public class MathUtil
implements IMinecraft {
    public static double deltaTick() {
        return mc.method_47599() > 0 ? 1.0 / (double)mc.method_47599() : 1.0;
    }

    public static float fast(float end, float start, float multiple) {
        return (1.0f - class_3532.method_15363((float)((float)(MathUtil.deltaTick() * (double)multiple)), (float)0.0f, (float)1.0f)) * end + class_3532.method_15363((float)((float)(MathUtil.deltaTick() * (double)multiple)), (float)0.0f, (float)1.0f) * start;
    }

    public static float lerp(float end, float start, float multiple) {
        return (float)((double)end + (double)(start - end) * class_3532.method_15350((double)(MathUtil.deltaTick() * (double)multiple), (double)0.0, (double)1.0));
    }

    public static double lerp(double end, double start, double multiple) {
        return end + (start - end) * class_3532.method_15350((double)(MathUtil.deltaTick() * multiple), (double)0.0, (double)1.0);
    }

    public static float faster(float current, float target, float speed) {
        float diff = target - current;
        float deltaTime = 1.0f / (float)mc.method_47599();
        deltaTime = Math.min((float)deltaTime, (float)0.01f);
        float step = speed * deltaTime;
        if (Math.abs((float)diff) <= step) {
            return target;
        }
        return current + Math.copySign((float)step, (float)diff);
    }

    public static double random(double min, double max) {
        return ThreadLocalRandom.current().nextDouble() * (max - min) + min;
    }

    public static float random(float min, float max) {
        return (float)(Math.random() * (double)(max - min) + (double)min);
    }

    public static int interpolateInt(int oldValue, int newValue, double interpolationValue) {
        return MathUtil.interpolate(oldValue, newValue, (float)interpolationValue).intValue();
    }

    private static int interpolateInt(int start, int end, float amount) {
        return Math.round((float)((float)start + (float)(end - start) * amount));
    }

    public static float interpolateFloat(float oldValue, float newValue, double delta) {
        return MathUtil.interpolate(oldValue, newValue, delta).floatValue();
    }

    public static Double interpolate(double old, double value, double interpolation) {
        return old + (value - old) * interpolation;
    }

    public static float interpolateFloat(float old, float value, float interpolation) {
        return old + (value - old) * interpolation;
    }

    public static float interpolateAngle(float start, float end, float progress) {
        float difference = class_3532.method_15393((float)(end - start));
        return start + difference * class_3532.method_15363((float)progress, (float)0.0f, (float)1.0f);
    }

    public static float smoothstep(float e0, float e1, float x) {
        float t = class_3532.method_15363((float)((x - e0) / (e1 - e0)), (float)0.0f, (float)1.0f);
        return t * t * (3.0f - 2.0f * t);
    }

    public static class_243 getClosestVec(class_1297 entity) {
        class_243 eyePosVec = MathUtil.mc.field_1724.method_33571();
        return MathUtil.getClosestVec(eyePosVec, entity).method_1020(eyePosVec);
    }

    public static class_243 getClosestVec(class_243 vec, class_1297 entity) {
        return MathUtil.getClosestVec(vec, entity.method_5829());
    }

    public static class_243 getClosestVec(class_243 vec, class_238 AABB) {
        return new class_243(MathUtil.clamp(vec.field_1352, AABB.field_1323, AABB.field_1320), MathUtil.clamp(vec.method_10214(), AABB.field_1322, AABB.field_1325), MathUtil.clamp(vec.method_10215(), AABB.field_1321, AABB.field_1324));
    }

    public static double getStrictDistance(class_1297 entity) {
        return MathUtil.getClosestVec(entity).method_1033();
    }

    public static int getRandom(int min, int max) {
        return (int)MathUtil.getRandom((float)min, (float)max + 1.0f);
    }

    private static float getRandom(float min, float max) {
        return (float)MathUtil.getRandom((double)min, (double)max);
    }

    private static double getRandom(double min, double max) {
        if (min == max) {
            return min;
        }
        if (min > max) {
            double d = min;
            min = max;
            max = d;
        }
        return ThreadLocalRandom.current().nextDouble(min, max);
    }

    public static float interpolateSmooth(double smooth, float prev, float orig) {
        return (float)MathUtil.lerp((double)mc.method_61966().method_60638() / smooth, (double)prev, (double)orig);
    }

    public static float clamp(float value, float min, float max) {
        return Math.max((float)min, (float)Math.min((float)max, (float)value));
    }

    public static double clamp(double value, double min, double max) {
        return Math.max((double)min, (double)Math.min((double)max, (double)value));
    }

    public static int clamp(int value, int min, int max) {
        return Math.max((int)min, (int)Math.min((int)max, (int)value));
    }
}

