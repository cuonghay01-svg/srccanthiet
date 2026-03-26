/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 *  java.util.concurrent.CopyOnWriteArrayList
 *  net.minecraft.class_1268
 *  net.minecraft.class_1297
 *  net.minecraft.class_1690
 *  net.minecraft.class_2246
 *  net.minecraft.class_2248
 *  net.minecraft.class_2338
 *  net.minecraft.class_2374
 *  net.minecraft.class_243
 *  net.minecraft.class_2596
 *  net.minecraft.class_2661
 *  net.minecraft.class_2680
 *  net.minecraft.class_2684
 *  net.minecraft.class_2692
 *  net.minecraft.class_2740
 *  net.minecraft.class_2824
 *  net.minecraft.class_2827
 *  net.minecraft.class_2828
 *  net.minecraft.class_2828$class_2831
 *  net.minecraft.class_2833
 *  net.minecraft.class_2851
 *  net.minecraft.class_304
 *  net.minecraft.class_310
 *  net.minecraft.class_315
 *  net.minecraft.class_634
 *  net.minecraft.class_638
 *  net.minecraft.class_746
 */
package ru.levin.modules.misc;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1690;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2374;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2661;
import net.minecraft.class_2680;
import net.minecraft.class_2684;
import net.minecraft.class_2692;
import net.minecraft.class_2740;
import net.minecraft.class_2824;
import net.minecraft.class_2827;
import net.minecraft.class_2828;
import net.minecraft.class_2833;
import net.minecraft.class_2851;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventPacket;
import ru.levin.events.impl.player.EventPlayerTravel;
import ru.levin.manager.Manager;
import ru.levin.manager.SyncManager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;
import ru.levin.util.move.MoveUtil;
import ru.levin.util.move.NetworkUtils;

@FunctionAnnotation(name="KTLeave", desc="\u0432\u044b \u0441\u0442\u0430\u043b\u0438 \u043a\u0430\u043b\u0435\u0441\u0442\u0438\u0443\u043c \u044e\u0437\u0435\u0440\u043e\u043c", type=Type.Misc)
public class KTLeave
extends Function {
    private final ModeSetting mode = new ModeSetting("\u041c\u043e\u0434", "Motion", "Motion", "Packet");
    private final BooleanSetting phase = new BooleanSetting("Phase", false);
    private final BooleanSetting gravity = new BooleanSetting("Gravity", false);
    private final BooleanSetting automount = new BooleanSetting("AutoMount", false);
    private final BooleanSetting allowShift = new BooleanSetting("AllowShift", false);
    private final SliderSetting speed = new SliderSetting("Speed", 2.0, 0.0, 25.0, 0.10000000149011612);
    private final SliderSetting yspeed = new SliderSetting("YSpeed", 1.0, 0.0, 10.0, 0.10000000149011612);
    private final BooleanSetting cancel = new BooleanSetting("Cancel", false);
    private final BooleanSetting stopunloaded = new BooleanSetting("StopUnloaded", false);
    private final BooleanSetting cancelrotations = new BooleanSetting("CancelRotations", false);
    private final BooleanSetting limit = new BooleanSetting("Limit", false);
    private final SliderSetting jitter = new SliderSetting("Jitter", 0.10000000149011612, 0.0, 10.0, 0.10000000149011612);
    private final BooleanSetting spoofpackets = new BooleanSetting("SpoofPackets", false);
    private final BooleanSetting ongroundpacket = new BooleanSetting("OnGroundPacket", false);
    private final CopyOnWriteArrayList<class_2833> vehiclePackets = new CopyOnWriteArrayList();
    private int ticksEnabled = 0;
    private int enableDelay = 0;
    private boolean waitedCooldown = false;
    private boolean returnGravity = false;
    private boolean jitterSwitch = false;

    public KTLeave() {
        this.addSettings(this.mode, this.phase, this.gravity, this.automount, this.allowShift, this.speed, this.yspeed, this.cancel, this.stopunloaded, this.cancelrotations, this.limit, this.jitter, this.spoofpackets, this.ongroundpacket);
    }

    private boolean fullNullCheck() {
        return KTLeave.mc.field_1724 == null || KTLeave.mc.field_1687 == null;
    }

    @Override
    public void onEnable() {
        if (this.fullNullCheck()) {
            this.toggle();
            return;
        }
        if (this.automount.get()) {
            this.mountToBoat();
        }
    }

    @Override
    public void onDisable() {
        this.vehiclePackets.clear();
        this.waitedCooldown = false;
        if (KTLeave.mc.field_1724 == null) {
            return;
        }
        if (this.phase.get() && this.mode.is("Motion")) {
            if (KTLeave.mc.field_1724.method_49694() != null) {
                KTLeave.mc.field_1724.method_49694().field_5960 = false;
            }
            KTLeave.mc.field_1724.field_5960 = false;
        }
        if (KTLeave.mc.field_1724.method_49694() != null) {
            KTLeave.mc.field_1724.method_49694().method_5875(false);
        }
        KTLeave.mc.field_1724.method_5875(false);
    }

    private float randomizeYOffset() {
        this.jitterSwitch = !this.jitterSwitch;
        return this.jitterSwitch ? this.jitter.get().floatValue() : -this.jitter.get().floatValue();
    }

    private void sendMovePacket(class_2833 pac) {
        this.vehiclePackets.add((Object)pac);
        this.send((class_2596<?>)pac);
    }

    private void teleportToGround(class_1297 boat) {
        if (boat == null || KTLeave.mc.field_1687 == null) {
            return;
        }
        class_2338 blockPos = class_2338.method_49638((class_2374)boat.method_19538());
        for (int i = 0; i < 255; ++i) {
            if (!KTLeave.mc.field_1687.method_8320(blockPos).method_45474() || KTLeave.mc.field_1687.method_8320(blockPos).method_26204() == class_2246.field_10382) {
                boat.method_5814(boat.method_23317(), (double)(blockPos.method_10264() + 1), boat.method_23321());
                this.sendMovePacket(class_2833.method_65307((class_1297)boat));
                boat.method_5814(boat.method_23317(), boat.method_23318(), boat.method_23321());
                break;
            }
            blockPos = blockPos.method_10074();
        }
    }

    private void mountToBoat() {
        if (KTLeave.mc.field_1724 == null || KTLeave.mc.field_1687 == null) {
            return;
        }
        for (class_1297 entity : Manager.SYNC_MANAGER.getEntities()) {
            if (!(entity instanceof class_1690) || KTLeave.mc.field_1724.method_5858(entity) > 25.0) continue;
            this.send((class_2596<?>)class_2824.method_34207((class_1297)entity, (boolean)false, (class_1268)class_1268.field_5808));
            break;
        }
    }

    @Override
    public void onEvent(Event event) {
        EventPacket eventPacket;
        EventPacket eventPacket2;
        if (event instanceof EventPlayerTravel) {
            EventPlayerTravel ev = (EventPlayerTravel)event;
            if (!ev.isPre() || this.fullNullCheck()) {
                return;
            }
            class_1297 entity = KTLeave.mc.field_1724.method_49694();
            if (entity == null) {
                if (this.automount.get()) {
                    this.mountToBoat();
                }
                return;
            }
            if (this.phase.get() && this.mode.is("Motion")) {
                entity.field_5960 = true;
                entity.method_5875(true);
                KTLeave.mc.field_1724.field_5960 = true;
            }
            if (!this.returnGravity) {
                entity.method_5875(!this.gravity.get());
                KTLeave.mc.field_1724.method_5875(!this.gravity.get());
            }
            if ((!KTLeave.mc.field_1687.method_8393((int)entity.method_23317() >> 4, (int)entity.method_23321() >> 4) || entity.method_23318() < -60.0) && this.stopunloaded.get()) {
                this.returnGravity = true;
                return;
            }
            entity.method_36456(KTLeave.mc.field_1724.method_36454());
            double[] boatMotion = MoveUtil.forward(this.speed.get().floatValue());
            double predictedX = entity.method_23317() + boatMotion[0];
            double predictedZ = entity.method_23321() + boatMotion[1];
            double predictedY = entity.method_23318();
            if ((!KTLeave.mc.field_1687.method_8393((int)predictedX >> 4, (int)predictedZ >> 4) || predictedY < -60.0) && this.stopunloaded.get()) {
                this.returnGravity = true;
                return;
            }
            this.returnGravity = false;
            if (this.mode.is("Motion")) {
                entity.method_18800(boatMotion[0], entity.method_18798().field_1351, boatMotion[1]);
            }
            if (KTLeave.mc.field_1690.field_1903.method_1434()) {
                if (this.mode.is("Motion")) {
                    entity.method_18800(entity.method_18798().field_1352, entity.method_18798().field_1351 + (double)this.yspeed.get().floatValue(), entity.method_18798().field_1350);
                } else {
                    predictedY += (double)this.yspeed.get().floatValue();
                }
            } else if (KTLeave.mc.field_1690.field_1832.method_1434()) {
                if (this.mode.is("Motion")) {
                    entity.method_18800(entity.method_18798().field_1352, entity.method_18798().field_1351 - (double)this.yspeed.get().floatValue(), entity.method_18798().field_1350);
                } else {
                    predictedY -= (double)this.yspeed.get().floatValue();
                }
            }
            if (!MoveUtil.isMoving()) {
                entity.method_18800(0.0, entity.method_18798().field_1351, 0.0);
            }
            if (this.ongroundpacket.get()) {
                this.teleportToGround(entity);
            }
            if (this.mode.is("Packet")) {
                entity.method_5814(predictedX, predictedY, predictedZ);
                this.sendMovePacket(class_2833.method_65307((class_1297)entity));
            }
            ev.setCancel(true);
            ++this.ticksEnabled;
        }
        if (event instanceof EventPacket && (eventPacket = (EventPacket)event).isReceivePacket()) {
            if (this.fullNullCheck()) {
                return;
            }
            if (eventPacket.getPacket() instanceof class_2661) {
                this.toggle();
            }
            if (!KTLeave.mc.field_1724.method_3144() || this.returnGravity || this.waitedCooldown) {
                return;
            }
            if (this.cancel.get() && (eventPacket.getPacket() instanceof class_2692 || eventPacket.getPacket() instanceof class_2684 || eventPacket.getPacket() instanceof class_2740 || !(eventPacket.getPacket() instanceof class_2827))) {
                eventPacket.setCancel(true);
            }
        }
        if (event instanceof EventPacket && (eventPacket2 = (EventPacket)event).isSendPacket()) {
            if (this.fullNullCheck()) {
                return;
            }
            if ((eventPacket2.getPacket() instanceof class_2828.class_2831 && this.cancelrotations.get() || eventPacket2.getPacket() instanceof class_2851) && KTLeave.mc.field_1724.method_3144()) {
                eventPacket2.setCancel(true);
            }
            if (this.returnGravity && eventPacket2.getPacket() instanceof class_2833) {
                eventPacket2.setCancel(true);
            }
            if (eventPacket2.getPacket() instanceof class_2851 && this.allowShift.get()) {
                eventPacket2.setCancel(true);
            }
            if (KTLeave.mc.field_1724.method_49694() == null || this.returnGravity || this.waitedCooldown) {
                return;
            }
            class_243 boatPos = KTLeave.mc.field_1724.method_49694().method_19538();
            if ((!KTLeave.mc.field_1687.method_8393((int)boatPos.field_1352 >> 4, (int)boatPos.field_1350 >> 4) || boatPos.field_1351 < -60.0) && this.stopunloaded.get()) {
                return;
            }
            class_2596 predictedX = eventPacket2.getPacket();
            if (predictedX instanceof class_2833) {
                class_2833 pac = (class_2833)predictedX;
                if (this.limit.get() && this.mode.is("Packet")) {
                    if (this.vehiclePackets.contains((Object)pac)) {
                        this.vehiclePackets.remove((Object)pac);
                    } else {
                        eventPacket2.setCancel(true);
                    }
                }
            }
        }
    }

    private void send(class_2596<?> packet) {
        if (KTLeave.mc.field_1724 != null && KTLeave.mc.field_1724.field_3944 != null) {
            NetworkUtils.sendSilentPacket(packet);
        }
    }
}

