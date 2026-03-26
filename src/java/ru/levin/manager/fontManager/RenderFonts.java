/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  it.unimi.dsi.fastutil.chars.Char2ObjectArrayMap
 *  it.unimi.dsi.fastutil.chars.Char2ObjectMap
 *  it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap
 *  it.unimi.dsi.fastutil.objects.ObjectArrayList
 *  it.unimi.dsi.fastutil.objects.ObjectCollection
 *  it.unimi.dsi.fastutil.objects.ObjectList
 *  java.awt.Font
 *  java.awt.Graphics2D
 *  java.awt.font.FontRenderContext
 *  java.awt.image.BufferedImage
 *  java.io.Closeable
 *  java.lang.Character
 *  java.lang.Exception
 *  java.lang.Float
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.Thread
 *  java.lang.ThreadLocal
 *  java.lang.Void
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.Map
 *  java.util.Random
 *  java.util.concurrent.Callable
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.ExecutorService
 *  java.util.concurrent.Executors
 *  java.util.concurrent.Future
 *  java.util.function.BiConsumer
 *  java.util.function.Consumer
 *  java.util.function.Function
 *  net.minecraft.class_10142
 *  net.minecraft.class_10156
 *  net.minecraft.class_287
 *  net.minecraft.class_289
 *  net.minecraft.class_290
 *  net.minecraft.class_293
 *  net.minecraft.class_293$class_5596
 *  net.minecraft.class_2960
 *  net.minecraft.class_4587
 *  net.minecraft.class_4587$class_4665
 *  net.minecraft.class_4588
 *  org.jetbrains.annotations.Nullable
 *  org.joml.Matrix4f
 *  ru.levin.manager.fontManager.RenderFonts$DrawEntry
 *  ru.levin.manager.fontManager.RenderFonts$Glyph
 *  ru.levin.manager.fontManager.RenderFonts$GlyphMap
 *  ru.levin.manager.fontManager.RenderFonts$GradientDrawEntry
 *  ru.levin.util.render.RenderUtil$render3D
 */
package ru.levin.manager.fontManager;

import com.mojang.blaze3d.systems.RenderSystem;
import it.unimi.dsi.fastutil.chars.Char2ObjectArrayMap;
import it.unimi.dsi.fastutil.chars.Char2ObjectMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectCollection;
import it.unimi.dsi.fastutil.objects.ObjectList;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.font.FontRenderContext;
import java.awt.image.BufferedImage;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import net.minecraft.class_10142;
import net.minecraft.class_10156;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4f;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.fontManager.RenderFonts;
import ru.levin.util.render.RenderUtil;

public class RenderFonts
implements Closeable,
IMinecraft {
    private static final ExecutorService ASYNC_WORKER = Executors.newSingleThreadExecutor();
    private static final float SCALE_FACTOR = 0.5f;
    private static final float INV_SCALE_FACTOR = 2.0f;
    private static final int COLOR_MASK_ALPHA = -16777216;
    private static final int COLOR_MASK_RED = 16711680;
    private static final int COLOR_MASK_GREEN = 65280;
    private static final int COLOR_MASK_BLUE = 255;
    private static final int COLOR_SHIFT_ALPHA = 24;
    private static final int COLOR_SHIFT_RED = 16;
    private static final int COLOR_SHIFT_GREEN = 8;
    private static final int COLOR_SHIFT_BLUE = 0;
    private static final float COLOR_DIVISOR = 255.0f;
    private static final float INV_COLOR_DIVISOR = 0.003921569f;
    private final Map<class_2960, ObjectList<DrawEntry>> GLYPH_PAGE_CACHE = new ConcurrentHashMap();
    private final List<GlyphMap> maps = new ArrayList();
    private final Char2ObjectMap<Glyph> allGlyphs = new Char2ObjectArrayMap();
    private final int charsPerPage;
    private final int padding;
    private final String prebakeGlyphs;
    private final float originalSize;
    private final FontRenderContext sharedFontRenderContext;
    private float cachedMaxHeight = 0.0f;
    private boolean heightDirty = true;
    private final Map<String, Float> widthCache = new ConcurrentHashMap();
    private static final int MAX_WIDTH_CACHE_SIZE = 1000;
    private Font font;
    private Future<Void> prebakeGlyphsFuture;
    private static final Char2ObjectMap<float[]> COLOR_CODES_FLOAT = new Char2ObjectArrayMap();
    private static final ThreadLocal<StringBuilder> STRING_BUILDER_POOL;
    private static final ThreadLocal<char[]> CHAR_ARRAY_BUFFER;

    public RenderFonts(Font font, float sizePx, int charsPerPage, int padding, String prebakeGlyphs) {
        this.originalSize = sizePx;
        this.charsPerPage = charsPerPage;
        this.padding = padding;
        this.prebakeGlyphs = prebakeGlyphs;
        BufferedImage tempImage = new BufferedImage(1, 1, 2);
        Graphics2D g = tempImage.createGraphics();
        this.sharedFontRenderContext = g.getFontRenderContext();
        g.dispose();
        this.initializeFont(font, sizePx);
    }

    public RenderFonts(Font font, float sizePx) {
        this(font, sizePx, 256, 5, null);
    }

    private void initializeFont(Font baseFont, float sizePx) {
        this.font = baseFont.deriveFont(sizePx);
        if (this.prebakeGlyphs != null && !this.prebakeGlyphs.isEmpty()) {
            this.prebakeGlyphsFuture = ASYNC_WORKER.submit(() -> {
                for (char c : this.prebakeGlyphs.toCharArray()) {
                    if (Thread.interrupted()) break;
                    this.locateGlyph(c);
                }
                return null;
            });
        }
    }

    public void drawLeftAligned(class_4587 ms, String text, float x, float y, int color) {
        this.render(ms, text, x, y, color, false);
    }

    public void drawRightAligned(class_4587 ms, String text, float x, float y, int color) {
        float width = this.getWidth(text);
        this.render(ms, text, x - width, y, color, false);
    }

    public void centeredDraw(class_4587 ms, String text, float x, float y, int color) {
        float width = this.getWidth(text);
        this.render(ms, text, x - width * 0.5f, y, color, false);
    }

    public float getWidth(String text) {
        if (text == null || text.isEmpty()) {
            return 0.0f;
        }
        Float cached = (Float)this.widthCache.get((Object)text);
        if (cached != null) {
            return cached.floatValue();
        }
        float width = 0.0f;
        char[] chars = this.getCharArray(text);
        int len = text.length();
        for (int i = 0; i < len; ++i) {
            char c = chars[i];
            if ((c == '\u00a7' || c == '&') && i + 1 < len) {
                ++i;
                continue;
            }
            Glyph glyph = this.locateGlyph(c);
            if (glyph == null) continue;
            width += (float)glyph.width() * 0.5f;
        }
        if (this.widthCache.size() < 1000) {
            this.widthCache.put((Object)text, (Object)Float.valueOf((float)width));
        }
        return width;
    }

    public float getHeight() {
        if (this.heightDirty) {
            float max = 0.0f;
            for (Glyph glyph : this.allGlyphs.values()) {
                float h;
                if (glyph == null || !((h = (float)glyph.height()) > max)) continue;
                max = h;
            }
            this.cachedMaxHeight = max * 0.5f;
            this.heightDirty = false;
        }
        return this.cachedMaxHeight;
    }

    public void drawClipped(class_4587 ms, String text, float maxWidth, float x, float y, int color) {
        if (text == null || text.isEmpty()) {
            return;
        }
        StringBuilder clipped = (StringBuilder)STRING_BUILDER_POOL.get();
        clipped.setLength(0);
        float width = 0.0f;
        char[] chars = this.getCharArray(text);
        int len = text.length();
        for (int i = 0; i < len; ++i) {
            char c = chars[i];
            if ((c == '\u00a7' || c == '&') && i + 1 < len) {
                ++i;
                continue;
            }
            Glyph glyph = this.locateGlyph(c);
            if (glyph == null) continue;
            float glyphWidth = (float)glyph.width() * 0.5f;
            if (width + glyphWidth > maxWidth) break;
            clipped.append(c);
            width += glyphWidth;
        }
        this.render(ms, clipped.toString(), x, y, color, false);
    }

    public List<String> splitTextToLines(String text, float maxWidth) {
        String[] words;
        ArrayList lines = new ArrayList();
        if (text == null || text.isEmpty()) {
            return lines;
        }
        StringBuilder currentLine = new StringBuilder();
        for (String word : words = text.split(" ")) {
            if (currentLine.length() > 0) {
                String testLine = String.valueOf((Object)currentLine) + " " + word;
                if (this.getWidth(testLine) <= maxWidth) {
                    currentLine.append(" ").append(word);
                    continue;
                }
                lines.add((Object)currentLine.toString());
                currentLine = new StringBuilder(word);
                continue;
            }
            if (this.getWidth(word) <= maxWidth) {
                currentLine.append(word);
                continue;
            }
            StringBuilder part = new StringBuilder();
            for (char c : word.toCharArray()) {
                if (this.getWidth(part.toString() + c) <= maxWidth) {
                    part.append(c);
                    continue;
                }
                lines.add((Object)part.toString());
                part = new StringBuilder("" + c);
            }
            currentLine = part;
        }
        if (currentLine.length() > 0) {
            lines.add((Object)currentLine.toString());
        }
        return lines;
    }

    private void render(class_4587 ms, String text, float x, float y, int color, boolean isGradient) {
        if (text == null || text.isEmpty()) {
            return;
        }
        if (this.prebakeGlyphsFuture != null && !this.prebakeGlyphsFuture.isDone()) {
            try {
                this.prebakeGlyphsFuture.get();
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        float a = (float)(color >>> 24 & 255) * 0.003921569f;
        float r = (float)(color >>> 16 & 255) * 0.003921569f;
        float g = (float)(color >>> 8 & 255) * 0.003921569f;
        float b = (float)(color & 255) * 0.003921569f;
        RenderSystem.setShaderColor((float)r, (float)g, (float)b, (float)a);
        ms.method_22903();
        ms.method_46416(x, y, 0.0f);
        ms.method_22905(0.5f, 0.5f, 1.0f);
        RenderUtil.enableRender();
        RenderSystem.setShader((class_10156)class_10142.field_53880);
        Matrix4f matrix4f = ms.method_23760().method_23761();
        Object2ObjectOpenHashMap localCache = new Object2ObjectOpenHashMap();
        this.GLYPH_PAGE_CACHE.forEach((arg_0, arg_1) -> RenderFonts.lambda$render$2((Map)localCache, arg_0, arg_1));
        this.GLYPH_PAGE_CACHE.clear();
        float cursorX = 0.0f;
        char[] chars = this.getCharArray(text);
        int len = text.length();
        for (int i = 0; i < len; ++i) {
            char c = chars[i];
            if (!(isGradient || c != '\u00a7' && c != '&' || i + 1 >= len)) {
                float[] col;
                char code;
                if ((col = (float[])COLOR_CODES_FLOAT.get(code = Character.toLowerCase((char)chars[++i]))) == null) continue;
                r = col[0];
                g = col[1];
                b = col[2];
                continue;
            }
            Glyph glyph = this.locateGlyph(c);
            if (glyph == null) continue;
            class_2960 tex = glyph.owner().bindToTexture;
            ((List)localCache.computeIfAbsent((Object)tex, k -> new ObjectArrayList())).add((Object)new DrawEntry(cursorX, 0.0f, r, g, b, glyph));
            cursorX += (float)glyph.width();
        }
        class_289 tessellator = IMinecraft.tessellator();
        localCache.forEach((identifier, entries) -> {
            RenderSystem.setShaderTexture((int)0, (class_2960)identifier);
            class_287 bufferBuilder = tessellator.method_60827(class_293.class_5596.field_27382, class_290.field_1575);
            for (DrawEntry entry : entries) {
                Glyph g2 = entry.toDraw;
                GlyphMap gm = g2.owner();
                float w = g2.width();
                float h = g2.height();
                float u1 = (float)g2.u() * gm.invWidth;
                float v1 = (float)g2.v() * gm.invHeight;
                float u2 = ((float)g2.u() + w) * gm.invWidth;
                float v2 = ((float)g2.v() + h) * gm.invHeight;
                bufferBuilder.method_22918(matrix4f, entry.atX, entry.atY + h, 0.0f).method_22913(u1, v2).method_22915(entry.r, entry.g, entry.b, a);
                bufferBuilder.method_22918(matrix4f, entry.atX + w, entry.atY + h, 0.0f).method_22913(u2, v2).method_22915(entry.r, entry.g, entry.b, a);
                bufferBuilder.method_22918(matrix4f, entry.atX + w, entry.atY, 0.0f).method_22913(u2, v1).method_22915(entry.r, entry.g, entry.b, a);
                bufferBuilder.method_22918(matrix4f, entry.atX, entry.atY, 0.0f).method_22913(u1, v1).method_22915(entry.r, entry.g, entry.b, a);
            }
            RenderUtil.render3D.endBuilding((class_287)bufferBuilder);
        });
        ms.method_22909();
        RenderUtil.disableRender();
        RenderSystem.setShaderColor((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
    }

    public void renderGradientText(class_4587 matrixStack, String text, float x, float y, int color1, int color2) {
        this.renderGradientInternal(matrixStack, text, x, y, color1, color2, 0.0f, false);
    }

    public void renderAnimatedGradientText(class_4587 matrixStack, String text, float x, float y, int color1, int color2, float time) {
        this.renderGradientInternal(matrixStack, text, x, y, color1, color2, time, true);
    }

    private void renderGradientInternal(class_4587 matrixStack, String text, float x, float y, int color1, int color2, float time, boolean animated) {
        if (text == null || text.isEmpty()) {
            return;
        }
        int length = text.length();
        if (length == 0) {
            return;
        }
        float rStart = (float)(color1 >>> 16 & 255) * 0.003921569f;
        float gStart = (float)(color1 >>> 8 & 255) * 0.003921569f;
        float bStart = (float)(color1 & 255) * 0.003921569f;
        float aStart = (float)(color1 >>> 24 & 255) * 0.003921569f;
        float rEnd = (float)(color2 >>> 16 & 255) * 0.003921569f;
        float gEnd = (float)(color2 >>> 8 & 255) * 0.003921569f;
        float bEnd = (float)(color2 & 255) * 0.003921569f;
        float aEnd = (float)(color2 >>> 24 & 255) * 0.003921569f;
        if (this.prebakeGlyphsFuture != null && !this.prebakeGlyphsFuture.isDone()) {
            try {
                this.prebakeGlyphsFuture.get();
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        matrixStack.method_22903();
        matrixStack.method_46416(x, y, 0.0f);
        matrixStack.method_22905(0.5f, 0.5f, 1.0f);
        RenderUtil.enableRender();
        RenderSystem.setShader((class_10156)class_10142.field_53880);
        Matrix4f matrix4f = matrixStack.method_23760().method_23761();
        Object2ObjectOpenHashMap textureMap = new Object2ObjectOpenHashMap();
        float cursorX = 0.0f;
        float invLength = length == 1 ? 0.0f : 1.0f / (float)(length - 1);
        char[] chars = this.getCharArray(text);
        for (int i = 0; i < length; ++i) {
            char c = chars[i];
            float t = (float)i * invLength;
            if (animated) {
                float tRaw = t + time % 1.0f;
                t = tRaw % 1.0f;
                t = t < 0.5f ? t * 2.0f : (1.0f - t) * 2.0f;
            }
            float r = rStart + (rEnd - rStart) * t;
            float g = gStart + (gEnd - gStart) * t;
            float b = bStart + (bEnd - bStart) * t;
            float a = aStart + (aEnd - aStart) * t;
            Glyph glyph = this.locateGlyph(c);
            if (glyph == null) continue;
            ((List)textureMap.computeIfAbsent((Object)glyph.owner().bindToTexture, k -> new ObjectArrayList())).add((Object)new GradientDrawEntry(cursorX, r, g, b, a, glyph));
            cursorX += (float)glyph.width();
        }
        class_289 tessellator = IMinecraft.tessellator();
        textureMap.forEach((texture, entries) -> {
            RenderSystem.setShaderTexture((int)0, (class_2960)texture);
            class_287 bufferBuilder = tessellator.method_60827(class_293.class_5596.field_27382, class_290.field_1575);
            for (GradientDrawEntry entry : entries) {
                Glyph glyph = entry.glyph;
                float w = glyph.width();
                float h = glyph.height();
                float u1 = (float)glyph.u() * glyph.owner().invWidth;
                float v1 = (float)glyph.v() * glyph.owner().invHeight;
                float u2 = ((float)glyph.u() + w) * glyph.owner().invWidth;
                float v2 = ((float)glyph.v() + h) * glyph.owner().invHeight;
                bufferBuilder.method_22918(matrix4f, entry.x, h, 0.0f).method_22913(u1, v2).method_22915(entry.r, entry.g, entry.b, entry.a);
                bufferBuilder.method_22918(matrix4f, entry.x + w, h, 0.0f).method_22913(u2, v2).method_22915(entry.r, entry.g, entry.b, entry.a);
                bufferBuilder.method_22918(matrix4f, entry.x + w, 0.0f, 0.0f).method_22913(u2, v1).method_22915(entry.r, entry.g, entry.b, entry.a);
                bufferBuilder.method_22918(matrix4f, entry.x, 0.0f, 0.0f).method_22913(u1, v1).method_22915(entry.r, entry.g, entry.b, entry.a);
            }
            RenderUtil.render3D.endBuilding((class_287)bufferBuilder);
        });
        matrixStack.method_22909();
        RenderUtil.disableRender();
        RenderSystem.setShaderColor((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
    }

    @Nullable
    private Glyph locateGlyph(char glyphChar) {
        Glyph existing = (Glyph)this.allGlyphs.get(glyphChar);
        if (existing != null) {
            return existing;
        }
        Glyph newGlyph = this.createGlyph(glyphChar);
        if (newGlyph != null) {
            this.allGlyphs.put(glyphChar, (Object)newGlyph);
            this.heightDirty = true;
        }
        return newGlyph;
    }

    @Nullable
    private Glyph createGlyph(char glyphChar) {
        for (GlyphMap map : this.maps) {
            if (!map.contains(glyphChar)) continue;
            return map.getGlyph(glyphChar);
        }
        int base = this.charsPerPage * (glyphChar / this.charsPerPage);
        String id = RenderFonts.generateRandomId(16);
        GlyphMap newMap = new GlyphMap(this, (char)base, (char)(base + this.charsPerPage), this.font, class_2960.method_60655((String)"font", (String)("temp/" + id)), this.padding, this.sharedFontRenderContext);
        this.maps.add((Object)newMap);
        return newMap.getGlyph(glyphChar);
    }

    private char[] getCharArray(String text) {
        char[] buffer = (char[])CHAR_ARRAY_BUFFER.get();
        int len = text.length();
        if (len > buffer.length) {
            buffer = new char[len];
            CHAR_ARRAY_BUFFER.set((Object)buffer);
        }
        text.getChars(0, len, buffer, 0);
        return buffer;
    }

    private static String generateRandomId(int length) {
        Random random = new Random();
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; ++i) {
            sb.append((char)(97 + random.nextInt(26)));
        }
        return sb.toString();
    }

    public void close() {
        try {
            if (this.prebakeGlyphsFuture != null && !this.prebakeGlyphsFuture.isDone() && !this.prebakeGlyphsFuture.isCancelled()) {
                this.prebakeGlyphsFuture.cancel(true);
                this.prebakeGlyphsFuture.get();
                this.prebakeGlyphsFuture = null;
            }
            this.maps.forEach(GlyphMap::destroy);
            this.maps.clear();
            this.allGlyphs.clear();
            this.GLYPH_PAGE_CACHE.clear();
            this.widthCache.clear();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private static /* synthetic */ void lambda$render$2(Map localCache, class_2960 key, ObjectList value) {
        localCache.put((Object)key, (Object)new ObjectArrayList(value));
    }

    static {
        COLOR_CODES_FLOAT.put('0', (Object)new float[]{0.0f, 0.0f, 0.0f});
        COLOR_CODES_FLOAT.put('1', (Object)new float[]{0.0f, 0.0f, 0.6666667f});
        COLOR_CODES_FLOAT.put('2', (Object)new float[]{0.0f, 0.6666667f, 0.0f});
        COLOR_CODES_FLOAT.put('3', (Object)new float[]{0.0f, 0.6666667f, 0.6666667f});
        COLOR_CODES_FLOAT.put('4', (Object)new float[]{0.6666667f, 0.0f, 0.0f});
        COLOR_CODES_FLOAT.put('5', (Object)new float[]{0.6666667f, 0.0f, 0.6666667f});
        COLOR_CODES_FLOAT.put('6', (Object)new float[]{1.0f, 0.6666667f, 0.0f});
        COLOR_CODES_FLOAT.put('7', (Object)new float[]{0.6666667f, 0.6666667f, 0.6666667f});
        COLOR_CODES_FLOAT.put('8', (Object)new float[]{0.33333334f, 0.33333334f, 0.33333334f});
        COLOR_CODES_FLOAT.put('9', (Object)new float[]{0.33333334f, 0.33333334f, 1.0f});
        COLOR_CODES_FLOAT.put('a', (Object)new float[]{0.33333334f, 1.0f, 0.33333334f});
        COLOR_CODES_FLOAT.put('b', (Object)new float[]{0.33333334f, 1.0f, 1.0f});
        COLOR_CODES_FLOAT.put('c', (Object)new float[]{1.0f, 0.33333334f, 0.33333334f});
        COLOR_CODES_FLOAT.put('d', (Object)new float[]{1.0f, 0.33333334f, 1.0f});
        COLOR_CODES_FLOAT.put('e', (Object)new float[]{1.0f, 1.0f, 0.33333334f});
        COLOR_CODES_FLOAT.put('f', (Object)new float[]{1.0f, 1.0f, 1.0f});
        STRING_BUILDER_POOL = ThreadLocal.withInitial(StringBuilder::new);
        CHAR_ARRAY_BUFFER = ThreadLocal.withInitial(() -> new char[1024]);
    }
}

