/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Arrays
 *  java.util.Collection
 */
package ru.levin.modules.render;

import java.util.Arrays;
import java.util.Collection;
import ru.levin.events.Event;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.MultiSetting;
import ru.levin.modules.setting.Setting;

@FunctionAnnotation(name="NoRender", type=Type.Render, desc="\u0423\u0431\u0438\u0440\u0430\u0435\u0442 \u0440\u0430\u0437\u043d\u044b\u0435 \u0442\u0438\u043f\u044b \u043d\u0430 \u044d\u043a\u0440\u0430\u043d\u0435")
public class NoRender
extends Function {
    public MultiSetting mods = new MultiSetting("\u0423\u0431\u0440\u0430\u0442\u044c", (Collection<String>)Arrays.asList((Object[])new String[]{"\u0422\u0440\u044f\u0441\u043a\u0430 \u043a\u0430\u043c\u0435\u0440\u044b", "\u041e\u0433\u043e\u043d\u044c \u043d\u0430 \u044d\u043a\u0440\u0430\u043d\u0435", "\u0412\u043e\u0434\u0430 \u043d\u0430 \u044d\u043a\u0440\u0430\u043d\u0435", "\u0423\u0434\u0443\u0448\u044c\u0435", "\u041f\u043b\u043e\u0445\u0438\u0435 \u044d\u0444\u0444\u0435\u043a\u0442\u044b"}), new String[]{"\u0422\u0440\u044f\u0441\u043a\u0430 \u043a\u0430\u043c\u0435\u0440\u044b", "\u041e\u0433\u043e\u043d\u044c \u043d\u0430 \u044d\u043a\u0440\u0430\u043d\u0435", "\u0412\u043e\u0434\u0430 \u043d\u0430 \u044d\u043a\u0440\u0430\u043d\u0435", "\u0423\u0434\u0443\u0448\u044c\u0435", "\u0421\u043a\u043e\u0440\u0431\u043e\u0440\u0434", "\u041f\u043b\u043e\u0445\u0438\u0435 \u044d\u0444\u0444\u0435\u043a\u0442\u044b"});

    public NoRender() {
        this.addSettings(this.mods);
    }

    @Override
    public void onEvent(Event event) {
    }
}

