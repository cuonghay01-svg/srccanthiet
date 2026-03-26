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
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.List
 *  java.util.function.Predicate
 *  net.minecraft.class_10142
 *  net.minecraft.class_10156
 *  net.minecraft.class_1657
 *  net.minecraft.class_243
 *  net.minecraft.class_2561
 *  net.minecraft.class_287
 *  net.minecraft.class_290
 *  net.minecraft.class_293
 *  net.minecraft.class_293$class_5596
 *  net.minecraft.class_310
 *  net.minecraft.class_315
 *  net.minecraft.class_4184
 *  net.minecraft.class_4587
 *  net.minecraft.class_4587$class_4665
 *  net.minecraft.class_4588
 *  net.minecraft.class_5498
 *  net.minecraft.class_742
 *  net.minecraft.class_746
 *  net.minecraft.class_757
 *  net.minecraft.class_9779
 *  org.joml.Matrix4f
 */
package ru.levin.modules.render;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Color;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.function.Predicate;
import net.minecraft.class_10142;
import net.minecraft.class_10156;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_287;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_5498;
import net.minecraft.class_742;
import net.minecraft.class_746;
import net.minecraft.class_757;
import net.minecraft.class_9779;
import org.joml.Matrix4f;
import ru.levin.events.Event;
import ru.levin.events.impl.EventUpdate;
import ru.levin.events.impl.render.EventRender3D;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.Manager;
import ru.levin.manager.SyncManager;
import ru.levin.manager.friendManager.FriendManager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.MultiSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.util.IEntity;
import ru.levin.util.color.ColorUtil;
import ru.levin.util.render.RenderUtil;

@FunctionAnnotation(name="Trails", type=Type.Render, desc="\u041a\u0440\u0430\u0441\u0438\u0432\u0430\u044f \u043b\u0438\u043d\u0438\u044f \u0437\u0430 \u0432\u0430\u043c\u0438")
public class Trails
extends Function {
    private final MultiSetting targets = new MultiSetting("\u041e\u0442\u043e\u0431\u0440\u0430\u0436\u0430\u0442\u044c \u0443", (Collection<String>)Arrays.asList((Object[])new String[]{"\u0414\u0440\u0443\u0437\u0435\u0439", "\u041c\u0435\u043d\u044f"}), new String[]{"\u0418\u0433\u0440\u043e\u043a\u043e\u0432", "\u0414\u0440\u0443\u0437\u0435\u0439", "\u041c\u0435\u043d\u044f"});
    private final long trailLifetimeMs = 250L;
    private final double minDistance = 0.01;

    public Trails() {
        this.addSettings(this.targets);
    }

    @Override
    public void onEvent(Event event) {
        long now = System.currentTimeMillis();
        if (event instanceof EventUpdate) {
            for (class_1657 entity : Manager.SYNC_MANAGER.getPlayers()) {
                if (!this.shouldRenderTrails(entity)) continue;
                List<Trail> trails = ((IEntity)entity).exosWareFabric1_21_4$getTrails();
                trails.removeIf(t -> t.isExpired(now));
            }
            return;
        }
        if (event instanceof EventRender3D) {
            EventRender3D renderEvent = (EventRender3D)event;
            float tickDelta = renderEvent.getDeltatick().method_60637(true);
            class_243 cameraPos = Trails.mc.field_1773.method_19418().method_19326();
            for (class_1657 entity : Manager.SYNC_MANAGER.getPlayers()) {
                if (!this.shouldRenderTrails(entity)) continue;
                class_243 interp = this.interpolateEntityPosition(entity, tickDelta);
                List<Trail> trails = ((IEntity)entity).exosWareFabric1_21_4$getTrails();
                if (trails.isEmpty()) {
                    trails.add((Object)new Trail(this, interp, this.getTrailColor(entity), now));
                } else {
                    Trail last = (Trail)trails.get(trails.size() - 1);
                    if (last.pos.method_1022(interp) >= 0.01) {
                        trails.add((Object)new Trail(this, interp, this.getTrailColor(entity), now));
                    }
                }
                this.render(renderEvent, entity, cameraPos, now);
            }
        }
    }

    private int getTrailColor(class_1657 entity) {
        if (Manager.FRIEND_MANAGER.isFriend(entity.method_5477().getString())) {
            return new Color(0, 255, 0).getRGB();
        }
        return ColorUtil.getColorStyle(360.0f);
    }

    private boolean shouldRenderTrails(class_1657 entity) {
        if (entity == Trails.mc.field_1724) {
            if (Trails.mc.field_1690.method_31044() == class_5498.field_26664) {
                return false;
            }
            return this.targets.get("\u041c\u0435\u043d\u044f");
        }
        if (this.targets.get("\u0414\u0440\u0443\u0437\u0435\u0439") && Manager.FRIEND_MANAGER.isFriend(entity.method_5477().getString())) {
            return true;
        }
        return this.targets.get("\u0418\u0433\u0440\u043e\u043a\u043e\u0432");
    }

    private class_243 interpolateEntityPosition(class_1657 entity, float tickDelta) {
        double ix = entity.field_6014 + (entity.method_23317() - entity.field_6014) * (double)tickDelta;
        double iy = entity.field_6036 + (entity.method_23318() - entity.field_6036) * (double)tickDelta;
        double iz = entity.field_5969 + (entity.method_23321() - entity.field_5969) * (double)tickDelta;
        return new class_243(ix, iy, iz);
    }

    private void render(EventRender3D event, class_1657 entity, class_243 cameraPos, long now) {
        List<Trail> trails = ((IEntity)entity).exosWareFabric1_21_4$getTrails();
        if (trails.isEmpty()) {
            return;
        }
        float playerHeight = entity.method_17682();
        event.getMatrixStack().method_22903();
        RenderSystem.disableCull();
        RenderUtil.enableRender(GlStateManager.class_4535.SRC_ALPHA, GlStateManager.class_4534.ONE_MINUS_SRC_ALPHA);
        RenderSystem.enableDepthTest();
        RenderSystem.depthFunc((int)515);
        RenderSystem.setShader((class_10156)class_10142.field_53876);
        class_287 buffer = IMinecraft.tessellator().method_60827(class_293.class_5596.field_27380, class_290.field_1576);
        for (Trail p : trails) {
            if (p.isExpired(now)) continue;
            float ageFrac = (float)(now - p.time) / 250.0f;
            float alpha = 1.0f - Math.min((float)1.0f, (float)ageFrac);
            alpha = Math.max((float)0.01f, (float)alpha);
            int color = RenderUtil.injectAlpha(p.color, (int)(alpha * 255.0f));
            class_243 posRel = p.pos.method_1020(cameraPos);
            buffer.method_22918(event.getMatrixStack().method_23760().method_23761(), (float)posRel.field_1352, (float)(posRel.field_1351 + (double)playerHeight), (float)posRel.field_1350).method_39415(color);
            buffer.method_22918(event.getMatrixStack().method_23760().method_23761(), (float)posRel.field_1352, (float)posRel.field_1351, (float)posRel.field_1350).method_39415(color);
        }
        RenderUtil.render3D.endBuilding(buffer);
        RenderUtil.disableRender();
        RenderSystem.disableDepthTest();
        event.getMatrixStack().method_22909();
    }

    public class Trail {
        public final class_243 pos;
        public final int color;
        public final long time;

        public Trail(Trails this$0, class_243 pos, int color, long time) {
            this.pos = pos;
            this.color = color;
            this.time = time;
        }

        public boolean isExpired(long now) {
            return now - this.time > 250L;
        }
    }

}

