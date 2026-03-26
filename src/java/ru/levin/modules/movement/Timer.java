/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Number
 *  java.lang.String
 *  java.util.function.Supplier
 */
package ru.levin.modules.movement;

import java.util.function.Supplier;
import ru.levin.events.Event;
import ru.levin.events.impl.EventUpdate;
import ru.levin.manager.ClientManager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;

@FunctionAnnotation(name="Timer", type=Type.Move, desc="\u0423\u0441\u043a\u043e\u0440\u0435\u043d\u0438\u0435 \u0438\u0433\u0440\u044b")
public class Timer
extends Function {
    private final SliderSetting timerAmount = new SliderSetting("\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c", 2.0, 0.0, 10.0, 0.009999999776482582);
    private final BooleanSetting smart = new BooleanSetting("\u0423\u043c\u043d\u044b\u0439", true);
    private final SliderSetting ticks = new SliderSetting("\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c \u0443\u0431\u044b\u0432\u0430\u043d\u0438\u044f", 3.799999952316284, 0.15000000596046448, 5.0, 0.10000000149011612, (Supplier<Boolean>)((Supplier)() -> this.smart.get()));
    private float maxViolation = 100.0f;
    private float violation = 0.0f;
    private boolean isCooldown = false;

    public Timer() {
        this.addSettings(this.timerAmount, this.smart, this.ticks);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventUpdate) {
            if (!this.smart.get()) {
                ClientManager.TICK_TIMER = this.timerAmount.get().floatValue();
                return;
            }
            if (this.isCooldown) {
                this.violation -= this.ticks.get().floatValue();
                ClientManager.TICK_TIMER = 1.0f;
                if (this.violation <= 0.0f) {
                    this.violation = 0.0f;
                    this.isCooldown = false;
                }
            } else {
                ClientManager.TICK_TIMER = this.timerAmount.get().floatValue();
                this.violation += this.ticks.get().floatValue();
                if (this.violation >= this.maxViolation) {
                    this.violation = this.maxViolation;
                    this.isCooldown = true;
                }
            }
        }
    }

    @Override
    public void onDisable() {
        ClientManager.TICK_TIMER = 1.0f;
        this.violation = 0.0f;
        this.isCooldown = false;
        super.onDisable();
    }

    @Override
    public void onEnable() {
        this.violation = 0.0f;
        this.isCooldown = false;
        super.onEnable();
    }
}

