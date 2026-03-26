/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.String
 *  net.minecraft.class_310
 *  net.minecraft.class_746
 */
package ru.levin.modules.combat;

import net.minecraft.class_310;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.input.EventKeyBoard;
import ru.levin.events.impl.player.EventAttack;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.util.move.MoveUtil;

@FunctionAnnotation(name="WTap", type=Type.Combat, keywords={"ExtendedAttack", "ExtendedKnockBack"}, desc="\u041f\u043e\u0437\u0432\u043e\u043b\u044f\u0435\u0442 \u043e\u0442\u0442\u043e\u043b\u043a\u043d\u0443\u0442\u044c \u043f\u0440\u043e\u0442\u0438\u0432\u043d\u0438\u043a\u0430 \u0434\u0430\u043b\u044c\u0448\u0435")
public class AttackExtend
extends Function {
    private final BooleanSetting onlyOnGround = new BooleanSetting("\u0422\u043e\u043b\u044c\u043a\u043e \u043d\u0430 \u0437\u0435\u043c\u043b\u0435", true);
    private int sprintResetTicks;

    public AttackExtend() {
        this.addSettings(this.onlyOnGround);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventKeyBoard) {
            EventKeyBoard e = (EventKeyBoard)event;
            if (this.sprintResetTicks > 0 && MoveUtil.isMoving()) {
                e.setMovementForward(0.0f);
                --this.sprintResetTicks;
            }
        }
        if (event instanceof EventAttack && (!this.onlyOnGround.get() || AttackExtend.mc.field_1724.method_24828()) && !AttackExtend.mc.field_1724.method_52535() && AttackExtend.mc.field_1724.method_5624()) {
            this.sprintResetTicks = 1;
        }
    }
}

