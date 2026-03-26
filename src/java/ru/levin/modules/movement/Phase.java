/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.util.List
 *  java.util.concurrent.CopyOnWriteArrayList
 *  net.minecraft.class_2338
 *  net.minecraft.class_238
 *  net.minecraft.class_243
 *  net.minecraft.class_2596
 *  net.minecraft.class_2680
 *  net.minecraft.class_2828
 *  net.minecraft.class_2828$class_2830
 *  net.minecraft.class_310
 *  net.minecraft.class_3532
 *  net.minecraft.class_634
 *  net.minecraft.class_638
 *  net.minecraft.class_746
 */
package ru.levin.modules.movement;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2680;
import net.minecraft.class_2828;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventPacket;
import ru.levin.events.impl.EventUpdate;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.util.move.NetworkUtils;

@FunctionAnnotation(name="Phase", desc="\u041f\u043e\u0437\u0432\u043e\u043b\u044f\u0435\u0442 \u0445\u043e\u0434\u0438\u0442\u044c \u0432 \u0431\u043b\u043e\u043a\u0430\u0445 \u043f\u043e x,z \u043d\u0430 ReallyWorld", type=Type.Move)
public class Phase
extends Function {
    private final List<class_2596<?>> bufferedPackets = new CopyOnWriteArrayList();
    private boolean semiPacketSent;
    private boolean skipReleaseOnDisable;

    @Override
    public void onEvent(Event event) {
        class_2596 packet;
        EventPacket ep;
        if (Phase.mc.field_1724 == null || Phase.mc.field_1687 == null) {
            this.toggle();
        }
        if (event instanceof EventPacket && (ep = (EventPacket)event).isSendPacket() && (packet = ep.getPacket()) instanceof class_2828) {
            this.bufferedPackets.add((Object)packet);
            ep.setCancel(true);
        }
        if (event instanceof EventUpdate) {
            boolean semiInsideBlock;
            Phase.mc.field_1724.method_18800(Phase.mc.field_1724.method_18798().field_1352, 0.0, Phase.mc.field_1724.method_18798().field_1350);
            class_238 box = Phase.mc.field_1724.method_5829().method_1014(0.001);
            int minX = class_3532.method_15357((double)box.field_1323);
            int minY = class_3532.method_15357((double)box.field_1322);
            int minZ = class_3532.method_15357((double)box.field_1321);
            int maxX = class_3532.method_15357((double)box.field_1320);
            int maxY = class_3532.method_15357((double)box.field_1325);
            int maxZ = class_3532.method_15357((double)box.field_1324);
            long totalStates = 0L;
            long solidStates = 0L;
            for (int x = minX; x <= maxX; ++x) {
                for (int y = minY; y <= maxY; ++y) {
                    for (int z = minZ; z <= maxZ; ++z) {
                        class_2338 pos = new class_2338(x, y, z);
                        class_2680 state = Phase.mc.field_1687.method_8320(pos);
                        ++totalStates;
                        if (!state.method_51367()) continue;
                        ++solidStates;
                    }
                }
            }
            boolean noSolidInAABB = solidStates == 0L;
            boolean bl = semiInsideBlock = solidStates > 0L && solidStates < totalStates;
            if (!this.semiPacketSent && semiInsideBlock) {
                double x = Phase.mc.field_1724.method_23317();
                double y = Phase.mc.field_1724.method_23318();
                double z = Phase.mc.field_1724.method_23321();
                float yaw = Phase.mc.field_1724.method_36454();
                float pitch = Phase.mc.field_1724.method_36455();
                boolean onGround = Phase.mc.field_1724.method_24828();
                for (int i = 0; i < 2; ++i) {
                    Phase.mc.field_1724.field_3944.method_52787((class_2596)new class_2828.class_2830(x, y, z, yaw, pitch, onGround, false));
                }
                this.semiPacketSent = true;
                return;
            }
            if (this.semiPacketSent && noSolidInAABB) {
                this.skipReleaseOnDisable = true;
                this.toggle();
            }
        }
    }

    @Override
    public void onDisable() {
        if (!this.skipReleaseOnDisable && this.semiPacketSent) {
            double x = Phase.mc.field_1724.method_23317();
            double y = Phase.mc.field_1724.method_23318();
            double z = Phase.mc.field_1724.method_23321();
            float yaw = Phase.mc.field_1724.method_36454();
            float pitch = Phase.mc.field_1724.method_36455();
            Phase.mc.field_1724.field_3944.method_52787((class_2596)new class_2828.class_2830(x - 5000.0, y, z - 5000.0, yaw, pitch, false, false));
            Phase.mc.field_1724.field_3944.method_52787((class_2596)new class_2828.class_2830(x, y, z, yaw, pitch, Phase.mc.field_1724.method_24828(), false));
        }
        if (Phase.mc.field_1724 != null && Phase.mc.field_1724.field_3944 != null && !this.bufferedPackets.isEmpty()) {
            for (class_2596 packet : this.bufferedPackets) {
                NetworkUtils.sendSilentPacket(packet);
            }
            this.bufferedPackets.clear();
        }
        super.onDisable();
    }

    @Override
    public void onEnable() {
        this.bufferedPackets.clear();
        this.semiPacketSent = false;
        this.skipReleaseOnDisable = false;
        super.onEnable();
    }
}

