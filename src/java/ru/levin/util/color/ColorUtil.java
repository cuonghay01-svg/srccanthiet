/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.awt.Color
 *  java.awt.image.BufferedImage
 *  java.io.IOException
 *  java.io.InputStream
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.System
 *  java.util.HashMap
 *  java.util.Map
 *  java.util.Optional
 *  javax.imageio.ImageIO
 *  net.minecraft.class_2960
 *  net.minecraft.class_310
 *  net.minecraft.class_3298
 *  net.minecraft.class_3300
 *  net.minecraft.class_3532
 */
package ru.levin.util.color;

import java.awt.Color;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import javax.imageio.ImageIO;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3298;
import net.minecraft.class_3300;
import net.minecraft.class_3532;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.Manager;
import ru.levin.manager.themeManager.StyleManager;
import ru.levin.util.math.MathUtil;

public class ColorUtil
implements IMinecraft {
    public static final int hud_color = new Color(25, 22, 33, 220).getRGB();
    public static final int hud_color2 = new Color(16, 15, 19, 255).getRGB();
    private static final Map<class_2960, BufferedImage> CACHED_IMAGES = new HashMap();

    public static void loadImage(class_2960 identifier) {
        if (!CACHED_IMAGES.containsKey((Object)identifier)) {
            try {
                Optional resourceOptional = mc.method_1478().method_14486(identifier);
                if (resourceOptional.isPresent()) {
                    CACHED_IMAGES.put((Object)identifier, (Object)ImageIO.read((InputStream)((class_3298)resourceOptional.get()).method_14482()));
                }
            }
            catch (IOException resourceOptional) {
                // empty catch block
            }
        }
    }

    public static int applyAlpha(int color, float alpha) {
        int a = (int)((float)(color >> 24 & 255) * alpha);
        int r = color >> 16 & 255;
        int g = color >> 8 & 255;
        int b = color & 255;
        return a << 24 | r << 16 | g << 8 | b;
    }

    public static int getPixelColor(class_2960 id, float pixelX, float pixelY) {
        BufferedImage bufferedImage = (BufferedImage)CACHED_IMAGES.get((Object)id);
        int x = Math.max((int)0, (int)Math.min((int)((int)(pixelX * (float)bufferedImage.getWidth())), (int)(bufferedImage.getWidth() - 1)));
        int y = Math.max((int)0, (int)Math.min((int)((int)(pixelY * (float)bufferedImage.getHeight())), (int)(bufferedImage.getHeight() - 1)));
        return bufferedImage.getRGB(x, y);
    }

    public static int blendColors(int color1, int color2, float ratio) {
        int r1 = color1 >> 16 & 255;
        int g1 = color1 >> 8 & 255;
        int b1 = color1 & 255;
        int r2 = color2 >> 16 & 255;
        int g2 = color2 >> 8 & 255;
        int b2 = color2 & 255;
        int r = (int)((float)r1 * (1.0f - ratio) + (float)r2 * ratio);
        int g = (int)((float)g1 * (1.0f - ratio) + (float)g2 * ratio);
        int b = (int)((float)b1 * (1.0f - ratio) + (float)b2 * ratio);
        return r << 16 | g << 8 | b;
    }

    public static int blendColorsInt(int color1, int color2, float ratio) {
        float ir = 1.0f - ratio;
        int a1 = color1 >> 24 & 255;
        int r1 = color1 >> 16 & 255;
        int g1 = color1 >> 8 & 255;
        int b1 = color1 & 255;
        int a2 = color2 >> 24 & 255;
        int r2 = color2 >> 16 & 255;
        int g2 = color2 >> 8 & 255;
        int b2 = color2 & 255;
        int a = (int)((float)a1 * ir + (float)a2 * ratio);
        int r = (int)((float)r1 * ir + (float)r2 * ratio);
        int g = (int)((float)g1 * ir + (float)g2 * ratio);
        int b = (int)((float)b1 * ir + (float)b2 * ratio);
        return a << 24 | r << 16 | g << 8 | b;
    }

    public static int withAlpha(int rgb, float a) {
        int ai = class_3532.method_15340((int)((int)(a * 255.0f)), (int)0, (int)255);
        return rgb & 16777215 | ai << 24;
    }

    public static int rgba(int r, int g, int b, int a) {
        return a << 24 | r << 16 | g << 8 | b;
    }

    public static int getRed(int hex) {
        return hex >> 16 & 255;
    }

    public static int getGreen(int hex) {
        return hex >> 8 & 255;
    }

    public static int getBlue(int hex) {
        return hex & 255;
    }

    public static int getAlpha(int hex) {
        return hex >> 24 & 255;
    }

    public static int getColorStyle(float index) {
        return ColorUtil.getColorHud((int)index);
    }

    public static int getColorStyle(float index, float alpha) {
        return ColorUtil.getColorHud((int)index, (int)alpha);
    }

    public static int getColorHud(int index) {
        StyleManager theme = Manager.STYLE_MANAGER;
        Color upColor = new Color(theme.getFirstColor());
        Color downColor = new Color(theme.getSecondColor());
        return ColorUtil.gradient(5, index, upColor.getRGB(), downColor.getRGB());
    }

    public static int getColorHud(int index, int alpha) {
        StyleManager theme = Manager.STYLE_MANAGER;
        Color upColor = new Color(theme.getFirstColor());
        Color downColor = new Color(theme.getSecondColor());
        int gradientColor = ColorUtil.gradient(5, index, upColor.getRGB(), downColor.getRGB());
        int red = gradientColor >> 16 & 255;
        int green = gradientColor >> 8 & 255;
        int blue = gradientColor & 255;
        return new Color(red, green, blue, alpha).getRGB();
    }

    public static float[] rgba(int color) {
        return new float[]{(float)(color >> 16 & 255) / 255.0f, (float)(color >> 8 & 255) / 255.0f, (float)(color & 255) / 255.0f, (float)(color >> 24 & 255) / 255.0f};
    }

    public static /* varargs */ int gradient(int speed, int index, int ... colors) {
        int angle = (int)((System.currentTimeMillis() / (long)speed + (long)index) % 360L);
        angle = (angle > 180 ? 360 - angle : angle) + 180;
        int colorIndex = (int)((float)angle / 360.0f * (float)colors.length);
        if (colorIndex == colors.length) {
            --colorIndex;
        }
        int color1 = colors[colorIndex];
        int color2 = colors[colorIndex == colors.length - 1 ? 0 : colorIndex + 1];
        return ColorUtil.interpolateColor(color1, color2, (float)angle / 360.0f * (float)colors.length - (float)colorIndex);
    }

    public static int interpolateColor(int color1, int color2, float amount) {
        amount = Math.min((float)1.0f, (float)Math.max((float)0.0f, (float)amount));
        int red1 = ColorUtil.getRed(color1);
        int green1 = ColorUtil.getGreen(color1);
        int blue1 = ColorUtil.getBlue(color1);
        int alpha1 = ColorUtil.getAlpha(color1);
        int red2 = ColorUtil.getRed(color2);
        int green2 = ColorUtil.getGreen(color2);
        int blue2 = ColorUtil.getBlue(color2);
        int alpha2 = ColorUtil.getAlpha(color2);
        int interpolatedRed = MathUtil.interpolateInt(red1, red2, (double)amount);
        int interpolatedGreen = MathUtil.interpolateInt(green1, green2, (double)amount);
        int interpolatedBlue = MathUtil.interpolateInt(blue1, blue2, (double)amount);
        int interpolatedAlpha = MathUtil.interpolateInt(alpha1, alpha2, (double)amount);
        return interpolatedAlpha << 24 | interpolatedRed << 16 | interpolatedGreen << 8 | interpolatedBlue;
    }

    public static int reAlphaInt(int color, int alpha) {
        return class_3532.method_15340((int)alpha, (int)0, (int)255) << 24 | color & 16777215;
    }

    public static int multRed(int color, float percent01) {
        int r = color >> 16 & 255;
        int g = color >> 8 & 255;
        int b = color & 255;
        int a = color >> 24 & 255;
        g = Math.min((int)255, (int)Math.round((float)((float)g / percent01)));
        b = Math.min((int)255, (int)Math.round((float)((float)b / percent01)));
        return a << 24 | r << 16 | g << 8 | b;
    }
}

