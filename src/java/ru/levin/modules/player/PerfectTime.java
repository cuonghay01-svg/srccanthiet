/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1309
 *  net.minecraft.class_1764
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1835
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350
 *  net.minecraft.class_2596
 *  net.minecraft.class_2846
 *  net.minecraft.class_2846$class_2847
 *  net.minecraft.class_310
 *  net.minecraft.class_634
 *  net.minecraft.class_746
 */
package ru.levin.modules.player;

import net.minecraft.class_1309;
import net.minecraft.class_1764;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1835;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2596;
import net.minecraft.class_2846;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventUpdate;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;

@FunctionAnnotation(name="PerfectTime", desc="\u0410\u0432\u0442\u043e\u043c\u0430\u0442\u0438\u0447\u0435\u0441\u043a\u0438 \u043e\u0442\u043f\u0443\u0441\u043a\u0430\u0435\u0442 \u0442\u0440\u0435\u0437\u0443\u0431\u0435\u0446 \u0438\u043b\u0438 \u0430\u0440\u0431\u0430\u043b\u0435\u0442, \u043a\u043e\u0433\u0434\u0430 \u043e\u043d\u0438 \u043f\u043e\u043b\u043d\u043e\u0441\u0442\u044c\u044e \u043d\u0430\u0442\u044f\u043d\u0443\u0442\u044b", type=Type.Player)
public class PerfectTime
extends Function {
    @Override
    public void onEvent(Event event) {
        if (!(event instanceof EventUpdate) || PerfectTime.mc.field_1724 == null || !PerfectTime.mc.field_1724.method_6115()) {
            return;
        }
        class_1799 stack = PerfectTime.mc.field_1724.method_6047();
        class_1792 item = stack.method_7909();
        int useTime = stack.method_7935((class_1309)PerfectTime.mc.field_1724) - PerfectTime.mc.field_1724.method_6014();
        if (item instanceof class_1835 && useTime >= 10) {
            this.releaseUse();
        } else if (item instanceof class_1764 && useTime >= stack.method_7935((class_1309)PerfectTime.mc.field_1724) - 1) {
            this.releaseUse();
        }
    }

    private void releaseUse() {
        PerfectTime.mc.field_1724.field_3944.method_52787((class_2596)new class_2846(class_2846.class_2847.field_12974, class_2338.field_10980, class_2350.field_11033));
        PerfectTime.mc.field_1724.method_6075();
    }
}

