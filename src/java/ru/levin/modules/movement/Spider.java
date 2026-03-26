/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.CharSequence
 *  java.lang.Math
 *  java.lang.String
 *  net.minecraft.class_1268
 *  net.minecraft.class_1657
 *  net.minecraft.class_1661
 *  net.minecraft.class_1703
 *  net.minecraft.class_1713
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_2338
 *  net.minecraft.class_243
 *  net.minecraft.class_2561
 *  net.minecraft.class_2596
 *  net.minecraft.class_2868
 *  net.minecraft.class_2886
 *  net.minecraft.class_304
 *  net.minecraft.class_310
 *  net.minecraft.class_315
 *  net.minecraft.class_4050
 *  net.minecraft.class_634
 *  net.minecraft.class_636
 *  net.minecraft.class_638
 *  net.minecraft.class_7439
 *  net.minecraft.class_746
 */
package ru.levin.modules.movement;

import net.minecraft.class_1268;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_2868;
import net.minecraft.class_2886;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_4050;
import net.minecraft.class_634;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_7439;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventPacket;
import ru.levin.events.impl.EventUpdate;
import ru.levin.events.impl.move.EventMotion;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.util.player.TimerUtil;

@FunctionAnnotation(name="Spider", desc="\u0410\u0432\u0442\u043e\u043c\u0430\u0442\u0438\u0447\u0435\u0441\u043a\u0438 \u0441\u0442\u0430\u0432\u0438\u0442 \u0432\u043e\u0434\u0443 \u0438 \u043a\u0430\u0440\u0430\u0431\u043a\u0430\u0435\u0442\u0441\u044f \u043f\u043e\u0441\u043b\u0435 \u043f\u0440\u044b\u0436\u043a\u0430", type=Type.Move)
public class Spider
extends Function {
    public final ModeSetting mode = new ModeSetting("\u0422\u0438\u043f", "RwWater", "RwWater", "Matrix");
    private final TimerUtil timerUtil = new TimerUtil();
    private boolean climbing = false;
    private boolean switched = false;
    private int waterSlot = -1;
    private int originalSlot = -1;
    private int movedFromInvSlot = -1;

    public Spider() {
        this.addSettings(this.mode);
    }

    @Override
    public void onEvent(Event event) {
        EventPacket eventPacket;
        String message;
        class_7439 packet;
        class_2596 class_25962;
        if (Spider.mc.field_1724 == null || Spider.mc.field_1687 == null) {
            return;
        }
        if (event instanceof EventPacket && (class_25962 = (eventPacket = (EventPacket)event).getPacket()) instanceof class_7439 && (message = (packet = (class_7439)class_25962).comp_763().getString()).contains((CharSequence)"\u0418\u0437\u0432\u0438\u043d\u0438\u0442\u0435, \u043d\u043e \u0432\u044b \u043d\u0435 \u043c\u043e\u0436\u0435\u0442\u0435 \u043f\u043e\u0441\u0442\u0430\u0432\u0438\u0442\u044c \u0431\u043b\u043e\u043a \u0437\u0434\u0435\u0441\u044c.")) {
            eventPacket.setCancel(true);
        }
        if (event instanceof EventUpdate) {
            if (this.mode.is("RwWater")) {
                this.handleRwWater();
            } else if (this.mode.is("Matrix")) {
                this.handleMatrix();
            }
        }
        if (event instanceof EventMotion && this.climbing && this.mode.is("RwWater")) {
            class_243 eyePos = Spider.mc.field_1724.method_5836(1.0f);
            class_243 lookVec = Spider.mc.field_1724.method_5828(1.0f).method_1029();
            class_243 targetVec = eyePos.method_1019(lookVec);
            class_2338 targetBlock = new class_2338((int)targetVec.field_1352, (int)targetVec.field_1351 - 1, (int)targetVec.field_1350);
            float neededYaw = this.getNeededYaw(targetBlock.method_46558());
            float neededPitch = this.getNeededPitch(targetBlock.method_46558());
            Spider.mc.field_1724.method_36457(neededPitch);
            Spider.mc.field_1724.method_36456(neededYaw);
        }
    }

    private void handleRwWater() {
        if (Spider.mc.field_1690.field_1903.method_1434() && Spider.mc.field_1724.field_5976 && !Spider.mc.field_1724.method_24828() && !this.climbing) {
            this.climbing = true;
            this.switched = false;
            this.originalSlot = Spider.mc.field_1724.method_31548().field_7545;
            this.waterSlot = this.ensureWaterBucketInHotbar();
        }
        if (this.climbing) {
            if (this.waterSlot == -1) {
                this.stopClimbing();
                return;
            }
            if (!Spider.mc.field_1724.field_5976 || Spider.mc.field_1724.method_24828()) {
                this.stopClimbing();
                return;
            }
            class_243 eyePos = Spider.mc.field_1724.method_5836(1.0f);
            class_243 lookVec = Spider.mc.field_1724.method_5828(1.0f).method_1029();
            class_243 targetVec = eyePos.method_1019(lookVec);
            class_2338 targetBlock = new class_2338((int)targetVec.field_1352, (int)targetVec.field_1351 - 1, (int)targetVec.field_1350);
            float neededYaw = this.getNeededYaw(targetBlock.method_46558());
            float neededPitch = this.getNeededPitch(targetBlock.method_46558());
            if (!this.switched) {
                Spider.mc.field_1724.field_3944.method_52787((class_2596)new class_2868(this.waterSlot));
                this.switched = true;
            }
            if (this.timerUtil.hasTimeElapsed(20L, true)) {
                Spider.mc.field_1724.field_3944.method_52787((class_2596)new class_2886(class_1268.field_5808, 0, neededYaw, neededPitch));
            }
            Spider.mc.field_1724.field_6017 = 0.0f;
            Spider.mc.field_1724.method_18800(0.0, 0.3, 0.0);
        }
    }

    private void handleMatrix() {
        if (Spider.mc.field_1690.field_1903.method_1434() && Spider.mc.field_1724.field_5976) {
            Spider.mc.field_1724.method_18800(Spider.mc.field_1724.method_18798().field_1352, 0.42, Spider.mc.field_1724.method_18798().field_1350);
            Spider.mc.field_1724.field_6017 = 0.0f;
        }
    }

    @Override
    public void onDisable() {
        super.onDisable();
        this.stopClimbing();
        if (Spider.mc.field_1724 != null) {
            Spider.mc.field_1724.method_18800(0.0, 0.0, 0.0);
        }
        this.timerUtil.reset();
    }

    private void stopClimbing() {
        if (!this.climbing) {
            return;
        }
        this.climbing = false;
        this.switched = false;
        if (this.originalSlot != -1 && Spider.mc.field_1724 != null) {
            Spider.mc.field_1724.field_3944.method_52787((class_2596)new class_2868(this.originalSlot));
            this.originalSlot = -1;
        }
        if (this.waterSlot != -1 && this.movedFromInvSlot != -1 && Spider.mc.field_1724 != null) {
            Spider.mc.field_1761.method_2906(Spider.mc.field_1724.field_7512.field_7763, this.waterSlot, this.movedFromInvSlot, class_1713.field_7791, (class_1657)Spider.mc.field_1724);
        }
        this.waterSlot = -1;
        this.movedFromInvSlot = -1;
    }

    private int ensureWaterBucketInHotbar() {
        int i;
        class_1799 stack;
        for (i = 0; i < 9; ++i) {
            stack = Spider.mc.field_1724.method_31548().method_5438(i);
            if (stack.method_7909() != class_1802.field_8705) continue;
            this.movedFromInvSlot = -1;
            return i;
        }
        for (i = 9; i < 36; ++i) {
            stack = Spider.mc.field_1724.method_31548().method_5438(i);
            if (stack.method_7909() != class_1802.field_8705) continue;
            int freeHotbar = this.findFreeHotbarSlot();
            if (freeHotbar == -1) {
                freeHotbar = 0;
            }
            Spider.mc.field_1761.method_2906(Spider.mc.field_1724.field_7512.field_7763, i, freeHotbar, class_1713.field_7791, (class_1657)Spider.mc.field_1724);
            this.movedFromInvSlot = i;
            return freeHotbar;
        }
        return -1;
    }

    private int findFreeHotbarSlot() {
        for (int i = 0; i < 9; ++i) {
            if (!Spider.mc.field_1724.method_31548().method_5438(i).method_7960()) continue;
            return i;
        }
        return -1;
    }

    private float getNeededYaw(class_243 target) {
        double dx = target.field_1352 - Spider.mc.field_1724.method_23317();
        double dz = target.field_1350 - Spider.mc.field_1724.method_23321();
        return (float)(Math.toDegrees((double)Math.atan2((double)dz, (double)dx)) - 90.0);
    }

    private float getNeededPitch(class_243 target) {
        double dx = target.field_1352 - Spider.mc.field_1724.method_23317();
        double dy = target.field_1351 - (Spider.mc.field_1724.method_23318() + (double)Spider.mc.field_1724.method_18381(Spider.mc.field_1724.method_18376()));
        double dz = target.field_1350 - Spider.mc.field_1724.method_23321();
        double dist = Math.sqrt((double)(dx * dx + dz * dz));
        return (float)(-Math.toDegrees((double)Math.atan2((double)dy, (double)dist)));
    }
}

