/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_2596
 *  net.minecraft.class_2868
 */
package ru.levin.modules.player;

import net.minecraft.class_2596;
import net.minecraft.class_2868;
import ru.levin.events.Event;
import ru.levin.events.impl.EventPacket;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.Setting;

@FunctionAnnotation(name="ItemFixSwap", keywords={"NoSlotChange", "NoServerDesync", "\u0421\u043b\u043e\u0442\u0424\u0438\u043a\u0441\u0435\u0440"}, desc="\u0423\u0431\u0438\u0440\u0430\u0435\u0442 \u043f\u0435\u0440\u0435\u043a\u043b\u044e\u0447\u0435\u043d\u0438\u0435 \u0441\u043b\u043e\u0442\u0430 \u043e\u0442 \u0430\u043d\u0442\u0438\u0447\u0438\u0442\u0430", type=Type.Player)
public class ItemFixSwap
extends Function {
    public ItemFixSwap() {
        this.addSettings(new Setting[0]);
    }

    @Override
    public void onEvent(Event event) {
        class_2596 class_25962;
        EventPacket e;
        if (event instanceof EventPacket && (e = (EventPacket)event).isReceivePacket() && (class_25962 = e.getPacket()) instanceof class_2868) {
            class_2868 packetHeldItemChange = (class_2868)class_25962;
            event.setCancel(true);
        }
    }
}

