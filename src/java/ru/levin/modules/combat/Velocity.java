/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.String
 *  net.minecraft.class_2596
 *  net.minecraft.class_2743
 *  net.minecraft.class_310
 *  net.minecraft.class_746
 */
package ru.levin.modules.combat;

import net.minecraft.class_2596;
import net.minecraft.class_2743;
import net.minecraft.class_310;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventPacket;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.ModeSetting;

@FunctionAnnotation(name="Velocity", keywords={"AKB", "AntiKnockBack"}, type=Type.Combat, desc="\u041e\u0442\u043a\u043b\u044e\u0447\u0430\u0435\u0442 \u043e\u0442\u0431\u0440\u0430\u0441\u044b\u0432\u0430\u043d\u0438\u0435")
public class Velocity
extends Function {
    public ModeSetting mode = new ModeSetting("\u0422\u0438\u043f", "Cancel", "Cancel");

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventPacket) {
            class_2596 class_25962;
            class_2743 entityVelocityUpdateS2CPacket;
            EventPacket eventPacket = (EventPacket)event;
            if (this.mode.is("Cancel") && (class_25962 = eventPacket.getPacket()) instanceof class_2743 && (entityVelocityUpdateS2CPacket = (class_2743)class_25962).method_11818() == Velocity.mc.field_1724.method_5628()) {
                eventPacket.setCancel(true);
            }
        }
    }
}

