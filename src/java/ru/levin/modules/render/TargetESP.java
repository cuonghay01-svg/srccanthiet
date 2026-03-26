/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.platform.GlStateManager
 *  com.mojang.blaze3d.platform.GlStateManager$class_4534
 *  com.mojang.blaze3d.platform.GlStateManager$class_4535
 *  com.mojang.blaze3d.systems.RenderSystem
 *  java.awt.Color
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  net.minecraft.class_10142
 *  net.minecraft.class_10156
 *  net.minecraft.class_1297
 *  net.minecraft.class_1309
 *  net.minecraft.class_2350
 *  net.minecraft.class_2350$class_2352
 *  net.minecraft.class_243
 *  net.minecraft.class_287
 *  net.minecraft.class_290
 *  net.minecraft.class_293
 *  net.minecraft.class_293$class_5596
 *  net.minecraft.class_2960
 *  net.minecraft.class_310
 *  net.minecraft.class_3532
 *  net.minecraft.class_4050
 *  net.minecraft.class_4184
 *  net.minecraft.class_4587
 *  net.minecraft.class_4587$class_4665
 *  net.minecraft.class_4588
 *  net.minecraft.class_746
 *  net.minecraft.class_757
 *  net.minecraft.class_7833
 *  net.minecraft.class_9779
 *  org.joml.Matrix4f
 *  org.joml.Quaternionf
 */
package ru.levin.modules.render;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import net.minecraft.class_10142;
import net.minecraft.class_10156;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_287;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4050;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_746;
import net.minecraft.class_757;
import net.minecraft.class_7833;
import net.minecraft.class_9779;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import ru.levin.events.Event;
import ru.levin.events.impl.render.EventRender3D;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.Manager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.Type;
import ru.levin.modules.combat.AttackAura;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.util.animations.impl.EaseInOutQuad;
import ru.levin.util.color.ColorUtil;
import ru.levin.util.math.MathUtil;
import ru.levin.util.math.RayTraceUtil;
import ru.levin.util.render.RenderUtil;
import ru.levin.util.render.providers.ResourceProvider;

@FunctionAnnotation(name="TargetESP", desc="\u041a\u0440\u0430\u0441\u0438\u0432\u044b\u0439 \u0443\u043a\u0430\u0437\u0430\u0442\u0435\u043b\u044c \u043d\u0430 \u0432\u0430\u0448\u0435\u043c \u043f\u0440\u043e\u0442\u0438\u0432\u043d\u0438\u043a\u0435", type=Type.Render)
public class TargetESP
extends Function {
    private final ModeSetting mode = new ModeSetting("\u041c\u043e\u0434", "\u041f\u0440\u0438\u0437\u0440\u0430\u043a\u0438", "\u041c\u0430\u0440\u043a\u0435\u0440", "\u041c\u0430\u0440\u043a\u0435\u04402", "\u041f\u0440\u0438\u0437\u0440\u0430\u043a\u0438", "\u041a\u0440\u0443\u0436\u043e\u043a");
    private final float[] SCALE_CACHE = new float[101];
    private final EaseInOutQuad animation = new EaseInOutQuad(800, 1.0);
    private class_1297 lastTarget = null;
    private double scale = 0.0;

    public TargetESP() {
        this.addSettings(this.mode);
        for (int i = 0; i <= 100; ++i) {
            this.SCALE_CACHE[i] = Math.max((float)(0.28f * ((float)i / 100.0f)), (float)0.2f);
        }
    }

    @Override
    public void onEvent(Event event) {
        if (!(event instanceof EventRender3D)) {
            return;
        }
        EventRender3D renderEvent = (EventRender3D)event;
        class_1309 currentTarget = Manager.FUNCTION_MANAGER.attackAura.target;
        if (!(currentTarget == null || this.lastTarget != null && this.lastTarget.equals((Object)currentTarget))) {
            this.animation.setDirection(class_2350.class_2352.field_11056);
        } else if (currentTarget == null) {
            this.animation.setDirection(class_2350.class_2352.field_11060);
        }
        this.lastTarget = currentTarget;
        if (currentTarget != null) {
            if (this.mode.is("\u041c\u0430\u0440\u043a\u0435\u0440") || this.mode.is("\u041c\u0430\u0440\u043a\u0435\u04402")) {
                this.render((class_1297)currentTarget);
            } else if (this.mode.is("\u041f\u0440\u0438\u0437\u0440\u0430\u043a\u0438")) {
                this.renderGhosts(14, 8, 1.8f, 3.0f, (class_1297)currentTarget);
            } else if (this.mode.is("\u041a\u0440\u0443\u0436\u043e\u043a")) {
                this.cicle((class_1297)currentTarget, renderEvent.getMatrixStack(), renderEvent.getDeltatick().method_60637(true));
            }
        }
    }

    @Override
    public void onDisable() {
        super.onDisable();
    }

    public void renderGhosts(int espLength, int factor, float shaking, float amplitude, class_1297 target) {
        if (target == null) {
            return;
        }
        class_4184 camera = TargetESP.mc.field_1773.method_19418();
        if (camera == null) {
            return;
        }
        float hitProgress = RayTraceUtil.getHitProgress(target);
        float delta = mc.method_61966().method_60637(true);
        class_243 camPos = camera.method_19326();
        double tX = MathUtil.interpolate(target.field_6014, target.method_23317(), delta) - camPos.field_1352;
        double tY = MathUtil.interpolate(target.field_6036, target.method_23318(), delta) - camPos.field_1351;
        double tZ = MathUtil.interpolate(target.field_5969, target.method_23321(), delta) - camPos.field_1350;
        float age = MathUtil.interpolateFloat((float)(target.field_6012 - 1), (float)target.field_6012, delta);
        boolean canSee = TargetESP.mc.field_1724.method_6057(target);
        RenderUtil.enableRender(GlStateManager.class_4535.SRC_ALPHA, GlStateManager.class_4534.ONE);
        RenderSystem.setShaderTexture((int)0, (class_2960)ResourceProvider.firefly);
        RenderSystem.setShader((class_10156)class_10142.field_53880);
        if (canSee) {
            RenderSystem.enableDepthTest();
            RenderSystem.depthMask((boolean)false);
        } else {
            RenderSystem.disableDepthTest();
        }
        class_287 buffer = IMinecraft.tessellator().method_60827(class_293.class_5596.field_27382, class_290.field_1575);
        float pitch = camera.method_19329();
        float yaw = camera.method_19330();
        float ghostAlpha = (float)this.animation.getOutput();
        for (int j = 0; j < 3; ++j) {
            for (int i = 0; i <= espLength; ++i) {
                float offset = (float)i / (float)espLength;
                double radians = Math.toRadians((double)((((float)i / 1.5f + age) * (float)factor + (float)(j * 120)) % (float)(factor * 360)));
                double sinQuad = Math.sin((double)(Math.toRadians((double)(age * 2.5f + (float)(i * (j + 1)))) * (double)amplitude)) / (double)shaking;
                class_4587 matrices = new class_4587();
                matrices.method_22907(class_7833.field_40714.rotationDegrees(pitch));
                matrices.method_22907(class_7833.field_40716.rotationDegrees(yaw + 180.0f));
                matrices.method_22904(tX + Math.cos((double)radians) * (double)target.method_17681(), tY + 1.0 + sinQuad, tZ + Math.sin((double)radians) * (double)target.method_17681());
                matrices.method_22907(class_7833.field_40716.rotationDegrees(-yaw));
                matrices.method_22907(class_7833.field_40714.rotationDegrees(pitch));
                Matrix4f matrix = matrices.method_23760().method_23761();
                int baseColor = hitProgress > 0.0f ? Color.RED.getRGB() : ColorUtil.getColorStyle((int)(180.0f * offset));
                int color = RenderUtil.applyOpacity(baseColor, offset * ghostAlpha);
                float scale = this.SCALE_CACHE[Math.min((int)((int)(offset * 100.0f)), (int)100)];
                buffer.method_22918(matrix, -scale, scale, 0.0f).method_22913(0.0f, 1.0f).method_39415(color);
                buffer.method_22918(matrix, scale, scale, 0.0f).method_22913(1.0f, 1.0f).method_39415(color);
                buffer.method_22918(matrix, scale, -scale, 0.0f).method_22913(1.0f, 0.0f).method_39415(color);
                buffer.method_22918(matrix, -scale, -scale, 0.0f).method_22913(0.0f, 0.0f).method_39415(color);
            }
        }
        RenderUtil.render3D.endBuilding(buffer);
        if (canSee) {
            RenderSystem.depthMask((boolean)true);
            RenderSystem.disableDepthTest();
        } else {
            RenderSystem.enableDepthTest();
        }
        RenderSystem.disableBlend();
    }

    private void cicle(class_1297 target, class_4587 matrices, float tickDelta) {
        class_243 camPos = TargetESP.mc.field_1773.method_19418().method_19326();
        double x = class_3532.method_16436((double)tickDelta, (double)target.field_6038, (double)target.method_23317()) - camPos.field_1352;
        double z = class_3532.method_16436((double)tickDelta, (double)target.field_5989, (double)target.method_23321()) - camPos.field_1350;
        double y = class_3532.method_16436((double)tickDelta, (double)target.field_5971, (double)target.method_23318()) - camPos.field_1351 + Math.min((double)(Math.sin((double)((double)System.currentTimeMillis() / 400.0)) + 0.95), (double)target.method_17682());
        TargetESP.disableDepth();
        RenderUtil.enableRender(GlStateManager.class_4535.SRC_ALPHA, GlStateManager.class_4534.ONE);
        RenderSystem.setShader((class_10156)class_10142.field_53876);
        Matrix4f matrix = matrices.method_23760().method_23761();
        class_287 buffer = IMinecraft.tessellator().method_60827(class_293.class_5596.field_27380, class_290.field_1576);
        int baseColor = ColorUtil.getColorStyle(360.0f);
        float r = (float)(baseColor >> 16 & 255) / 255.0f;
        float g = (float)(baseColor >> 8 & 255) / 255.0f;
        float b = (float)(baseColor & 255) / 255.0f;
        float alpha = (float)this.animation.getOutput();
        float radius = target.method_17681() * 0.8f;
        float i = 0.0f;
        while ((double)i <= 6.440264939859076) {
            double vecX = x + (double)radius * Math.cos((double)i);
            double vecZ = z + (double)radius * Math.sin((double)i);
            buffer.method_22918(matrix, (float)vecX, (float)(y - Math.cos((double)((double)System.currentTimeMillis() / 400.0)) / 2.0), (float)vecZ).method_22915(r, g, b, 0.01f * alpha);
            buffer.method_22918(matrix, (float)vecX, (float)y, (float)vecZ).method_22915(r, g, b, 1.0f * alpha);
            i = (float)((double)i + 0.15707963267948966);
        }
        RenderUtil.render3D.endBuilding(buffer);
        TargetESP.endRender();
    }

    private static void disableDepth() {
        RenderSystem.disableDepthTest();
        RenderSystem.disableCull();
    }

    private static void endRender() {
        RenderUtil.disableRender();
        RenderSystem.enableDepthTest();
        RenderSystem.blendFunc((GlStateManager.class_4535)GlStateManager.class_4535.SRC_ALPHA, (GlStateManager.class_4534)GlStateManager.class_4534.ONE_MINUS_SRC_ALPHA);
        RenderSystem.setShaderColor((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
    }

    private void render(class_1297 target) {
        int[] arrn;
        class_4184 camera = TargetESP.mc.field_1773.method_19418();
        if (camera == null) {
            return;
        }
        this.scale = this.animation.getOutput();
        if (this.scale == 0.0) {
            return;
        }
        float delta = mc.method_61966().method_60637(true);
        float hitProgress = RayTraceUtil.getHitProgress(target);
        class_243 camPos = camera.method_19326();
        double tX = MathUtil.interpolate(target.field_6014, target.method_23317(), delta) - camPos.field_1352;
        double tY = MathUtil.interpolate(target.field_6036, target.method_23318(), delta) - camPos.field_1351;
        double tZ = MathUtil.interpolate(target.field_5969, target.method_23321(), delta) - camPos.field_1350;
        class_4587 matrices = this.setupMatrices(camera, target, delta, tX, tY, tZ);
        Matrix4f matrix = matrices.method_23760().method_23761();
        TargetESP.disableDepth();
        RenderUtil.enableRender(GlStateManager.class_4535.SRC_ALPHA, GlStateManager.class_4534.ONE);
        if (this.mode.is("\u041c\u0430\u0440\u043a\u0435\u0440")) {
            RenderSystem.setShaderTexture((int)0, (class_2960)ResourceProvider.marker);
        }
        if (this.mode.is("\u041c\u0430\u0440\u043a\u0435\u04402")) {
            RenderSystem.setShaderTexture((int)0, (class_2960)ResourceProvider.marker2);
        }
        RenderSystem.setShader((class_10156)class_10142.field_53880);
        float alpha = (float)this.animation.getOutput();
        if (hitProgress > 0.0f) {
            int[] arrn2 = new int[4];
            arrn2[0] = Color.RED.getRGB();
            arrn2[1] = ColorUtil.getColorStyle(0.0f);
            arrn2[2] = Color.RED.getRGB();
            arrn = arrn2;
            arrn2[3] = ColorUtil.getColorStyle(270.0f);
        } else {
            int[] arrn3 = new int[4];
            arrn3[0] = ColorUtil.getColorStyle(90.0f);
            arrn3[1] = ColorUtil.getColorStyle(0.0f);
            arrn3[2] = ColorUtil.getColorStyle(180.0f);
            arrn = arrn3;
            arrn3[3] = ColorUtil.getColorStyle(270.0f);
        }
        int[] baseColors = arrn;
        this.drawQuad(matrix, this.applyAlphaToColors(baseColors, alpha));
        TargetESP.endRender();
    }

    private class_4587 setupMatrices(class_4184 camera, class_1297 target, float delta, double tX, double tY, double tZ) {
        class_4587 matrices = new class_4587();
        float pitch = camera.method_19329();
        float yaw = camera.method_19330();
        matrices.method_22907(class_7833.field_40714.rotationDegrees(pitch));
        matrices.method_22907(class_7833.field_40716.rotationDegrees(yaw + 180.0f));
        matrices.method_22904(tX, tY + (double)(target.method_18381(target.method_18376()) / 2.0f), tZ);
        matrices.method_22907(class_7833.field_40716.rotationDegrees(-yaw));
        matrices.method_22907(class_7833.field_40714.rotationDegrees(pitch));
        float interpolatedAngle = MathUtil.interpolateFloat(1.0f, 1.0f, delta);
        matrices.method_22907(class_7833.field_40718.rotationDegrees(interpolatedAngle));
        float radians = (float)Math.toRadians((double)((float)(System.currentTimeMillis() % 3600L) / 5.0f));
        matrices.method_34425(new Matrix4f().rotate(radians, 0.0f, 0.0f, 1.0f));
        matrices.method_22904(-0.75, -0.75, -0.01);
        return matrices;
    }

    private int[] applyAlphaToColors(int[] colors, float alpha) {
        int[] out = new int[colors.length];
        for (int i = 0; i < colors.length; ++i) {
            Color color = new Color(colors[i]);
            out[i] = new Color(color.getRed(), color.getGreen(), color.getBlue(), (int)((float)color.getAlpha() * alpha)).getRGB();
        }
        return out;
    }

    private void drawQuad(Matrix4f matrix, int[] colors) {
        class_287 buffer = IMinecraft.tessellator().method_60827(class_293.class_5596.field_27382, class_290.field_1575);
        buffer.method_22918(matrix, 0.0f, 1.5f, 0.0f).method_22913(0.0f, 1.0f).method_39415(colors[0]);
        buffer.method_22918(matrix, 1.5f, 1.5f, 0.0f).method_22913(1.0f, 1.0f).method_39415(colors[1]);
        buffer.method_22918(matrix, 1.5f, 0.0f, 0.0f).method_22913(1.0f, 0.0f).method_39415(colors[2]);
        buffer.method_22918(matrix, 0.0f, 0.0f, 0.0f).method_22913(0.0f, 0.0f).method_39415(colors[3]);
        RenderUtil.render3D.endBuilding(buffer);
    }
}

