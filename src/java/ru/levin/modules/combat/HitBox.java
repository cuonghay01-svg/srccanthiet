/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.String
 */
package ru.levin.modules.combat;

import ru.levin.events.Event;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;

@FunctionAnnotation(name="HitBox", type=Type.Combat, desc="\u041f\u043e\u0437\u0432\u043e\u043b\u044f\u0435\u0442 \u0443\u0432\u0435\u043b\u0438\u0447\u0438\u0432\u0430\u0442\u044c \u0445\u0438\u0442-\u0431\u043e\u043a\u0441 \u0438\u0433\u0440\u043e\u043a\u043e\u0432")
public class HitBox
extends Function {
    public SliderSetting size = new SliderSetting("\u0420\u0430\u0437\u043c\u0435\u0440", 0.4000000059604645, 0.10000000149011612, 5.5, 0.10000000149011612);

    public HitBox() {
        this.addSettings(this.size);
    }

    @Override
    public void onEvent(Event event) {
    }
}

