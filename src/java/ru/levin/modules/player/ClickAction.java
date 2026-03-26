/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.String
 */
package ru.levin.modules.player;

import ru.levin.events.Event;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.ModeSetting;

@FunctionAnnotation(name="ClickAction", keywords={"SwapAction"}, desc="\u0421\u0442\u0430\u0432\u0438\u0442 \u0441\u0432\u0430\u043f\u044b \u043f\u043e\u0434 \u0432\u044b\u0431\u0440\u0430\u043d\u043d\u044b\u0439 \u0442\u0438\u043f \u0441\u0435\u0440\u0432\u0435\u0440\u0430 (\u0447\u0442\u043e\u0431\u044b \u043d\u0435 \u0437\u0430\u0431\u0430\u043d\u0438\u043b\u043e)", type=Type.Player)
public class ClickAction
extends Function {
    public final ModeSetting type = new ModeSetting("\u0422\u0438\u043f", "ReallyWorld", "ReallyWorld", "FunTime", "HollyWorld");

    @Override
    public void onEvent(Event event) {
    }

    public final boolean nonBatch() {
        return this.type.is("ReallyWorld");
    }

    public final boolean batch() {
        return this.type.is("FunTime") || this.type.is("HollyWorld");
    }
}

