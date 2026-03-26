/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.platform.GlStateManager
 *  com.mojang.blaze3d.platform.GlStateManager$class_4534
 *  com.mojang.blaze3d.platform.GlStateManager$class_4535
 *  com.mojang.blaze3d.systems.RenderSystem
 *  java.lang.Float
 *  java.lang.Object
 *  java.lang.Record
 *  java.lang.String
 *  java.lang.UnsupportedOperationException
 *  java.lang.invoke.MethodHandle
 *  java.lang.runtime.ObjectMethods
 *  java.util.ArrayList
 *  java.util.HashMap
 *  java.util.LinkedHashSet
 *  java.util.List
 *  java.util.Map
 *  java.util.Set
 *  java.util.function.Consumer
 *  java.util.function.Function
 *  java.util.function.Predicate
 *  java.util.stream.Collector
 *  java.util.stream.Collectors
 *  java.util.stream.Stream
 *  net.minecraft.class_10142
 *  net.minecraft.class_10156
 *  net.minecraft.class_2338
 *  net.minecraft.class_238
 *  net.minecraft.class_2382
 *  net.minecraft.class_243
 *  net.minecraft.class_259
 *  net.minecraft.class_259$class_260
 *  net.minecraft.class_265
 *  net.minecraft.class_286
 *  net.minecraft.class_287
 *  net.minecraft.class_289
 *  net.minecraft.class_290
 *  net.minecraft.class_293
 *  net.minecraft.class_293$class_5596
 *  net.minecraft.class_2960
 *  net.minecraft.class_310
 *  net.minecraft.class_3532
 *  net.minecraft.class_3545
 *  net.minecraft.class_4587
 *  net.minecraft.class_4587$class_4665
 *  net.minecraft.class_4588
 *  net.minecraft.class_4604
 *  net.minecraft.class_761
 *  net.minecraft.class_9801
 *  org.jetbrains.annotations.NotNull
 *  org.joml.Matrix4f
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 *  org.joml.Vector4i
 *  org.lwjgl.opengl.GL11
 */
package ru.levin.util.render;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.class_10142;
import net.minecraft.class_10156;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_286;
import net.minecraft.class_287;
import net.minecraft.class_289;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3545;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4604;
import net.minecraft.class_761;
import net.minecraft.class_9801;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4i;
import org.lwjgl.opengl.GL11;
import ru.levin.events.impl.render.EventRender3D;
import ru.levin.manager.IMinecraft;
import ru.levin.util.render.ColorUtilTest;

public final class Render3DUtil
implements IMinecraft {
    private static final Map<class_265, class_3545<List<class_238>, List<Line>>> SHAPE_OUTLINES = new HashMap();
    private static final Map<class_265, List<class_238>> SHAPE_BOXES = new HashMap();
    public static final List<Texture> TEXTURE_DEPTH = new ArrayList();
    public static final List<Texture> TEXTURE = new ArrayList();
    public static final List<Line> LINE_DEPTH = new ArrayList();
    public static final List<Line> LINE = new ArrayList();
    public static final List<Quad> QUAD_DEPTH = new ArrayList();
    public static final List<Quad> QUAD = new ArrayList();
    public static class_4587.class_4665 lastWorldSpaceMatrix = new class_4587().method_23760();
    public static Matrix4f lastProjMat = new Matrix4f();

    public static void onWorldRender(EventRender3D e) {
        class_287 buffer;
        Set widths;
        Set identifiers;
        if (!TEXTURE.isEmpty()) {
            identifiers = (Set)TEXTURE.stream().map(texture -> texture.id).collect(Collectors.toCollection(LinkedHashSet::new));
            RenderSystem.enableBlend();
            RenderSystem.blendFunc((GlStateManager.class_4535)GlStateManager.class_4535.SRC_ALPHA, (GlStateManager.class_4534)GlStateManager.class_4534.ONE_MINUS_CONSTANT_ALPHA);
            identifiers.forEach(id -> {
                RenderSystem.setShaderTexture((int)0, (class_2960)id);
                RenderSystem.setShader((class_10156)class_10142.field_53880);
                class_287 buffer = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1575);
                TEXTURE.stream().filter(texture -> texture.id.equals((Object)id)).forEach(tex -> Render3DUtil.quadTexture(tex.entry, buffer, tex.x, tex.y, tex.width, tex.height, tex.color));
                class_286.method_43433((class_9801)buffer.method_60800());
            });
            RenderSystem.disableBlend();
            TEXTURE.clear();
        }
        if (!TEXTURE_DEPTH.isEmpty()) {
            identifiers = (Set)TEXTURE_DEPTH.stream().map(texture -> texture.id).collect(Collectors.toCollection(LinkedHashSet::new));
            RenderSystem.enableBlend();
            RenderSystem.enableDepthTest();
            RenderSystem.depthMask((boolean)false);
            RenderSystem.blendFunc((GlStateManager.class_4535)GlStateManager.class_4535.SRC_ALPHA, (GlStateManager.class_4534)GlStateManager.class_4534.ONE_MINUS_CONSTANT_ALPHA);
            identifiers.forEach(id -> {
                RenderSystem.setShaderTexture((int)0, (class_2960)id);
                RenderSystem.setShader((class_10156)class_10142.field_53880);
                class_287 buffer = class_289.method_1348().method_60827(class_293.class_5596.field_27382, class_290.field_1575);
                TEXTURE_DEPTH.stream().filter(texture -> texture.id.equals((Object)id)).forEach(tex -> Render3DUtil.quadTexture(tex.entry, buffer, tex.x, tex.y, tex.width, tex.height, tex.color));
                class_286.method_43433((class_9801)buffer.method_60800());
            });
            RenderSystem.depthMask((boolean)true);
            RenderSystem.disableBlend();
            TEXTURE_DEPTH.clear();
        }
        if (!LINE.isEmpty()) {
            GL11.glEnable((int)2881);
            widths = (Set)LINE.stream().map(line -> Float.valueOf((float)line.width)).collect(Collectors.toCollection(LinkedHashSet::new));
            RenderSystem.enableBlend();
            RenderSystem.disableCull();
            RenderSystem.disableDepthTest();
            RenderSystem.blendFunc((GlStateManager.class_4535)GlStateManager.class_4535.SRC_ALPHA, (GlStateManager.class_4534)GlStateManager.class_4534.ONE_MINUS_CONSTANT_ALPHA);
            RenderSystem.setShader((class_10156)class_10142.field_53864);
            widths.forEach(width -> {
                RenderSystem.lineWidth((float)width.floatValue());
                class_287 buffer = IMinecraft.tessellator().method_60827(class_293.class_5596.field_27377, class_290.field_29337);
                LINE.stream().filter(line -> line.width == width.floatValue()).forEach(line -> Render3DUtil.vertexLine(line.entry, (class_4588)buffer, line.start.method_46409(), line.end.method_46409(), line.colorStart, line.colorEnd));
                class_286.method_43433((class_9801)buffer.method_60800());
            });
            RenderSystem.enableDepthTest();
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
            LINE.clear();
            GL11.glDisable((int)2881);
        }
        if (!QUAD.isEmpty()) {
            RenderSystem.enableBlend();
            RenderSystem.disableCull();
            RenderSystem.disableDepthTest();
            RenderSystem.blendFunc((GlStateManager.class_4535)GlStateManager.class_4535.SRC_ALPHA, (GlStateManager.class_4534)GlStateManager.class_4534.ONE_MINUS_CONSTANT_ALPHA);
            RenderSystem.setShader((class_10156)class_10142.field_53876);
            buffer = IMinecraft.tessellator().method_60827(class_293.class_5596.field_27382, class_290.field_1576);
            QUAD.forEach(quad -> Render3DUtil.vertexQuad(quad.entry, (class_4588)buffer, quad.x, quad.y, quad.w, quad.z, quad.color));
            class_286.method_43433((class_9801)buffer.method_60800());
            RenderSystem.enableDepthTest();
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
            QUAD.clear();
        }
        if (!LINE_DEPTH.isEmpty()) {
            GL11.glEnable((int)2881);
            widths = (Set)LINE_DEPTH.stream().map(line -> Float.valueOf((float)line.width)).collect(Collectors.toCollection(LinkedHashSet::new));
            RenderSystem.enableBlend();
            RenderSystem.disableCull();
            RenderSystem.enableDepthTest();
            RenderSystem.depthMask((boolean)false);
            RenderSystem.blendFunc((GlStateManager.class_4535)GlStateManager.class_4535.SRC_ALPHA, (GlStateManager.class_4534)GlStateManager.class_4534.ONE_MINUS_CONSTANT_ALPHA);
            RenderSystem.setShader((class_10156)class_10142.field_53864);
            widths.forEach(width -> {
                RenderSystem.lineWidth((float)width.floatValue());
                class_287 buffer = IMinecraft.tessellator().method_60827(class_293.class_5596.field_27377, class_290.field_29337);
                LINE_DEPTH.stream().filter(line -> line.width == width.floatValue()).forEach(line -> Render3DUtil.vertexLine(line.entry, (class_4588)buffer, line.start.method_46409(), line.end.method_46409(), line.colorStart, line.colorEnd));
                class_286.method_43433((class_9801)buffer.method_60800());
            });
            RenderSystem.depthMask((boolean)true);
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
            LINE_DEPTH.clear();
            GL11.glDisable((int)2881);
        }
        if (!QUAD_DEPTH.isEmpty()) {
            RenderSystem.enableBlend();
            RenderSystem.disableCull();
            RenderSystem.enableDepthTest();
            RenderSystem.blendFunc((GlStateManager.class_4535)GlStateManager.class_4535.SRC_ALPHA, (GlStateManager.class_4534)GlStateManager.class_4534.ONE_MINUS_CONSTANT_ALPHA);
            RenderSystem.setShader((class_10156)class_10142.field_53876);
            buffer = IMinecraft.tessellator().method_60827(class_293.class_5596.field_27382, class_290.field_1576);
            QUAD_DEPTH.forEach(quad -> Render3DUtil.vertexQuad(quad.entry, (class_4588)buffer, quad.x, quad.y, quad.w, quad.z, quad.color));
            class_286.method_43433((class_9801)buffer.method_60800());
            RenderSystem.enableCull();
            RenderSystem.disableBlend();
            QUAD_DEPTH.clear();
        }
    }

    public static void drawShape(class_2338 blockPos, class_265 voxelShape, int color, float width) {
        Render3DUtil.drawShape(blockPos, voxelShape, color, width, true, false);
    }

    public static boolean canSee(class_238 box) {
        class_4604 frustum = Render3DUtil.mc.field_1769.method_62222();
        return box != null && frustum != null && frustum.method_23093(box);
    }

    public static void drawShape(class_2338 blockPos, class_265 voxelShape, int color, float width, boolean fill, boolean depth) {
        if (SHAPE_BOXES.containsKey((Object)voxelShape)) {
            ((List)SHAPE_BOXES.get((Object)voxelShape)).forEach(box -> {
                if (Render3DUtil.canSee(box = box.method_996(blockPos))) {
                    Render3DUtil.drawBox(box, color, width, true, fill, depth);
                }
            });
            return;
        }
        SHAPE_BOXES.put((Object)voxelShape, (Object)voxelShape.method_1090());
    }

    public static void drawShapeAlternative(class_2338 blockPos, class_265 voxelShape, int color, float width, boolean fill, boolean depth) {
        class_243 vec3d = class_243.method_24954((class_2382)blockPos);
        if (SHAPE_OUTLINES.containsKey((Object)voxelShape)) {
            class_3545 pair = (class_3545)SHAPE_OUTLINES.get((Object)voxelShape);
            if (fill) {
                ((List)pair.method_15442()).forEach(box -> Render3DUtil.drawBox(box.method_997(vec3d), color, width, false, true, depth));
            }
            ((List)pair.method_15441()).forEach(line -> Render3DUtil.drawLine(line.start.method_1019(vec3d), line.end.method_1019(vec3d), color, width, depth));
            return;
        }
        ArrayList lines = new ArrayList();
        voxelShape.method_1104((arg_0, arg_1, arg_2, arg_3, arg_4, arg_5) -> Render3DUtil.lambda$drawShapeAlternative$21((List)lines, arg_0, arg_1, arg_2, arg_3, arg_4, arg_5));
        SHAPE_OUTLINES.put((Object)voxelShape, (Object)new class_3545((Object)voxelShape.method_1090(), (Object)lines));
    }

    public static void drawBox(class_238 box, int color, float width) {
        Render3DUtil.drawBox(box, color, width, true, true, false);
    }

    public static void drawBox(class_238 box, int color, float width, boolean line, boolean fill, boolean depth) {
        Render3DUtil.drawBox(null, box, color, width, line, fill, depth);
    }

    public static void drawBox(class_4587.class_4665 entry, class_238 box, int color, float width, boolean line, boolean fill, boolean depth) {
        box = box.method_1014(0.001);
        double x1 = box.field_1323;
        double y1 = box.field_1322;
        double z1 = box.field_1321;
        double x2 = box.field_1320;
        double y2 = box.field_1325;
        double z2 = box.field_1324;
        if (fill) {
            int fillColor = ColorUtilTest.multAlpha(color, 0.1f);
            Render3DUtil.drawQuad(entry, new class_243(x1, y1, z1), new class_243(x2, y1, z1), new class_243(x2, y1, z2), new class_243(x1, y1, z2), fillColor, depth);
            Render3DUtil.drawQuad(entry, new class_243(x1, y1, z1), new class_243(x1, y2, z1), new class_243(x2, y2, z1), new class_243(x2, y1, z1), fillColor, depth);
            Render3DUtil.drawQuad(entry, new class_243(x2, y1, z1), new class_243(x2, y2, z1), new class_243(x2, y2, z2), new class_243(x2, y1, z2), fillColor, depth);
            Render3DUtil.drawQuad(entry, new class_243(x1, y1, z2), new class_243(x2, y1, z2), new class_243(x2, y2, z2), new class_243(x1, y2, z2), fillColor, depth);
            Render3DUtil.drawQuad(entry, new class_243(x1, y1, z1), new class_243(x1, y1, z2), new class_243(x1, y2, z2), new class_243(x1, y2, z1), fillColor, depth);
            Render3DUtil.drawQuad(entry, new class_243(x1, y2, z1), new class_243(x1, y2, z2), new class_243(x2, y2, z2), new class_243(x2, y2, z1), fillColor, depth);
        }
        if (line) {
            Render3DUtil.drawLine(entry, x1, y1, z1, x2, y1, z1, color, width, depth);
            Render3DUtil.drawLine(entry, x2, y1, z1, x2, y1, z2, color, width, depth);
            Render3DUtil.drawLine(entry, x2, y1, z2, x1, y1, z2, color, width, depth);
            Render3DUtil.drawLine(entry, x1, y1, z2, x1, y1, z1, color, width, depth);
            Render3DUtil.drawLine(entry, x1, y1, z2, x1, y2, z2, color, width, depth);
            Render3DUtil.drawLine(entry, x1, y1, z1, x1, y2, z1, color, width, depth);
            Render3DUtil.drawLine(entry, x2, y1, z2, x2, y2, z2, color, width, depth);
            Render3DUtil.drawLine(entry, x2, y1, z1, x2, y2, z1, color, width, depth);
            Render3DUtil.drawLine(entry, x1, y2, z1, x2, y2, z1, color, width, depth);
            Render3DUtil.drawLine(entry, x2, y2, z1, x2, y2, z2, color, width, depth);
            Render3DUtil.drawLine(entry, x2, y2, z2, x1, y2, z2, color, width, depth);
            Render3DUtil.drawLine(entry, x1, y2, z2, x1, y2, z1, color, width, depth);
        }
    }

    public static void vertexLine(class_4587 matrices, class_4588 buffer, class_243 start, class_243 end, int startColor, int endColor) {
        Render3DUtil.vertexLine(matrices.method_23760(), buffer, start.method_46409(), end.method_46409(), startColor, endColor);
    }

    public static void vertexLine(class_4587.class_4665 entry, class_4588 buffer, Vector3f start, Vector3f end, int startColor, int endColor) {
        if (entry == null) {
            entry = lastWorldSpaceMatrix;
        }
        Vector3f vec = Render3DUtil.getNormal(start, end);
        buffer.method_61032(entry, start).method_39415(startColor).method_61959(entry, vec);
        buffer.method_61032(entry, end).method_39415(endColor).method_61959(entry, vec);
    }

    public static void vertexQuad(class_4587.class_4665 entry, class_4588 buffer, class_243 vec1, class_243 vec2, class_243 vec3, class_243 vec4, int color) {
        Render3DUtil.vertexQuad(entry, buffer, vec1.method_46409(), vec2.method_46409(), vec3.method_46409(), vec4.method_46409(), color);
    }

    public static void vertexQuad(class_4587.class_4665 entry, class_4588 buffer, Vector3f vec1, Vector3f vec2, Vector3f vec3, Vector3f vec4, int color) {
        if (entry == null) {
            entry = lastWorldSpaceMatrix;
        }
        buffer.method_61032(entry, vec1).method_39415(color);
        buffer.method_61032(entry, vec2).method_39415(color);
        buffer.method_61032(entry, vec3).method_39415(color);
        buffer.method_61032(entry, vec4).method_39415(color);
    }

    public static void quadTexture(class_4587.class_4665 entry, class_287 buffer, float x, float y, float width, float height, Vector4i color) {
        buffer.method_56824(entry, x, y + height, 0.0f).method_22913(0.0f, 0.0f).method_39415(color.x);
        buffer.method_56824(entry, x + width, y + height, 0.0f).method_22913(0.0f, 1.0f).method_39415(color.y);
        buffer.method_56824(entry, x + width, y, 0.0f).method_22913(1.0f, 1.0f).method_39415(color.w);
        buffer.method_56824(entry, x, y, 0.0f).method_22913(1.0f, 0.0f).method_39415(color.z);
    }

    @NotNull
    public static Vector3f getNormal(Vector3f start, Vector3f end) {
        Vector3f normal = new Vector3f((Vector3fc)start).sub((Vector3fc)end);
        float sqrt = class_3532.method_15355((float)normal.lengthSquared());
        return normal.div(sqrt);
    }

    public static void drawLine(class_4587.class_4665 entry, double minX, double minY, double minZ, double maxX, double maxY, double maxZ, int color, float width, boolean depth) {
        Render3DUtil.drawLine(entry, new class_243(minX, minY, minZ), new class_243(maxX, maxY, maxZ), color, color, width, depth);
    }

    public static void drawLine(class_243 start, class_243 end, int color, float width, boolean depth) {
        Render3DUtil.drawLine(null, start, end, color, color, width, depth);
    }

    public static void drawLine(class_4587.class_4665 entry, class_243 start, class_243 end, int colorStart, int colorEnd, float width, boolean depth) {
        Line line = new Line(entry, start, end, colorStart, colorEnd, width);
        if (depth) {
            LINE_DEPTH.add((Object)line);
        } else {
            LINE.add((Object)line);
        }
    }

    public static void drawQuad(class_243 x, class_243 y, class_243 w, class_243 z, int color, boolean depth) {
        Render3DUtil.drawQuad(null, x, y, w, z, color, depth);
    }

    public static void drawQuad(class_4587.class_4665 entry, class_243 x, class_243 y, class_243 w, class_243 z, int color, boolean depth) {
        Quad quad = new Quad(entry, x, y, w, z, color);
        if (depth) {
            QUAD_DEPTH.add((Object)quad);
        } else {
            QUAD.add((Object)quad);
        }
    }

    public static void drawTexture(class_4587.class_4665 entry, class_2960 id, float x, float y, float width, float height, Vector4i color, boolean depth) {
        Texture texture = new Texture(entry, id, x, y, width, height, color);
        if (depth) {
            TEXTURE_DEPTH.add((Object)texture);
        } else {
            TEXTURE.add((Object)texture);
        }
    }

    private Render3DUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    public static void setLastWorldSpaceMatrix(class_4587.class_4665 lastWorldSpaceMatrix) {
        Render3DUtil.lastWorldSpaceMatrix = lastWorldSpaceMatrix;
    }

    public static void setLastProjMat(Matrix4f lastProjMat) {
        Render3DUtil.lastProjMat = lastProjMat;
    }

    private static /* synthetic */ void lambda$drawShapeAlternative$21(List lines, double minX, double minY, double minZ, double maxX, double maxY, double maxZ) {
        lines.add((Object)new Line(null, new class_243(minX, minY, minZ), new class_243(maxX, maxY, maxZ), 0, 0, 0.0f));
    }

    public static final class Line
    extends Record {
        private final class_4587.class_4665 entry;
        private final class_243 start;
        private final class_243 end;
        private final int colorStart;
        private final int colorEnd;
        private final float width;

        public Line(class_4587.class_4665 entry, class_243 start, class_243 end, int colorStart, int colorEnd, float width) {
            this.entry = entry;
            this.start = start;
            this.end = end;
            this.colorStart = colorStart;
            this.colorEnd = colorEnd;
            this.width = width;
        }

        public final String toString() {
            return ObjectMethods.bootstrap(new MethodHandle[]{Line.class, "entry;start;end;colorStart;colorEnd;width", }
        java.lang.ClassCastException: org.benf.cfr.reader.entities.d.e cannot be cast to org.benf.cfr.reader.entities.d.l
        
        