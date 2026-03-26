/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.String
 *  net.minecraft.class_1309
 *  net.minecraft.class_310
 *  net.minecraft.class_315
 *  net.minecraft.class_5498
 */
package ru.levin.modules.movement;

import net.minecraft.class_1309;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_5498;
import ru.levin.events.Event;
import ru.levin.events.impl.input.EventKey;
import ru.levin.manager.ClientManager;
import ru.levin.manager.Manager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.Type;
import ru.levin.modules.combat.AttackAura;
import ru.levin.modules.movement.freelook.FreeLookState;
import ru.levin.modules.setting.BindSetting;
import ru.levin.modules.setting.Setting;

@FunctionAnnotation(name="FreeLook", desc="\u041f\u043e\u0437\u0432\u043e\u043b\u0438\u0442 \u0432\u0440\u0430\u0449\u0430\u0442\u044c \u043a\u0430\u043c\u0435\u0440\u0443, \u043f\u0440\u0438 \u044d\u0442\u043e\u043c \u043d\u0435 \u043c\u0435\u043d\u044f\u044f \u043d\u0430\u043f\u0440\u0430\u0432\u043b\u0435\u043d\u0438\u044f \u0434\u0432\u0438\u0436\u0435\u043d\u0438\u044f", type=Type.Move)
public class FreeLook
extends Function {
    private final BindSetting bind = new BindSetting("\u041a\u043d\u043e\u043f\u043a\u0430", 0);
    private class_5498 previousPerspective;

    public FreeLook() {
        this.addSettings(this.bind);
    }

    @Override
    public void onEvent(Event event) {
        if (!(event instanceof EventKey)) {
            return;
        }
        EventKey keyEvent = (EventKey)event;
        if (keyEvent.key != this.bind.getKey()) {
            return;
        }
        if (mc == null || FreeLook.mc.field_1690 == null) {
            return;
        }
        AttackAura attackAura = Manager.FUNCTION_MANAGER.attackAura;
        if (attackAura != null && attackAura.state && attackAura.target != null) {
            ClientManager.message("\u041d\u0435\u043b\u044c\u0437\u044f \u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u044c \u0441 " + attackAura.name);
            return;
        }
        boolean bl = FreeLookState.active = !FreeLookState.active;
        if (FreeLookState.active) {
            this.previousPerspective = FreeLook.mc.field_1690.method_31044();
            if (this.previousPerspective != class_5498.field_26666) {
                FreeLook.mc.field_1690.method_31043(class_5498.field_26666);
            }
        } else {
            FreeLook.mc.field_1690.method_31043(this.previousPerspective != null ? this.previousPerspective : class_5498.field_26664);
        }
    }

    @Override
    public void onDisable() {
        FreeLookState.active = false;
        if (mc != null && FreeLook.mc.field_1690 != null) {
            FreeLook.mc.field_1690.method_31043(this.previousPerspective != null ? this.previousPerspective : class_5498.field_26664);
        }
        this.previousPerspective = null;
    }
}

