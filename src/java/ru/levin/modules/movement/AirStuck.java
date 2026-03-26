/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.String
 *  net.minecraft.class_243
 *  net.minecraft.class_310
 *  net.minecraft.class_746
 */
package ru.levin.modules.movement;

import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.move.EventMotion;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.Setting;

@FunctionAnnotation(name="AirStuck", desc="\u041f\u043e\u0437\u0432\u043e\u043b\u044f\u0435\u0442 \u0437\u0430\u0432\u0438\u0441\u0430\u0442\u044c \u0432 \u0432\u043e\u0437\u0434\u0443\u0445\u0435", type=Type.Move)
public class AirStuck
extends Function {
    private BooleanSetting packet = new BooleanSetting("\u041e\u0442\u043c\u0435\u043d\u044f\u0442\u044c \u0434\u0432\u0438\u0436\u0435\u043d\u0438\u0435", true, "\u041e\u0442\u043c\u0435\u043d\u044f\u0435\u0442 \u043f\u0430\u043a\u0435\u0442 \u043d\u0430 \u0434\u0432\u0438\u0436\u0435\u043d\u0438\u044f \u0434\u043b\u044f \u0441\u0435\u0440\u0432\u0435\u0440");
    private class_243 freezePosition = class_243.field_1353;

    public AirStuck() {
        this.addSettings(this.packet);
    }

    @Override
    public void onEnable() {
        if (AirStuck.mc.field_1724 != null) {
            this.freezePosition = AirStuck.mc.field_1724.method_19538();
        }
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventMotion) {
            EventMotion eventMotion = (EventMotion)event;
            if (AirStuck.mc.field_1724 != null && this.freezePosition != class_243.field_1353) {
                if (this.packet.get()) {
                    eventMotion.setCancel(true);
                }
                AirStuck.mc.field_1724.method_33574(this.freezePosition);
                AirStuck.mc.field_1724.method_18799(class_243.field_1353);
            }
        }
    }
}

