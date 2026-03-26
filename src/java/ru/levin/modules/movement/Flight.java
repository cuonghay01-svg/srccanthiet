/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Number
 *  java.lang.String
 *  net.minecraft.class_1297
 *  net.minecraft.class_1661
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_2596
 *  net.minecraft.class_2848
 *  net.minecraft.class_2848$class_2849
 *  net.minecraft.class_304
 *  net.minecraft.class_310
 *  net.minecraft.class_315
 *  net.minecraft.class_634
 *  net.minecraft.class_746
 */
package ru.levin.modules.movement;

import net.minecraft.class_1297;
import net.minecraft.class_1661;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2596;
import net.minecraft.class_2848;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_634;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventUpdate;
import ru.levin.events.impl.move.EventMotion;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;
import ru.levin.util.move.MoveUtil;
import ru.levin.util.player.InventoryUtil;
import ru.levin.util.player.TimerUtil;

@FunctionAnnotation(name="Flight", desc="", type=Type.Move)
public class Flight
extends Function {
    private final ModeSetting mode = new ModeSetting("\u0422\u0438\u043f", "Motion", "Motion", "ElytraRWOld");
    private final SliderSetting xspeed = new SliderSetting("X - \u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c", 1.0, 0.0, 5.0, 0.10000000149011612);
    private final SliderSetting yspeed = new SliderSetting("Y - \u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c", 1.0, 0.0, 5.0, 0.10000000149011612);
    private final TimerUtil timerUtil = new TimerUtil();
    private final TimerUtil swapTimer = new TimerUtil();
    int item = -1;

    public Flight() {
        this.addSettings(this.mode, this.xspeed, this.yspeed);
    }

    @Override
    public void onEvent(Event event) {
        if (this.mode.is("Motion") && event instanceof EventMotion) {
            double y = 0.0;
            if (Flight.mc.field_1690.field_1903.method_1434()) {
                y = this.yspeed.get().floatValue();
            } else if (Flight.mc.field_1690.field_1832.method_1434()) {
                y = -this.yspeed.get().floatValue();
            }
            Flight.mc.field_1724.method_18800(0.0, y, 0.0);
            if (Flight.mc.field_1690.field_1867.method_1434()) {
                MoveUtil.setMotion(this.xspeed.get().floatValue());
            }
        }
        if (this.mode.is("ElytraRWOld") && event instanceof EventUpdate) {
            for (int i = 0; i < 9; ++i) {
                if (!Flight.mc.field_1724.method_31548().method_5438(i).method_31574(class_1802.field_8833) || Flight.mc.field_1724.method_24828() || Flight.mc.field_1724.method_5869() || Flight.mc.field_1724.method_5771() || Flight.mc.field_1724.method_6128()) continue;
                int swapDelay = 520;
                if (this.timerUtil.hasTimeElapsed(swapDelay)) {
                    this.swapTimer.reset();
                    InventoryUtil.swapSlotsUniversal(6, i, false, false);
                    mc.method_1562().method_52787((class_2596)new class_2848((class_1297)Flight.mc.field_1724, class_2848.class_2849.field_12982));
                    Flight.mc.field_1724.method_23669();
                    InventoryUtil.swapSlotsUniversal(6, i, false, false);
                    this.item = i;
                    this.timerUtil.reset();
                }
                if (!Flight.mc.field_1724.method_6128()) continue;
                InventoryUtil.inventorySwapClick2(class_1802.field_8639, true, false);
            }
        }
    }
}

