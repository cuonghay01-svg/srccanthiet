/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Double
 *  java.lang.Math
 *  java.lang.Object
 *  net.minecraft.class_310
 *  net.minecraft.class_315
 *  net.minecraft.class_7172
 */
package ru.levin.util.player;

import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_7172;
import ru.levin.manager.IMinecraft;

public class GCDUtil
implements IMinecraft {
    public static float getSensitivity(float rotation) {
        float gcdValue = GCDUtil.getGCDValue();
        return GCDUtil.getDeltaMouse(rotation, gcdValue) * gcdValue;
    }

    public static float getGCDValue() {
        return GCDUtil.getGCD() * 0.15f;
    }

    public static float getGCD() {
        float sens = (float)((Double)GCDUtil.mc.field_1690.method_42495().method_41753() * 0.6 + 0.2);
        return sens * sens * sens * 8.0f;
    }

    public static float getDeltaMouse(float delta, float gcdValue) {
        return Math.round((float)(delta / gcdValue));
    }
}

