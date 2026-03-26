/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1922
 *  net.minecraft.class_2338
 *  net.minecraft.class_239
 *  net.minecraft.class_239$class_240
 *  net.minecraft.class_265
 *  net.minecraft.class_2680
 *  net.minecraft.class_310
 *  net.minecraft.class_3965
 *  net.minecraft.class_638
 */
package ru.levin.modules.render;

import net.minecraft.class_1922;
import net.minecraft.class_2338;
import net.minecraft.class_239;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_638;
import ru.levin.events.Event;
import ru.levin.events.impl.render.EventRender3D;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.util.color.ColorUtil;
import ru.levin.util.render.Render3DUtil;

@FunctionAnnotation(name="BlockHighLight", desc="\u041f\u043e\u0434\u0441\u0432\u0435\u0447\u0438\u0432\u0430\u0435\u0442 \u0442\u0435\u043a\u0443\u0449\u0438\u0439 \u0431\u043b\u043e\u043a, \u043d\u0430 \u043a\u043e\u0442\u043e\u0440\u044b\u0439 \u0442\u044b \u043d\u0430\u0432\u0451\u043b\u0441\u044f", type=Type.Render)
public class BlockHighLight
extends Function {
    @Override
    public void onEvent(Event event) {
        if (!(event instanceof EventRender3D)) {
            return;
        }
        EventRender3D e = (EventRender3D)event;
        class_239 class_2392 = BlockHighLight.mc.field_1765;
        if (!(class_2392 instanceof class_3965)) {
            return;
        }
        class_3965 result = (class_3965)class_2392;
        if (result.method_17783() != class_239.class_240.field_1332) {
            return;
        }
        class_2338 pos = result.method_17777();
        if (pos == null) {
            return;
        }
        Render3DUtil.drawShapeAlternative(pos, BlockHighLight.mc.field_1687.method_8320(pos).method_26218((class_1922)BlockHighLight.mc.field_1687, pos), ColorUtil.getColorStyle(360.0f), 2.0f, true, true);
    }
}

