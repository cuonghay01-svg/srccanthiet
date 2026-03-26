/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Number
 *  java.lang.String
 *  java.lang.System
 *  net.minecraft.class_243
 *  net.minecraft.class_304
 *  net.minecraft.class_310
 *  net.minecraft.class_315
 *  net.minecraft.class_437
 *  net.minecraft.class_495
 *  net.minecraft.class_746
 */
package ru.levin.modules.player;

import net.minecraft.class_243;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_437;
import net.minecraft.class_495;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.move.EventMotion;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;
import ru.levin.util.move.MoveUtil;

@FunctionAnnotation(name="HighJump", type=Type.Move)
public class HighJump
extends Function {
    private final SliderSetting sila = new SliderSetting("\u0421\u0438\u043b\u0430", 2.0, 0.0, 5.0, 0.10000000149011612);
    private boolean wasShulkerOpen = false;
    private long jumpStartTime = 0L;
    private long guiOpenTime = 0L;

    public HighJump() {
        this.addSettings(this.sila);
    }

    @Override
    public void onEvent(Event event) {
        if (!(event instanceof EventMotion)) {
            return;
        }
        HighJump.mc.field_1724.method_18800(HighJump.mc.field_1724.method_18798().field_1352, (double)this.sila.get().floatValue(), HighJump.mc.field_1724.method_18798().field_1350);
        if (HighJump.mc.field_1690.field_1867.method_1434()) {
            MoveUtil.setMotion(this.sila.get().floatValue());
        }
        long currentTime = System.currentTimeMillis();
        if (HighJump.mc.field_1755 instanceof class_495 && this.guiOpenTime == 0L) {
            this.wasShulkerOpen = true;
            this.guiOpenTime = currentTime;
        }
        if (this.guiOpenTime != 0L && currentTime - this.guiOpenTime >= 800L) {
            HighJump.mc.field_1724.method_3137();
            HighJump.mc.field_1724.method_7346();
            this.guiOpenTime = 0L;
        }
        if (this.wasShulkerOpen && HighJump.mc.field_1755 == null) {
            this.wasShulkerOpen = false;
            this.jumpStartTime = currentTime;
            HighJump.mc.field_1724.method_18800(HighJump.mc.field_1724.method_18798().field_1352, (double)this.sila.get().floatValue(), HighJump.mc.field_1724.method_18798().field_1350);
            if (HighJump.mc.field_1690.field_1867.method_1434()) {
                MoveUtil.setMotion(this.sila.get().floatValue());
            }
        }
        if (this.jumpStartTime != 0L && currentTime - this.jumpStartTime >= 3000L) {
            this.jumpStartTime = 0L;
        }
    }
}

