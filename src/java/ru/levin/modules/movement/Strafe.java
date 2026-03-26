/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.String
 *  net.minecraft.class_1293
 *  net.minecraft.class_1294
 *  net.minecraft.class_304
 *  net.minecraft.class_310
 *  net.minecraft.class_315
 *  net.minecraft.class_6880
 *  net.minecraft.class_746
 */
package ru.levin.modules.movement;

import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.move.EventMotion;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.util.move.MoveUtil;

@FunctionAnnotation(name="Strafe", desc="\u0411\u044b\u0441\u0442\u0440\u043e\u0435 \u043f\u0435\u0440\u0435\u043c\u0435\u0449\u0435\u043d\u0438\u0435", type=Type.Move)
public class Strafe
extends Function {
    private final ModeSetting mode = new ModeSetting("\u0422\u0438\u043f", "MetaHvH", "MetaHvH");

    public Strafe() {
        this.addSettings(this.mode);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventMotion && Strafe.mc.field_1724 != null && this.mode.is("MetaHvH") && !Strafe.mc.field_1724.method_6128() && (!Strafe.mc.field_1724.method_5799() || !Strafe.mc.field_1724.method_5681()) && MoveUtil.isMoving()) {
            float motion = 0.19f;
            class_1293 speedEffect = Strafe.mc.field_1724.method_6112(class_1294.field_5904);
            if (speedEffect != null) {
                int amplifier = speedEffect.method_5578();
                switch (amplifier) {
                    case 0: {
                        motion = 0.25f;
                        break;
                    }
                    case 1: {
                        motion = 0.37f;
                        break;
                    }
                    case 2: {
                        motion = 0.46f;
                        break;
                    }
                    case 3: {
                        motion = 0.7f;
                        break;
                    }
                    default: {
                        motion = 0.75f + (float)(amplifier - 3) * 0.05f;
                    }
                }
            }
            if (Strafe.mc.field_1690.field_1903.method_1434()) {
                motion += 0.1f;
            }
            MoveUtil.setMotion(motion);
        }
    }
}

