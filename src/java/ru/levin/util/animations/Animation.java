/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.System
 *  net.minecraft.class_2350
 *  net.minecraft.class_2350$class_2352
 */
package ru.levin.util.animations;

import net.minecraft.class_2350;
import ru.levin.util.player.TimerUtil;

public abstract class Animation {
    public TimerUtil timerUtil = new TimerUtil();
    protected int duration;
    protected double endPoint;
    protected class_2350.class_2352 direction;

    public Animation(int ms, double endPoint) {
        this.duration = ms;
        this.endPoint = endPoint;
        this.direction = class_2350.class_2352.field_11056;
    }

    public Animation(int ms, double endPoint, class_2350.class_2352 direction) {
        this.duration = ms;
        this.endPoint = endPoint;
        this.direction = direction;
    }

    public boolean finished(class_2350.class_2352 direction) {
        return this.isDone() && this.direction.equals((Object)direction);
    }

    public void setEndPoint(double endPoint) {
        this.endPoint = endPoint;
    }

    public void reset() {
        this.timerUtil.reset();
    }

    public boolean isDone() {
        return this.timerUtil.hasTimeElapsed(this.duration);
    }

    public class_2350.class_2352 getDirection() {
        return this.direction;
    }

    public void setDirection(class_2350.class_2352 direction) {
        if (this.direction != direction) {
            this.direction = direction;
            this.timerUtil.setTime(System.currentTimeMillis() - ((long)this.duration - Math.min((long)this.duration, (long)this.timerUtil.getTime())));
        }
    }

    public Animation setDirection(boolean forwards) {
        class_2350.class_2352 direction;
        class_2350.class_2352 class_23522 = direction = forwards ? class_2350.class_2352.field_11056 : class_2350.class_2352.field_11056;
        if (this.direction != direction) {
            this.direction = direction;
            this.timerUtil.setTime(System.currentTimeMillis() - ((long)this.duration - Math.min((long)this.duration, (long)this.timerUtil.getTime())));
        }
        return this;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    protected boolean correctOutput() {
        return false;
    }

    public double getOutput() {
        if (this.direction == class_2350.class_2352.field_11056) {
            if (this.isDone()) {
                return this.endPoint;
            }
            return this.getEquation(this.timerUtil.getTime()) * this.endPoint;
        }
        if (this.isDone()) {
            return 0.0;
        }
        if (this.correctOutput()) {
            double revTime = Math.min((long)this.duration, (long)Math.max((long)0L, (long)((long)this.duration - this.timerUtil.getTime())));
            return this.getEquation(revTime) * this.endPoint;
        }
        return (1.0 - this.getEquation(this.timerUtil.getTime())) * this.endPoint;
    }

    public double getEndput() {
        if (this.direction == class_2350.class_2352.field_11060) {
            if (this.isDone()) {
                return this.endPoint;
            }
            return this.getEquation(this.timerUtil.getTime()) * this.endPoint;
        }
        if (this.isDone()) {
            return 0.0;
        }
        if (this.correctOutput()) {
            double revTime = Math.min((long)this.duration, (long)Math.max((long)0L, (long)((long)this.duration - this.timerUtil.getTime())));
            return this.getEquation(revTime) * this.endPoint;
        }
        return (1.0 - this.getEquation(this.timerUtil.getTime())) * this.endPoint;
    }

    protected abstract double getEquation(double var1);
}

