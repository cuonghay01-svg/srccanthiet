/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Arrays
 *  java.util.Collection
 *  ru.levin.modules.FunctionAnnotation
 *  ru.levin.modules.Type
 *  ru.levin.modules.setting.ModeSetting
 *  ru.levin.modules.setting.SliderSetting
 */
package ru.levin.modules.misc;

import java.util.Arrays;
import java.util.Collection;
import ru.levin.events.Event;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.MultiSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;

@FunctionAnnotation(name="ClientSounds", desc="\u0417\u0432\u0443\u043a\u0438", type=Type.Misc)
public class ClientSounds
extends Function {
    public final MultiSetting check = new MultiSetting("\u0412\u044b\u0431\u0440\u0430\u0442\u044c", (Collection<String>)Arrays.asList((Object[])new String[]{"\u0412\u0445\u043e\u0434 \u0432 \u043a\u043b\u0438\u0435\u043d\u0442"}), new String[]{"\u0412\u0445\u043e\u0434 \u0432 \u043a\u043b\u0438\u0435\u043d\u0442"});
    public final ModeSetting mode = new ModeSetting("\u041c\u043e\u0434", "Type-1", new String[]{"Type-1", "Type-2", "Type-3", "Type-4"});
    public final SliderSetting volume = new SliderSetting("\u0413\u0440\u043e\u043c\u043a\u043e\u0441\u0442\u044c", 100.0, 1.0, 100.0, 1.0);

    public ClientSounds() {
        this.addSettings(new Setting[]{this.check, this.mode, this.volume});
    }

    @Override
    public void onEvent(Event event) {
    }
}

