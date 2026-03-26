/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.chars.Char2IntArrayMap
 *  java.awt.Color
 *  java.lang.CharSequence
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.System
 *  java.lang.UnsupportedOperationException
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.DelayQueue
 *  java.util.concurrent.Delayed
 *  java.util.concurrent.Executors
 *  java.util.concurrent.ScheduledExecutorService
 *  java.util.concurrent.ScheduledFuture
 *  java.util.concurrent.TimeUnit
 *  java.util.function.Function
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 *  net.minecraft.class_3532
 *  org.joml.Vector4i
 */
package ru.levin.util.render;

import it.unimi.dsi.fastutil.chars.Char2IntArrayMap;
import java.awt.Color;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.DelayQueue;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.class_3532;
import org.joml.Vector4i;

public final class ColorUtilTest {
    private static final long CACHE_EXPIRATION_TIME = 60000L;
    private static final ConcurrentHashMap<ColorKey, CacheEntry> colorCache = new ConcurrentHashMap();
    private static final ScheduledExecutorService cacheCleaner = Executors.newScheduledThreadPool((int)1);
    private static final DelayQueue<CacheEntry> cleanupQueue = new DelayQueue();
    public static final Pattern FORMATTING_CODE_PATTERN = Pattern.compile((String)"(?i)\u00a7[0-9a-f-or]");
    public static Char2IntArrayMap colorCodes = new Char2IntArrayMap(){
        {
            this.put('0', 0);
            this.put('1', 170);
            this.put('2', 43520);
            this.put('3', 43690);
            this.put('4', 11141120);
            this.put('5', 11141290);
            this.put('6', 16755200);
            this.put('7', 11184810);
            this.put('8', 5592405);
            this.put('9', 5592575);
            this.put('A', 5635925);
            this.put('B', 5636095);
            this.put('C', 16733525);
            this.put('D', 16733695);
            this.put('E', 16777045);
            this.put('F', 16777215);
        }
    };
    public static final int RED;
    public static final int GREEN;
    public static final int BLUE;
    public static final int YELLOW;
    public static final int WHITE;
    public static final int BLACK;
    public static final int HALF_BLACK;
    public static final int LIGHT_RED;

    public static int red(int c) {
        return c >> 16 & 255;
    }

    public static int green(int c) {
        return c >> 8 & 255;
    }

    public static int blue(int c) {
        return c & 255;
    }

    public static int alpha(int c) {
        return c >> 24 & 255;
    }

    public static float redf(int c) {
        return (float)ColorUtilTest.red(c) / 255.0f;
    }

    public static float greenf(int c) {
        return (float)ColorUtilTest.green(c) / 255.0f;
    }

    public static float bluef(int c) {
        return (float)ColorUtilTest.blue(c) / 255.0f;
    }

    public static float alphaf(int c) {
        return (float)ColorUtilTest.alpha(c) / 255.0f;
    }

    public static int[] getRGBA(int c) {
        return new int[]{ColorUtilTest.red(c), ColorUtilTest.green(c), ColorUtilTest.blue(c), ColorUtilTest.alpha(c)};
    }

    public static int[] getRGB(int c) {
        return new int[]{ColorUtilTest.red(c), ColorUtilTest.green(c), ColorUtilTest.blue(c)};
    }

    public static float[] getRGBAf(int c) {
        return new float[]{ColorUtilTest.redf(c), ColorUtilTest.greenf(c), ColorUtilTest.bluef(c), ColorUtilTest.alphaf(c)};
    }

    public static float[] getRGBf(int c) {
        return new float[]{ColorUtilTest.redf(c), ColorUtilTest.greenf(c), ColorUtilTest.bluef(c)};
    }

    public static int getColor(float red, float green, float blue, float alpha) {
        return ColorUtilTest.getColor(Math.round((float)(red * 255.0f)), Math.round((float)(green * 255.0f)), Math.round((float)(blue * 255.0f)), Math.round((float)(alpha * 255.0f)));
    }

    public static int getColor(int red, int green, int blue, float alpha) {
        return ColorUtilTest.getColor(red, green, blue, Math.round((float)(alpha * 255.0f)));
    }

    public static int getColor(float red, float green, float blue) {
        return ColorUtilTest.getColor(red, green, blue, 1.0f);
    }

    public static int getColor(int brightness, int alpha) {
        return ColorUtilTest.getColor(brightness, brightness, brightness, alpha);
    }

    public static int getColor(int brightness, float alpha) {
        return ColorUtilTest.getColor(brightness, Math.round((float)(alpha * 255.0f)));
    }

    public static int getColor(int brightness) {
        return ColorUtilTest.getColor(brightness, brightness, brightness);
    }

    public static int replAlpha(int color, int alpha) {
        return ColorUtilTest.getColor(ColorUtilTest.red(color), ColorUtilTest.green(color), ColorUtilTest.blue(color), alpha);
    }

    public static int replAlpha(int color, float alpha) {
        return ColorUtilTest.getColor(ColorUtilTest.red(color), ColorUtilTest.green(color), ColorUtilTest.blue(color), alpha);
    }

    public static int multAlpha(int color, float percent01) {
        return ColorUtilTest.getColor(ColorUtilTest.red(color), ColorUtilTest.green(color), ColorUtilTest.blue(color), Math.round((float)((float)ColorUtilTest.alpha(color) * percent01)));
    }

    public static int multColor(int colorStart, int colorEnd, float progress) {
        return ColorUtilTest.getColor(Math.round((float)((float)ColorUtilTest.red(colorStart) * (ColorUtilTest.redf(colorEnd) * progress))), Math.round((float)((float)ColorUtilTest.green(colorStart) * (ColorUtilTest.greenf(colorEnd) * progress))), Math.round((float)((float)ColorUtilTest.blue(colorStart) * (ColorUtilTest.bluef(colorEnd) * progress))), Math.round((float)((float)ColorUtilTest.alpha(colorStart) * (ColorUtilTest.alphaf(colorEnd) * progress))));
    }

    public static int multRed(int colorStart, int colorEnd, float progress) {
        return ColorUtilTest.getColor(Math.round((float)((float)ColorUtilTest.red(colorStart) * (ColorUtilTest.redf(colorEnd) * progress))), Math.round((float)((float)ColorUtilTest.green(colorStart) * (ColorUtilTest.greenf(colorEnd) * progress))), Math.round((float)((float)ColorUtilTest.blue(colorStart) * (ColorUtilTest.bluef(colorEnd) * progress))), Math.round((float)((float)ColorUtilTest.alpha(colorStart) * (ColorUtilTest.alphaf(colorEnd) * progress))));
    }

    public static int multDark(int color, float percent01) {
        return ColorUtilTest.getColor(Math.round((float)((float)ColorUtilTest.red(color) * percent01)), Math.round((float)((float)ColorUtilTest.green(color) * percent01)), Math.round((float)((float)ColorUtilTest.blue(color) * percent01)), ColorUtilTest.alpha(color));
    }

    public static int multBright(int color, float percent01) {
        return ColorUtilTest.getColor(Math.min((int)255, (int)Math.round((float)((float)ColorUtilTest.red(color) / percent01))), Math.min((int)255, (int)Math.round((float)((float)ColorUtilTest.green(color) / percent01))), Math.min((int)255, (int)Math.round((float)((float)ColorUtilTest.blue(color) / percent01))), ColorUtilTest.alpha(color));
    }

    public static int overCol(int color1, int color2, float percent01) {
        float percent = class_3532.method_15363((float)percent01, (float)0.0f, (float)1.0f);
        return ColorUtilTest.getColor(class_3532.method_48781((float)percent, (int)ColorUtilTest.red(color1), (int)ColorUtilTest.red(color2)), class_3532.method_48781((float)percent, (int)ColorUtilTest.green(color1), (int)ColorUtilTest.green(color2)), class_3532.method_48781((float)percent, (int)ColorUtilTest.blue(color1), (int)ColorUtilTest.blue(color2)), class_3532.method_48781((float)percent, (int)ColorUtilTest.alpha(color1), (int)ColorUtilTest.alpha(color2)));
    }

    public static Vector4i multRedAndAlpha(Vector4i color, float red, float alpha) {
        return new Vector4i(ColorUtilTest.multRedAndAlpha(color.x, red, alpha), ColorUtilTest.multRedAndAlpha(color.y, red, alpha), ColorUtilTest.multRedAndAlpha(color.w, red, alpha), ColorUtilTest.multRedAndAlpha(color.z, red, alpha));
    }

    public static int multRedAndAlpha(int color, float red, float alpha) {
        return ColorUtilTest.getColor(ColorUtilTest.red(color), Math.min((int)255, (int)Math.round((float)((float)ColorUtilTest.green(color) / red))), Math.min((int)255, (int)Math.round((float)((float)ColorUtilTest.blue(color) / red))), Math.round((float)((float)ColorUtilTest.alpha(color) * alpha)));
    }

    public static int multRed(int color, float percent01) {
        return ColorUtilTest.getColor(ColorUtilTest.red(color), Math.min((int)255, (int)Math.round((float)((float)ColorUtilTest.green(color) / percent01))), Math.min((int)255, (int)Math.round((float)((float)ColorUtilTest.blue(color) / percent01))), ColorUtilTest.alpha(color));
    }

    public static int multGreen(int color, float percent01) {
        return ColorUtilTest.getColor(Math.min((int)255, (int)Math.round((float)((float)ColorUtilTest.green(color) / percent01))), ColorUtilTest.green(color), Math.min((int)255, (int)Math.round((float)((float)ColorUtilTest.blue(color) / percent01))), ColorUtilTest.alpha(color));
    }

    public static int[] genGradientForText(int color1, int color2, int length) {
        int[] gradient = new int[length];
        for (int i = 0; i < length; ++i) {
            float pc = (float)i / (float)(length - 1);
            gradient[i] = ColorUtilTest.overCol(color1, color2, pc);
        }
        return gradient;
    }

    public static int rainbow(int speed, int index, float saturation, float brightness, float opacity) {
        int angle = (int)((System.currentTimeMillis() / (long)speed + (long)index) % 360L);
        float hue = (float)angle / 360.0f;
        int color = Color.HSBtoRGB((float)hue, (float)saturation, (float)brightness);
        return ColorUtilTest.getColor(ColorUtilTest.red(color), ColorUtilTest.green(color), ColorUtilTest.blue(color), Math.round((float)(opacity * 255.0f)));
    }

    public static int fade(int speed, int index, int first, int second) {
        int angle = (int)((System.currentTimeMillis() / (long)speed + (long)index) % 360L);
        angle = angle >= 180 ? 360 - angle : angle;
        return ColorUtilTest.overCol(first, second, (float)angle / 180.0f);
    }

    public static int getColor(int red, int green, int blue, int alpha) {
        ColorKey key = new ColorKey(red, green, blue, alpha);
        CacheEntry cacheEntry = (CacheEntry)colorCache.computeIfAbsent((Object)key, k -> {
            CacheEntry newEntry = new CacheEntry((ColorKey)k, ColorUtilTest.computeColor(red, green, blue, alpha), 60000L);
            cleanupQueue.offer((Delayed)newEntry);
            return newEntry;
        });
        return cacheEntry.getColor();
    }

    public static int getColor(int red, int green, int blue) {
        return ColorUtilTest.getColor(red, green, blue, 255);
    }

    private static int computeColor(int red, int green, int blue, int alpha) {
        return class_3532.method_15340((int)alpha, (int)0, (int)255) << 24 | class_3532.method_15340((int)red, (int)0, (int)255) << 16 | class_3532.method_15340((int)green, (int)0, (int)255) << 8 | class_3532.method_15340((int)blue, (int)0, (int)255);
    }

    private static String generateKey(int red, int green, int blue, int alpha) {
        return red + "," + green + "," + blue + "," + alpha;
    }

    public static String formatting(int color) {
        return "\u23cf" + color + "\u23cf";
    }

    public static String removeFormatting(String text) {
        return text == null || text.isEmpty() ? null : FORMATTING_CODE_PATTERN.matcher((CharSequence)text).replaceAll("");
    }

    public static int getMainGuiColor() {
        return new Color(1579037).getRGB();
    }

    public static int getGuiRectColor(float alpha) {
        return ColorUtilTest.multAlpha(new Color(1710623).getRGB(), alpha);
    }

    public static int getGuiRectColor2(float alpha) {
        return ColorUtilTest.multAlpha(new Color(1973798).getRGB(), alpha);
    }

    public static int getRect(float alpha) {
        return ColorUtilTest.multAlpha(new Color(1579036).getRGB(), alpha);
    }

    public static int getRectDarker(float alpha) {
        return ColorUtilTest.multAlpha(new Color(1579038).getRGB(), alpha);
    }

    public static int getText(float alpha) {
        return ColorUtilTest.multAlpha(ColorUtilTest.getText(), alpha);
    }

    public static int getText() {
        return new Color(15132390).getRGB();
    }

    public static int getFriendColor() {
        return new Color(5635925).getRGB();
    }

    public static int getOutline(float alpha, float bright) {
        return ColorUtilTest.multBright(ColorUtilTest.multAlpha(ColorUtilTest.getOutline(), alpha), bright);
    }

    public static int getOutline(float alpha) {
        return ColorUtilTest.multAlpha(ColorUtilTest.getOutline(), alpha);
    }

    public static int getOutline() {
        return new Color(3618630).getRGB();
    }

    private ColorUtilTest() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    static {
        cacheCleaner.scheduleWithFixedDelay(() -> {
            CacheEntry entry = (CacheEntry)cleanupQueue.poll();
            while (entry != null) {
                if (entry.isExpired()) {
                    colorCache.remove((Object)entry.getKey());
                }
                entry = (CacheEntry)cleanupQueue.poll();
            }
        }, 0L, 1L, TimeUnit.SECONDS);
        RED = ColorUtilTest.getColor(255, 0, 0);
        GREEN = ColorUtilTest.getColor(0, 255, 0);
        BLUE = ColorUtilTest.getColor(0, 0, 255);
        YELLOW = ColorUtilTest.getColor(255, 255, 0);
        WHITE = ColorUtilTest.getColor(255);
        BLACK = ColorUtilTest.getColor(0);
        HALF_BLACK = ColorUtilTest.getColor(0, 0.5f);
        LIGHT_RED = ColorUtilTest.getColor(255, 85, 85);
    }

    private static class ColorKey {
        final int red;
        final int green;
        final int blue;
        final int alpha;

        public int getRed() {
            return this.red;
        }

        public int getGreen() {
            return this.green;
        }

        public int getBlue() {
            return this.blue;
        }

        public int getAlpha() {
            return this.alpha;
        }

        public ColorKey(int red, int green, int blue, int alpha) {
            this.red = red;
            this.green = green;
            this.blue = blue;
            this.alpha = alpha;
        }

        public boolean equals(Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof ColorKey)) {
                return false;
            }
            ColorKey other = (ColorKey)o;
            if (!other.canEqual(this)) {
                return false;
            }
            if (this.getRed() != other.getRed()) {
                return false;
            }
            if (this.getGreen() != other.getGreen()) {
                return false;
            }
            if (this.getBlue() != other.getBlue()) {
                return false;
            }
            return this.getAlpha() == other.getAlpha();
        }

        protected boolean canEqual(Object other) {
            return other instanceof ColorKey;
        }

        public int hashCode() {
            int PRIME = 59;
            int result = 1;
            result = result * 59 + this.getRed();
            result = result * 59 + this.getGreen();
            result = result * 59 + this.getBlue();
            result = result * 59 + this.getAlpha();
            return result;
        }
    }

    private static class CacheEntry
    implements Delayed {
        private final ColorKey key;
        private final int color;
        private final long expirationTime;

        CacheEntry(ColorKey key, int color, long ttl) {
            this.key = key;
            this.color = color;
            this.expirationTime = System.currentTimeMillis() + ttl;
        }

        public long getDelay(TimeUnit unit) {
            long delay = this.expirationTime - System.currentTimeMillis();
            return unit.convert(delay, TimeUnit.MILLISECONDS);
        }

        public int compareTo(Delayed other) {
            if (other instanceof CacheEntry) {
                return Long.compare((long)this.expirationTime, (long)((CacheEntry)other).expirationTime);
            }
            return 0;
        }

        public boolean isExpired() {
            return System.currentTimeMillis() > this.expirationTime;
        }

        public ColorKey getKey() {
            return this.key;
        }

        public int getColor() {
            return this.color;
        }

        public long getExpirationTime() {
            return this.expirationTime;
        }
    }

}

