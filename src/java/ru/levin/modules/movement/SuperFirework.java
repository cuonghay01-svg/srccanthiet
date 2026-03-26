/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.String
 *  java.util.function.Supplier
 */
package ru.levin.modules.movement;

import java.util.function.Supplier;
import ru.levin.events.Event;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;

@FunctionAnnotation(name="SuperFirework", desc="\u0414\u0430\u0451\u0442 \u0431\u043e\u043b\u044c\u0448\u0435 \u0431\u0443\u0441\u0442\u0430 \u043e\u0442 \u0444\u0435\u0439\u0435\u0440\u0432\u0435\u0440\u043a", type=Type.Move)
public class SuperFirework
extends Function {
    public ModeSetting mode = new ModeSetting("\u041c\u043e\u0434", "BravoHvH", "BravoHvH", "ReallyWorld", "PulseHVH", "Custom");
    public final SliderSetting speed = new SliderSetting("\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c", 1.7000000476837158, 1.5, 8.0, 0.009999999776482582, (Supplier<Boolean>)((Supplier)() -> this.mode.is("Custom")));
    public final BooleanSetting nearBoost = new BooleanSetting("\u0423\u0441\u043a\u043e\u0440\u0435\u043d\u0438\u0435 \u0435\u0441\u043b\u0438 \u0440\u044f\u0434\u043e\u043c \u0438\u0433\u0440\u043e\u043a", false, "\u041c\u043e\u0436\u0435\u0442 \u0444\u043b\u0430\u0433\u0430\u0442\u044c \u043d\u0430 \u043d\u043e\u0432\u044b\u0439 \u0432\u0435\u0440\u0441\u0438\u044f\u0445 GrimAC");
    public float speedXZ = 1.5f;
    public float speedY = 1.5f;
    public float diag1 = 5.0f;
    public float diag2 = 5.0f;
    public float diag3 = 5.0f;
    public float diag4 = 5.0f;
    public float diag5 = 5.0f;
    public float diag6 = 5.0f;
    public float diag7 = 5.0f;
    public float diag8 = 5.0f;
    public float diag9 = 5.0f;
    public float diag10 = 5.0f;
    public float speedD_1 = 1.5f;
    public float speedD_2 = 1.5f;
    public float speedD_3 = 1.5f;
    public float speedD_4 = 1.5f;
    public float speedD_5 = 1.5f;
    public float speedD_6 = 1.5f;
    public float speedD_7 = 1.5f;
    public float speedD_8 = 1.5f;
    public float speedD_9 = 1.5f;
    public float speedPitch = 1.5f;
    public float speedPitchY = 1.5f;
    public float speedNXZ = 1.5f;
    public float speedNY = 1.5f;

    public SuperFirework() {
        this.addSettings(this.mode, this.speed, this.nearBoost);
    }

    @Override
    public void onEvent(Event event) {
        this.speedXZ = 1.61f;
        this.speedY = 1.61f;
        this.diag1 = 4.0f;
        this.diag2 = 8.0f;
        this.diag3 = 12.0f;
        this.diag4 = 16.0f;
        this.diag5 = 20.0f;
        this.diag6 = 24.0f;
        this.diag7 = 28.0f;
        this.diag8 = 32.0f;
        this.diag9 = 36.0f;
        this.diag10 = 40.0f;
        this.speedPitch = 2.5f;
        this.speedPitchY = 2.5f;
        this.speedD_1 = 2.2f;
        this.speedD_2 = 2.06f;
        this.speedD_3 = 1.98f;
        this.speedD_4 = 1.87f;
        this.speedD_5 = 1.8f;
        this.speedD_6 = 1.74f;
        this.speedD_7 = 1.7f;
        this.speedD_8 = 1.65f;
        this.speedD_9 = 1.63f;
        this.speedNXZ = 1.66f;
        this.speedNY = 1.66f;
    }
}

