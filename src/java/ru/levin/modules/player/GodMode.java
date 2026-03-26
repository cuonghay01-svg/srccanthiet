/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.CharSequence
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Thread
 *  net.minecraft.class_124
 *  net.minecraft.class_1657
 *  net.minecraft.class_1703
 *  net.minecraft.class_1713
 *  net.minecraft.class_2561
 *  net.minecraft.class_2596
 *  net.minecraft.class_310
 *  net.minecraft.class_312
 *  net.minecraft.class_418
 *  net.minecraft.class_437
 *  net.minecraft.class_634
 *  net.minecraft.class_636
 *  net.minecraft.class_7439
 *  net.minecraft.class_746
 */
package ru.levin.modules.player;

import net.minecraft.class_124;
import net.minecraft.class_1657;
import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_310;
import net.minecraft.class_312;
import net.minecraft.class_418;
import net.minecraft.class_437;
import net.minecraft.class_634;
import net.minecraft.class_636;
import net.minecraft.class_7439;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventPacket;
import ru.levin.events.impl.EventUpdate;
import ru.levin.manager.ClientManager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.Setting;
import ru.levin.util.player.TimerUtil;

@FunctionAnnotation(name="GodMode", type=Type.Player, desc="\u0413\u043e\u0434\u041c\u043e\u0434 \u0430 \u043a\u0430\u0442\u043b\u0430\u0432\u0430\u043d \u0435\u0431\u0430\u043d\u0430\u044f \u043f\u0430\u0441\u0442\u0430")
public class GodMode
extends Function {
    TimerUtil timerUtil = new TimerUtil();
    private long lastClickTime = 0L;
    private boolean firstClick = true;

    public GodMode() {
        this.addSettings(new Setting[0]);
    }

    @Override
    public void onEvent(Event event) {
        EventPacket eventPacket;
        String message;
        class_7439 packet;
        long currentTime;
        class_2596 class_25962;
        if (event instanceof EventPacket && (class_25962 = (eventPacket = (EventPacket)event).getPacket()) instanceof class_7439 && ((message = (packet = (class_7439)class_25962).comp_763().getString()).contains((CharSequence)"\u0412\u044b \u043d\u0435 \u043c\u043e\u0436\u0435\u0442\u0435 \u0442\u0435\u043b\u0435\u043f\u043e\u0440\u0442\u0438\u0440\u043e\u0432\u0430\u0442\u044c\u0441\u044f \u0432 PVP \u0440\u0435\u0436\u0438\u043c\u0435") || message.contains((CharSequence)"\u0412\u044b \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u0442\u0435\u043b\u0435\u043f\u043e\u0440\u0442\u0438\u0440\u043e\u0432\u0430\u043d\u044b \u043d\u0430 \u0432\u0430\u0440\u043f farm!"))) {
            eventPacket.setCancel(true);
        }
        if (event instanceof EventUpdate) {
            if (this.timerUtil.hasTimeElapsed(8000L)) {
                ClientManager.message(String.valueOf((Object)class_124.field_1068) + "\u041f\u0440\u0438 \u0432\u043a\u043b\u044e\u0447\u0435\u043d\u043d\u043e\u043c GodMode" + String.valueOf((Object)class_124.field_1061) + " \u041d\u0415\u041b\u042c\u0417\u042f " + String.valueOf((Object)class_124.field_1068) + "\u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u044c \u043b\u044e\u0431\u044b\u0435 \u0441\u0432\u0430\u043f\u044b");
            }
            this.timerUtil.reset();
            if (GodMode.mc.field_1755 instanceof class_418) {
                this.toggle();
            }
        }
        if (event instanceof EventUpdate && ClientManager.playerIsPVP() && (currentTime = System.currentTimeMillis()) - this.lastClickTime >= 35L) {
            this.lastClickTime = currentTime;
            class_310.method_1551().execute(() -> GodMode.mc.field_1761.method_2906(GodMode.mc.field_1724.field_7512.field_7763, 1, 1, class_1713.field_7790, (class_1657)GodMode.mc.field_1724));
        }
    }

    @Override
    public void onEnable() {
        this.firstClick = true;
        this.lastClickTime = System.currentTimeMillis();
        if (!ClientManager.playerIsPVP()) {
            GodMode.mc.field_1724.field_3944.method_45731("warp");
            new Thread(() -> {
                try {
                    Thread.sleep((long)500L);
                    class_310.method_1551().execute(() -> GodMode.mc.field_1761.method_2906(GodMode.mc.field_1724.field_7512.field_7763, 21, 1, class_1713.field_7790, (class_1657)GodMode.mc.field_1724));
                }
                catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }).start();
            new Thread(() -> {
                try {
                    Thread.sleep((long)700L);
                    class_310.method_1551().execute(() -> {
                        GodMode.mc.field_1755 = null;
                        GodMode.mc.field_1729.method_1612();
                    });
                }
                catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }).start();
        }
    }
}

