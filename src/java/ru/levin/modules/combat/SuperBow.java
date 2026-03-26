/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Number
 *  java.lang.String
 *  net.minecraft.class_1297
 *  net.minecraft.class_2596
 *  net.minecraft.class_2828
 *  net.minecraft.class_2828$class_2829
 *  net.minecraft.class_2846
 *  net.minecraft.class_2846$class_2847
 *  net.minecraft.class_2848
 *  net.minecraft.class_2848$class_2849
 *  net.minecraft.class_310
 *  net.minecraft.class_634
 *  net.minecraft.class_638
 *  net.minecraft.class_746
 */
package ru.levin.modules.combat;

import net.minecraft.class_1297;
import net.minecraft.class_2596;
import net.minecraft.class_2828;
import net.minecraft.class_2846;
import net.minecraft.class_2848;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventPacket;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;

@FunctionAnnotation(name="SuperBow", type=Type.Combat, desc="\u0423\u0432\u0435\u043b\u0438\u0447\u0438\u0432\u0430\u0435\u0442 \u0441\u0438\u043b\u0443 \u0443\u0440\u043e\u043d\u0430 \u043e\u0442 \u043b\u0443\u043a\u0430")
public class SuperBow
extends Function {
    private final SliderSetting power = new SliderSetting("\u0421\u0438\u043b\u0430", 30.0, 1.0, 200.0, 1.0);

    public SuperBow() {
        this.addSettings(this.power);
    }

    @Override
    public void onEvent(Event event) {
        class_2846 p;
        class_2596 class_25962;
        EventPacket e;
        if (SuperBow.mc.field_1724 == null || SuperBow.mc.field_1687 == null) {
            return;
        }
        if (event instanceof EventPacket && (class_25962 = (e = (EventPacket)event).getPacket()) instanceof class_2846 && (p = (class_2846)class_25962).method_12363() == class_2846.class_2847.field_12974) {
            SuperBow.mc.field_1724.field_3944.method_52787((class_2596)new class_2848((class_1297)SuperBow.mc.field_1724, class_2848.class_2849.field_12981));
            for (int i = 0; i < this.power.get().intValue(); ++i) {
                SuperBow.mc.field_1724.field_3944.method_52787((class_2596)new class_2828.class_2829(SuperBow.mc.field_1724.method_23317(), SuperBow.mc.field_1724.method_23318() - 1.0E-9, SuperBow.mc.field_1724.method_23321(), true, true));
                SuperBow.mc.field_1724.field_3944.method_52787((class_2596)new class_2828.class_2829(SuperBow.mc.field_1724.method_23317(), SuperBow.mc.field_1724.method_23318() + 1.0E-9, SuperBow.mc.field_1724.method_23321(), true, false));
            }
        }
    }
}

