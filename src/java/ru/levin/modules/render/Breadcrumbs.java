/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.platform.GlStateManager
 *  com.mojang.blaze3d.platform.GlStateManager$class_4534
 *  com.mojang.blaze3d.platform.GlStateManager$class_4535
 *  com.mojang.blaze3d.systems.RenderSystem
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collections
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.function.Function
 *  java.util.function.Predicate
 *  net.minecraft.class_10142
 *  net.minecraft.class_10156
 *  net.minecraft.class_1657
 *  net.minecraft.class_2350
 *  net.minecraft.class_2350$class_2352
 *  net.minecraft.class_243
 *  net.minecraft.class_287
 *  net.minecraft.class_290
 *  net.minecraft.class_293
 *  net.minecraft.class_293$class_5596
 *  net.minecraft.class_2960
 *  net.minecraft.class_310
 *  net.minecraft.class_4184
 *  net.minecraft.class_4587
 *  net.minecraft.class_4587$class_4665
 *  net.minecraft.class_4588
 *  net.minecraft.class_746
 *  net.minecraft.class_7833
 *  net.minecraft.class_898
 *  org.joml.Matrix4f
 *  org.joml.Quaternionf
 */
package ru.levin.modules.render;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.class_10142;
import net.minecraft.class_10156;
import net.minecraft.class_1657;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_287;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_746;
import net.minecraft.class_7833;
import net.minecraft.class_898;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import ru.levin.events.Event;
import ru.levin.events.impl.EventUpdate;
import ru.levin.events.impl.render.EventRender3D;
import ru.levin.manager.IMinecraft;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.util.animations.Animation;
import ru.levin.util.animations.impl.EaseBackIn;
import ru.levin.util.color.ColorUtil;
import ru.levin.util.math.MathUtil;
import ru.levin.util.player.TimerUtil;
import ru.levin.util.render.RenderAddon;
import ru.levin.util.render.RenderUtil;

@FunctionAnnotation(name="Breadcrumbs", type=Type.Render, desc="\u041a\u0440\u0430\u0441\u0438\u0432\u044b\u0435 \u043a\u0440\u0443\u0433\u0438 \u043f\u0440\u0438 \u0434\u0432\u0438\u0436\u0435\u043d\u0438\u0438")
public class Breadcrumbs
extends Function {
    private final class_2960 IMAGE = class_2960.method_60655((String)"exosware", (String)"images/circles/circles5.png");
    private final List<Circle> circles = new ArrayList();
    private final Map<class_1657, TimerUtil> spawnTimers = new HashMap();

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventUpdate) {
            this.circles.removeIf(c -> c.timer.getTime() > 8000L);
            class_243 velocity = Breadcrumbs.mc.field_1724.method_18798();
            boolean isMoving = velocity.field_1352 * velocity.field_1352 + velocity.field_1350 * velocity.field_1350 > 0.001;
            TimerUtil spawnTimer = (TimerUtil)this.spawnTimers.computeIfAbsent((Object)Breadcrumbs.mc.field_1724, p -> new TimerUtil());
            if (isMoving && Breadcrumbs.mc.field_1724.method_24828() && spawnTimer.hasTimeElapsed(150L)) {
                spawnTimer.reset();
                class_243 spawnPos = new class_243(Breadcrumbs.mc.field_1724.method_23317(), Math.floor((double)Breadcrumbs.mc.field_1724.method_23318()) + 0.0010000000474974513, Breadcrumbs.mc.field_1724.method_23321());
                Circle circle = new Circle(spawnPos, new TimerUtil(), new EaseBackIn(400, 1.0, 1.3f));
                circle.animation.setDirection(class_2350.class_2352.field_11056);
                circle.yaw = Breadcrumbs.getYawFromVelocity(velocity);
                this.circles.add((Object)circle);
            }
        }
        if (event instanceof EventRender3D) {
            EventRender3D render3D2 = (EventRender3D)event;
            this.render(render3D2);
        }
    }

    private static float getYawFromVelocity(class_243 velocity) {
        if (velocity.method_1027() < 1.0E-4) {
            return 0.0f;
        }
        double dx = velocity.field_1352;
        double dz = velocity.field_1350;
        return (float)(-(Math.atan2((double)dx, (double)dz) * 57.29577951308232));
    }

    private void render(EventRender3D eventRender3D) {
        Collections.reverse(this.circles);
        eventRender3D.getMatrixStack().method_22903();
        RenderUtil.enableRender(GlStateManager.class_4535.SRC_ALPHA, GlStateManager.class_4534.ONE);
        RenderSystem.enableDepthTest();
        RenderSystem.depthMask((boolean)false);
        RenderSystem.setShaderTexture((int)0, (class_2960)this.IMAGE);
        RenderSystem.setShader((class_10156)class_10142.field_53880);
        class_287 buffer = IMinecraft.tessellator().method_60827(class_293.class_5596.field_27382, class_290.field_1575);
        for (Circle c : this.circles) {
            float elapsed = c.timer.getTime();
            float alphaFade = MathUtil.clamp(1.0f - elapsed / 1200.0f, 0.0f, 1.0f);
            float animScale = (float)c.animation.getOutput();
            eventRender3D.getMatrixStack().method_22903();
            eventRender3D.getMatrixStack().method_22904(c.pos.field_1352 - Breadcrumbs.mc.method_1561().field_4686.method_19326().method_10216(), c.pos.field_1351 - Breadcrumbs.mc.method_1561().field_4686.method_19326().method_10214(), c.pos.field_1350 - Breadcrumbs.mc.method_1561().field_4686.method_19326().method_10215());
            eventRender3D.getMatrixStack().method_22907(class_7833.field_40714.rotationDegrees(90.0f));
            eventRender3D.getMatrixStack().method_22907(class_7833.field_40718.rotationDegrees(c.yaw - 180.0f));
            RenderAddon.sizeAnimation(eventRender3D.getMatrixStack(), 0.0, 0.0, animScale * 0.45f);
            float size = 1.0f;
            Matrix4f matrix = eventRender3D.getMatrixStack().method_23760().method_23761();
            buffer.method_22918(matrix, -size, size, 0.0f).method_22913(0.0f, 1.0f).method_39415(RenderUtil.applyOpacity(ColorUtil.getColorStyle(270.0f), alphaFade));
            buffer.method_22918(matrix, size - 0.3f, size, 0.0f).method_22913(1.0f, 1.0f).method_39415(RenderUtil.applyOpacity(ColorUtil.getColorStyle(0.0f), alphaFade));
            buffer.method_22918(matrix, size - 0.3f, -size, 0.0f).method_22913(1.0f, 0.0f).method_39415(RenderUtil.applyOpacity(ColorUtil.getColorStyle(180.0f), alphaFade));
            buffer.method_22918(matrix, -size, -size, 0.0f).method_22913(0.0f, 0.0f).method_39415(RenderUtil.applyOpacity(ColorUtil.getColorStyle(90.0f), alphaFade));
            eventRender3D.getMatrixStack().method_22909();
        }
        RenderUtil.render3D.endBuilding(buffer);
        RenderSystem.depthMask((boolean)true);
        RenderSystem.blendFunc((GlStateManager.class_4535)GlStateManager.class_4535.SRC_ALPHA, (GlStateManager.class_4534)GlStateManager.class_4534.ONE_MINUS_SRC_ALPHA);
        RenderSystem.disableDepthTest();
        RenderSystem.disableBlend();
        eventRender3D.getMatrixStack().method_22909();
        Collections.reverse(this.circles);
    }

    static class Circle {
        private final class_243 pos;
        private final TimerUtil timer;
        private final Animation animation;
        private float yaw;

        public Circle(class_243 pos, TimerUtil timer, Animation animation) {
            this.pos = pos;
            this.timer = timer;
            this.animation = animation;
        }

        public class_243 pos() {
            return this.pos;
        }

        public TimerUtil timer() {
            return this.timer;
        }

        public Animation animation() {
            return this.animation;
        }

        public float yaw() {
            return this.yaw;
        }
    }

}

