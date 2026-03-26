/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  net.minecraft.class_124
 *  net.minecraft.class_310
 *  net.minecraft.class_418
 *  net.minecraft.class_437
 *  net.minecraft.class_746
 */
package ru.levin.modules.misc;

import net.minecraft.class_124;
import net.minecraft.class_310;
import net.minecraft.class_418;
import net.minecraft.class_437;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventUpdate;
import ru.levin.manager.ClientManager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;

@FunctionAnnotation(name="DeathCoords", type=Type.Misc, desc="\u041e\u0442\u043f\u0440\u0430\u0432\u043b\u044f\u0435\u0442 \u043a\u043e\u043e\u0440\u0434\u0438\u043d\u0430\u0442\u044b \u043f\u0440\u0438 \u0441\u043c\u0435\u0440\u0442\u0438")
public class DeathCoords
extends Function {
    @Override
    public void onEvent(Event event) {
        if (event instanceof EventUpdate && this.isPlayerDead()) {
            int positionX = (int)DeathCoords.mc.field_1724.method_23317();
            int positionY = (int)DeathCoords.mc.field_1724.method_23318();
            int positionZ = (int)DeathCoords.mc.field_1724.method_23321();
            if (DeathCoords.mc.field_1724.field_6213 < 1) {
                String message = "\u041a\u043e\u043e\u0440\u0434\u0438\u043d\u0430\u0442\u044b: " + String.valueOf((Object)class_124.field_1080) + "X: " + positionX + " Y: " + positionY + " Z: " + positionZ + String.valueOf((Object)class_124.field_1070);
                ClientManager.message(message);
            }
        }
    }

    private boolean isPlayerDead() {
        return DeathCoords.mc.field_1724.method_6032() < 1.0f && DeathCoords.mc.field_1755 instanceof class_418;
    }
}

