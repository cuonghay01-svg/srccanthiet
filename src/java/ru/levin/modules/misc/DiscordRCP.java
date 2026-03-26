/*
 * Decompiled with CFR 0.0.
 */
package ru.levin.modules.misc;

import ru.levin.events.Event;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;

@FunctionAnnotation(name="DiscordRPC", desc="Desactivado para estabilidad en m\u00f3vil", type=Type.Misc)
public class DiscordRCP
extends Function {
    @Override
    public void onEvent(Event event) {
    }

    @Override
    public void onEnable() {
        this.toggle();
    }

    @Override
    public void onDisable() {
    }
}

