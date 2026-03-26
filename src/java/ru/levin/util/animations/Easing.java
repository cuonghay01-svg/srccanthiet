/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.CharSequence
 *  java.lang.Double
 *  java.lang.Enum
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.util.function.Function
 *  org.apache.commons.lang3.StringUtils
 */
package ru.levin.util.animations;

import java.util.function.Function;
import org.apache.commons.lang3.StringUtils;

public final class Easing
extends Enum<Easing> {
    public static final /* enum */ Easing LINEAR = new Easing((Function<Double, Double>)((Function)x -> x));
    public static final /* enum */ Easing SIGMOID = new Easing((Function<Double, Double>)((Function)x -> 1.0 / (1.0 + Math.exp((double)(-x.doubleValue())))));
    public static final /* enum */ Easing EASE_IN_QUAD = new Easing((Function<Double, Double>)((Function)x -> x * x));
    public static final /* enum */ Easing EASE_OUT_QUAD = new Easing((Function<Double, Double>)((Function)x -> x * (2.0 - x)));
    public static final /* enum */ Easing EASE_IN_OUT_QUAD = new Easing((Function<Double, Double>)((Function)x -> x < 0.5 ? 2.0 * x * x : -1.0 + (4.0 - 2.0 * x) * x));
    public static final /* enum */ Easing EASE_IN_CUBIC = new Easing((Function<Double, Double>)((Function)x -> x * x * x));
    public static final /* enum */ Easing EASE_OUT_CUBIC = new Easing((Function<Double, Double>)((Function)x -> {
        x = x - 1.0;
        return x * x * x + 1.0;
    }));
    public static final /* enum */ Easing EASE_IN_OUT_CUBIC = new Easing((Function<Double, Double>)((Function)x -> x < 0.5 ? 4.0 * x * x * x : (x - 1.0) * (2.0 * x - 2.0) * (2.0 * x - 2.0) + 1.0));
    public static final /* enum */ Easing EASE_IN_QUART = new Easing((Function<Double, Double>)((Function)x -> x * x * x * x));
    public static final /* enum */ Easing EASE_OUT_QUART = new Easing((Function<Double, Double>)((Function)x -> {
        x = x - 1.0;
        return 1.0 - x * x * x * x;
    }));
    public static final /* enum */ Easing EASE_IN_OUT_QUART = new Easing((Function<Double, Double>)((Function)x -> {
        double d;
        if (x < 0.5) {
            d = 8.0 * x * x * x * x;
        } else {
            x = x - 1.0;
            d = 1.0 - 8.0 * x * x * x * x;
        }
        return d;
    }));
    public static final /* enum */ Easing EASE_IN_QUINT = new Easing((Function<Double, Double>)((Function)x -> x * x * x * x * x));
    public static final /* enum */ Easing EASE_OUT_QUINT = new Easing((Function<Double, Double>)((Function)x -> {
        x = x - 1.0;
        return 1.0 + x * x * x * x * x;
    }));
    public static final /* enum */ Easing EASE_IN_OUT_QUINT = new Easing((Function<Double, Double>)((Function)x -> {
        double d;
        if (x < 0.5) {
            d = 16.0 * x * x * x * x * x;
        } else {
            x = x - 1.0;
            d = 1.0 + 16.0 * x * x * x * x * x;
        }
        return d;
    }));
    public static final /* enum */ Easing EASE_IN_SINE = new Easing((Function<Double, Double>)((Function)x -> 1.0 - Math.cos((double)(x * 3.141592653589793 / 2.0))));
    public static final /* enum */ Easing EASE_OUT_SINE = new Easing((Function<Double, Double>)((Function)x -> Math.sin((double)(x * 3.141592653589793 / 2.0))));
    public static final /* enum */ Easing EASE_IN_OUT_SINE = new Easing((Function<Double, Double>)((Function)x -> 1.0 - Math.cos((double)(3.141592653589793 * x / 2.0))));
    public static final /* enum */ Easing EASE_IN_EXPO = new Easing((Function<Double, Double>)((Function)x -> x == 0.0 ? 0.0 : Math.pow((double)2.0, (double)(10.0 * x - 10.0))));
    public static final /* enum */ Easing EASE_OUT_EXPO = new Easing((Function<Double, Double>)((Function)x -> x == 1.0 ? 1.0 : 1.0 - Math.pow((double)2.0, (double)(-10.0 * x))));
    public static final /* enum */ Easing EASE_IN_OUT_EXPO = new Easing((Function<Double, Double>)((Function)x -> x == 0.0 ? 0.0 : (x == 1.0 ? 1.0 : (x < 0.5 ? Math.pow((double)2.0, (double)(20.0 * x - 10.0)) / 2.0 : (2.0 - Math.pow((double)2.0, (double)(-20.0 * x + 10.0))) / 2.0))));
    public static final /* enum */ Easing EASE_IN_CIRC = new Easing((Function<Double, Double>)((Function)x -> 1.0 - Math.sqrt((double)(1.0 - x * x))));
    public static final /* enum */ Easing EASE_OUT_CIRC = new Easing((Function<Double, Double>)((Function)x -> {
        x = x - 1.0;
        return Math.sqrt((double)(1.0 - x * x));
    }));
    public static final /* enum */ Easing EASE_IN_OUT_CIRC = new Easing((Function<Double, Double>)((Function)x -> x < 0.5 ? (1.0 - Math.sqrt((double)(1.0 - 4.0 * x * x))) / 2.0 : (Math.sqrt((double)(1.0 - 4.0 * (x - 1.0) * x)) + 1.0) / 2.0));
    public static final /* enum */ Easing EASE_IN_BACK = new Easing((Function<Double, Double>)((Function)x -> 2.70158 * x * x * x - 1.70158 * x * x));
    public static final /* enum */ Easing EASE_OUT_BACK = new Easing((Function<Double, Double>)((Function)x -> 1.0 + 2.70158 * Math.pow((double)(x - 1.0), (double)3.0) + 1.70158 * Math.pow((double)(x - 1.0), (double)2.0)));
    public static final /* enum */ Easing EASE_IN_OUT_BACK = new Easing((Function<Double, Double>)((Function)x -> x < 0.5 ? Math.pow((double)(2.0 * x), (double)2.0) * (7.189819 * x - 2.5949095) / 2.0 : (Math.pow((double)(2.0 * x - 2.0), (double)2.0) * (3.5949095 * (x * 2.0 - 2.0) + 2.5949095) + 2.0) / 2.0));
    public static final /* enum */ Easing EASE_IN_ELASTIC = new Easing((Function<Double, Double>)((Function)x -> x == 0.0 ? 0.0 : (x == 1.0 ? 1.0 : -Math.pow((double)2.0, (double)(10.0 * x - 10.0)) * Math.sin((double)((x * 10.0 - 10.75) * 2.0943951023931953)))));
    public static final /* enum */ Easing EASE_OUT_ELASTIC = new Easing((Function<Double, Double>)((Function)x -> x == 0.0 ? 0.0 : (x == 1.0 ? 1.0 : Math.pow((double)2.0, (double)(-10.0 * x)) * Math.sin((double)((x * 10.0 - 0.75) * 2.0943951023931953)) * 0.5 + 1.0)));
    public static final /* enum */ Easing EASE_IN_OUT_ELASTIC = new Easing((Function<Double, Double>)((Function)x -> x == 0.0 ? 0.0 : (x == 1.0 ? 1.0 : (x < 0.5 ? -(Math.pow((double)2.0, (double)(20.0 * x - 10.0)) * Math.sin((double)((20.0 * x - 11.125) * 1.3962634015954636))) / 2.0 : Math.pow((double)2.0, (double)(-20.0 * x + 10.0)) * Math.sin((double)((20.0 * x - 11.125) * 1.3962634015954636)) / 2.0 + 1.0))));
    public static final /* enum */ Easing SHRINK_EASING = new Easing((Function<Double, Double>)((Function)x -> {
        float easeAmount = 1.3f;
        float shrink = easeAmount + 1.0f;
        return Math.max((double)0.0, (double)(1.0 + (double)shrink * Math.pow((double)(x - 1.0), (double)3.0) + (double)easeAmount * Math.pow((double)(x - 1.0), (double)2.0)));
    }));
    private final Function<Double, Double> function;
    private static final /* synthetic */ Easing[] $VALUES;

    public static Easing[] values() {
        return (Easing[])$VALUES.clone();
    }

    public static Easing valueOf(String name) {
        return (Easing)Enum.valueOf(Easing.class, (String)name);
    }

    private Easing(Function<Double, Double> function) {
        this.function = function;
    }

    public double apply(double x) {
        return (Double)this.getFunction().apply((Object)x);
    }

    public float apply(float x) {
        return ((Double)this.getFunction().apply((Object)x)).floatValue();
    }

    public String toString() {
        return StringUtils.capitalize((String)super.toString().toLowerCase().replace((CharSequence)"_", (CharSequence)" "));
    }

    public Function<Double, Double> getFunction() {
        return this.function;
    }

    private static /* synthetic */ Easing[] $values() {
        return new Easing[]{LINEAR, SIGMOID, EASE_IN_QUAD, EASE_OUT_QUAD, EASE_IN_OUT_QUAD, EASE_IN_CUBIC, EASE_OUT_CUBIC, EASE_IN_OUT_CUBIC, EASE_IN_QUART, EASE_OUT_QUART, EASE_IN_OUT_QUART, EASE_IN_QUINT, EASE_OUT_QUINT, EASE_IN_OUT_QUINT, EASE_IN_SINE, EASE_OUT_SINE, EASE_IN_OUT_SINE, EASE_IN_EXPO, EASE_OUT_EXPO, EASE_IN_OUT_EXPO, EASE_IN_CIRC, EASE_OUT_CIRC, EASE_IN_OUT_CIRC, EASE_IN_BACK, EASE_OUT_BACK, EASE_IN_OUT_BACK, EASE_IN_ELASTIC, EASE_OUT_ELASTIC, EASE_IN_OUT_ELASTIC, SHRINK_EASING};
    }

    static {
        $VALUES = Easing.$values();
    }
}

