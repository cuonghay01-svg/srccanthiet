/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.String
 *  java.util.function.Supplier
 *  net.minecraft.class_3532
 */
package ru.levin.modules.setting;

import java.util.function.Supplier;
import net.minecraft.class_3532;
import ru.levin.modules.setting.Setting;

public class SliderSetting
extends Setting {
    public boolean dragging;
    public float circleScale = 1.0f;
    private String name;
    private double value;
    private double min;
    private double max;
    private double increment;
    private Supplier<Boolean> visible;
    public double circlePos = -1.0;

    public SliderSetting(String name, double value, double min, double max, double increment) {
        this.name = name;
        this.value = value;
        this.min = min;
        this.max = max;
        this.increment = increment;
        this.setVisible((Supplier<Boolean>)((Supplier)() -> true));
    }

    public SliderSetting(String name, double value, double min, double max, double increment, Supplier<Boolean> visible) {
        this.name = name;
        this.value = value;
        this.min = min;
        this.max = max;
        this.increment = increment;
        this.setVisible(visible);
    }

    @Override
    public boolean isVisible() {
        return (Boolean)this.visible.get();
    }

    @Override
    public void setVisible(Supplier<Boolean> visible) {
        this.visible = visible;
    }

    @Override
    public String getName() {
        return this.name;
    }

    public Number get() {
        return class_3532.method_15350((double)this.value, (double)this.getMin(), (double)this.getMax());
    }

    public void set(double value) {
        this.value = class_3532.method_15350((double)value, (double)this.getMin(), (double)this.getMax());
    }

    public double getMin() {
        return this.min;
    }

    public double getMax() {
        return this.max;
    }

    public double getIncrement() {
        return this.increment;
    }
}

