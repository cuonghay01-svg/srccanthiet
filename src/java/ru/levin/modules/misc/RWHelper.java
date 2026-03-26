/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.String
 *  net.minecraft.class_1656
 *  net.minecraft.class_243
 *  net.minecraft.class_304
 *  net.minecraft.class_310
 *  net.minecraft.class_315
 *  net.minecraft.class_746
 */
package ru.levin.modules.misc;

import net.minecraft.class_1656;
import net.minecraft.class_243;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.move.EventMotion;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.BindBooleanSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.util.move.MoveUtil;

@FunctionAnnotation(name="RWHelper", desc="", type=Type.Misc)
public class RWHelper
extends Function {
    private final BindBooleanSetting dragonFly = new BindBooleanSetting("DragonFly", "\u041f\u043e\u0437\u0432\u043e\u043b\u044f\u0435\u0442 \u043b\u0435\u0442\u0430\u0442\u044c \u0431\u044b\u0441\u0442\u0440\u0435\u0435 \u043d\u0430 \u0434\u0440\u0430\u0433\u043e\u043d\u0435", true);

    public RWHelper() {
        this.addSettings(this.dragonFly);
    }

    @Override
    public void onEvent(Event event) {
        boolean noForward;
        if (!(event instanceof EventMotion)) {
            return;
        }
        if (!this.dragonFly.get() || !RWHelper.mc.field_1724.method_31549().field_7479) {
            return;
        }
        MoveUtil.setSpeed(1.0f);
        float y = 0.0f;
        boolean bl = noForward = RWHelper.mc.field_1724.field_6250 == 0.0f && !RWHelper.mc.field_1690.field_1913.method_1434() && !RWHelper.mc.field_1690.field_1849.method_1434();
        if (RWHelper.mc.field_1690.field_1903.method_1434()) {
            y = noForward ? 0.5f : 0.25f;
        } else if (RWHelper.mc.field_1690.field_1832.method_1434()) {
            y = noForward ? -0.5f : -0.25f;
        }
        RWHelper.mc.field_1724.method_18800(RWHelper.mc.field_1724.method_18798().field_1352, (double)y, RWHelper.mc.field_1724.method_18798().field_1350);
    }
}

