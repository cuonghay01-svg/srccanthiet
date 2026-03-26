/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Arrays
 *  java.util.Collection
 */
package ru.levin.modules.player;

import java.util.Arrays;
import java.util.Collection;
import ru.levin.events.Event;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.MultiSetting;
import ru.levin.modules.setting.Setting;

@FunctionAnnotation(name="NoPush", desc="\u0423\u0431\u0438\u0432\u0430\u0435\u0442 \u043a\u043e\u043b\u043b\u0438\u0437\u0438\u044e \u043e\u0442 \u0440\u0430\u0437\u043d\u044b\u0445 \u0442\u0438\u043f\u043e\u0432", type=Type.Player)
public class NoPush
extends Function {
    public MultiSetting mods = new MultiSetting("\u0422\u0438\u043f\u044b", (Collection<String>)Arrays.asList((Object[])new String[]{"\u0418\u0433\u0440\u043e\u043a\u0438", "\u0411\u043b\u043e\u043a\u0438"}), new String[]{"\u0412\u043e\u0434\u0430", "\u0418\u0433\u0440\u043e\u043a\u0438", "\u0411\u043b\u043e\u043a\u0438"});

    public NoPush() {
        this.addSettings(this.mods);
    }

    @Override
    public void onEvent(Event event) {
    }
}

