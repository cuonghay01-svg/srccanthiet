/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.System
 *  net.minecraft.class_310
 *  net.minecraft.class_3532
 *  net.minecraft.class_746
 *  org.joml.Vector2f
 *  ru.levin.util.player.GCDUtil
 */
package ru.levin.modules.combat.rotation;

import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_746;
import org.joml.Vector2f;
import ru.levin.manager.IMinecraft;
import ru.levin.util.math.MathUtil;
import ru.levin.util.player.GCDUtil;

public final class RotationController
implements IMinecraft {
    private static final RotationController I = new RotationController();
    private final Vector2f rotate = new Vector2f(0.0f, 0.0f);
    private long resetStartTime = -1L;
    private long resetDuration = 0L;
    private float startYaw;
    private float startPitch;
    private float targetYaw;
    private float targetPitch;
    private boolean resetting = false;

    public static RotationController get() {
        return I;
    }

    private RotationController() {
    }

    public float getYaw() {
        return this.rotate.x;
    }

    public float getPitch() {
        return this.rotate.y;
    }

    public void set(float yaw, float pitch) {
        this.rotate.x = yaw;
        this.rotate.y = pitch;
    }

    public void setSmooth(float targetYaw, float targetPitch, float smooth, float maxYawStep, float maxPitchStep, boolean applyGcd) {
        float dYaw = class_3532.method_15393((float)(targetYaw - this.rotate.x));
        float dPitch = targetPitch - this.rotate.y;
        float stepYaw = Math.min((float)Math.max((float)Math.abs((float)dYaw), (float)1.0f), (float)maxYawStep);
        float stepPitch = Math.min((float)Math.max((float)Math.abs((float)dPitch), (float)1.0f), (float)maxPitchStep);
        float ny = this.rotate.x + (dYaw > 0.0f ? stepYaw : -stepYaw) * smooth;
        float np = class_3532.method_15363((float)(this.rotate.y + (dPitch > 0.0f ? stepPitch : -stepPitch) * smooth), (float)-89.9f, (float)89.9f);
        if (applyGcd) {
            float gcd = GCDUtil.getGCDValue();
            ny -= (ny - this.rotate.x) % gcd;
            np -= (np - this.rotate.y) % gcd;
        }
        this.rotate.x = ny;
        this.rotate.y = np;
    }

    public void smoothReturn(long durationMs) {
        if (RotationController.mc.field_1724 == null) {
            return;
        }
        this.resetStartTime = System.currentTimeMillis();
        this.resetDuration = durationMs;
        this.startYaw = this.rotate.x;
        this.startPitch = this.rotate.y;
        this.targetYaw = RotationController.mc.field_1724.method_36454();
        this.targetPitch = RotationController.mc.field_1724.method_36455();
        this.resetting = true;
    }

    public void onUpdate() {
        if (!this.resetting) {
            return;
        }
        long elapsed = System.currentTimeMillis() - this.resetStartTime;
        float progress = Math.min((float)1.0f, (float)((float)elapsed / (float)this.resetDuration));
        float eased = (float)(1.0 - Math.pow((double)(1.0f - progress), (double)3.0));
        this.rotate.x = MathUtil.interpolateAngle(this.startYaw, this.targetYaw, eased);
        this.rotate.y = MathUtil.interpolateAngle(this.startPitch, this.targetPitch, eased);
        if (progress >= 1.0f) {
            this.resetting = false;
            this.resetStartTime = -1L;
        }
    }

    public boolean isControlling() {
        return this.resetting;
    }

    public void updateIfFree(float yaw, float pitch) {
        if (!this.resetting) {
            this.rotate.x = yaw;
            this.rotate.y = pitch;
        }
    }
}

