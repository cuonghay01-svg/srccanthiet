/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.String
 *  java.util.function.Supplier
 */
package ru.levin.modules.render;

import java.util.function.Supplier;
import ru.levin.events.Event;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;

@FunctionAnnotation(name="AspectRatio", desc="\u041f\u043e\u0437\u0432\u043e\u043b\u044f\u0435\u0442 \u0438\u0437\u043c\u0435\u043d\u044f\u0442\u044c \u0441\u043e\u043e\u0442\u043d\u043e\u0448\u0435\u043d\u0438\u0435 \u0441\u0442\u043e\u0440\u043e\u043d \u044d\u043a\u0440\u0430\u043d\u0430", type=Type.Render)
public class AspectRatio
extends Function {
    public final ModeSetting mods = new ModeSetting("\u0420\u0435\u0436\u0438\u043c", "16:9", "4:3", "16:9", "1:1", "16:10", "\u041a\u0430\u0441\u0442\u043e\u043c\u043d\u044b\u0439");
    public final SliderSetting slider = new SliderSetting("\u0421\u043e\u043e\u0442\u043d\u043e\u0448\u0435\u043d\u0438\u0435", 1.7999999523162842, 0.10000000149011612, 5.0, 0.10000000149011612, (Supplier<Boolean>)((Supplier)() -> this.mods.is("\u041a\u0430\u0441\u0442\u043e\u043c\u043d\u044b\u0439")));

    public AspectRatio() {
        this.addSettings(this.mods, this.slider);
    }

    @Override
    public void onEvent(Event event) {
    }
}

