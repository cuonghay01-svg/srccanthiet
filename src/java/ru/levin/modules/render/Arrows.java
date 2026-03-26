/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Float
 *  java.lang.Math
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.UUID
 *  net.minecraft.class_1041
 *  net.minecraft.class_1309
 *  net.minecraft.class_1657
 *  net.minecraft.class_2561
 *  net.minecraft.class_310
 *  net.minecraft.class_3532
 *  net.minecraft.class_4587
 *  net.minecraft.class_742
 *  net.minecraft.class_746
 *  net.minecraft.class_7833
 *  org.joml.Quaternionf
 *  org.joml.Vector2f
 */
package ru.levin.modules.render;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1041;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_742;
import net.minecraft.class_746;
import net.minecraft.class_7833;
import org.joml.Quaternionf;
import org.joml.Vector2f;
import ru.levin.events.Event;
import ru.levin.events.impl.render.EventRender2D;
import ru.levin.manager.Manager;
import ru.levin.manager.SyncManager;
import ru.levin.manager.friendManager.FriendManager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.Type;
import ru.levin.modules.combat.AntiBot;
import ru.levin.modules.combat.AttackAura;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;
import ru.levin.util.color.ColorUtil;
import ru.levin.util.render.RenderUtil;

@FunctionAnnotation(name="Arrows", desc="\u0421\u0442\u0440\u0435\u043b\u043a\u0438 \u043a \u0438\u0433\u0440\u043e\u043a\u0430\u043c \u043d\u0430 \u044d\u043a\u0440\u0430\u043d\u0435", type=Type.Render)
public class Arrows
extends Function {
    private final SliderSetting radius = new SliderSetting("\u0420\u0430\u0434\u0438\u0443\u0441", 70.0, 50.0, 160.0, 1.0);
    private final BooleanSetting dynamic = new BooleanSetting("\u0414\u0438\u043d\u0430\u043c\u0438\u0447\u0435\u0441\u043a\u0438\u0435", true);
    private float animatedRadius = this.radius.get().floatValue();
    private final Map<UUID, Float> smoothedAngles = new HashMap();

    public Arrows() {
        this.addSettings(this.radius, this.dynamic);
    }

    @Override
    public void onEvent(Event event) {
        if (!(event instanceof EventRender2D)) {
            return;
        }
        EventRender2D render2D = (EventRender2D)event;
        class_746 player = Arrows.mc.field_1724;
        if (player == null) {
            return;
        }
        float targetRadius = this.radius.get().floatValue();
        if (this.dynamic.get() && player.method_5624()) {
            targetRadius += 20.0f;
        }
        this.animatedRadius += (targetRadius - this.animatedRadius) * 0.1f;
        List<class_742> players = Manager.SYNC_MANAGER.getPlayers();
        for (class_1657 other : players) {
            if (other.equals((Object)player) || Manager.FUNCTION_MANAGER.antiBot.check((class_1309)other)) continue;
            this.drawArrow(render2D.getMatrixStack(), other, other.method_23317(), other.method_23321(), ColorUtil.getColorStyle(360.0f));
        }
    }

    private void drawArrow(class_4587 stack, class_1657 target, double x, double z, int baseColor) {
        class_746 player = Arrows.mc.field_1724;
        class_1041 window = mc.method_22683();
        int width = window.method_4486();
        int height = window.method_4502();
        float centerX = (float)width / 2.0f;
        float centerY = (float)height / 2.0f;
        float desiredAngle = class_3532.method_15393((float)(this.getRotationTo(new Vector2f((float)x, (float)z)) - player.method_36454()));
        float angle = this.smoothAngle(target.method_5667(), desiredAngle);
        stack.method_22903();
        stack.method_46416(centerX, centerY, 0.0f);
        stack.method_22907(class_7833.field_40718.rotationDegrees(angle));
        stack.method_46416(-centerX, -centerY, 0.0f);
        int color = Manager.FRIEND_MANAGER.isFriend(target.method_5477().getString()) ? ColorUtil.rgba(20, 255, 20, 255) : (Manager.FUNCTION_MANAGER.attackAura.target == target ? ColorUtil.rgba(255, 50, 50, 255) : baseColor);
        RenderUtil.drawTexture(stack, "images/triangle.png", centerX - 7.0f, centerY - this.animatedRadius, 20.0f, 20.0f, 1.0f, color);
        stack.method_22909();
    }

    private float smoothAngle(UUID id, float targetAngle) {
        float prev = ((Float)this.smoothedAngles.getOrDefault((Object)id, (Object)Float.valueOf((float)targetAngle))).floatValue();
        float delta = class_3532.method_15393((float)(targetAngle - prev));
        float factor = 0.08f;
        float result = prev + delta * factor;
        this.smoothedAngles.put((Object)id, (Object)Float.valueOf((float)result));
        return result;
    }

    private float getRotationTo(Vector2f vec) {
        class_746 player = Arrows.mc.field_1724;
        if (player == null) {
            return 0.0f;
        }
        double dx = (double)vec.x - player.method_23317();
        double dz = (double)vec.y - player.method_23321();
        return (float)(-(Math.atan2((double)dx, (double)dz) * 57.29577951308232));
    }
}

