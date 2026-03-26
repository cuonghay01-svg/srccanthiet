/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.String
 *  net.minecraft.class_1268
 *  net.minecraft.class_2596
 *  net.minecraft.class_2886
 *  net.minecraft.class_310
 *  net.minecraft.class_634
 *  net.minecraft.class_746
 */
package ru.levin.modules.movement;

import net.minecraft.class_1268;
import net.minecraft.class_2596;
import net.minecraft.class_2886;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventUpdate;
import ru.levin.events.impl.move.EventNoSlow;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.Setting;

@FunctionAnnotation(name="NoSlow", desc="\u041f\u0440\u0435\u0434\u043e\u0442\u0432\u0440\u0430\u0449\u0430\u0435\u0442 \u0437\u0430\u043c\u0435\u0434\u043b\u0435\u043d\u0438\u0435 \u043f\u0440\u0438 \u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u043d\u0438\u0438 \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u043e\u0432", type=Type.Move)
public class NoSlow
extends Function {
    private final ModeSetting mode = new ModeSetting("\u0420\u0435\u0436\u0438\u043c", "Grim", "Grim", "ReallyWorld", "LonyGrief");
    private int ticks;

    public NoSlow() {
        this.addSettings(this.mode);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventUpdate && this.mode.is("ReallyWorld") && !NoSlow.mc.field_1724.method_6128()) {
            this.ticks = NoSlow.mc.field_1724.method_6115() ? ++this.ticks : 0;
        }
        if (event instanceof EventNoSlow) {
            class_1268 active;
            EventNoSlow eventNoSlow = (EventNoSlow)event;
            if (this.mode.is("Grim")) {
                eventNoSlow.setCancel(true);
            } else if (this.mode.is("ReallyWorld")) {
                if (this.ticks == 1 || this.ticks == 2) {
                    eventNoSlow.setCancel(true);
                }
                if (this.ticks >= 2) {
                    this.ticks = 0;
                }
                if (this.ticks == 0) {
                    eventNoSlow.setCancel(false);
                }
            }
            if (this.mode.is("LonyGrief") && (active = NoSlow.mc.field_1724.method_6058()) != null) {
                class_1268 opposite = active == class_1268.field_5808 ? class_1268.field_5810 : class_1268.field_5808;
                NoSlow.mc.field_1724.field_3944.method_52787((class_2596)new class_2886(opposite, 0, NoSlow.mc.field_1724.method_36454(), NoSlow.mc.field_1724.method_36455()));
                eventNoSlow.setCancel(true);
            }
        }
    }
}

