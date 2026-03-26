/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.String
 */
package ru.levin.modules.render;

import ru.levin.events.Event;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.Setting;

@FunctionAnnotation(name="ItemPhysic", desc="\u041a\u0440\u0430\u0441\u0438\u0432\u043e \u043b\u0435\u0436\u0430\u0442 \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u044b \u043d\u0430 \u0437\u0435\u043c\u043b\u0435", type=Type.Render)
public class ItemPhysic
extends Function {
    public final ModeSetting mode = new ModeSetting("\u0424\u0438\u0437\u0438\u043a\u0430", "\u041e\u0431\u044b\u0447\u043d\u0430\u044f", "\u041e\u0431\u044b\u0447\u043d\u0430\u044f", "2D");

    public ItemPhysic() {
        this.addSettings(this.mode);
    }

    @Override
    public void onEvent(Event event) {
    }
}

