/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.String
 *  java.util.function.Supplier
 *  net.minecraft.class_304
 *  net.minecraft.class_310
 *  net.minecraft.class_315
 */
package ru.levin.modules.combat;

import java.util.function.Supplier;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import ru.levin.events.Event;
import ru.levin.manager.Manager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.Type;
import ru.levin.modules.movement.Speed;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;

@FunctionAnnotation(name="TargetStrafe", type=Type.Combat, desc="\u041a\u0430\u043a \u0432 \u043d\u0443\u0440\u0438\u043a\u0435 \u0441\u0442\u0440\u0435\u0439\u0444\u044b\u044b \u044b\u044b\u044b")
public class TargetStrafe
extends Function {
    public final SliderSetting speedSlider = new SliderSetting("\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c", 0.0949999988079071, 0.009999999776482582, 1.2000000476837158, 0.009999999776482582);
    public final ModeSetting ptytag = new ModeSetting("\u041c\u0435\u0442\u043e\u0434 \u043f\u0440\u0438\u0442\u044f\u0433\u0430", "Vector", "Vector", "Motion / Velocity");
    public final SliderSetting blocks = new SliderSetting("\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f \u043f\u0440\u0438\u0442\u044f\u0433\u0430", 7.0, 0.009999999776482582, 12.0, 0.009999999776482582);
    public final SliderSetting hitbox = new SliderSetting("\u0425\u0438\u0442\u0431\u043e\u043a\u0441 \u0434\u043b\u044f \u0431\u0443\u0441\u0442\u0430", 0.0949999988079071, 0.009999999776482582, 50.0, 0.009999999776482582);
    public final BooleanSetting predictCheck = new BooleanSetting("\u041f\u0440\u0435\u0434\u0438\u043a\u0442", true);
    public final SliderSetting predict = new SliderSetting("\u041f\u0440\u0435\u0434\u0438\u043a\u0442 \u0437\u043d\u0430\u0447\u0435\u043d\u0438\u0435", 2.5, 0.10000000149011612, 4.0, 0.10000000149011612, (Supplier<Boolean>)((Supplier)() -> this.predictCheck.get()));
    public final BooleanSetting predictView = new BooleanSetting("\u0412\u0438\u0434\u0435\u0442\u044c \u043f\u0440\u0435\u0434\u0438\u043a\u0442", false, "\u0414\u043b\u044f \u0432\u0430\u0448\u0435\u0433\u043e \u044d\u043a\u0440\u0430\u043d\u0430 \u0432\u044b \u0431\u0443\u0434\u0438\u0442\u0435 \u043f\u0440\u044f\u043c \u043e\u0431\u0433\u043e\u043d\u044f\u0442\u044c \u043f\u0440\u043e\u0442\u0438\u0432\u043d\u0438\u043a\u0430");

    public TargetStrafe() {
        this.addSettings(this.speedSlider, this.ptytag, this.blocks, this.hitbox, this.predictCheck, this.predict, this.predictView);
    }

    @Override
    public void onEvent(Event event) {
    }

    @Override
    protected void onDisable() {
        if (TargetStrafe.mc.field_1690.field_1894.method_1434()) {
            TargetStrafe.mc.field_1690.field_1894.method_23481(false);
        }
        super.onDisable();
    }

    @Override
    public void onEnable() {
        Speed speed = Manager.FUNCTION_MANAGER.speed;
        if (speed.state) {
            speed.setState(false);
        }
        super.onEnable();
    }
}

