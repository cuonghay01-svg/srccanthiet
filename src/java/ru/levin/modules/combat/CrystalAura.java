/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Class
 *  java.lang.Math
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.Iterator
 *  java.util.List
 *  java.util.function.Supplier
 *  net.minecraft.class_1268
 *  net.minecraft.class_1269
 *  net.minecraft.class_1297
 *  net.minecraft.class_1309
 *  net.minecraft.class_1511
 *  net.minecraft.class_1661
 *  net.minecraft.class_1792
 *  net.minecraft.class_1802
 *  net.minecraft.class_2246
 *  net.minecraft.class_2248
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350
 *  net.minecraft.class_2374
 *  net.minecraft.class_238
 *  net.minecraft.class_2382
 *  net.minecraft.class_243
 *  net.minecraft.class_2561
 *  net.minecraft.class_2596
 *  net.minecraft.class_2680
 *  net.minecraft.class_2824
 *  net.minecraft.class_310
 *  net.minecraft.class_3965
 *  net.minecraft.class_4050
 *  net.minecraft.class_634
 *  net.minecraft.class_636
 *  net.minecraft.class_638
 *  net.minecraft.class_7439
 *  net.minecraft.class_746
 *  org.joml.Vector2f
 */
package ru.levin.modules.combat;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1511;
import net.minecraft.class_1661;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_2374;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_2680;
import net.minecraft.class_2824;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_4050;
import net.minecraft.class_634;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_7439;
import net.minecraft.class_746;
import org.joml.Vector2f;
import ru.levin.events.Event;
import ru.levin.events.impl.EventPacket;
import ru.levin.events.impl.input.EventKeyBoard;
import ru.levin.events.impl.move.EventMotion;
import ru.levin.events.impl.render.EventRender3D;
import ru.levin.manager.Manager;
import ru.levin.manager.SyncManager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.Type;
import ru.levin.modules.combat.AutoTotem;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.MultiSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;
import ru.levin.util.color.ColorUtil;
import ru.levin.util.move.MoveUtil;
import ru.levin.util.player.InventoryUtil;
import ru.levin.util.player.TimerUtil;
import ru.levin.util.render.RenderUtil;

@FunctionAnnotation(name="CrystalAura", type=Type.Combat, desc="\u0423\u043c\u043d\u043e\u0435 \u0430\u0432\u0442\u043e\u0443\u0441\u0442\u0430\u043d\u043e\u0432\u043b\u0435\u043d\u0438\u0435 \u0438 \u0432\u0437\u0440\u044b\u0432 \u043a\u0440\u0438\u0441\u0442\u0430\u043b\u043b\u043e\u0432 (test)")
public class CrystalAura
extends Function {
    private final MultiSetting options = new MultiSetting("\u041d\u0430\u0441\u0442\u0440\u043e\u0439\u043a\u0438", (Collection<String>)List.of((Object)"\u041d\u0435 \u0432\u0437\u0440\u044b\u0432\u0430\u0442\u044c \u0441\u0435\u0431\u044f", (Object)"\u041a\u043e\u0440\u0440\u0435\u043a\u0446\u0438\u044f \u0434\u0432\u0438\u0436\u0435\u043d\u0438\u044f", (Object)"\u0418\u0433\u0440\u043e\u043a \u0432 \u043f\u0430\u0434\u0435\u043d\u0438\u0438", (Object)"\u041f\u043e\u0434\u0441\u0432\u0435\u0442\u043a\u0430 \u0431\u043b\u043e\u043a\u0430"), new String[]{"\u041d\u0435 \u0432\u0437\u0440\u044b\u0432\u0430\u0442\u044c \u0441\u0435\u0431\u044f", "\u041a\u043e\u0440\u0440\u0435\u043a\u0446\u0438\u044f \u0434\u0432\u0438\u0436\u0435\u043d\u0438\u044f", "\u0418\u0433\u0440\u043e\u043a \u0432 \u043f\u0430\u0434\u0435\u043d\u0438\u0438", "\u041f\u043e\u0434\u0441\u0432\u0435\u0442\u043a\u0430 \u0431\u043b\u043e\u043a\u0430"});
    private final ModeSetting distanceMode = new ModeSetting("\u0422\u0438\u043f \u0440\u0430\u0434\u0438\u0443\u0441\u0430", "\u0421\u0432\u043e\u0439", "\u0421\u0432\u043e\u0439", "Grim");
    private final SliderSetting customDistance = new SliderSetting("\u0420\u0430\u0434\u0438\u0443\u0441", 5.0, 2.5, 6.0, 0.05000000074505806, (Supplier<Boolean>)((Supplier)() -> this.distanceMode.is("\u0421\u0432\u043e\u0439")));
    private final SliderSetting breakDelay = new SliderSetting("\u0417\u0430\u0434\u0435\u0440\u0436\u043a\u0430", 100.0, 0.0, 500.0, 1.0);
    public final BooleanSetting offHandCrystal = new BooleanSetting("\u0411\u0440\u0430\u0442\u044c \u043a\u0440\u0438\u0441\u0442. \u0432 \u043b\u0435\u0432\u0443\u044e \u0440\u0443\u043a\u0443", true);
    private final BooleanSetting renderBlock = new BooleanSetting("\u041f\u043e\u0434\u0441\u0432\u0435\u0442\u043a\u0430 \u0431\u043b\u043e\u043a\u0430", true);
    private final BooleanSetting rgCheck = new BooleanSetting("\u041f\u0440\u043e\u0432\u0435\u0440\u043a\u0430 \u0440\u0435\u0433\u0438\u043e\u043d\u0430", true, "\u0434\u043b\u044f \u0433\u0440\u0438\u0444\u0435\u0440\u0441\u043a\u0438\u0445 \u0441\u0435\u0440\u0432\u0435\u0440\u043e\u0432");
    private final BooleanSetting twoPlace = new BooleanSetting("\u0421\u0442\u0430\u0432\u0438\u0442\u044c \u0432 \u043d\u0435\u0441\u043a\u043e\u043b\u044c\u043a\u043e \u043c\u0435\u0441\u0442", true);
    private class_2338 closestObsidian = null;
    public class_1511 closestCrystal = null;
    private class_243 obsidianVec = null;
    private final TimerUtil attackTimer = new TimerUtil();
    private final TimerUtil placeTimer = new TimerUtil();
    public final Vector2f rotate = new Vector2f(0.0f, 0.0f);
    private int originalSlot = -1;
    private boolean regionBlocked = false;
    private class_243 regionBlockPos = null;
    private static final double REGION_BLOCK_RADIUS = 12.0;
    private static final double MIN_DISTANCE_BETWEEN_CRYSTALS = 2.5;
    private final List<class_2338> multiPlaceTargets = new ArrayList();
    private class_1792 originalOffhandItem = null;

    public CrystalAura() {
        this.addSettings(this.distanceMode, this.options, this.customDistance, this.breakDelay, this.offHandCrystal, this.renderBlock, this.rgCheck, this.twoPlace);
    }

    private double getEffectiveDistance() {
        return this.distanceMode.is("Grim") ? 3.6 : (double)this.customDistance.get().intValue();
    }

    public boolean check() {
        return (this.closestObsidian != null || this.closestCrystal != null) && this.rotate != null && this.options.get("\u041a\u043e\u0440\u0440\u0435\u043a\u0446\u0438\u044f \u0434\u0432\u0438\u0436\u0435\u043d\u0438\u044f");
    }

    @Override
    public void onDisable() {
        this.reset();
        super.onDisable();
    }

    @Override
    public void onEvent(Event event) {
        EventPacket eventPacket;
        String message;
        class_7439 packet;
        class_2596 class_25962;
        if (this.rgCheck.get() && event instanceof EventPacket && (class_25962 = (eventPacket = (EventPacket)event).getPacket()) instanceof class_7439 && (message = (packet = (class_7439)class_25962).comp_763().getString()).contains((CharSequence)"can't place that block here")) {
            this.regionBlocked = true;
            this.regionBlockPos = CrystalAura.mc.field_1724.method_19538();
        }
        if (event instanceof EventRender3D && this.renderBlock.get() && this.obsidianVec != null) {
            class_2338 pos = class_2338.method_49638((class_2374)this.obsidianVec);
            RenderUtil.render3D.drawHoleOutline(new class_238(pos), ColorUtil.getColorStyle(360.0f), 2.0f);
            if (!this.multiPlaceTargets.isEmpty()) {
                for (class_2338 p : this.multiPlaceTargets) {
                    RenderUtil.render3D.drawHoleOutline(new class_238(p), ColorUtil.getColorStyle(220.0f), 1.0f);
                }
            }
        }
        if (event instanceof EventKeyBoard) {
            EventKeyBoard input = (EventKeyBoard)event;
            if (this.check()) {
                MoveUtil.fixMovement(input, this.rotate.x);
            }
        }
        if (event instanceof EventMotion) {
            float currentHp;
            float minHp;
            EventMotion motion = (EventMotion)event;
            if (this.offHandCrystal.get() && (currentHp = CrystalAura.mc.field_1724.method_6032()) > (minHp = Manager.FUNCTION_MANAGER.autoTotem.hp.get().floatValue())) {
                InventoryUtil.moveToOffhand(class_1802.field_8301);
            }
            this.handleCrystalLogic(motion);
        }
    }

    private void handleCrystalLogic(EventMotion motion) {
        int crystalSlot;
        if (this.regionBlocked && this.regionBlockPos != null) {
            if (CrystalAura.mc.field_1724.method_19538().method_1022(this.regionBlockPos) < 12.0) {
                return;
            }
            this.regionBlocked = false;
            this.regionBlockPos = null;
        }
        double maxDist = this.getEffectiveDistance();
        this.closestCrystal = this.findNearestCrystal(maxDist);
        if (this.closestCrystal != null) {
            this.breakCrystal((class_1297)this.closestCrystal, motion);
            return;
        }
        if (this.originalSlot == -1) {
            this.originalSlot = CrystalAura.mc.field_1724.method_31548().field_7545;
        }
        if ((crystalSlot = InventoryUtil.getItem(class_1802.field_8301.getClass(), true)) == -1 && !this.offHandCrystal.get()) {
            this.restoreOriginalSlot();
            return;
        }
        this.closestObsidian = null;
        double bestDamage = 0.0;
        for (class_1297 e : Manager.SYNC_MANAGER.getEntities()) {
            class_2338 pos;
            if (!(e instanceof class_1309)) continue;
            Iterator target = (Iterator)e;
            if (e == CrystalAura.mc.field_1724 || !e.method_5805() || (pos = this.findBestCrystalPosition((class_1309)target, maxDist)) == null) continue;
            double damage = this.calculateCrystalDamage(pos, e);
            if (this.options.get("\u041d\u0435 \u0432\u0437\u0440\u044b\u0432\u0430\u0442\u044c \u0441\u0435\u0431\u044f") && this.calculateCrystalDamage(pos, (class_1297)CrystalAura.mc.field_1724) > 6.0 || !(damage > bestDamage)) continue;
            bestDamage = damage;
            this.closestObsidian = pos;
        }
        this.multiPlaceTargets.clear();
        if (this.closestObsidian != null) {
            this.obsidianVec = class_243.method_24953((class_2382)this.closestObsidian);
            this.aimAt(this.obsidianVec, motion);
            this.multiPlaceTargets.add((Object)this.closestObsidian);
            if (this.twoPlace.get()) {
                Iterator nearby;
                Iterator candidates = new ArrayList();
                for (class_2338 pos : nearby = new Iterator[]{this.closestObsidian.method_10095(), this.closestObsidian.method_10072(), this.closestObsidian.method_10078(), this.closestObsidian.method_10067(), this.closestObsidian.method_10095().method_10078(), this.closestObsidian.method_10095().method_10067(), this.closestObsidian.method_10072().method_10078(), this.closestObsidian.method_10072().method_10067()}) {
                    if (!this.canPlaceCrystal(pos, maxDist)) continue;
                    boolean tooClose = false;
                    for (class_2338 existing : this.multiPlaceTargets) {
                        if (!(existing.method_10262((class_2382)pos) < 6.25)) continue;
                        tooClose = true;
                        break;
                    }
                    if (tooClose) continue;
                    candidates.add((Object)pos);
                }
                Collections.shuffle((List)candidates);
                for (class_2338 pos : candidates) {
                    if (this.multiPlaceTargets.size() >= 3) break;
                    this.multiPlaceTargets.add((Object)pos);
                }
            }
        }
        if (!this.multiPlaceTargets.isEmpty() && this.placeTimer.hasTimeElapsed((long)this.breakDelay.get().doubleValue())) {
            if (!this.offHandCrystal.get()) {
                CrystalAura.mc.field_1724.method_31548().field_7545 = crystalSlot;
            }
            for (class_2338 pos : this.multiPlaceTargets) {
                this.tryPlaceCrystal(pos, motion);
            }
            this.multiPlaceTargets.clear();
            this.placeTimer.reset();
        }
    }

    private void breakCrystal(class_1297 crystal, EventMotion motion) {
        if (crystal == null) {
            return;
        }
        this.aimAt(crystal.method_19538().method_1031(0.0, 0.5, 0.0), motion);
        if (this.attackTimer.hasTimeElapsed((long)this.breakDelay.get().doubleValue())) {
            CrystalAura.mc.field_1724.method_6104(class_1268.field_5808);
            mc.method_1562().method_52787((class_2596)class_2824.method_34206((class_1297)crystal, (boolean)CrystalAura.mc.field_1724.method_5715()));
            this.attackTimer.reset();
        }
    }

    private class_2338 findBestCrystalPosition(class_1309 target, double maxDist) {
        class_2338 base = target.method_24515();
        class_2338[] positions = new class_2338[]{base.method_10095(), base.method_10072(), base.method_10078(), base.method_10067(), base.method_10095().method_10078(), base.method_10095().method_10067(), base.method_10072().method_10078(), base.method_10072().method_10067(), base.method_10084(), base.method_10084().method_10095(), base.method_10084().method_10072(), base.method_10084().method_10078(), base.method_10084().method_10067(), base.method_10084().method_10095().method_10078(), base.method_10084().method_10095().method_10067(), base.method_10084().method_10072().method_10078(), base.method_10084().method_10072().method_10067()};
        class_2338 bestPos = null;
        double bestDamage = 0.0;
        for (class_2338 airPos : positions) {
            class_2338 baseBlock = airPos.method_10074();
            if (baseBlock.equals((Object)CrystalAura.mc.field_1724.method_24515().method_10074()) || !this.canPlaceCrystal(baseBlock, maxDist)) continue;
            double damage = this.calculateCrystalDamage(baseBlock, (class_1297)target);
            double selfDamage = this.calculateCrystalDamage(baseBlock, (class_1297)CrystalAura.mc.field_1724);
            if (this.options.get("\u041d\u0435 \u0432\u0437\u0440\u044b\u0432\u0430\u0442\u044c \u0441\u0435\u0431\u044f") && selfDamage > 6.0 || !(damage > bestDamage)) continue;
            bestDamage = damage;
            bestPos = baseBlock;
        }
        return bestPos;
    }

    private boolean canPlaceCrystal(class_2338 baseBlock, double maxDist) {
        if (CrystalAura.mc.field_1687 == null || CrystalAura.mc.field_1724 == null) {
            return false;
        }
        if (CrystalAura.mc.field_1687.method_8320(baseBlock).method_26204() != class_2246.field_10540 && CrystalAura.mc.field_1687.method_8320(baseBlock).method_26204() != class_2246.field_9987) {
            return false;
        }
        class_2338 air1 = baseBlock.method_10084();
        class_2338 air2 = baseBlock.method_10086(2);
        if (!CrystalAura.mc.field_1687.method_8320(air1).method_26215() || !CrystalAura.mc.field_1687.method_8320(air2).method_26215()) {
            return false;
        }
        if (CrystalAura.mc.field_1724.method_19538().method_1022(class_243.method_24953((class_2382)baseBlock)) > maxDist) {
            return false;
        }
        class_238 placeBox = new class_238((double)air1.method_10263(), (double)air1.method_10264(), (double)air1.method_10260(), (double)(air1.method_10263() + 1), (double)(air1.method_10264() + 1), (double)(air1.method_10260() + 1));
        for (class_1297 e : CrystalAura.mc.field_1687.method_8335(null, placeBox)) {
            if (!(e instanceof class_1511)) continue;
            return false;
        }
        return true;
    }

    private void tryPlaceCrystal(class_2338 pos, EventMotion motion) {
        if (pos == null || CrystalAura.mc.field_1724 == null || CrystalAura.mc.field_1761 == null) {
            return;
        }
        class_3965 hitResult = new class_3965(class_243.method_24954((class_2382)pos).method_1031(0.5, 1.0, 0.5), class_2350.field_11036, pos, false);
        CrystalAura.mc.field_1761.method_2896(CrystalAura.mc.field_1724, this.offHandCrystal.get() ? class_1268.field_5810 : class_1268.field_5808, hitResult);
        CrystalAura.mc.field_1724.method_6104(this.offHandCrystal.get() ? class_1268.field_5810 : class_1268.field_5808);
        class_1511 newCrystal = null;
        for (class_1297 e : Manager.SYNC_MANAGER.getEntities()) {
            if (!(e instanceof class_1511) || !(e.method_5707(class_243.method_24953((class_2382)pos.method_10084())) < 3.2)) continue;
            newCrystal = (class_1511)e;
            break;
        }
        if (newCrystal != null) {
            this.breakCrystal((class_1297)newCrystal, motion);
        }
    }

    private class_1511 findNearestCrystal(double maxDist) {
        class_1511 closest = null;
        double minDist = Double.MAX_VALUE;
        class_243 eyePos = CrystalAura.mc.field_1724.method_33571();
        for (class_1297 entity : Manager.SYNC_MANAGER.getEntities()) {
            class_1511 crystal;
            double dist;
            if (!(entity instanceof class_1511) || !(crystal = (class_1511)entity).method_5805() || !((dist = CrystalAura.mc.field_1724.method_5858((class_1297)crystal)) <= maxDist * maxDist) || !(dist < minDist)) continue;
            closest = crystal;
            minDist = dist;
        }
        return closest;
    }

    private double calculateCrystalDamage(class_2338 pos, class_1297 target) {
        if (target == null || CrystalAura.mc.field_1687 == null) {
            return 0.0;
        }
        double distance = target.method_5707(class_243.method_24953((class_2382)pos));
        if (distance > 12.0) {
            return 0.0;
        }
        double exposure = 1.0 - distance / 12.0;
        double damage = exposure * 12.0;
        return Math.max((double)0.0, (double)damage);
    }

    private void aimAt(class_243 vec, EventMotion motion) {
        float[] rot = CrystalAura.rotations(vec);
        if (motion != null) {
            motion.setYaw(rot[0]);
            motion.setPitch(rot[1]);
        }
        this.rotate.set(rot[0], rot[1]);
    }

    private void restoreOriginalSlot() {
        if (this.originalSlot >= 0 && this.originalSlot <= 8) {
            CrystalAura.mc.field_1724.method_31548().field_7545 = this.originalSlot;
            this.originalSlot = -1;
        }
    }

    public void reset() {
        this.restoreOriginalSlot();
        this.closestObsidian = null;
        this.closestCrystal = null;
        this.obsidianVec = null;
        this.multiPlaceTargets.clear();
        this.attackTimer.reset();
        this.placeTimer.reset();
        this.regionBlocked = false;
        this.regionBlockPos = null;
    }

    public static float[] rotations(class_243 vec) {
        double dx = vec.field_1352 - CrystalAura.mc.field_1724.method_23317();
        double dy = vec.field_1351 - (CrystalAura.mc.field_1724.method_23318() + (double)CrystalAura.mc.field_1724.method_18381(CrystalAura.mc.field_1724.method_18376()));
        double dz = vec.field_1350 - CrystalAura.mc.field_1724.method_23321();
        double dist = Math.sqrt((double)(dx * dx + dz * dz));
        float yaw = (float)(Math.toDegrees((double)Math.atan2((double)dz, (double)dx)) - 90.0);
        float pitch = (float)(-Math.toDegrees((double)Math.atan2((double)dy, (double)dist)));
        return new float[]{yaw, pitch};
    }
}

