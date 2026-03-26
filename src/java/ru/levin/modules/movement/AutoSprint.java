/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_304
 *  net.minecraft.class_310
 *  net.minecraft.class_315
 */
package ru.levin.modules.movement;

import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import ru.levin.events.Event;
import ru.levin.events.impl.EventUpdate;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;

@FunctionAnnotation(name="AutoSprint", desc="\u0410\u0432\u0442\u043e\u043c\u0430\u0442\u0438\u0447\u0435\u0441\u043a\u0438 \u0432\u043a\u043b\u044e\u0447\u0430\u0435\u0442 \u0431\u0435\u0433", type=Type.Move)
public class AutoSprint
extends Function {
    @Override
    public void onEvent(Event event) {
        if (event instanceof EventUpdate) {
            AutoSprint.mc.field_1690.field_1867.method_23481(true);
        }
    }

    @Override
    protected void onDisable() {
        AutoSprint.mc.field_1690.field_1867.method_23481(false);
        super.onDisable();
    }
}

