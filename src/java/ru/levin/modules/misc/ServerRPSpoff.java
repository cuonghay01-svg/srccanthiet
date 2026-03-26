/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.util.UUID
 *  net.minecraft.class_2596
 *  net.minecraft.class_2720
 *  net.minecraft.class_2856
 *  net.minecraft.class_2856$class_2857
 *  net.minecraft.class_310
 *  net.minecraft.class_634
 */
package ru.levin.modules.misc;

import java.util.UUID;
import net.minecraft.class_2596;
import net.minecraft.class_2720;
import net.minecraft.class_2856;
import net.minecraft.class_310;
import net.minecraft.class_634;
import ru.levin.events.Event;
import ru.levin.events.impl.EventPacket;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;

@FunctionAnnotation(name="ServerRPSpoff", desc="", type=Type.Misc)
public class ServerRPSpoff
extends Function {
    @Override
    public void onEvent(Event event) {
        EventPacket packetEvent;
        class_2596 class_25962;
        if (event instanceof EventPacket && (class_25962 = (packetEvent = (EventPacket)event).getPacket()) instanceof class_2720) {
            class_2720 packet = (class_2720)class_25962;
            class_634 networkHandler = mc.method_1562();
            if (networkHandler != null) {
                networkHandler.method_52787((class_2596)new class_2856(packet.comp_2158(), class_2856.class_2857.field_13016));
                networkHandler.method_52787((class_2596)new class_2856(packet.comp_2158(), class_2856.class_2857.field_13017));
            }
            event.setCancel(true);
        }
    }
}

