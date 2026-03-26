/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.InterruptedException
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.Thread
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Queue
 *  java.util.concurrent.ConcurrentLinkedQueue
 *  java.util.function.Consumer
 *  net.minecraft.class_1041
 *  net.minecraft.class_2596
 *  net.minecraft.class_2813
 *  net.minecraft.class_304
 *  net.minecraft.class_310
 *  net.minecraft.class_315
 *  net.minecraft.class_3675
 *  net.minecraft.class_3675$class_306
 *  net.minecraft.class_408
 *  net.minecraft.class_437
 *  net.minecraft.class_490
 *  net.minecraft.class_498
 *  net.minecraft.class_634
 */
package ru.levin.modules.player;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.function.Consumer;
import net.minecraft.class_1041;
import net.minecraft.class_2596;
import net.minecraft.class_2813;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_3675;
import net.minecraft.class_408;
import net.minecraft.class_437;
import net.minecraft.class_490;
import net.minecraft.class_498;
import net.minecraft.class_634;
import ru.levin.events.Event;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.util.player.TimerUtil;

@FunctionAnnotation(name="GuiWalk", keywords={"InventoryMove", "GuiMove"}, type=Type.Player)
public class GuiWalk
extends Function {
    public final ModeSetting bypass = new ModeSetting("\u0422\u0438\u043f", "\u041e\u0431\u044b\u0447\u043d\u044b\u0439", "\u041e\u0431\u044b\u0447\u043d\u044b\u0439", "FunTime");
    private final Queue<class_2813> packetQueue = new ConcurrentLinkedQueue();
    private boolean wasInventoryOpen = false;
    private final TimerUtil timer = new TimerUtil();

    public GuiWalk() {
        this.addSettings(this.bypass);
    }

    @Override
    public void onEvent(Event event) {
        ArrayList keyBindings = new ArrayList((Collection)Arrays.asList((Object[])new class_304[]{GuiWalk.mc.field_1690.field_1894, GuiWalk.mc.field_1690.field_1881, GuiWalk.mc.field_1690.field_1913, GuiWalk.mc.field_1690.field_1849, GuiWalk.mc.field_1690.field_1903}));
        if (GuiWalk.mc.field_1755 instanceof class_408 || GuiWalk.mc.field_1755 instanceof class_498) {
            for (class_304 keyBinding : keyBindings) {
                keyBinding.method_23481(false);
            }
            return;
        }
        if (this.bypass.is("FunTime") && !this.packetQueue.isEmpty() && !this.timer.hasTimeElapsed(100L)) {
            for (class_304 keyBinding : keyBindings) {
                keyBinding.method_23481(false);
            }
            return;
        }
        keyBindings.forEach(this::updateKeyBinding);
        boolean isInventoryOpen = GuiWalk.mc.field_1755 instanceof class_490;
        if (this.bypass.is("FunTime")) {
            if (isInventoryOpen) {
                this.wasInventoryOpen = true;
            } else if (this.wasInventoryOpen) {
                this.sendQueuedPackets();
                this.wasInventoryOpen = false;
                this.timer.reset();
            }
        } else {
            this.packetQueue.clear();
        }
    }

    private void updateKeyBinding(class_304 keyBinding) {
        long handle = mc.method_22683().method_4490();
        int code = keyBinding.method_1429().method_1444();
        keyBinding.method_23481(class_3675.method_15987((long)handle, (int)code));
    }

    public void queuePacket(class_2813 packet) {
        if (this.bypass.is("FunTime")) {
            this.packetQueue.add((Object)packet);
        } else if (mc.method_1562() != null) {
            mc.method_1562().method_52787((class_2596)packet);
        }
    }

    private void sendQueuedPackets() {
        new Thread(() -> {
            try {
                Thread.sleep((long)80L);
                while (!this.packetQueue.isEmpty()) {
                    class_2813 packet = (class_2813)this.packetQueue.poll();
                    if (packet == null || mc.method_1562() == null) continue;
                    mc.method_1562().method_52787((class_2596)packet);
                }
            }
            catch (InterruptedException e) {
                e.printStackTrace();
            }
        }).start();
    }
}

