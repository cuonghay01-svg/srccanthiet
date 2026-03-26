/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_1656
 *  net.minecraft.class_2596
 *  net.minecraft.class_2828
 *  net.minecraft.class_2828$class_2829
 *  net.minecraft.class_310
 *  net.minecraft.class_634
 *  net.minecraft.class_638
 *  net.minecraft.class_746
 */
package ru.levin.modules.combat;

import net.minecraft.class_1656;
import net.minecraft.class_2596;
import net.minecraft.class_2828;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.player.EventAttack;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;

@FunctionAnnotation(name="Criticals", type=Type.Combat, desc="\u043f\u0440\u0438 \u0443\u0434\u0430\u0440\u0435 \u0431\u0435\u0437 \u043f\u0440\u044b\u0436\u043a\u0430 \u043d\u0430\u043d\u043e\u0441\u0438\u0442 \u043a\u0440\u0438\u0442\u0438\u0447\u0435\u0441\u043a\u0438\u0439 \u0443\u0434\u0430\u0440")
public class Criticals
extends Function {
    @Override
    public void onEvent(Event event) {
        if (event instanceof EventAttack) {
            this.packet(0.01250004768372);
        }
    }

    private void packet(double y) {
        if (Criticals.mc.field_1724 == null || Criticals.mc.field_1687 == null) {
            return;
        }
        if (Criticals.mc.field_1724.method_24828() || Criticals.mc.field_1724.method_31549().field_7479 || Criticals.mc.field_1724.method_5799() || !Criticals.mc.field_1724.method_5771() && !Criticals.mc.field_1724.method_5869()) {
            Criticals.mc.field_1724.field_3944.method_52787((class_2596)new class_2828.class_2829(Criticals.mc.field_1724.method_23317(), Criticals.mc.field_1724.method_23318() + y, Criticals.mc.field_1724.method_23321(), false, true));
            Criticals.mc.field_1724.field_3944.method_52787((class_2596)new class_2828.class_2829(Criticals.mc.field_1724.method_23317(), Criticals.mc.field_1724.method_23318(), Criticals.mc.field_1724.method_23321(), false, true));
        }
    }
}

