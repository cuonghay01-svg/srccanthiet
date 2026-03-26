/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Double
 *  java.lang.Exception
 *  java.lang.Math
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.concurrent.CopyOnWriteArrayList
 *  java.util.function.Supplier
 *  net.minecraft.class_1297
 *  net.minecraft.class_1309
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_2338
 *  net.minecraft.class_238
 *  net.minecraft.class_239
 *  net.minecraft.class_239$class_240
 *  net.minecraft.class_243
 *  net.minecraft.class_2596
 *  net.minecraft.class_2680
 *  net.minecraft.class_2827
 *  net.minecraft.class_2902
 *  net.minecraft.class_2902$class_2903
 *  net.minecraft.class_310
 *  net.minecraft.class_3532
 *  net.minecraft.class_3959
 *  net.minecraft.class_3959$class_242
 *  net.minecraft.class_3959$class_3960
 *  net.minecraft.class_3965
 *  net.minecraft.class_4050
 *  net.minecraft.class_638
 *  net.minecraft.class_746
 */
package ru.levin.modules.movement;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Supplier;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2680;
import net.minecraft.class_2827;
import net.minecraft.class_2902;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_4050;
import net.minecraft.class_638;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventPacket;
import ru.levin.events.impl.EventUpdate;
import ru.levin.events.impl.render.EventRender3D;
import ru.levin.manager.ClientManager;
import ru.levin.manager.Manager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.Type;
import ru.levin.modules.combat.AttackAura;
import ru.levin.modules.combat.rotation.RotationController;
import ru.levin.modules.setting.BindBooleanSetting;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.MultiSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;
import ru.levin.util.color.ColorUtil;
import ru.levin.util.move.NetworkUtils;
import ru.levin.util.player.InventoryUtil;
import ru.levin.util.player.TimerUtil;
import ru.levin.util.render.RenderAddon;
import ru.levin.util.render.RenderUtil;

@FunctionAnnotation(name="ElytraTarget", desc="Target players to elytra!", type=Type.Move)
public class ElytraTarget
extends Function {
    public final ModeSetting mode = new ModeSetting("\u0422\u0438\u043f", "\u041e\u0431\u044b\u0447\u043d\u044b\u0439", "\u041e\u0431\u044b\u0447\u043d\u044b\u0439", "\u041f\u0440\u043e\u0434\u0432\u0438\u043d\u0443\u0442\u044b\u0439");
    private final SliderSetting sila = new SliderSetting("\u041e\u0442\u043b\u0451\u0442", 8.0, 5.0, 40.0, 1.0, (Supplier<Boolean>)((Supplier)() -> this.mode.is("\u041f\u0440\u043e\u0434\u0432\u0438\u043d\u0443\u0442\u044b\u0439")));
    private final SliderSetting silaTime = new SliderSetting("\u0412\u0440\u0435\u043c\u044f \u043e\u0442\u043b\u0451\u0442\u0430", 400.0, 200.0, 1000.0, 10.0, (Supplier<Boolean>)((Supplier)() -> this.mode.is("\u041f\u0440\u043e\u0434\u0432\u0438\u043d\u0443\u0442\u044b\u0439")));
    private final BindBooleanSetting perelet = new BindBooleanSetting("\u041f\u0435\u0440\u0435\u043b\u0451\u0442", true);
    private final SliderSetting predict = new SliderSetting("\u041f\u0440\u0435\u0434\u0438\u043a\u0442", 2.5999999046325684, 0.10000000149011612, 6.0, 0.10000000149011612, (Supplier<Boolean>)((Supplier)() -> this.perelet.get()));
    private final BooleanSetting leaveHP = new BooleanSetting("\u0423\u043b\u0435\u0442\u0430\u0442\u044c", true, (Supplier<Boolean>)((Supplier)() -> this.mode.is("\u041f\u0440\u043e\u0434\u0432\u0438\u043d\u0443\u0442\u044b\u0439")));
    private final MultiSetting leaveList = new MultiSetting("\u0423\u043b\u0435\u0442\u0430\u0442\u044c \u043f\u0440\u0438", (Collection<String>)Arrays.asList((Object[])new String[]{"\u041c\u0430\u043b\u043e \u0437\u0434\u043e\u0440\u043e\u0432\u044c\u044f", "\u041f\u0440\u0438 \u0438\u0441\u043f. \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u0430", "\u041e\u0442\u0436\u0438\u043c \u0449\u0438\u0442\u0430"}), (List<String>)List.of((Object)"\u041c\u0430\u043b\u043e \u0437\u0434\u043e\u0440\u043e\u0432\u044c\u044f", (Object)"\u041f\u0440\u0438 \u0438\u0441\u043f. \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u0430"), (Supplier<Boolean>)((Supplier)() -> this.leaveHP.get() && this.mode.is("\u041f\u0440\u043e\u0434\u0432\u0438\u043d\u0443\u0442\u044b\u0439")));
    private final BindBooleanSetting resolver = new BindBooleanSetting("Resolver \u0443\u043a\u043b\u043e\u043d\u0435\u043d\u0438\u0435", true, "\u041d\u0435 \u0434\u0430\u0451\u0442 \u043f\u0440\u043e\u0442\u0438\u0432\u043d\u0438\u043a\u0443 \u043f\u043e\u043f\u0430\u0441\u0442\u044c \u043f\u043e \u0432\u0430\u043c, \u043d\u0435 \u044d\u0444\u0444\u0435\u043a\u0442\u0438\u0432\u043d\u043e \u0435\u0441\u043b\u0438 \u0432 \u043d\u0430 \u0437\u0435\u043c\u043b\u0435", (Supplier<Boolean>)((Supplier)() -> this.mode.is("\u041f\u0440\u043e\u0434\u0432\u0438\u043d\u0443\u0442\u044b\u0439")));
    private final SliderSetting resolverStrength = new SliderSetting("\u0421\u0438\u043b\u0430 \u0440\u0435\u0437\u043e\u043b\u044c\u0432\u0435\u0440\u0430", 12.0, 4.0, 30.0, 1.0, (Supplier<Boolean>)((Supplier)() -> this.resolver.get() && this.mode.is("\u041f\u0440\u043e\u0434\u0432\u0438\u043d\u0443\u0442\u044b\u0439")));
    public final BindBooleanSetting prefer = new BindBooleanSetting("\u041c\u0435\u043d\u044f\u0442\u044c \u043d\u0430\u043f\u0440\u0430\u0432\u043b\u0435\u043d\u0438\u0435", true, "\u041c\u0435\u043d\u044f\u0442\u044c \u043d\u0430\u043f\u0440\u0430\u0432\u043b\u0435\u043d\u0438\u0435 \u043f\u043e\u043b\u0451\u0442\u0430 \u043f\u0440\u0438 \u0443\u0434\u0430\u0440\u0435", (Supplier<Boolean>)((Supplier)() -> this.mode.is("\u041f\u0440\u043e\u0434\u0432\u0438\u043d\u0443\u0442\u044b\u0439")));
    private final MultiSetting preferDir = new MultiSetting("\u041d\u0430\u043f\u0440\u0430\u0432\u043b\u0435\u043d\u0438\u0435", (Collection<String>)Arrays.asList((Object[])new String[]{"\u0421\u0435\u0432\u0435\u0440", "\u042e\u0433", "\u0417\u0430\u043f\u0430\u0434", "\u0412\u043e\u0441\u0442\u043e\u043a", "\u0412\u0435\u0440\u0445"}), (List<String>)List.of((Object)"\u0421\u0435\u0432\u0435\u0440", (Object)"\u042e\u0433", (Object)"\u0417\u0430\u043f\u0430\u0434", (Object)"\u0412\u043e\u0441\u0442\u043e\u043a", (Object)"\u0412\u0435\u0440\u0445", (Object)"\u0412\u043d\u0438\u0437"), (Supplier<Boolean>)((Supplier)() -> this.mode.is("\u041f\u0440\u043e\u0434\u0432\u0438\u043d\u0443\u0442\u044b\u0439") && this.prefer.get()));
    private final BooleanSetting avoidWalls = new BooleanSetting("\u0418\u0437\u0431\u0435\u0433\u0430\u0442\u044c \u0441\u0442\u0435\u043d\u044b", true, "\u041e\u0442\u043a\u043b\u043e\u043d\u044f\u0435\u0442 \u0442\u0440\u0430\u0435\u043a\u0442\u043e\u0440\u0438\u044e, \u0435\u0441\u043b\u0438 \u0432\u043f\u0435\u0440\u0435\u0434\u0438 \u0441\u0442\u0435\u043d\u0430", (Supplier<Boolean>)((Supplier)() -> this.mode.is("\u041f\u0440\u043e\u0434\u0432\u0438\u043d\u0443\u0442\u044b\u0439")));
    private final BooleanSetting firework = new BooleanSetting("\u041e\u0442\u043f\u0440\u0430\u0432\u043a\u0430 \u0444\u0435\u0439\u0435\u0440\u0432\u0435\u0440\u043a\u043e\u0432", true, (Supplier<Boolean>)((Supplier)() -> this.mode.is("\u041f\u0440\u043e\u0434\u0432\u0438\u043d\u0443\u0442\u044b\u0439")));
    private final SliderSetting fireworkTime = new SliderSetting("\u0412\u0440\u0435\u043c\u044f \u043e\u0442\u043f\u0440\u0430\u0432\u043a\u0438", 800.0, 100.0, 2000.0, 10.0, (Supplier<Boolean>)((Supplier)() -> this.firework.get() && this.mode.is("\u041f\u0440\u043e\u0434\u0432\u0438\u043d\u0443\u0442\u044b\u0439")));
    private final BooleanSetting fakelags = new BooleanSetting("Fake Lags", true, (Supplier<Boolean>)((Supplier)() -> this.mode.is("\u041f\u0440\u043e\u0434\u0432\u0438\u043d\u0443\u0442\u044b\u0439")));
    private final SliderSetting fakelagsDistance = new SliderSetting("\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f \u0444\u043b\u0430\u0433\u0435\u0440\u0430", 10.0, 5.0, 20.0, 0.5, (Supplier<Boolean>)((Supplier)() -> this.fakelags.get() && this.mode.is("\u041f\u0440\u043e\u0434\u0432\u0438\u043d\u0443\u0442\u044b\u0439")));
    private final SliderSetting fakelagsMaxDistance = new SliderSetting("\u041c\u0430\u043a\u0441 \u0434\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f \u0444\u043b\u0430\u0433\u0435\u0440\u0430", 30.0, 15.0, 50.0, 1.0, (Supplier<Boolean>)((Supplier)() -> this.fakelags.get() && this.mode.is("\u041f\u0440\u043e\u0434\u0432\u0438\u043d\u0443\u0442\u044b\u0439")));
    private final CopyOnWriteArrayList<class_2596<?>> packetBuffer = new CopyOnWriteArrayList();
    private boolean isAccumulatingPackets = false;
    private boolean wasInFarRange = false;
    private class_1309 currentTarget = null;
    private class_243 defensivePos = null;
    private final TimerUtil defensiveTimer = new TimerUtil();
    private final BooleanSetting visual = new BooleanSetting("\u0420\u0435\u043d\u0434\u0435\u0440\u0438\u0442\u044c \u043f\u043e\u0437\u0438\u0446\u0438\u044e", false, (Supplier<Boolean>)((Supplier)() -> this.mode.is("\u041f\u0440\u043e\u0434\u0432\u0438\u043d\u0443\u0442\u044b\u0439") || this.mode.is("\u041e\u0431\u044b\u0447\u043d\u044b\u0439")));
    boolean defensiveActive;
    boolean lastDefensive;
    private int rotationPhase = 0;
    private int directionIndex = 0;
    private long lastHitTime = 0L;
    private class_1309 lastTarget = null;
    private long targetLastAttackTime = 0L;
    private final Map<String, class_243> namedDirections = Map.of((Object)"\u0421\u0435\u0432\u0435\u0440", (Object)new class_243(0.0, 0.0, -1.0), (Object)"\u042e\u0433", (Object)new class_243(0.0, 0.0, 1.0), (Object)"\u0417\u0430\u043f\u0430\u0434", (Object)new class_243(-1.0, 0.0, 0.0), (Object)"\u0412\u043e\u0441\u0442\u043e\u043a", (Object)new class_243(1.0, 0.0, 0.0), (Object)"\u0412\u0435\u0440\u0445", (Object)new class_243(0.0, 1.0, 0.0), (Object)"\u0412\u043d\u0438\u0437", (Object)new class_243(0.0, -1.0, 0.0));
    private List<class_243> airDirections = new ArrayList();
    private final TimerUtil fireworkTimer = new TimerUtil();
    private final TimerUtil sanyaEblan = new TimerUtil();
    public boolean trueFireWork = false;
    private int x;
    private int y;
    private int z;

    public ElytraTarget() {
        this.addSettings(this.mode, this.sila, this.silaTime, this.perelet, this.predict, this.leaveHP, this.leaveList, this.resolver, this.resolverStrength, this.prefer, this.preferDir, this.avoidWalls, this.firework, this.fireworkTime, this.fakelags, this.fakelagsDistance, this.fakelagsMaxDistance, this.visual);
    }

    @Override
    public void onEnable() {
        this.rebuildAirDirections();
        this.packetBuffer.clear();
        this.isAccumulatingPackets = false;
        this.wasInFarRange = false;
        this.currentTarget = null;
        this.defensivePos = null;
    }

    private void rebuildAirDirections() {
        this.airDirections.clear();
        boolean isFlying = ElytraTarget.mc.field_1724 != null && ElytraTarget.mc.field_1724.method_6128();
        for (String name : this.preferDir.getAvailableModes()) {
            class_243 dir;
            if (!this.preferDir.get(name) || name.equals((Object)"\u0412\u043d\u0438\u0437") && !isFlying || (dir = (class_243)this.namedDirections.get((Object)name)) == null) continue;
            this.airDirections.add((Object)dir);
        }
        if (this.airDirections.isEmpty()) {
            for (Map.Entry entry : this.namedDirections.entrySet()) {
                if (((String)entry.getKey()).equals((Object)"\u0412\u043d\u0438\u0437") && !isFlying) continue;
                this.airDirections.add((Object)((class_243)entry.getValue()));
            }
        }
        if (this.directionIndex >= this.airDirections.size()) {
            this.directionIndex = 0;
        }
    }

    @Override
    public void onEvent(Event event) {
        if (this.mode.is("\u041f\u0440\u043e\u0434\u0432\u0438\u043d\u0443\u0442\u044b\u0439") && ElytraTarget.mc.field_1724.method_6128()) {
            if (event instanceof EventPacket) {
                EventPacket packetEvent = (EventPacket)event;
                this.handlePacketEvent(packetEvent);
            }
            if (event instanceof EventUpdate) {
                this.updateFakeLagsState();
                if (this.firework.get() && this.fireworkTimer.hasTimeElapsed(this.fireworkTime.get().longValue())) {
                    if (this.trueFireWork) {
                        InventoryUtil.inventorySwapClick2(class_1802.field_8639, true, false);
                    }
                    this.fireworkTimer.reset();
                }
            }
            if (event instanceof EventUpdate) {
                this.lastDefensive = this.defensiveActive = this.shouldLeave();
                if (this.resolver.get() && this.rotationPhase != 0) {
                    float evadePitch = (float)(Math.sin((double)((double)System.currentTimeMillis() / 100.0)) * (double)this.resolverStrength.get().floatValue());
                    float evadeYaw = (float)(Math.cos((double)((double)System.nanoTime() / 100.0)) * (double)this.resolverStrength.get().floatValue());
                    float cy = Manager.ROTATION.getYaw();
                    float cp = Manager.ROTATION.getPitch();
                    Manager.ROTATION.set(cy + evadeYaw, class_3532.method_15363((float)(cp + evadePitch), (float)-89.9f, (float)89.9f));
                }
                if (this.rotationPhase != 0 && (float)(System.currentTimeMillis() - this.lastHitTime) > this.silaTime.get().floatValue()) {
                    this.rotationPhase = 0;
                }
            }
            if (event instanceof EventRender3D) {
                EventRender3D render = (EventRender3D)event;
                if (this.visual.get() && ElytraTarget.mc.field_1724.method_6128() && Manager.FUNCTION_MANAGER.attackAura.target != null) {
                    class_2338 pos = new class_2338(this.x, this.y, this.z);
                    class_2680 state = ElytraTarget.mc.field_1687.method_8320(pos);
                    class_238 box = new class_238(pos).method_1011(0.01);
                    RenderUtil.render3D.drawHoleOutline(box, ColorUtil.rgba(128, 255, 128, 255), 2.0f);
                }
                if (this.defensivePos != null && this.fakelags.get() && this.isAccumulatingPackets) {
                    RenderAddon.renderFakePlayer(this.defensivePos, this.fakelags.get(), this.isAccumulatingPackets, render);
                }
            }
        }
    }

    private void handlePacketEvent(EventPacket packetEvent) {
        if (!this.fakelags.get() || !(packetEvent.getPacket() instanceof class_2596)) {
            return;
        }
        if (this.isAccumulatingPackets && packetEvent.isSendPacket() && !(packetEvent.getPacket() instanceof class_2827)) {
            this.packetBuffer.add((Object)packetEvent.getPacket());
            packetEvent.setCancel(true);
        }
    }

    private void updateFakeLagsState() {
        boolean hasTarget;
        if (!this.fakelags.get()) {
            if (this.isAccumulatingPackets) {
                this.sendBufferedPackets();
                this.isAccumulatingPackets = false;
            }
            return;
        }
        boolean isFlying = ElytraTarget.mc.field_1724.method_6128();
        class_1309 target = Manager.FUNCTION_MANAGER.attackAura.target;
        boolean bl = hasTarget = target != null;
        if (target != null && !target.equals((Object)this.currentTarget)) {
            this.currentTarget = target;
            if (this.isAccumulatingPackets) {
                this.sendBufferedPackets();
            }
        }
        if (!isFlying || !hasTarget || this.perelet.get() || this.defensiveActive) {
            if (this.isAccumulatingPackets) {
                this.sendBufferedPackets();
                this.isAccumulatingPackets = false;
            }
            this.wasInFarRange = false;
            this.defensivePos = null;
            return;
        }
        double distanceToTarget = ElytraTarget.mc.field_1724.method_19538().method_1022(target.method_19538());
        double triggerDistance = this.fakelagsDistance.get().doubleValue();
        double maxDistance = this.fakelagsMaxDistance.get().doubleValue();
        if (distanceToTarget > maxDistance) {
            if (this.isAccumulatingPackets) {
                this.sendBufferedPackets();
                this.isAccumulatingPackets = false;
            }
            this.wasInFarRange = false;
            this.defensivePos = null;
            return;
        }
        if (distanceToTarget > triggerDistance && distanceToTarget <= maxDistance) {
            if (!this.isAccumulatingPackets) {
                this.isAccumulatingPackets = true;
                this.defensivePos = ElytraTarget.mc.field_1724.method_19538();
                this.defensiveTimer.reset();
            }
            this.wasInFarRange = true;
        } else if (distanceToTarget <= triggerDistance && this.wasInFarRange) {
            this.sendBufferedPackets();
            this.isAccumulatingPackets = false;
            this.wasInFarRange = false;
            this.defensivePos = null;
        } else if (distanceToTarget <= triggerDistance) {
            this.isAccumulatingPackets = false;
            this.wasInFarRange = false;
            this.defensivePos = null;
        }
        if (this.isAccumulatingPackets && this.defensiveTimer.hasTimeElapsed(1500L)) {
            this.sendBufferedPackets();
            this.isAccumulatingPackets = true;
            this.defensiveTimer.reset();
        }
    }

    private void sendBufferedPackets() {
        if (this.packetBuffer.isEmpty()) {
            return;
        }
        for (class_2596 packet : this.packetBuffer) {
            NetworkUtils.sendSilentPacket(packet);
        }
        this.packetBuffer.clear();
    }

    public void onTargetAttack(class_1309 attacker) {
        if (attacker != null && attacker.equals((Object)this.lastTarget)) {
            this.targetLastAttackTime = System.currentTimeMillis();
            if (this.fakelags.get()) {
                this.sendBufferedPackets();
                this.isAccumulatingPackets = false;
                this.wasInFarRange = false;
                this.defensivePos = null;
            }
        }
    }

    @Override
    public void onDisable() {
        this.sendBufferedPackets();
        this.isAccumulatingPackets = false;
        this.wasInFarRange = false;
        this.currentTarget = null;
        this.defensivePos = null;
    }

    private boolean shouldLeave() {
        boolean lowHP = ElytraTarget.mc.field_1724.method_6032() <= 4.0f && this.leaveList.get("\u041c\u0430\u043b\u043e \u0437\u0434\u043e\u0440\u043e\u0432\u044c\u044f");
        boolean usingItem = ElytraTarget.mc.field_1724.method_6115() && !ElytraTarget.mc.field_1724.method_6030().method_31574(class_1802.field_8255) && this.leaveList.get("\u041f\u0440\u0438 \u0438\u0441\u043f. \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u0430");
        return this.leaveHP.get() && (lowHP || usingItem);
    }

    public void nextPhase(class_1309 target) {
        this.lastTarget = target;
        this.lastHitTime = System.currentTimeMillis();
        this.rotationPhase = 1;
        if (this.fakelags.get()) {
            this.sendBufferedPackets();
            this.isAccumulatingPackets = false;
            this.wasInFarRange = false;
            this.defensivePos = null;
        }
        boolean isFlying = ElytraTarget.mc.field_1724 != null && ElytraTarget.mc.field_1724.method_6128();
        ArrayList newDirections = new ArrayList();
        for (String name : this.preferDir.getAvailableModes()) {
            class_243 dir;
            if (!this.preferDir.get(name) || name.equals((Object)"\u0412\u043d\u0438\u0437") && !isFlying || (dir = (class_243)this.namedDirections.get((Object)name)) == null) continue;
            newDirections.add((Object)dir);
        }
        if (newDirections.isEmpty()) {
            for (Map.Entry entry : this.namedDirections.entrySet()) {
                if (((String)entry.getKey()).equals((Object)"\u0412\u043d\u0438\u0437") && !isFlying) continue;
                newDirections.add((Object)((class_243)entry.getValue()));
            }
        }
        int oldIndexInNew = -1;
        class_243 oldDir = null;
        if (!this.airDirections.isEmpty() && this.directionIndex >= 0 && this.directionIndex < this.airDirections.size()) {
            oldDir = (class_243)this.airDirections.get(this.directionIndex);
        }
        if (oldDir != null) {
            for (int i = 0; i < newDirections.size(); ++i) {
                class_243 v = (class_243)newDirections.get(i);
                if (Double.compare((double)v.field_1352, (double)oldDir.field_1352) != 0 || Double.compare((double)v.field_1351, (double)oldDir.field_1351) != 0 || Double.compare((double)v.field_1350, (double)oldDir.field_1350) != 0) continue;
                oldIndexInNew = i;
                break;
            }
        }
        int size = newDirections.size();
        int candidateIndex = oldIndexInNew == -1 ? 0 : (oldIndexInNew + 1) % size;
        int attempts = 0;
        int chosenIndex = candidateIndex;
        while (attempts < size) {
            class_243 checkPos;
            class_243 dir = (class_243)newDirections.get(candidateIndex);
            if (this.resolver.get() && dir.field_1351 < 0.0 && !ElytraTarget.mc.field_1724.method_6128()) {
                candidateIndex = (candidateIndex + 1) % size;
                ++attempts;
                continue;
            }
            class_243 candidatePos = target.method_19538().method_1019(dir.method_1029().method_1021((double)this.sila.get().floatValue()));
            class_243 tryBetter = this.findClosestValidPosAround(candidatePos, 4.5);
            class_243 class_2432 = checkPos = tryBetter != null ? tryBetter : new class_243(candidatePos.field_1352, Math.max((double)candidatePos.field_1351, (double)(ElytraTarget.mc.field_1724.method_23318() + 6.0)), candidatePos.field_1350);
            if (!(this.avoidWalls.get() && this.isObstructed(ElytraTarget.mc.field_1724.method_33571(), checkPos) || !this.isValidFlyPosition(checkPos))) {
                chosenIndex = candidateIndex;
                break;
            }
            candidateIndex = (candidateIndex + 1) % size;
            ++attempts;
        }
        this.airDirections = newDirections;
        this.directionIndex = chosenIndex;
    }

    public void overtakingElytra(class_1309 base, boolean attack) {
        class_243 modifiedPos;
        boolean leave = this.shouldLeave();
        boolean inEvasion = this.rotationPhase != 0 || leave;
        class_243 targetPos = base.method_19538().method_1031(0.0, (double)base.method_17682() / 2.0, 0.0);
        if (inEvasion) {
            class_243 dir = (class_243)this.airDirections.get(this.directionIndex);
            double strength = this.sila.get().floatValue();
            class_243 candidatePos = targetPos.method_1019(dir.method_1029().method_1021(strength));
            class_243 tryBetter = this.findClosestValidPosAround(candidatePos, 10.0);
            if (tryBetter != null) {
                this.trueFireWork = true;
                candidatePos = tryBetter;
            } else {
                candidatePos = new class_243(candidatePos.field_1352, Math.max((double)candidatePos.field_1351, (double)(ElytraTarget.mc.field_1724.method_23318() + 2.0)), candidatePos.field_1350);
            }
            modifiedPos = candidatePos;
            if (ElytraTarget.mc.field_1724.method_19538().method_1022(modifiedPos) < 1.0) {
                this.rotationPhase = 0;
            }
        } else {
            double bps;
            boolean canPredict;
            try {
                bps = Double.parseDouble((String)ClientManager.getBps((class_1297)base));
            }
            catch (Exception e) {
                bps = 0.0;
            }
            boolean bl = canPredict = this.perelet.get() && bps >= 20.0 && !ElytraTarget.mc.field_1724.method_5799() && !ElytraTarget.mc.field_1724.method_5869();
            if (canPredict) {
                double predictFactor;
                class_243 motion = new class_243(base.method_23317() - base.field_6014, base.method_23318() - base.field_6036, base.method_23321() - base.field_5969);
                class_243 predicted = motion.method_1021((predictFactor = (double)class_3532.method_15363((float)this.predict.get().floatValue(), (float)0.2f, (float)2.5f)) * 1.5);
                if (predicted.method_1027() < 1.0E-4) {
                    predicted = base.method_5663().method_1029().method_1021(predictFactor);
                }
                modifiedPos = base.method_19538().method_1019(predicted).method_1031(0.0, (double)base.method_17682() / 2.0, 0.0);
            } else {
                modifiedPos = base.method_19538().method_1031(0.0, (double)base.method_17682() / 2.0, 0.0);
            }
        }
        double dx = modifiedPos.field_1352 - ElytraTarget.mc.field_1724.method_23317();
        double dy = modifiedPos.field_1351 - (ElytraTarget.mc.field_1724.method_23318() + (double)ElytraTarget.mc.field_1724.method_18381(ElytraTarget.mc.field_1724.method_18376()));
        double dz = modifiedPos.field_1350 - ElytraTarget.mc.field_1724.method_23321();
        this.x = (int)modifiedPos.field_1352;
        this.y = (int)modifiedPos.field_1351;
        this.z = (int)modifiedPos.field_1350;
        float targetYaw = (float)Math.toDegrees((double)Math.atan2((double)dz, (double)dx)) - 90.0f;
        float targetPitch = (float)(-Math.toDegrees((double)Math.atan2((double)dy, (double)Math.hypot((double)dx, (double)dz))));
        Manager.ROTATION.setSmooth(targetYaw, targetPitch, 1.15f, 140.0f, 40.0f, true);
    }

    public void targetDefault(class_1309 base, boolean attack) {
        boolean canPredict;
        double bps;
        class_243 targetPos = base.method_19538();
        try {
            bps = Double.parseDouble((String)ClientManager.getBps((class_1297)base));
        }
        catch (Exception e) {
            bps = 0.0;
        }
        boolean bl = canPredict = this.perelet.get() && bps >= 20.0 && !ElytraTarget.mc.field_1724.method_5799() && !ElytraTarget.mc.field_1724.method_5869();
        if (canPredict) {
            double predictFactor;
            class_243 motion = new class_243(base.method_23317() - base.field_6014, base.method_23318() - base.field_6036, base.method_23321() - base.field_5969);
            class_243 predicted = motion.method_1021((predictFactor = (double)class_3532.method_15363((float)this.predict.get().floatValue(), (float)0.2f, (float)2.5f)) * 1.5);
            if (predicted.method_1027() < 1.0E-4) {
                predicted = base.method_5663().method_1029().method_1021(predictFactor);
            }
            targetPos = targetPos.method_1019(predicted);
        }
        double diffX = targetPos.field_1352 - ElytraTarget.mc.field_1724.method_23317();
        double diffY = targetPos.field_1351 - (ElytraTarget.mc.field_1724.method_23318() + (double)ElytraTarget.mc.field_1724.method_18381(ElytraTarget.mc.field_1724.method_18376()));
        double diffZ = targetPos.field_1350 - ElytraTarget.mc.field_1724.method_23321();
        this.x = (int)targetPos.field_1352;
        this.y = (int)targetPos.field_1351;
        this.z = (int)targetPos.field_1350;
        float yaw = (float)(Math.toDegrees((double)Math.atan2((double)diffZ, (double)diffX)) - 90.0);
        float pitch = (float)(-Math.toDegrees((double)Math.atan2((double)diffY, (double)Math.hypot((double)diffX, (double)diffZ))));
        Manager.ROTATION.setSmooth(yaw, pitch, 1.15f, 140.0f, 40.0f, true);
    }

    private class_243 findClosestValidPosAround(class_243 center, double radius) {
        ArrayList offsets = new ArrayList();
        for (int y = 2; y >= -1; --y) {
            for (int dx = -1; dx <= 1; ++dx) {
                for (int dz = -1; dz <= 1; ++dz) {
                    if (dx == 0 && dz == 0 && y == 0) continue;
                    offsets.add((Object)new class_243((double)dx, (double)y, (double)dz));
                }
            }
        }
        class_243 best = null;
        double bestDist = Double.MAX_VALUE;
        for (class_243 offset : offsets) {
            double dist;
            class_243 candidate = center;
            if (!this.isValidFlyPosition(candidate) || this.isObstructed(ElytraTarget.mc.field_1724.method_33571(), candidate) || !((dist = candidate.method_1025(center)) < bestDist)) continue;
            best = candidate;
            bestDist = dist;
        }
        return best;
    }

    private boolean isObstructed(class_243 from, class_243 to) {
        return ElytraTarget.mc.field_1687.method_17742(new class_3959(from, to, class_3959.class_3960.field_17558, class_3959.class_242.field_1348, (class_1297)ElytraTarget.mc.field_1724)).method_17783() != class_239.class_240.field_1333;
    }

    private boolean isValidFlyPosition(class_243 pos) {
        class_243 feet;
        class_243 head = new class_243(pos.field_1352, pos.field_1351 + (double)ElytraTarget.mc.field_1724.method_17682(), pos.field_1350);
        boolean obstructedVertically = ElytraTarget.mc.field_1687.method_17742(new class_3959(head, feet = new class_243(pos.field_1352, pos.field_1351, pos.field_1350), class_3959.class_3960.field_17558, class_3959.class_242.field_1348, (class_1297)ElytraTarget.mc.field_1724)).method_17783() != class_239.class_240.field_1333;
        int blockX = (int)Math.floor((double)pos.field_1352);
        int blockY = (int)Math.floor((double)pos.field_1351);
        int blockZ = (int)Math.floor((double)pos.field_1350);
        boolean isBlockSolid = ElytraTarget.mc.field_1687.method_8320(new class_2338(blockX, blockY, blockZ)).method_26216();
        int groundY = ElytraTarget.mc.field_1687.method_8598(class_2902.class_2903.field_13197, new class_2338(blockX, 0, blockZ)).method_10264();
        boolean belowGround = pos.field_1351 < (double)groundY + 1.0;
        return !obstructedVertically && !isBlockSolid && !belowGround;
    }

    public boolean isDefensiveActive() {
        return this.defensiveActive;
    }

    public boolean isLastDefensive() {
        return this.lastDefensive;
    }
}

