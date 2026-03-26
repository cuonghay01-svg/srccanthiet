/*
 * Decompiled with CFR 0.0.
 */
package ru.levin.modules.combat;

import ru.levin.events.Event;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.Setting;

@FunctionAnnotation(name="NoFriendDamage", keywords={"NFD", "FriendDamage"}, type=Type.Combat, desc="\u041e\u0442\u043a\u043b\u044e\u0447\u0430\u0435\u0442 \u0443\u0440\u043e\u043d \u043f\u043e \u0434\u0440\u0443\u0437\u044c\u044f\u043c")
public class NoFriendDamage
extends Function {
    public NoFriendDamage() {
        this.addSettings(new Setting[0]);
    }

    @Override
    public void onEvent(Event event) {
    }
}

