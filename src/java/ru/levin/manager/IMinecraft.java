/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  net.minecraft.class_289
 *  net.minecraft.class_310
 *  net.minecraft.class_9779
 */
package ru.levin.manager;

import net.minecraft.class_289;
import net.minecraft.class_310;
import net.minecraft.class_9779;

public interface IMinecraft {
    public static final class_310 mc = class_310.method_1551();

    public static class_9779 tickCounter() {
        return Holder.tickCounter;
    }

    public static class_289 tessellator() {
        return Holder.tessellator;
    }

    public static class_310 getMc() {
        return Holder.minecraftClient;
    }

    public static class Holder {
        private static final class_310 minecraftClient = class_310.method_1551();
        private static final class_9779 tickCounter = IMinecraft.mc.method_61966();
        private static final class_289 tessellator = class_289.method_1348();
    }

}

