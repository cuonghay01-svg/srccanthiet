/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Number
 *  java.lang.String
 *  java.util.function.Supplier
 *  net.minecraft.class_243
 *  net.minecraft.class_304
 *  net.minecraft.class_310
 *  net.minecraft.class_315
 *  net.minecraft.class_746
 */
package ru.levin.modules.movement;

import java.util.function.Supplier;
import net.minecraft.class_243;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;
import ru.levin.util.move.MoveUtil;

@FunctionAnnotation(name="NoWeb", type=Type.Move)
public class NoWeb
extends Function {
    private final ModeSetting mode = new ModeSetting("\u0420\u0435\u0436\u0438\u043c", "Custom", "Custom", "ReallyWorld");
    private final SliderSetting speedXZ = new SliderSetting("\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c \u043f\u043e X \u0438 Z", 0.10000000149011612, 0.10000000149011612, 1.0, 0.10000000149011612, (Supplier<Boolean>)((Supplier)() -> this.mode.is("Custom")));
    private final SliderSetting speedY = new SliderSetting("\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c \u043f\u043e Y", 0.10000000149011612, 0.10000000149011612, 4.0, 0.10000000149011612, (Supplier<Boolean>)((Supplier)() -> this.mode.is("Custom")));

    public NoWeb() {
        this.addSettings(this.mode, this.speedXZ, this.speedY);
    }

    @Override
    public void onEvent(Event event) {
        if (this.mode.getIndex() == 0) {
            this.custom();
        }
        if (this.mode.getIndex() == 1) {
            this.reallyWorld();
        }
    }

    private void custom() {
        if (MoveUtil.isInWeb()) {
            class_243 velocity = NoWeb.mc.field_1724.method_18798();
            NoWeb.mc.field_1724.method_18800(velocity.field_1352, 0.0, velocity.field_1350);
            if (NoWeb.mc.field_1690.field_1903.method_1434()) {
                NoWeb.mc.field_1724.method_18800(velocity.field_1352, (double)this.speedY.get().floatValue(), velocity.field_1350);
            }
            if (NoWeb.mc.field_1690.field_1832.method_1434()) {
                NoWeb.mc.field_1724.method_18800(velocity.field_1352, (double)(-this.speedY.get().floatValue()), velocity.field_1350);
            }
            MoveUtil.setSpeed(this.speedXZ.get().floatValue());
        }
    }

    private void reallyWorld() {
        if (MoveUtil.isInWeb()) {
            class_243 velocity = NoWeb.mc.field_1724.method_18798();
            NoWeb.mc.field_1724.method_18800(velocity.field_1352, 0.0, velocity.field_1350);
            if (NoWeb.mc.field_1690.field_1903.method_1434()) {
                NoWeb.mc.field_1724.method_18800(velocity.field_1352, 0.9, velocity.field_1350);
            }
            if (NoWeb.mc.field_1690.field_1832.method_1434()) {
                NoWeb.mc.field_1724.method_18800(velocity.field_1352, -0.9, velocity.field_1350);
            }
            MoveUtil.setSpeed(0.21f);
        }
    }
}

