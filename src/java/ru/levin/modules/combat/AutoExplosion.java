/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Math
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.util.List
 *  java.util.concurrent.Executors
 *  java.util.concurrent.ScheduledExecutorService
 *  java.util.concurrent.ScheduledFuture
 *  java.util.concurrent.TimeUnit
 *  java.util.function.Predicate
 *  java.util.function.Supplier
 *  java.util.stream.Stream
 *  net.minecraft.class_1268
 *  net.minecraft.class_1269
 *  net.minecraft.class_1269$class_9860
 *  net.minecraft.class_1297
 *  net.minecraft.class_1511
 *  net.minecraft.class_1657
 *  net.minecraft.class_1661
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350
 *  net.minecraft.class_238
 *  net.minecraft.class_2382
 *  net.minecraft.class_243
 *  net.minecraft.class_310
 *  net.minecraft.class_3959
 *  net.minecraft.class_3959$class_242
 *  net.minecraft.class_3959$class_3960
 *  net.minecraft.class_3965
 *  net.minecraft.class_636
 *  net.minecraft.class_638
 *  net.minecraft.class_746
 *  org.joml.Vector2f
 */
package ru.levin.modules.combat;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1511;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_746;
import org.joml.Vector2f;
import ru.levin.events.Event;
import ru.levin.events.impl.EventUpdate;
import ru.levin.events.impl.input.EventKey;
import ru.levin.events.impl.input.EventKeyBoard;
import ru.levin.events.impl.move.EventMotion;
import ru.levin.events.impl.world.EventObsidianPlace;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.BindSetting;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;
import ru.levin.util.move.MoveUtil;

@FunctionAnnotation(name="AutoExplosion", type=Type.Combat, desc="\u0410\u0432\u0442\u043e\u043c\u0430\u0442\u0438\u0447\u0435\u0441\u043a\u0438 \u0441\u0442\u0430\u0432\u0438\u0442 \u043a\u0440\u0438\u0441\u0442\u0430\u043b, \u043f\u0440\u0438 \u0441\u0442\u0430\u0432\u043a\u0435 \u043e\u0431\u0441\u0438\u0434\u0438\u0430\u043d\u0430")
public class AutoExplosion
extends Function {
    private final BooleanSetting correction = new BooleanSetting("\u041a\u043e\u0440\u0440\u0435\u043a\u0446\u0438\u044f \u0434\u0432\u0438\u0436\u0435\u043d\u0438\u044f", true);
    private final SliderSetting delay = new SliderSetting("\u0417\u0430\u0434\u0435\u0440\u0436\u043a\u0430", 100.0, 50.0, 300.0, 1.0);
    private final BooleanSetting sanya = new BooleanSetting("\u0421\u0442\u0430\u0432\u0438\u0442\u044c \u043f\u043e \u0431\u0438\u043d\u0434\u0443", false);
    private final BindSetting bind = new BindSetting("\u041a\u043d\u043e\u043f\u043a\u0430", 0, (Supplier<Boolean>)((Supplier)() -> this.sanya.get()));
    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();
    private class_2338 crystalPos = null;
    private class_1297 crystalEntity = null;
    private int previousSlot = -1;
    public Vector2f serverRot = null;
    private boolean rotating = false;

    public AutoExplosion() {
        this.addSettings(this.correction, this.delay, this.sanya, this.bind);
    }

    public boolean check() {
        return this.correction.get() && this.crystalEntity != null && this.crystalPos != null && this.serverRot != null && this.state;
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventKey) {
            EventKey key = (EventKey)event;
            if (this.sanya.get() && key.key == this.bind.getKey()) {
                this.schedulePlaceSequence();
            }
        }
        if (event instanceof EventKeyBoard) {
            EventKeyBoard input = (EventKeyBoard)event;
            if (this.shouldCorrect()) {
                MoveUtil.fixMovement(input, this.serverRot.x);
            }
        }
        if (event instanceof EventMotion) {
            EventMotion motion = (EventMotion)event;
            this.handleRotation(motion);
        }
        if (event instanceof EventObsidianPlace) {
            EventObsidianPlace place = (EventObsidianPlace)event;
            this.scheduleCrystalPlace(place.getPos());
        }
        if (event instanceof EventUpdate) {
            this.updateLogic();
        }
    }

    private void schedulePlaceSequence() {
        class_2338 pos = this.getLookingBlockPos();
        if (pos == null) {
            return;
        }
        int obsidianSlot = this.findObsidianSlot();
        if (obsidianSlot == -1) {
            return;
        }
        this.previousSlot = AutoExplosion.mc.field_1724.method_31548().field_7545;
        AutoExplosion.mc.field_1724.method_31548().field_7545 = obsidianSlot;
        this.scheduler.schedule(() -> mc.execute(() -> {
            this.placeBlock(pos);
            AutoExplosion.mc.field_1724.method_31548().field_7545 = this.previousSlot;
            this.scheduleCrystalPlace(pos);
        }), 50L, TimeUnit.MILLISECONDS);
    }

    private void placeBlock(class_2338 pos) {
        class_3965 bhr = new class_3965(class_243.method_24953((class_2382)pos), class_2350.field_11036, pos, false);
        class_1269 result = AutoExplosion.mc.field_1761.method_2896(AutoExplosion.mc.field_1724, class_1268.field_5808, bhr);
        if (result == class_1269.field_5812) {
            AutoExplosion.mc.field_1724.method_6104(class_1268.field_5808);
        }
    }

    private void scheduleCrystalPlace(class_2338 pos) {
        int crystalSlot = this.findCrystalSlot();
        if (crystalSlot == -1 || !this.canPlaceCrystal(pos)) {
            return;
        }
        this.scheduler.schedule(() -> mc.execute(() -> {
            this.previousSlot = AutoExplosion.mc.field_1724.method_31548().field_7545;
            AutoExplosion.mc.field_1724.method_31548().field_7545 = crystalSlot;
            class_3965 hit = new class_3965(class_243.method_24953((class_2382)pos), class_2350.field_11036, pos, false);
            class_1269 result = AutoExplosion.mc.field_1761.method_2896(AutoExplosion.mc.field_1724, class_1268.field_5808, hit);
            if (result == class_1269.field_5812) {
                AutoExplosion.mc.field_1724.method_6104(class_1268.field_5808);
                this.crystalPos = pos;
            }
            AutoExplosion.mc.field_1724.method_31548().field_7545 = this.previousSlot;
        }), this.delay.get().longValue(), TimeUnit.MILLISECONDS);
    }

    private boolean canPlaceCrystal(class_2338 pos) {
        class_2338 above = pos.method_10084();
        return AutoExplosion.mc.field_1687.method_22347(above);
    }

    private void updateLogic() {
        if (this.crystalPos == null) {
            return;
        }
        if (AutoExplosion.mc.field_1724.method_19538().method_1022(class_243.method_24953((class_2382)this.crystalPos)) > 6.0) {
            this.reset();
            return;
        }
        List crystals = AutoExplosion.mc.field_1687.method_8335(null, new class_238(this.crystalPos).method_1014(1.0)).stream().filter(e -> e instanceof class_1511).toList();
        if (!crystals.isEmpty()) {
            this.crystalEntity = (class_1297)crystals.get(0);
            this.tryAttack(this.crystalEntity);
        }
    }

    private void handleRotation(EventMotion event) {
        if (this.crystalEntity == null) {
            return;
        }
        Vector2f targetRot = AutoExplosion.rotationToEntity(this.crystalEntity);
        if (this.serverRot == null) {
            this.serverRot = targetRot;
        }
        this.serverRot.x += this.clampRotation(targetRot.x - this.serverRot.x, 10.0f);
        this.serverRot.y += this.clampRotation(targetRot.y - this.serverRot.y, 10.0f);
        event.setYaw(this.serverRot.x);
        event.setPitch(this.serverRot.y);
    }

    private float clampRotation(float value, float maxStep) {
        if (value > maxStep) {
            return maxStep;
        }
        if (value < -maxStep) {
            return -maxStep;
        }
        return value;
    }

    private void tryAttack(class_1297 entity) {
        if (entity == null || AutoExplosion.mc.field_1724.method_7261(0.0f) < 1.0f) {
            return;
        }
        AutoExplosion.mc.field_1761.method_2918((class_1657)AutoExplosion.mc.field_1724, entity);
        AutoExplosion.mc.field_1724.method_6104(class_1268.field_5808);
        this.reset();
    }

    private int findCrystalSlot() {
        for (int i = 0; i < 9; ++i) {
            if (!AutoExplosion.mc.field_1724.method_31548().method_5438(i).method_31574(class_1802.field_8301)) continue;
            return i;
        }
        return -1;
    }

    private int findObsidianSlot() {
        for (int i = 0; i < 9; ++i) {
            if (!AutoExplosion.mc.field_1724.method_31548().method_5438(i).method_31574(class_1802.field_8281)) continue;
            return i;
        }
        return -1;
    }

    private class_2338 getLookingBlockPos() {
        class_243 look;
        class_243 eyes = AutoExplosion.mc.field_1724.method_5836(1.0f);
        class_3965 bhr = AutoExplosion.mc.field_1687.method_17742(new class_3959(eyes, eyes.method_1019(look = AutoExplosion.mc.field_1724.method_5828(1.0f).method_1021(4.0)), class_3959.class_3960.field_17559, class_3959.class_242.field_1348, (class_1297)AutoExplosion.mc.field_1724));
        if (bhr == null || bhr.method_17777() == null) {
            return null;
        }
        return bhr.method_17777();
    }

    private boolean shouldCorrect() {
        return this.correction.get() && this.crystalEntity != null && this.crystalPos != null && this.serverRot != null && this.state;
    }

    private void reset() {
        this.crystalEntity = null;
        this.crystalPos = null;
        this.serverRot = null;
        this.previousSlot = -1;
    }

    public static Vector2f rotationToEntity(class_1297 entity) {
        class_243 diff = entity.method_19538().method_1020(AutoExplosion.mc.field_1724.method_19538());
        double flatDist = Math.hypot((double)diff.field_1352, (double)diff.field_1350);
        float yaw = (float)Math.toDegrees((double)Math.atan2((double)diff.field_1350, (double)diff.field_1352)) - 90.0f;
        float pitch = (float)(-Math.toDegrees((double)Math.atan2((double)diff.field_1351, (double)flatDist)));
        return new Vector2f(yaw, pitch);
    }

    @Override
    protected void onDisable() {
        this.reset();
        super.onDisable();
    }
}

