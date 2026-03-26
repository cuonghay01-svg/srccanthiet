/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.System
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.Optional
 *  net.minecraft.class_1661
 *  net.minecraft.class_1799
 *  net.minecraft.class_1890
 *  net.minecraft.class_1893
 *  net.minecraft.class_2189
 *  net.minecraft.class_2248
 *  net.minecraft.class_2338
 *  net.minecraft.class_2378
 *  net.minecraft.class_239
 *  net.minecraft.class_2680
 *  net.minecraft.class_2960
 *  net.minecraft.class_304
 *  net.minecraft.class_310
 *  net.minecraft.class_315
 *  net.minecraft.class_3965
 *  net.minecraft.class_5321
 *  net.minecraft.class_5455
 *  net.minecraft.class_638
 *  net.minecraft.class_6880
 *  net.minecraft.class_746
 */
package ru.levin.modules.player;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.minecraft.class_1661;
import net.minecraft.class_1799;
import net.minecraft.class_1890;
import net.minecraft.class_1893;
import net.minecraft.class_2189;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2378;
import net.minecraft.class_239;
import net.minecraft.class_2680;
import net.minecraft.class_2960;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_3965;
import net.minecraft.class_5321;
import net.minecraft.class_5455;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventUpdate;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;

@FunctionAnnotation(name="AutoTool", desc="\u0411\u0435\u0440\u0451\u0442 \u0432 \u0440\u0443\u043a\u0443 \u043b\u0443\u0447\u0448\u0438\u0439 \u0438\u043d\u0441\u0442\u0440\u0443\u043c\u0435\u043d\u0442 \u0434\u043b\u044f \u043b\u043e\u043c\u0430\u043d\u0438\u044f", type=Type.Player)
public class AutoTool
extends Function {
    public static int itemIndex;
    private boolean swap;
    private long swapDelay;
    private final List<Integer> lastItem = new ArrayList();

    @Override
    public void onEvent(Event event) {
        if (!(event instanceof EventUpdate)) {
            return;
        }
        if (!(AutoTool.mc.field_1765 instanceof class_3965)) {
            return;
        }
        class_3965 result = (class_3965)AutoTool.mc.field_1765;
        if (result == null) {
            return;
        }
        class_2338 pos = result.method_17777();
        if (pos == null || AutoTool.mc.field_1687.method_8320(pos).method_26215()) {
            return;
        }
        int toolSlot = AutoTool.getBest(pos);
        if (toolSlot != -1 && AutoTool.mc.field_1690.field_1886.method_1434()) {
            this.lastItem.add((Object)AutoTool.mc.field_1724.method_31548().field_7545);
            AutoTool.mc.field_1724.method_31548().field_7545 = toolSlot;
            itemIndex = toolSlot;
            this.swap = true;
            this.swapDelay = System.currentTimeMillis();
        } else if (this.swap && !this.lastItem.isEmpty() && System.currentTimeMillis() >= this.swapDelay + 200L) {
            AutoTool.mc.field_1724.method_31548().field_7545 = (Integer)this.lastItem.get(0);
            itemIndex = (Integer)this.lastItem.get(0);
            this.lastItem.clear();
            this.swap = false;
        }
    }

    public static int getBest(class_2338 pos) {
        if (pos == null) {
            return -1;
        }
        int index = -1;
        float currentFastest = 1.0f;
        for (int i = 0; i < 9; ++i) {
            class_1799 stack = AutoTool.mc.field_1724.method_31548().method_5438(i);
            if (stack == class_1799.field_8037 || stack.method_7936() - stack.method_7919() <= 10) continue;
            float digSpeed = class_1890.method_8225((class_6880)((class_6880)AutoTool.mc.field_1687.method_30349().method_30530(class_1893.field_9131.method_58273()).method_10223(class_1893.field_9131.method_29177()).get()), (class_1799)stack);
            float destroySpeed = stack.method_7924(AutoTool.mc.field_1687.method_8320(pos));
            if (AutoTool.mc.field_1687.method_8320(pos).method_26204() instanceof class_2189 || !(digSpeed + destroySpeed > currentFastest)) continue;
            currentFastest = digSpeed + destroySpeed;
            index = i;
        }
        return index;
    }
}

