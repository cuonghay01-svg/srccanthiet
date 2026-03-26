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
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.Setting;

@FunctionAnnotation(name="NoInteract", desc="\u041d\u0435 \u0434\u0430\u0441\u0442 \u0432\u0430\u043c \u043e\u0442\u043a\u0440\u044b\u0442\u044c \u043a\u043e\u043d\u0442\u0435\u0439\u043d\u0435\u0440 \u043f\u043e \u043d\u0430\u0436\u0430\u0442\u0438\u044e \u043d\u0430 \u041f\u041a\u041c", type=Type.Player)
public class NoInteract
extends Function {
    public final BooleanSetting onlyAura = new BooleanSetting("\u0422\u043e\u043b\u044c\u043a\u043e \u0441 AttackAura", false);

    public NoInteract() {
        this.addSettings(this.onlyAura);
    }

    @Override
    public void onEvent(Event event) {
    }
}

