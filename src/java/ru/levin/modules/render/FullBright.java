/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1293
 *  net.minecraft.class_1294
 *  net.minecraft.class_1297
 *  net.minecraft.class_310
 *  net.minecraft.class_6880
 *  net.minecraft.class_746
 */
package ru.levin.modules.render;

import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_310;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventUpdate;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;

@FunctionAnnotation(name="FullBright", desc="\u041e\u0441\u0432\u0435\u0449\u0430\u0435\u0442 \u043c\u0435\u0441\u0442\u043d\u043e\u0441\u0442\u044c", type=Type.Render)
public class FullBright
extends Function {
    private final class_1293 nightVisionEffect = new class_1293(class_1294.field_5925, -1, 255, false, false, true);

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventUpdate) {
            FullBright.mc.field_1724.method_37222(this.nightVisionEffect, (class_1297)FullBright.mc.field_1724);
        }
    }

    @Override
    public void onDisable() {
        FullBright.mc.field_1724.method_6016(this.nightVisionEffect.method_5579());
        super.onDisable();
    }
}

