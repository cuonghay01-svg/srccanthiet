/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.awt.Color
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.String
 *  java.util.concurrent.CopyOnWriteArrayList
 *  net.minecraft.class_238
 *  net.minecraft.class_2596
 *  net.minecraft.class_2827
 *  net.minecraft.class_310
 *  net.minecraft.class_638
 *  net.minecraft.class_746
 */
package ru.levin.modules.movement;

import java.awt.Color;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.class_238;
import net.minecraft.class_2596;
import net.minecraft.class_2827;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventPacket;
import ru.levin.events.impl.EventUpdate;
import ru.levin.events.impl.render.EventRender3D;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;
import ru.levin.util.move.NetworkUtils;
import ru.levin.util.render.RenderUtil;

@FunctionAnnotation(name="Blink", desc="\u0417\u0430\u0434\u0435\u0440\u0436\u0438\u0432\u0430\u0435\u0442 \u043f\u0430\u043a\u0435\u0442\u044b \u043e\u0442\u043f\u0440\u0430\u0432\u043b\u0435\u043d\u043d\u044b\u0435 \u043d\u0430 \u0441\u0435\u0440\u0432\u0435\u0440", type=Type.Move)
public class Blink
extends Function {
    private final SliderSetting maxTicks = new SliderSetting("\u041c\u0430\u043a\u0441. \u0442\u0438\u043a\u0438", 20.0, 1.0, 50.0, 1.0);
    private final CopyOnWriteArrayList<class_2596<?>> packetBuffer = new CopyOnWriteArrayList();
    private class_238 playerBoundingBox;
    private int currentTick = 0;

    public Blink() {
        this.addSettings(this.maxTicks);
    }

    @Override
    public void onEvent(Event event) {
        if (Blink.mc.field_1724 == null || Blink.mc.field_1687 == null) {
            this.toggle();
            return;
        }
        if (event instanceof EventPacket) {
            EventPacket packetEvent = (EventPacket)event;
            class_2596 packet = packetEvent.getPacket();
            if (packetEvent.isSendPacket() && !(packet instanceof class_2827)) {
                this.packetBuffer.add((Object)packet);
                packetEvent.setCancel(true);
            }
        }
        if (event instanceof EventUpdate) {
            ++this.currentTick;
            if (this.currentTick >= this.maxTicks.get().intValue()) {
                this.send();
                this.currentTick = 0;
            }
        }
        if (event instanceof EventRender3D && this.playerBoundingBox != null) {
            RenderUtil.render3D.drawHoleOutline(this.playerBoundingBox, Color.WHITE.getRGB(), 2.0f);
        }
    }

    private void send() {
        if (Blink.mc.field_1724 == null || Blink.mc.field_1687 == null || this.packetBuffer.isEmpty()) {
            return;
        }
        for (class_2596 packet : this.packetBuffer) {
            NetworkUtils.sendSilentPacket(packet);
        }
        this.packetBuffer.clear();
        this.playerBoundingBox = Blink.mc.field_1724.method_5829();
    }

    @Override
    public void onDisable() {
        this.send();
        this.playerBoundingBox = null;
        this.currentTick = 0;
    }
}

