/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.platform.GlStateManager
 *  com.mojang.blaze3d.platform.GlStateManager$class_4534
 *  com.mojang.blaze3d.platform.GlStateManager$class_4535
 *  com.mojang.blaze3d.systems.RenderSystem
 *  java.awt.Color
 *  java.lang.Object
 *  java.lang.Record
 *  java.lang.String
 *  java.lang.invoke.MethodHandle
 *  java.lang.runtime.ObjectMethods
 *  java.util.ArrayList
 *  java.util.List
 *  net.minecraft.class_10142
 *  net.minecraft.class_10156
 *  net.minecraft.class_1297
 *  net.minecraft.class_1682
 *  net.minecraft.class_1684
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_1935
 *  net.minecraft.class_2338
 *  net.minecraft.class_2374
 *  net.minecraft.class_238
 *  net.minecraft.class_239
 *  net.minecraft.class_239$class_240
 *  net.minecraft.class_243
 *  net.minecraft.class_2680
 *  net.minecraft.class_287
 *  net.minecraft.class_290
 *  net.minecraft.class_293
 *  net.minecraft.class_293$class_5596
 *  net.minecraft.class_310
 *  net.minecraft.class_332
 *  net.minecraft.class_3486
 *  net.minecraft.class_3610
 *  net.minecraft.class_3959
 *  net.minecraft.class_3959$class_242
 *  net.minecraft.class_3959$class_3960
 *  net.minecraft.class_3965
 *  net.minecraft.class_4184
 *  net.minecraft.class_4587
 *  net.minecraft.class_4587$class_4665
 *  net.minecraft.class_4588
 *  net.minecraft.class_638
 *  net.minecraft.class_6862
 *  net.minecraft.class_898
 *  org.joml.Matrix4f
 *  org.joml.Vector3d
 *  org.joml.Vector3f
 *  org.lwjgl.opengl.GL11
 */
package ru.levin.modules.render;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_10142;
import net.minecraft.class_10156;
import net.minecraft.class_1297;
import net.minecraft.class_1682;
import net.minecraft.class_1684;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1935;
import net.minecraft.class_2338;
import net.minecraft.class_2374;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_287;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3486;
import net.minecraft.class_3610;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_638;
import net.minecraft.class_6862;
import net.minecraft.class_898;
import org.joml.Matrix4f;
import org.joml.Vector3d;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;
import ru.levin.events.Event;
import ru.levin.events.impl.render.EventRender2D;
import ru.levin.events.impl.render.EventRender3D;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.Manager;
import ru.levin.manager.SyncManager;
import ru.levin.manager.fontManager.FontUtils;
import ru.levin.manager.fontManager.RenderFonts;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.util.color.ColorUtil;
import ru.levin.util.math.MathUtil;
import ru.levin.util.render.RenderAddon;
import ru.levin.util.render.RenderUtil;
import ru.levin.util.shader.ShaderManager;
import ru.levin.util.vector.VectorUtil;

@FunctionAnnotation(name="Prediction", type=Type.Render, desc="\u0420\u0438\u0441\u0443\u0435\u0442 \u043b\u0438\u043d\u0438\u044e \u043a\u0443\u0434\u0430 \u0443\u043f\u0430\u0434\u0451\u0442 \u044d\u043d\u0434\u0435\u0440-\u0436\u0435\u043c\u0447\u044e\u0433")
public class Prediction
extends Function {
    private final BooleanSetting box = new BooleanSetting("\u0420\u0438\u0441\u043e\u0432\u0430\u0442\u044c \u0431\u043e\u043a\u0441", false);
    private final BooleanSetting rect = new BooleanSetting("\u0420\u0438\u0441\u043e\u0432\u0430\u0442\u044c \u0440\u0435\u043a\u0442 \u043f\u043e\u0434 \u044d\u043d\u0434\u0435\u0440-\u0436\u0435\u043c\u0447\u044e\u0433\u043e\u043c", false);
    private static final class_1799 ENDER_PEARL_STACK = new class_1799((class_1935)class_1802.field_8634);
    private static final Color BOX_COLOR = new Color(255, 255, 255, 255);
    private static final int MAX_STEPS = 150;
    private static final float FADE_LEN = 6.0f;
    private final List<PearlPoint> pearlPoints = new ArrayList();

    public Prediction() {
        this.addSettings(this.box, this.rect);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventRender2D) {
            EventRender2D render2D = (EventRender2D)event;
            for (PearlPoint pearlPoint : this.pearlPoints) {
                Vector3d projection = VectorUtil.toScreen(pearlPoint.position.field_1352, pearlPoint.position.field_1351 - 0.30000001192092896, pearlPoint.position.field_1350);
                if (projection == null || projection.z < 0.0) continue;
                double time = (double)pearlPoint.ticks * 0.05;
                String text = String.format((String)"%.1f \u0441\u0435\u043a", (Object[])new Object[]{time});
                float fontHeight = FontUtils.durman[15].getHeight();
                float textWidth = FontUtils.durman[15].getWidth(text);
                float paddingX = 3.0f;
                float bgWidth = textWidth + paddingX * 2.0f;
                float bgHeight = fontHeight + 1.0f;
                float centerX = (float)projection.x;
                float centerY = (float)projection.y;
                float bgX = centerX - bgWidth / 2.0f;
                float bgY = centerY;
                RenderUtil.drawRoundedRect(render2D.getMatrixStack(), bgX, bgY, bgWidth, bgHeight, 2.0f, -1308227822);
                float textX = centerX - textWidth / 2.0f;
                float textY = bgY + (bgHeight - fontHeight) / 2.0f;
                FontUtils.durman[15].drawLeftAligned(render2D.getDrawContext().method_51448(), text, textX, textY, -1);
                float pearlSize = 11.0f;
                float pearlX = centerX - pearlSize / 2.0f;
                float pearlY = bgY - pearlSize - 2.0f;
                if (this.rect.get()) {
                    RenderUtil.drawRoundedRect(render2D.getMatrixStack(), pearlX - 0.5f, pearlY - 0.2f, 12.0f, 12.0f, 2.0f, -1308227822);
                }
                RenderAddon.renderItem(render2D.getDrawContext(), ENDER_PEARL_STACK, pearlX, pearlY, pearlSize / 16.0f, false);
            }
        }
        if (event instanceof EventRender3D) {
            EventRender3D e3d = (EventRender3D)event;
            this.renderTrajectories(e3d);
        }
    }

    private void renderTrajectories(EventRender3D event) {
        class_4587 stack = event.getMatrixStack();
        class_243 cameraPos = Prediction.mc.method_1561().field_4686.method_19326();
        stack.method_22903();
        stack.method_22904(-cameraPos.field_1352, -cameraPos.field_1351, -cameraPos.field_1350);
        GL11.glEnable((int)2881);
        RenderSystem.disableDepthTest();
        RenderSystem.disableCull();
        RenderUtil.enableRender(GlStateManager.class_4535.SRC_ALPHA, GlStateManager.class_4534.ONE);
        RenderSystem.setShader((class_10156)class_10142.field_53864);
        RenderSystem.lineWidth((float)3.0f);
        class_287 buffer = IMinecraft.tessellator().method_60827(class_293.class_5596.field_27377, class_290.field_29337);
        this.pearlPoints.clear();
        for (class_1297 entity : Manager.SYNC_MANAGER.getEntities()) {
            if (!(entity instanceof class_1684)) continue;
            class_1684 enderPearlEntity = (class_1684)entity;
            this.simulatePearl(stack, buffer, enderPearlEntity);
        }
        RenderUtil.render3D.endBuilding(buffer);
        if (this.box.get()) {
            RenderSystem.setShader((class_10156)class_10142.field_53876);
            for (PearlPoint pearlPoint : this.pearlPoints) {
                class_243 pos = pearlPoint.position;
                class_238 outlineBox = new class_238(pos.field_1352 - 0.15, pos.field_1351 - 0.15, pos.field_1350 - 0.15, pos.field_1352 + 0.15, pos.field_1351 + 0.15, pos.field_1350 + 0.15);
                RenderUtil.render3D.drawHoleOutline(outlineBox, BOX_COLOR.getRGB(), 1.0f);
            }
        }
        RenderUtil.disableRender();
        RenderSystem.enableDepthTest();
        RenderSystem.blendFunc((GlStateManager.class_4535)GlStateManager.class_4535.SRC_ALPHA, (GlStateManager.class_4534)GlStateManager.class_4534.ONE_MINUS_SRC_ALPHA);
        RenderSystem.setShaderColor((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        GL11.glDisable((int)2881);
        stack.method_22909();
    }

    private void simulatePearl(class_4587 stack, class_287 buffer, class_1684 pearl) {
        class_243 motion = pearl.method_18798();
        class_243 pos = pearl.method_19538();
        int ticks = 0;
        float dist = 0.0f;
        int baseRGB = ColorUtil.getColorStyle(360.0f) & 16777215;
        for (int i = 0; i < 150; ++i) {
            class_243 prevPos = pos;
            pos = pos.method_1019(motion);
            motion = this.getNextMotion((class_1682)pearl, prevPos, motion);
            class_3965 hitResult = Prediction.mc.field_1687.method_17742(new class_3959(prevPos, pos, class_3959.class_3960.field_17558, class_3959.class_242.field_1348, (class_1297)pearl));
            if (hitResult.method_17783() == class_239.class_240.field_1332) {
                pos = hitResult.method_17784();
            }
            float segLen = (float)prevPos.method_1022(pos);
            float a1 = MathUtil.smoothstep(0.0f, 6.0f, dist);
            float a2 = MathUtil.smoothstep(0.0f, 6.0f, dist + segLen);
            int c1 = ColorUtil.withAlpha(baseRGB, a1);
            int c2 = ColorUtil.withAlpha(baseRGB, a2);
            this.vertexLineGradient(stack, (class_4588)buffer, (float)prevPos.field_1352, (float)prevPos.field_1351, (float)prevPos.field_1350, (float)pos.field_1352, (float)pos.field_1351, (float)pos.field_1350, c1, c2);
            dist += segLen;
            if (hitResult.method_17783() == class_239.class_240.field_1332 || pos.field_1351 < -128.0) {
                this.pearlPoints.add((Object)new PearlPoint(pos, ticks));
                break;
            }
            ++ticks;
        }
    }

    private void vertexLineGradient(class_4587 matrices, class_4588 buffer, float x1, float y1, float z1, float x2, float y2, float z2, int color1, int color2) {
        Matrix4f model = matrices.method_23760().method_23761();
        float[] col1 = ColorUtil.rgba(color1);
        float[] col2 = ColorUtil.rgba(color2);
        Vector3f normalVec = ShaderManager.getNormal(x1, y1, z1, x2, y2, z2);
        buffer.method_22918(model, x1, y1, z1).method_22915(col1[0], col1[1], col1[2], col1[3]).method_60831(matrices.method_23760(), normalVec.x(), normalVec.y(), normalVec.z());
        buffer.method_22918(model, x2, y2, z2).method_22915(col2[0], col2[1], col2[2], col2[3]).method_60831(matrices.method_23760(), normalVec.x(), normalVec.y(), normalVec.z());
    }

    private class_243 getNextMotion(class_1682 throwable, class_243 prevPos, class_243 motion) {
        boolean isInWater = Prediction.mc.field_1687.method_8320(class_2338.method_49638((class_2374)prevPos)).method_26227().method_15767(class_3486.field_15517);
        motion = motion.method_1021(isInWater ? 0.8 : 0.99);
        if (!throwable.method_5740()) {
            motion = motion.method_1031(0.0, -0.029999999329447746, 0.0);
        }
        return motion;
    }

    static final class PearlPoint
    extends Record {
        private final class_243 position;
        private final int ticks;

        PearlPoint(class_243 position, int ticks) {
            this.position = position;
            this.ticks = ticks;
        }

        public final String toString() {
            return ObjectMethods.bootstrap(new MethodHandle[]{PearlPoint.class, "position;ticks", }
        java.lang.ClassCastException: org.benf.cfr.reader.entities.d.e cannot be cast to org.benf.cfr.reader.entities.d.l
        
        