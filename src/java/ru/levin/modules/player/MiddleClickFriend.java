/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  net.minecraft.class_124
 *  net.minecraft.class_1297
 *  net.minecraft.class_1657
 *  net.minecraft.class_239
 *  net.minecraft.class_2561
 *  net.minecraft.class_310
 *  net.minecraft.class_3966
 */
package ru.levin.modules.player;

import net.minecraft.class_124;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_239;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_3966;
import ru.levin.events.Event;
import ru.levin.events.impl.input.EventMouse;
import ru.levin.manager.ClientManager;
import ru.levin.manager.Manager;
import ru.levin.manager.friendManager.FriendManager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;

@FunctionAnnotation(name="MiddleClickFriend", keywords={"MCF"}, desc="\u0423\u043f\u0440\u0430\u0432\u043b\u0435\u043d\u0438\u0435 \u0434\u0440\u0443\u0437\u044c\u044f\u043c\u0438", type=Type.Player)
public class MiddleClickFriend
extends Function {
    @Override
    public void onEvent(Event event) {
        class_3966 entityHitResult;
        EventMouse e;
        class_1297 class_12972;
        class_239 class_2392;
        if (event instanceof EventMouse && (e = (EventMouse)event).getButton() == 2 && (class_2392 = MiddleClickFriend.mc.field_1765) instanceof class_3966 && (class_12972 = (entityHitResult = (class_3966)class_2392).method_17782()) instanceof class_1657) {
            class_1657 player = (class_1657)class_12972;
            String name = player.method_5477().getString();
            if (Manager.FRIEND_MANAGER.isFriend(name)) {
                Manager.FRIEND_MANAGER.removeFriend(name);
                ClientManager.message(String.valueOf((Object)class_124.field_1080) + name + String.valueOf((Object)class_124.field_1061) + " \u0443\u0434\u0430\u043b\u0451\u043d \u0438\u0437 \u0434\u0440\u0443\u0437\u0435\u0439");
            } else {
                Manager.FRIEND_MANAGER.addFriend(name);
                ClientManager.message(String.valueOf((Object)class_124.field_1080) + name + String.valueOf((Object)class_124.field_1060) + " \u0434\u043e\u0431\u0430\u0432\u043b\u0435\u043d \u0432 \u0434\u0440\u0443\u0437\u044c\u044f");
            }
        }
    }
}

