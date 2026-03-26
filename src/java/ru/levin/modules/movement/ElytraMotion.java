/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Number
 *  java.lang.String
 *  net.minecraft.class_1297
 *  net.minecraft.class_1309
 *  net.minecraft.class_243
 *  net.minecraft.class_310
 *  net.minecraft.class_746
 */
package ru.levin.modules.movement;

import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventUpdate;
import ru.levin.events.impl.move.EventMotion;
import ru.levin.manager.Manager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.Type;
import ru.levin.modules.combat.AttackAura;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;

@FunctionAnnotation(name="ElytraMotion", desc="\u0417\u0430\u043c\u043e\u0440\u0430\u0436\u0438\u0432\u0430\u0435\u0442 \u0438\u0433\u0440\u043e\u043a\u0430 \u043f\u0440\u0438 \u043f\u043e\u043b\u0451\u0442\u0435 \u043d\u0430 \u044d\u043b\u0438\u0442\u0440\u0430\u0445 \u0438 \u0442\u0430\u0440\u0433\u0435\u0442\u0435", type=Type.Move)
public class ElytraMotion
extends Function {
    private final SliderSetting distance = new SliderSetting("\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f \u0440\u0430\u0431\u043e\u0442\u044b", 3.0, 0.10000000149011612, 5.0, 0.10000000149011612);
    private boolean shouldFreeze;
    private class_243 freezePosition = class_243.field_1353;

    public ElytraMotion() {
        this.addSettings(this.distance);
    }

    @Override
    public void onEvent(Event event) {
        if (ElytraMotion.mc.field_1724 == null) {
            return;
        }
        if (event instanceof EventUpdate) {
            if (ElytraMotion.mc.field_1724.method_6128()) {
                this.freezePosition = ElytraMotion.mc.field_1724.method_19538();
            }
            this.shouldFreeze = this.shouldFreeze();
        }
        if (event instanceof EventMotion) {
            EventMotion motion = (EventMotion)event;
            if (this.shouldFreeze) {
                ElytraMotion.mc.field_1724.method_33574(this.freezePosition);
                ElytraMotion.mc.field_1724.method_18799(class_243.field_1353);
                motion.setX(0.0);
                motion.setY(0.0);
                motion.setZ(0.0);
            }
        }
    }

    private boolean shouldFreeze() {
        if (!ElytraMotion.mc.field_1724.method_6128()) {
            return false;
        }
        AttackAura aura = Manager.FUNCTION_MANAGER.attackAura;
        if (aura == null) {
            return false;
        }
        class_1309 target = aura.target;
        if (target == null) {
            return false;
        }
        return target.method_5739((class_1297)ElytraMotion.mc.field_1724) < this.distance.get().floatValue();
    }

    @Override
    public void onDisable() {
        this.shouldFreeze = false;
        super.onDisable();
    }
}

