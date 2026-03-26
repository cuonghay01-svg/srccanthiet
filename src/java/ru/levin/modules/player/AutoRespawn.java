/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.String
 *  java.util.function.Supplier
 *  net.minecraft.class_2561
 *  net.minecraft.class_2596
 *  net.minecraft.class_310
 *  net.minecraft.class_418
 *  net.minecraft.class_437
 *  net.minecraft.class_634
 *  net.minecraft.class_7439
 *  net.minecraft.class_746
 */
package ru.levin.modules.player;

import java.util.function.Supplier;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_310;
import net.minecraft.class_418;
import net.minecraft.class_437;
import net.minecraft.class_634;
import net.minecraft.class_7439;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventPacket;
import ru.levin.events.impl.EventUpdate;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.TextSetting;

@FunctionAnnotation(name="AutoRespawn", desc="\u0410\u0432\u0442\u043e\u043c\u0430\u0442\u0438\u0447\u0435\u0441\u043a\u0438 \u0440\u0435\u0441\u043f\u0430\u0432\u043d\u0438\u0442 \u0432\u0430\u0441 \u043f\u0440\u0438 \u0441\u043c\u0435\u0440\u0442\u0438", type=Type.Player)
public class AutoRespawn
extends Function {
    private BooleanSetting autohome = new BooleanSetting("\u0410\u0432\u0442\u043e\u043c\u0430\u0442\u0438\u0447\u0435\u0441\u043a\u0438 \u0442\u0435\u043b\u0435\u043f\u043e\u0440\u0442\u0438\u0440\u043e\u0432\u0430\u0442\u044c\u0441\u044f \u0434\u043e\u043c\u043e\u0439", true);
    private TextSetting home = new TextSetting("\u041d\u0430\u0437\u0432\u0430\u043d\u0438\u0435 \u0442\u043e\u0447\u043a\u0438 \u0434\u043e\u043c\u0430", "home", (Supplier<Boolean>)((Supplier)() -> this.autohome.get()));

    public AutoRespawn() {
        this.addSettings(this.autohome, this.home);
    }

    @Override
    public void onEvent(Event event) {
        EventPacket eventPacket;
        String message;
        class_7439 packet;
        class_2596 class_25962;
        if (event instanceof EventPacket && (class_25962 = (eventPacket = (EventPacket)event).getPacket()) instanceof class_7439 && ((message = (packet = (class_7439)class_25962).comp_763().getString()).contains((CharSequence)"\u0412\u044b \u0431\u044b\u043b\u0438 \u0443\u0431\u0438\u0442\u044b") || message.contains((CharSequence)"\u0443\u0431\u0438\u0442\u044b") || message.contains((CharSequence)"\u043f\u043e\u0442\u0435\u0440\u044f\u043d\u043e \u043c\u043e\u043d\u0435\u0442") || message.contains((CharSequence)"\u043f\u043e\u0442\u0435\u0440\u044f\u043d\u043e") || message.contains((CharSequence)"\u043d\u0430\u0441\u043c\u0435\u0440\u0442\u044c")) && this.autohome.get()) {
            AutoRespawn.mc.field_1724.field_3944.method_45729("/home " + this.home.getValue());
        }
        if (event instanceof EventUpdate) {
            EventUpdate eventUpdate = (EventUpdate)event;
            if (AutoRespawn.mc.field_1755 instanceof class_418) {
                AutoRespawn.mc.field_1724.method_7331();
                mc.method_1507(null);
            }
        }
    }
}

