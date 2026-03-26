/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.Runtime
 *  java.lang.String
 *  java.lang.System
 *  net.minecraft.class_310
 *  net.minecraft.class_315
 *  net.minecraft.class_4063
 *  net.minecraft.class_5365
 *  net.minecraft.class_638
 *  net.minecraft.class_7172
 */
package ru.levin.modules.misc;

import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_4063;
import net.minecraft.class_5365;
import net.minecraft.class_638;
import net.minecraft.class_7172;
import ru.levin.events.Event;
import ru.levin.events.impl.EventUpdate;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.util.player.TimerUtil;

@FunctionAnnotation(name="Optimizer", desc="\u041e\u043f\u0442\u0438\u043c\u0438\u0437\u0438\u0440\u0443\u0435\u0442 \u043c\u0430\u0439\u043d\u043a\u0440\u0430\u0444\u0442, \u0434\u0435\u043b\u0430\u0435\u0442 \u0431\u043e\u043b\u044c\u0448\u0435 \u0424\u041f\u0421", type=Type.Misc)
public class Optimizer
extends Function {
    private final BooleanSetting memory = new BooleanSetting("Free memory", true);
    private final BooleanSetting graphics = new BooleanSetting("Low graphics", true);
    private final BooleanSetting boostFPS = new BooleanSetting("Max FPS", true);
    private final TimerUtil timerHelper = new TimerUtil();

    public Optimizer() {
        this.addSettings(this.memory, this.graphics, this.boostFPS);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventUpdate) {
            if (this.memory.get() && this.timerHelper.hasTimeElapsed(300000L)) {
                System.gc();
                Runtime.getRuntime().freeMemory();
                this.timerHelper.reset();
            }
            if (this.graphics.get() && Optimizer.mc.field_1687 != null) {
                Optimizer.mc.field_1690.method_42528().method_41748((Object)class_4063.field_18162);
                Optimizer.mc.field_1690.method_42534().method_41748((Object)class_5365.field_25427);
            }
            if (this.boostFPS.get()) {
                Optimizer.mc.field_1690.method_42433().method_41748((Object)false);
                Optimizer.mc.field_1690.method_42524().method_41748((Object)260);
            }
        }
    }
}

