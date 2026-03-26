/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Math
 *  net.minecraft.class_2350
 *  net.minecraft.class_2350$class_2352
 */
package ru.levin.util.animations.impl;

import net.minecraft.class_2350;
import ru.levin.util.animations.Animation;

public class EaseBackIn
extends Animation {
    private final float easeAmount;

    public EaseBackIn(int ms, double endPoint, float easeAmount) {
        super(ms, endPoint);
        this.easeAmount = easeAmount;
    }

    public EaseBackIn(int ms, double endPoint, float easeAmount, class_2350.class_2352 direction) {
        super(ms, endPoint, direction);
        this.easeAmount = easeAmount;
    }

    @Override
    protected boolean correctOutput() {
        return true;
    }

    @Override
    protected double getEquation(double x) {
        double x1 = x / (double)this.duration;
        float shrink = this.easeAmount + 1.0f;
        return Math.max((double)0.0, (double)(1.0 + (double)shrink * Math.pow((double)(x1 - 1.0), (double)3.0) + (double)this.easeAmount * Math.pow((double)(x1 - 1.0), (double)2.0)));
    }
}

