/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.concurrent.atomic.AtomicReference
 *  java.util.function.Consumer
 *  net.minecraft.class_2561
 *  net.minecraft.class_2596
 *  net.minecraft.class_310
 *  net.minecraft.class_634
 *  net.minecraft.class_640
 *  net.minecraft.class_7439
 *  net.minecraft.class_746
 */
package ru.levin.modules.player;

import com.mojang.authlib.GameProfile;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_640;
import net.minecraft.class_7439;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventPacket;
import ru.levin.manager.Manager;
import ru.levin.manager.friendManager.FriendManager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.Setting;

@FunctionAnnotation(name="AutoAccept", keywords={"TpaAccept"}, type=Type.Player, desc="")
public class AutoAccept
extends Function {
    private final BooleanSetting onlyFriend = new BooleanSetting("\u0422\u043e\u043b\u044c\u043a\u043e \u0434\u0440\u0443\u0437\u0435\u0439", true);

    public AutoAccept() {
        this.addSettings(this.onlyFriend);
    }

    @Override
    public void onEvent(Event event) {
        EventPacket eventPacket;
        String message;
        class_7439 packet;
        class_2596 class_25962;
        if (event instanceof EventPacket && (class_25962 = (eventPacket = (EventPacket)event).getPacket()) instanceof class_7439 && ((message = (packet = (class_7439)class_25962).comp_763().getString()).contains((CharSequence)"\u0445\u043e\u0447\u0435\u0442 \u0442\u0435\u043b\u0435\u043f\u043e\u0440\u0442\u0438\u0440\u043e\u0432\u0430\u0442\u044c\u0441\u044f \u043a \u0432\u0430\u043c.") || message.contains((CharSequence)"\u043f\u0440\u043e\u0441\u0438\u0442 \u0442\u0435\u043b\u0435\u043f\u043e\u0440\u0442\u0438\u0440\u043e\u0432\u0430\u0442\u044c\u0441\u044f \u043a \u0412\u0430\u043c"))) {
            String sender = this.extractName(message);
            String realName = AutoAccept.nameCheck(sender);
            if (!this.onlyFriend.get() || Manager.FRIEND_MANAGER.isFriend(realName)) {
                AutoAccept.mc.field_1724.field_3944.method_45731("tpaccept");
            }
        }
    }

    private String extractName(String message) {
        String clean = message.replaceAll("\u00a7.", "");
        int spaceIndex = clean.indexOf(32);
        if (spaceIndex != -1) {
            return clean.substring(0, spaceIndex);
        }
        return "UNKNOWN";
    }

    public static String nameCheck(String notSolved) {
        AtomicReference result = new AtomicReference((Object)notSolved);
        if (mc.method_1562() != null) {
            mc.method_1562().method_45732().forEach(player -> {
                if (notSolved.equalsIgnoreCase(player.method_2966().getName())) {
                    result.set((Object)player.method_2966().getName());
                }
            });
        }
        return (String)result.get();
    }
}

