/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Float
 *  java.lang.Math
 *  java.lang.Object
 *  java.util.Objects
 *  lombok.Generated
 *  net.minecraft.class_3532
 */
package ru.levin.util.render;

import java.util.Objects;
import lombok.Generated;
import net.minecraft.class_3532;

public class ColorRGBA {
    public static final ColorRGBA WHITE = new ColorRGBA(255, 255, 255);
    public static final ColorRGBA BLACK = new ColorRGBA(0, 0, 0);
    public static final ColorRGBA GREEN = new ColorRGBA(0, 255, 0);
    public static final ColorRGBA RED = new ColorRGBA(255, 0, 0);
    public static final ColorRGBA BLUE = new ColorRGBA(0, 0, 255);
    public static final ColorRGBA YELLOW = new ColorRGBA(255, 255, 0);
    public static final ColorRGBA GRAY = new ColorRGBA(88, 87, 93);
    private transient float[] hsbValues;
    private final int red;
    private final int green;
    private final int blue;
    private final int alpha;

    public ColorRGBA(int red, int green, int blue) {
        this(red, green, blue, 255);
    }

    public ColorRGBA(int red, int green, int blue, int alpha) {
        red = class_3532.method_15340((int)red, (int)0, (int)255);
        green = class_3532.method_15340((int)green, (int)0, (int)255);
        blue = class_3532.method_15340((int)blue, (int)0, (int)255);
        alpha = class_3532.method_15340((int)alpha, (int)0, (int)255);
        this.red = red;
        this.green = green;
        this.blue = blue;
        this.alpha = alpha;
    }

    public float getHue() {
        return this.getHSBValues()[0];
    }

    public float getSaturation() {
        return this.getHSBValues()[2];
    }

    public float getBrightness() {
        return this.getHSBValues()[1];
    }

    private float[] getHSBValues() {
        if (this.hsbValues == null) {
            this.hsbValues = this.calculateHSB();
        }
        return this.hsbValues;
    }

    private float[] calculateHSB() {
        float r = (float)this.red / 255.0f;
        float g = (float)this.green / 255.0f;
        float b = (float)this.blue / 255.0f;
        float maxC = Math.max((float)r, (float)Math.max((float)g, (float)b));
        float minC = Math.min((float)r, (float)Math.min((float)g, (float)b));
        float delta = maxC - minC;
        float hue = 0.0f;
        if (delta != 0.0f) {
            hue = maxC == r ? (g - b) / delta : (maxC == g ? (b - r) / delta + 2.0f : (r - g) / delta + 4.0f);
            if ((hue /= 6.0f) < 0.0f) {
                hue += 1.0f;
            }
        }
        float saturation = maxC == 0.0f ? 0.0f : delta / maxC;
        return new float[]{hue, saturation, maxC};
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o != null && this.getClass() == o.getClass()) {
            ColorRGBA colorRGBA = (ColorRGBA)o;
            return Float.compare((float)this.red, (float)colorRGBA.red) == 0 && Float.compare((float)this.green, (float)colorRGBA.green) == 0 && Float.compare((float)this.blue, (float)colorRGBA.blue) == 0 && Float.compare((float)this.alpha, (float)colorRGBA.alpha) == 0;
        }
        return false;
    }

    public float difference(ColorRGBA colorRGBA) {
        return Math.abs((float)(this.getHue() - colorRGBA.getHue())) + Math.abs((float)(this.getBrightness() - colorRGBA.getBrightness())) + Math.abs((float)(this.getSaturation() - colorRGBA.getSaturation()));
    }

    public int hashCode() {
        return Objects.hash((Object[])new Object[]{this.red, this.green, this.blue, this.alpha});
    }

    @Generated
    public int getRed() {
        return this.red;
    }

    @Generated
    public int getGreen() {
        return this.green;
    }

    @Generated
    public int getBlue() {
        return this.blue;
    }

    @Generated
    public int getAlpha() {
        return this.alpha;
    }
}

