/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  ru.levin.modules.FunctionAnnotation
 *  ru.levin.modules.Type
 */
package ru.levin.modules.misc;

import ru.levin.events.Event;
import ru.levin.manager.Manager;
import ru.levin.manager.ircManager.IrcManager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;

@FunctionAnnotation(name="IRC", desc="\u0427\u0430\u0442 \u043c\u0435\u0436\u0434\u0443 \u044e\u0437\u0435\u0440\u0430\u043c\u0438 \u0434\u0440\u0443\u0433\u0438\u0445 \u043a\u043b\u0438\u0435\u043d\u0442\u043e\u0432", type=Type.Misc)
public class IRC
extends Function {
    @Override
    public void onEvent(Event event) {
    }

    @Override
    protected void onDisable() {
        Manager.IRC_MANAGER.shutdown();
        super.onDisable();
    }
}

