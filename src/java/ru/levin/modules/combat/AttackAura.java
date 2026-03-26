/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Math
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Random
 *  java.util.function.Supplier
 *  net.minecraft.class_1268
 *  net.minecraft.class_1294
 *  net.minecraft.class_1297
 *  net.minecraft.class_1308
 *  net.minecraft.class_1309
 *  net.minecraft.class_1429
 *  net.minecraft.class_1531
 *  net.minecraft.class_1569
 *  net.minecraft.class_1646
 *  net.minecraft.class_1656
 *  net.minecraft.class_1657
 *  net.minecraft.class_1661
 *  net.minecraft.class_1702
 *  net.minecraft.class_1703
 *  net.minecraft.class_1713
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_238
 *  net.minecraft.class_241
 *  net.minecraft.class_243
 *  net.minecraft.class_2561
 *  net.minecraft.class_2596
 *  net.minecraft.class_2815
 *  net.minecraft.class_2848
 *  net.minecraft.class_2848$class_2849
 *  net.minecraft.class_2868
 *  net.minecraft.class_304
 *  net.minecraft.class_310
 *  net.minecraft.class_315
 *  net.minecraft.class_3532
 *  net.minecraft.class_4050
 *  net.minecraft.class_634
 *  net.minecraft.class_636
 *  net.minecraft.class_6880
 *  net.minecraft.class_744
 *  net.minecraft.class_746
 *  net.minecraft.class_9779
 */
package ru.levin.modules.combat;

import java.util.Arrays;
import java.util.Collection;
import java.util.Random;
import java.util.function.Supplier;
import net.minecraft.class_1268;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1429;
import net.minecraft.class_1531;
import net.minecraft.class_1569;
import net.minecraft.class_1646;
import net.minecraft.class_1656;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1702;
import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_238;
import net.minecraft.class_241;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_2815;
import net.minecraft.class_2848;
import net.minecraft.class_2868;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_3532;
import net.minecraft.class_4050;
import net.minecraft.class_634;
import net.minecraft.class_636;
import net.minecraft.class_6880;
import net.minecraft.class_744;
import net.minecraft.class_746;
import net.minecraft.class_9779;
import ru.levin.events.Event;
import ru.levin.events.impl.EventUpdate;
import ru.levin.events.impl.input.EventKeyBoard;
import ru.levin.events.impl.move.EventMotion;
import ru.levin.events.impl.player.EventSprint;
import ru.levin.manager.Manager;
import ru.levin.manager.friendManager.FriendManager;
import ru.levin.mixin.iface.ClientPlayerEntityAccessor;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.Type;
import ru.levin.modules.combat.AntiBot;
import ru.levin.modules.combat.AutoPotion;
import ru.levin.modules.combat.TargetStrafe;
import ru.levin.modules.combat.rotation.RotationController;
import ru.levin.modules.movement.ElytraTarget;
import ru.levin.modules.render.LittleSnickers;
import ru.levin.modules.render.littlePet.GhostWolfEntity;
import ru.levin.modules.setting.BindBooleanSetting;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.MultiSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;
import ru.levin.util.math.RayTraceUtil;
import ru.levin.util.move.MoveUtil;
import ru.levin.util.player.AuraUtil;
import ru.levin.util.player.InventoryUtil;

@FunctionAnnotation(name="AttackAura", keywords={"\u041f\u0438\u0437\u0434\u0438\u0442\u044c", "\u0425\u0443\u044f\u0447\u0438\u0442\u044c", "KillAura"}, desc="\u0415\u0431\u0430\u0448\u0438\u0442 \u0431\u043e\u0448\u043a\u0438 \u0432\u0441\u0435\u043c \u0432\u043e\u043a\u0440\u0443\u0433", type=Type.Combat)
public class AttackAura
extends Function {
    private final ModeSetting mode = new ModeSetting("\u041c\u043e\u0434", "ReallyWorld", "ReallyWorld", "HollyWorld", "FunTime", "SpookyTime", "Snap", "KoopinAc", "LonyGrief", "1.8.8");
    private final MultiSetting targets = new MultiSetting("\u0426\u0435\u043b\u0438", (Collection<String>)Arrays.asList((Object[])new String[]{"\u0418\u0433\u0440\u043e\u043a\u0438", "\u0413\u043e\u043b\u044b\u0435", "\u041c\u043e\u0431\u044b", "\u041c\u043e\u043d\u0441\u0442\u0440\u044b"}), new String[]{"\u0418\u0433\u0440\u043e\u043a\u0438", "\u0413\u043e\u043b\u044b\u0435", "\u0414\u0440\u0443\u0437\u044c\u044f", "\u041c\u043e\u0431\u044b", "\u041c\u043e\u043d\u0441\u0442\u0440\u044b", "\u0416\u0438\u0442\u0435\u043b\u0438"});
    private final ModeSetting sort = new ModeSetting("\u0421\u043e\u0440\u0442\u0438\u0440\u043e\u0432\u0430\u0442\u044c", "\u041f\u043e \u0437\u0434\u043e\u0440\u043e\u0432\u044c\u044e", "\u041f\u043e \u0437\u0434\u043e\u0440\u043e\u0432\u044c\u044e", "\u041f\u043e \u0434\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u0438", "\u041f\u043e \u0431\u0440\u043e\u043d\u0435");
    private final MultiSetting setting = new MultiSetting("\u041d\u0430\u0441\u0442\u0440\u043e\u0439\u043a\u0438", (Collection<String>)Arrays.asList((Object[])new String[]{"\u0422\u043e\u043b\u044c\u043a\u043e \u043a\u0440\u0438\u0442\u0430\u043c\u0438", "\u041b\u043e\u043c\u0430\u0442\u044c \u0449\u0438\u0442", "\u041e\u0442\u0436\u0438\u043c \u0449\u0438\u0442\u0430"}), new String[]{"\u0422\u043e\u043b\u044c\u043a\u043e \u043a\u0440\u0438\u0442\u0430\u043c\u0438", "\u041b\u043e\u043c\u0430\u0442\u044c \u0449\u0438\u0442", "\u041e\u0442\u0436\u0438\u043c \u0449\u0438\u0442\u0430"});
    private final SliderSetting distance = new SliderSetting("\u0420\u0430\u0434\u0438\u0443\u0441 \u0430\u0442\u0430\u043a\u0438", 3.0, 1.7999999523162842, 6.0, 0.10000000149011612);
    private final SliderSetting rotateDistance = new SliderSetting("\u0420\u0430\u0434\u0438\u0443\u0441 \u043e\u0431\u043d\u0430\u0440\u0443\u0436\u0435\u043d\u0438\u044f", 5.0, 0.0, 10.0, 0.10000000149011612);
    private final SliderSetting elytraDistance = new SliderSetting("\u0420\u0430\u0434\u0438\u0443\u0441 \u043d\u0430 \u044d\u043b\u0438\u0442\u0440\u0430\u0445", 40.0, 0.0, 80.0, 1.0);
    private final SliderSetting snapSpeed = new SliderSetting("\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c \u0441\u043d\u0430\u043f\u043e\u0432", 150.0, 50.0, 300.0, 50.0, (Supplier<Boolean>)((Supplier)() -> this.mode.is("Snap")));
    private final BindBooleanSetting onlySpaceCritical = new BindBooleanSetting("\u0422\u043e\u043b\u044c\u043a\u043e \u0441 \u043f\u0440\u043e\u0431\u0435\u043b\u043e\u043c", false, (Supplier<Boolean>)((Supplier)() -> this.setting.get("\u0422\u043e\u043b\u044c\u043a\u043e \u043a\u0440\u0438\u0442\u0430\u043c\u0438")));
    private final BooleanSetting noAttackIfEat = new BooleanSetting("\u041d\u0435 \u0431\u0438\u0442\u044c \u0435\u0441\u043b\u0438 \u0435\u0448\u044c", false);
    private final BooleanSetting raycast = new BooleanSetting("\u041f\u0440\u043e\u0432\u0435\u0440\u044f\u0442\u044c \u043d\u0430\u0432\u0435\u0434\u0435\u043d\u0438\u0435", false);
    public final BooleanSetting correction = new BooleanSetting("\u041a\u043e\u0440\u0440\u0435\u043a\u0446\u0438\u044f", true);
    public final ModeSetting correctionType = new ModeSetting((Supplier<Boolean>)((Supplier)() -> this.correction.get()), "\u0422\u0438\u043f \u043a\u043e\u0440\u0440\u0435\u043a\u0446\u0438\u0438", "Free", "Free", "Focus");
    private final ModeSetting sprintreset = new ModeSetting("\u0422\u0438\u043f \u0441\u043f\u0440\u0438\u043d\u0442\u0430", "Rage", "Rage", "Legit", "None");
    public class_1309 target = null;
    private long cpsLimit = 0L;
    private long lastHitMs = 0L;
    private int preSprintTicks = 0;
    private float randomYawOffset = 0.0f;
    private float randomPitchOffset = 0.0f;
    private int randomUpdateTicks = 0;
    private float bodyYaw;
    private float bodyPitch;
    private float prevBodyYaw;
    private float prevBodyPitch;
    private float headYaw;
    private float headPitch;
    private float prevHeadYaw;
    private float prevHeadPitch;
    private final int updateInterval = 2;
    private final float maxYawShake = 0.3f;
    private final float maxPitchShake = 0.25f;
    private final Random random = new Random();
    private long shakeStartTime = 0L;
    private boolean swingSideRight = false;
    private float jitterYaw = 0.0f;
    private float jitterYawTarget = 0.0f;
    private float jitterYawSpeed = 0.0f;
    private float microJitter = 0.0f;
    private float swayPhase = 0.0f;
    private float swaySpeed = 0.04f;
    private float swayAmplitude = 2.5f;
    private long lastSwitch = 0L;
    private long lastBreathChange = 0L;

    public AttackAura() {
        this.addSettings(this.mode, this.targets, this.sort, this.setting, this.distance, this.rotateDistance, this.elytraDistance, this.snapSpeed, this.correction, this.correctionType, this.sprintreset, this.onlySpaceCritical, this.noAttackIfEat, this.raycast);
    }

    @Override
    public void onEvent(Event event) {
        class_746 player = AttackAura.mc.field_1724;
        if (player == null || player.method_29504()) {
            this.target = null;
            this.preSprintTicks = 0;
            return;
        }
        if (event instanceof EventKeyBoard) {
            EventKeyBoard e = (EventKeyBoard)event;
            if (this.correction.get() && this.correctionType.is("Free")) {
                MoveUtil.fixMovement(e, Manager.FUNCTION_MANAGER.autoPotion.isActivePotion ? Manager.ROTATION.getPitch() : Manager.ROTATION.getYaw());
            }
        }
        if (event instanceof EventSprint) {
            EventSprint sprint = (EventSprint)event;
            if (this.sprintreset.is("Legit") && this.canAttack() && this.target != null && player.method_5624()) {
                sprint.setSprinting(false);
            }
        }
        if (event instanceof EventUpdate) {
            if (this.target == null || !this.isValidTarget(this.target)) {
                this.target = this.findTarget();
            }
            if (this.target == null) {
                Manager.ROTATION.set(player.method_36454(), player.method_36455());
                this.cpsLimit = System.currentTimeMillis();
                return;
            }
            this.handleAttackAndRotation(this.target);
        }
        if (event instanceof EventMotion) {
            EventMotion motion = (EventMotion)event;
            motion.setYaw(Manager.ROTATION.getYaw());
            motion.setPitch(Manager.ROTATION.getPitch());
        }
    }

    @Override
    protected void onEnable() {
        super.onEnable();
    }

    @Override
    protected void onDisable() {
        if (this.target != null && this.isValidTarget(this.target)) {
            String modeName = this.mode.get();
            if (modeName.equals((Object)"FunTime") || modeName.equals((Object)"HollyWorld") || modeName.equals((Object)"ReallyWorld")) {
                Manager.ROTATION.smoothReturn(350L);
            } else {
                Manager.ROTATION.set(AttackAura.mc.field_1724.method_36454(), AttackAura.mc.field_1724.method_36455());
            }
        }
        this.target = null;
        this.cpsLimit = System.currentTimeMillis();
        super.onDisable();
    }

    private boolean isValidTarget(class_1309 entity) {
        double detectRange;
        if (entity == null || entity.method_29504() || !entity.method_5805() || entity == AttackAura.mc.field_1724) {
            return false;
        }
        double dist = AuraUtil.getDistance(entity);
        double attackRange = this.distance.get().doubleValue();
        double d = detectRange = AttackAura.mc.field_1724.method_6128() ? this.elytraDistance.get().doubleValue() : this.rotateDistance.get().doubleValue();
        if (dist > attackRange && (detectRange <= 0.0 || dist > detectRange)) {
            return false;
        }
        if (Manager.FUNCTION_MANAGER.antiBot.check(entity)) {
            return false;
        }
        if (entity instanceof class_1657) {
            if (!this.targets.get("\u0418\u0433\u0440\u043e\u043a\u0438")) {
                return false;
            }
            if (!this.targets.get("\u0414\u0440\u0443\u0437\u044c\u044f") && Manager.FRIEND_MANAGER.isFriend(entity.method_5477().getString())) {
                return false;
            }
        } else {
            if (entity instanceof class_1646 && !this.targets.get("\u0416\u0438\u0442\u0435\u043b\u0438")) {
                return false;
            }
            if (entity instanceof class_1308 || entity instanceof class_1429 ? !this.targets.get("\u041c\u043e\u0431\u044b") : entity instanceof class_1569 && !this.targets.get("\u041c\u043e\u043d\u0441\u0442\u0440\u044b")) {
                return false;
            }
        }
        if (entity instanceof class_1531) {
            return false;
        }
        return !Manager.FUNCTION_MANAGER.littleSnickers.state || !(entity instanceof GhostWolfEntity);
    }

    /*
     * Exception decompiling
     */
    private class_1309 findTarget() {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.b.a.a.c.y$c
        // org.benf.cfr.reader.b.a.a.c.y.c(SwitchStringRewriter.java:253)
        // org.benf.cfr.reader.b.a.a.c.y.a(SwitchStringRewriter.java:30)
        // org.benf.cfr.reader.b.a.a.c.y$b.a(SwitchStringRewriter.java:217)
        // org.benf.cfr.reader.b.a.a.c.b.m.a(ResetAfterTest.java:24)
        // org.benf.cfr.reader.b.a.a.c.b.e.a(KleeneN.java:24)
        // org.benf.cfr.reader.b.a.a.c.b.k.a(MatchSequence.java:26)
        // org.benf.cfr.reader.b.a.a.c.b.m.a(ResetAfterTest.java:23)
        // org.benf.cfr.reader.b.a.a.c.y.a(SwitchStringRewriter.java:102)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:722)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1154)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:652)
        // java.lang.Thread.run(Thread.java:1563)
        throw new IllegalStateException("Decompilation failed");
    }

    private void handleAttackAndRotation(class_1309 t) {
        boolean noPotion;
        float currYaw = Manager.ROTATION.getYaw();
        float currPitch = Manager.ROTATION.getPitch();
        boolean canAttackNow = this.shouldAttack(t);
        boolean passRay = !this.raycast.get() || RayTraceUtil.getMouseOver((class_1297)t, currYaw, currPitch, this.distance.get().floatValue()) == t;
        boolean bl = noPotion = !Manager.FUNCTION_MANAGER.autoPotion.isActivePotion;
        if (this.handleElytraRotation(t)) {
            if (canAttackNow && passRay && noPotion) {
                this.attackTarget((class_1657)AttackAura.mc.field_1724);
            }
            return;
        }
        if (this.mode.is("KoopinAc") || this.mode.is("1.8.8")) {
            this.koopinVector(t, true);
            if (canAttackNow && passRay && noPotion) {
                this.attackTarget((class_1657)AttackAura.mc.field_1724);
            }
            return;
        }
        if (this.mode.is("SpookyTime")) {
            if (AttackAura.mc.field_1724 == null) {
                return;
            }
            if (this.target == null) {
                this.randomYawOffset = 0.0f;
                this.randomPitchOffset = 0.0f;
                float centerYaw = AttackAura.mc.field_1724.method_36454();
                float centerPitch = AttackAura.mc.field_1724.method_36455();
                this.prevBodyYaw = this.bodyYaw;
                this.prevBodyPitch = this.bodyPitch;
                float yawDiff = class_3532.method_15393((float)(centerYaw - this.bodyYaw));
                float pitchDiff = centerPitch - this.bodyPitch;
                float yawStep = class_3532.method_15363((float)yawDiff, (float)-45.0f, (float)45.0f);
                float pitchStep = class_3532.method_15363((float)pitchDiff, (float)-45.0f, (float)45.0f);
                this.bodyYaw += yawStep;
                this.bodyPitch = class_3532.method_15363((float)(this.bodyPitch + pitchStep), (float)-90.0f, (float)90.0f);
                this.prevHeadYaw = this.headYaw;
                this.prevHeadPitch = this.headPitch;
                yawDiff = class_3532.method_15393((float)(centerYaw - this.headYaw));
                pitchDiff = centerPitch - this.headPitch;
                yawStep = class_3532.method_15363((float)yawDiff, (float)-50.0f, (float)50.0f);
                pitchStep = class_3532.method_15363((float)pitchDiff, (float)-50.0f, (float)50.0f);
                this.headYaw += yawStep;
                this.headPitch = class_3532.method_15363((float)(this.headPitch + pitchStep), (float)-90.0f, (float)90.0f);
                return;
            }
            ++this.randomUpdateTicks;
            if (this.randomUpdateTicks >= 2) {
                this.randomUpdateTicks = 0;
                this.randomYawOffset = (this.random.nextFloat() * 2.0f - 1.0f) * 0.3f;
                this.randomPitchOffset = (this.random.nextFloat() * 2.0f - 1.0f) * 0.25f;
            }
            double x = this.target.method_5829().method_1005().field_1352;
            double y = this.target.method_23318();
            double z = this.target.method_5829().method_1005().field_1350;
            int randPoint = this.random.nextInt(4);
            switch (randPoint) {
                case 0: {
                    y += (double)this.target.method_17682() * 0.9;
                    break;
                }
                case 1: {
                    y += (double)this.target.method_17682() * 0.75;
                    break;
                }
                case 2: {
                    y += (double)this.target.method_17682() * 0.5;
                    break;
                }
                case 3: {
                    y += (double)this.target.method_17682() * 0.25;
                }
            }
            class_243 targetPos = new class_243(x += this.random.nextDouble() * 0.4 - 0.2, y, z += this.random.nextDouble() * 0.4 - 0.2);
            class_243 eyePos = AttackAura.mc.field_1724.method_33571();
            double deltaX = targetPos.field_1352 - eyePos.field_1352;
            double deltaY = targetPos.field_1351 - eyePos.field_1351;
            double deltaZ = targetPos.field_1350 - eyePos.field_1350;
            double hDistance = Math.sqrt((double)(deltaX * deltaX + deltaZ * deltaZ));
            double yaw = Math.atan2((double)deltaZ, (double)deltaX) * 180.0 / 3.141592653589793 - 90.0;
            double pitch = -(Math.atan2((double)deltaY, (double)hDistance) * 180.0 / 3.141592653589793);
            class_241 rot = new class_241((float)pitch, (float)yaw);
            this.prevBodyYaw = this.bodyYaw;
            this.prevBodyPitch = this.bodyPitch;
            float yawDiff = class_3532.method_15393((float)(rot.field_1342 - this.bodyYaw));
            float pitchDiff = rot.field_1343 - this.bodyPitch;
            this.bodyYaw += class_3532.method_15363((float)yawDiff, (float)-45.0f, (float)45.0f);
            this.bodyPitch = class_3532.method_15363((float)(this.bodyPitch + pitchDiff), (float)-45.0f, (float)45.0f);
            this.prevHeadYaw = this.headYaw;
            this.prevHeadPitch = this.headPitch;
            float yawDiff2 = class_3532.method_15393((float)(rot.field_1342 - this.headYaw));
            float pitchDiff2 = rot.field_1343 - this.headPitch;
            this.headYaw += class_3532.method_15363((float)yawDiff2, (float)-50.0f, (float)50.0f);
            this.headPitch = class_3532.method_15363((float)pitchDiff2, (float)-50.0f, (float)50.0f);
            class_241 headRotation = new class_241(rot.field_1343 + this.randomPitchOffset, rot.field_1342 + this.randomYawOffset);
            Manager.ROTATION.setSmooth(headRotation.field_1342, headRotation.field_1343, 0.8f, 60.0f, 90.0f, true);
            if (canAttackNow && passRay && noPotion) {
                this.attackTarget((class_1657)AttackAura.mc.field_1724);
            }
            return;
        }
        if (this.mode.is("LonyGrief")) {
            class_243 tp = this.predictPos(t);
            double yawToTarget = Math.toDegrees((double)Math.atan2((double)(tp.field_1350 - AttackAura.mc.field_1724.method_23321()), (double)(tp.field_1352 - AttackAura.mc.field_1724.method_23317()))) - 90.0;
            double yawDiff = Math.abs((float)class_3532.method_15393((float)((float)yawToTarget - currYaw)));
            if (yawDiff <= 180.0 && canAttackNow && passRay && noPotion) {
                this.attackTarget((class_1657)AttackAura.mc.field_1724);
            }
            Manager.ROTATION.set(AttackAura.mc.field_1724.method_36454(), AttackAura.mc.field_1724.method_36455());
            return;
        }
        if (this.mode.is("FunTime")) {
            if (canAttackNow && this.canAttack() && noPotion) {
                if (passRay) {
                    this.attackTarget((class_1657)AttackAura.mc.field_1724);
                }
                this.lastHitMs = System.currentTimeMillis();
            }
            if (System.currentTimeMillis() - this.lastHitMs < 450L) {
                this.funtime(t);
            } else {
                long currentTime = System.currentTimeMillis();
                if (this.shakeStartTime == 0L) {
                    this.shakeStartTime = currentTime;
                }
                float elapsedSec = (float)(currentTime - this.shakeStartTime) / 1000.0f;
                double angle = 15.079644737231007 * (double)elapsedSec;
                float yawOffset = (float)Math.sin((double)angle) * 24.0f;
                double angle2 = 0.5026548133391561 * (double)elapsedSec;
                double[] options = new double[]{5.0, 5.5, 5.8, 6.0};
                double randAmplitude = options[(int)(Math.random() * (double)options.length)];
                float yawOffset2 = (float)((double)((float)Math.sin((double)angle2)) * randAmplitude);
                float finalYaw = AttackAura.mc.field_1724.method_36454() + yawOffset + yawOffset2;
                float finalPitch = 0.0f + yawOffset2;
                Manager.ROTATION.setSmooth(finalYaw, finalPitch, 1.0f, 20.0f, 10.0f, true);
            }
            return;
        }
        if (this.mode.is("HollyWorld")) {
            if (canAttackNow && this.canAttack() && passRay && noPotion) {
                this.hollyworld(t, true);
                this.attackTarget((class_1657)AttackAura.mc.field_1724);
            } else {
                this.hollyworld(t, false);
            }
            return;
        }
        if (this.mode.is("Snap")) {
            if (canAttackNow && this.canAttack() && passRay && noPotion) {
                this.attackTarget((class_1657)AttackAura.mc.field_1724);
                this.lastHitMs = System.currentTimeMillis();
            }
            if (System.currentTimeMillis() - this.lastHitMs < (long)this.snapSpeed.get().floatValue()) {
                this.setRotation(t, true);
            } else {
                Manager.ROTATION.set(AttackAura.mc.field_1724.method_36454(), AttackAura.mc.field_1724.method_36455());
            }
            return;
        }
        if (canAttackNow && passRay && noPotion) {
            this.attackTarget((class_1657)AttackAura.mc.field_1724);
        }
        this.setRotation(t, true);
    }

    private void setRotation(class_1309 entity, boolean applyGcd) {
        class_243 tp = this.predictPos(entity);
        double dx = tp.field_1352 - AttackAura.mc.field_1724.method_23317();
        double dy = tp.field_1351 + (double)entity.method_18381(entity.method_18376()) / 2.0 - (AttackAura.mc.field_1724.method_23318() + (double)AttackAura.mc.field_1724.method_18381(AttackAura.mc.field_1724.method_18376()));
        double dz = tp.field_1350 - AttackAura.mc.field_1724.method_23321();
        float yaw = (float)Math.toDegrees((double)Math.atan2((double)dz, (double)dx)) - 90.0f;
        float pitch = (float)(-Math.toDegrees((double)Math.atan2((double)dy, (double)Math.hypot((double)dx, (double)dz))));
        Manager.ROTATION.setSmooth(yaw, pitch, 1.2f, 180.0f, 15.0f, applyGcd);
    }

    private void koopinVector(class_1309 entity, boolean attackContext) {
        class_243 head = entity.method_33571().method_1031(0.0, (double)entity.method_17682(), 0.0);
        class_243 chest = entity.method_33571().method_1031(0.0, (double)(entity.method_5751() / 2.0f), 0.0);
        class_243 legs = entity.method_33571().method_1031(0.0, 0.05, 0.0);
        class_243[] points = new class_243[]{head, chest, legs};
        float bestPitchDelta = Float.MAX_VALUE;
        class_243 best = chest;
        float currPitch = Manager.ROTATION.getPitch();
        float currYaw = Manager.ROTATION.getYaw();
        for (class_243 p : points) {
            class_243 eye = AttackAura.mc.field_1724.method_33571();
            double dx = p.field_1352 - eye.field_1352;
            double dy = p.field_1351 - eye.field_1351;
            double dz = p.field_1350 - eye.field_1350;
            float yaw = (float)Math.toDegrees((double)Math.atan2((double)dz, (double)dx)) - 90.0f;
            float pitch = (float)(-Math.toDegrees((double)Math.atan2((double)dy, (double)Math.sqrt((double)(dx * dx + dz * dz)))));
            float pitchDelta = Math.abs((float)(pitch - currPitch));
            if (!(pitchDelta < bestPitchDelta)) continue;
            bestPitchDelta = pitchDelta;
            best = p;
        }
        class_243 eye = AttackAura.mc.field_1724.method_33571();
        double dx = best.field_1352 - eye.field_1352;
        double dy = best.field_1351 - eye.field_1351;
        double dz = best.field_1350 - eye.field_1350;
        double dst = Math.sqrt((double)(dx * dx + dz * dz));
        float yawTo = (float)Math.toDegrees((double)Math.atan2((double)dz, (double)dx)) - 90.0f;
        float pitchTo = (float)(-Math.toDegrees((double)Math.atan2((double)dy, (double)dst)));
        float yawDelta = class_3532.method_15393((float)(yawTo - currYaw));
        float pitchDelta = pitchTo - currPitch;
        float addYaw = Math.min((float)Math.max((float)Math.abs((float)yawDelta), (float)1.0f), (float)80.0f);
        if (Math.abs((float)addYaw) <= 3.0f) {
            addYaw = 3.1f;
        }
        float addPitch = Math.max((float)(attackContext ? Math.abs((float)pitchDelta) : 1.0f), (float)2.0f);
        float ny = currYaw + (yawDelta > 0.0f ? addYaw : -addYaw);
        float np = class_3532.method_15363((float)(currPitch + (pitchDelta > 0.0f ? addPitch : -addPitch)), (float)-90.0f, (float)90.0f);
        Manager.ROTATION.set(ny, np);
    }

    private void funtime(class_1309 entity) {
        class_243 eye = AttackAura.mc.field_1724.method_33571();
        class_243 base = entity.method_19538();
        float[] points = new float[]{0.82f, 0.67f, 0.43f, 0.27f};
        float mul = points[(int)(System.currentTimeMillis() / 180L % (long)points.length)];
        class_243 targetPos = new class_243(base.field_1352, base.field_1351 + (double)(entity.method_17682() * mul), base.field_1350);
        double halfWidth = (double)entity.method_17681() / 2.0;
        double sideOffset = this.swingSideRight ? halfWidth * 1.2000000476837158 : -halfWidth * 1.0;
        double yawToEntity = Math.atan2((double)(entity.method_23321() - AttackAura.mc.field_1724.method_23321()), (double)(entity.method_23317() - AttackAura.mc.field_1724.method_23317()));
        double offsetX = Math.cos((double)(yawToEntity + 1.5707963267948966)) * sideOffset;
        double offsetZ = Math.sin((double)(yawToEntity + 1.5707963267948966)) * sideOffset;
        targetPos = targetPos.method_1031(offsetX, 0.0, offsetZ);
        double dx = targetPos.field_1352 - eye.field_1352;
        double dy = targetPos.field_1351 - eye.field_1351;
        double dz = targetPos.field_1350 - eye.field_1350;
        double dist = Math.sqrt((double)(dx * dx + dz * dz));
        float baseYaw = (float)Math.toDegrees((double)Math.atan2((double)dz, (double)dx)) - 90.0f;
        float basePitch = (float)(-Math.toDegrees((double)Math.atan2((double)dy, (double)dist)));
        long now = System.currentTimeMillis();
        if (now - this.lastSwitch > (long)(200 + this.random.nextInt(250))) {
            this.lastSwitch = now;
            this.swingSideRight = !this.swingSideRight;
            float distanceFactor = (float)class_3532.method_15350((double)(dist / 6.0), (double)0.4000000059604645, (double)1.0);
            float maxDeviation = 4.0f * distanceFactor;
            this.jitterYawTarget = (this.swingSideRight ? maxDeviation : -maxDeviation) + (float)(this.random.nextGaussian() * 0.6000000238418579);
        }
        float diff = this.jitterYawTarget - this.jitterYaw;
        this.jitterYawSpeed += diff * 0.05f;
        this.jitterYawSpeed *= 0.88f;
        this.jitterYaw += this.jitterYawSpeed;
        this.jitterYaw *= 0.985f;
        if (now - this.lastBreathChange > (long)(2000 + this.random.nextInt(1500))) {
            this.lastBreathChange = now;
            this.swaySpeed = 0.035f + this.random.nextFloat() * 0.02f;
            this.swayAmplitude = 2.0f + this.random.nextFloat() * 1.2f;
        }
        this.swayPhase += this.swaySpeed;
        float sway = (float)Math.sin((double)this.swayPhase) * this.swayAmplitude;
        float totalYawOffset = (float)class_3532.method_15350((double)(this.jitterYaw + sway), (double)(-halfWidth * 8.5), (double)(halfWidth * 8.5));
        this.microJitter += (this.random.nextFloat() - 0.5f) * 0.25f;
        this.microJitter *= 0.85f;
        float finalYaw = baseYaw + totalYawOffset + this.microJitter;
        float finalPitch = basePitch + (float)Math.sin((double)(this.swayPhase * 0.8f)) * 0.5f;
        Manager.ROTATION.setSmooth(finalYaw, finalPitch, 1.1f, 180.0f, 15.0f, true);
    }

    private void hollyworld(class_1309 entity, boolean force) {
        class_243 eye = AttackAura.mc.field_1724.method_33571();
        class_243 base = entity.method_19538();
        float[] points = new float[]{0.85f, 0.65f, 0.35f, 0.25f};
        float mul = points[(int)(System.nanoTime() % (long)points.length)];
        class_243 aim = new class_243(base.field_1352, base.field_1351 + (double)(entity.method_17682() * mul), base.field_1350);
        double dx = aim.field_1352 - eye.field_1352;
        double dy = aim.field_1351 - eye.field_1351;
        double dz = aim.field_1350 - eye.field_1350;
        double hd = Math.sqrt((double)(dx * dx + dz * dz));
        float yaw = (float)Math.toDegrees((double)Math.atan2((double)dz, (double)dx)) - 90.0f;
        float pitch = (float)(-Math.toDegrees((double)Math.atan2((double)dy, (double)hd)));
        if (force) {
            Manager.ROTATION.set(yaw, class_3532.method_15363((float)pitch, (float)-89.9f, (float)89.9f));
        } else {
            Manager.ROTATION.setSmooth(yaw, pitch, 0.25f, 45.0f, 12.0f, true);
        }
    }

    private boolean handleElytraRotation(class_1309 t) {
        ElytraTarget ely = Manager.FUNCTION_MANAGER.elytraTarget;
        if (ely.state && AttackAura.mc.field_1724.method_6128()) {
            if (ely.mode.is("\u041f\u0440\u043e\u0434\u0432\u0438\u043d\u0443\u0442\u044b\u0439")) {
                ely.overtakingElytra(t, false);
            } else {
                ely.targetDefault(t, false);
            }
            return true;
        }
        return false;
    }

    public void attackTarget(class_1657 player) {
        boolean canStartSprint;
        boolean sprintStop = false;
        boolean bl = canStartSprint = AttackAura.mc.field_1724.field_3913.field_3905 > 0.0f && !AttackAura.mc.field_1724.method_6059(class_1294.field_5919) && !AttackAura.mc.field_1724.method_6128() && !AttackAura.mc.field_1724.method_6115() && !AttackAura.mc.field_1724.field_5976 && AttackAura.mc.field_1724.method_7344().method_7586() > 6 && !AttackAura.mc.field_1724.method_5715();
        if (this.setting.get("\u041e\u0442\u0436\u0438\u043c \u0449\u0438\u0442\u0430") && AttackAura.mc.field_1724.method_6039()) {
            AttackAura.mc.field_1761.method_2897((class_1657)AttackAura.mc.field_1724);
        }
        if (this.sprintreset.is("Legit") && (AttackAura.mc.field_1724.method_5624() || this.canAttack()) && AttackAura.mc.field_1724.method_5624()) {
            return;
        }
        if (this.sprintreset.is("Rage") && ((ClientPlayerEntityAccessor)AttackAura.mc.field_1724).getLastSprinting()) {
            AttackAura.mc.field_1724.field_3944.method_52787((class_2596)new class_2848((class_1297)AttackAura.mc.field_1724, class_2848.class_2849.field_12985));
            AttackAura.mc.field_1724.method_5728(false);
            sprintStop = true;
        }
        this.cpsLimit = System.currentTimeMillis() + 500L;
        AttackAura.mc.field_1761.method_2918(player, (class_1297)this.target);
        AttackAura.mc.field_1724.method_6104(class_1268.field_5808);
        ElytraTarget elytraTarget = Manager.FUNCTION_MANAGER.elytraTarget;
        if (elytraTarget.mode.is("\u041f\u0440\u043e\u0434\u0432\u0438\u043d\u0443\u0442\u044b\u0439")) {
            elytraTarget.trueFireWork = true;
            if (elytraTarget.prefer.get()) {
                elytraTarget.nextPhase(this.target);
            }
        }
        if (this.setting.get("\u041b\u043e\u043c\u0430\u0442\u044c \u0449\u0438\u0442")) {
            this.shieldBreaker(false);
        }
        if (this.sprintreset.is("Rage") && sprintStop && canStartSprint && ((ClientPlayerEntityAccessor)AttackAura.mc.field_1724).getLastSprinting()) {
            AttackAura.mc.field_1724.field_3944.method_52787((class_2596)new class_2848((class_1297)AttackAura.mc.field_1724, class_2848.class_2849.field_12981));
            AttackAura.mc.field_1724.method_5728(true);
        }
    }

    private boolean shouldAttack(class_1309 e) {
        if (e == null || this.cpsLimit > System.currentTimeMillis()) {
            return false;
        }
        if (AuraUtil.getDistance(e) > this.distance.get().doubleValue()) {
            return false;
        }
        return this.canAttack();
    }

    private boolean canAttack() {
        boolean needSpace;
        if (this.noAttackIfEat.get() && AttackAura.mc.field_1724.method_6115() && !AttackAura.mc.field_1724.method_6030().method_31574(class_1802.field_8255)) {
            return false;
        }
        if (System.currentTimeMillis() < this.cpsLimit || !AttackAura.mc.field_1724.method_6047().method_31574(class_1802.field_49814) && AttackAura.mc.field_1724.method_7261(mc.method_61966().method_60637(true)) < 0.9f) {
            return false;
        }
        boolean restrict = AttackAura.mc.field_1724.method_6059(class_1294.field_5919) || AttackAura.mc.field_1724.method_6059(class_1294.field_5902) || AttackAura.mc.field_1724.method_6059(class_1294.field_5906) || AttackAura.mc.field_1724.method_5771() || AttackAura.mc.field_1724.field_27857 || AttackAura.mc.field_1724.method_6101() || AttackAura.mc.field_1724.method_5765() || AttackAura.mc.field_1724.method_31549().field_7479 || AttackAura.mc.field_1724.method_52535() && !AttackAura.mc.field_1690.field_1903.method_1434() || MoveUtil.isInWeb();
        boolean bl = needSpace = this.onlySpaceCritical.get() && AttackAura.mc.field_1724.method_24828() && !AttackAura.mc.field_1690.field_1903.method_1434();
        if (this.setting.get("\u0422\u043e\u043b\u044c\u043a\u043e \u043a\u0440\u0438\u0442\u0430\u043c\u0438") && !restrict) {
            return needSpace || !AttackAura.mc.field_1724.method_24828() && AttackAura.mc.field_1724.field_6017 > 0.0f;
        }
        return true;
    }

    private boolean shieldBreaker(boolean instant) {
        int axeSlot = InventoryUtil.getAxe().slot();
        if (axeSlot == -1) {
            return false;
        }
        if (!(this.target instanceof class_1657)) {
            return false;
        }
        if (!((class_1657)this.target).method_6115() && !instant) {
            return false;
        }
        if (((class_1657)this.target).method_6079().method_7909() != class_1802.field_8255 && ((class_1657)this.target).method_6047().method_7909() != class_1802.field_8255) {
            return false;
        }
        if (axeSlot >= 9) {
            AttackAura.mc.field_1761.method_2906(AttackAura.mc.field_1724.field_7512.field_7763, axeSlot, AttackAura.mc.field_1724.method_31548().field_7545, class_1713.field_7791, (class_1657)AttackAura.mc.field_1724);
            mc.method_1562().method_52787((class_2596)new class_2815(AttackAura.mc.field_1724.field_7512.field_7763));
            AttackAura.mc.field_1761.method_2918((class_1657)AttackAura.mc.field_1724, (class_1297)this.target);
            AttackAura.mc.field_1724.method_6104(class_1268.field_5808);
            AttackAura.mc.field_1761.method_2906(AttackAura.mc.field_1724.field_7512.field_7763, axeSlot, AttackAura.mc.field_1724.method_31548().field_7545, class_1713.field_7791, (class_1657)AttackAura.mc.field_1724);
            mc.method_1562().method_52787((class_2596)new class_2815(AttackAura.mc.field_1724.field_7512.field_7763));
        } else {
            mc.method_1562().method_52787((class_2596)new class_2868(axeSlot));
            AttackAura.mc.field_1761.method_2918((class_1657)AttackAura.mc.field_1724, (class_1297)this.target);
            AttackAura.mc.field_1724.method_6104(class_1268.field_5808);
            mc.method_1562().method_52787((class_2596)new class_2868(AttackAura.mc.field_1724.method_31548().field_7545));
        }
        return true;
    }

    private class_243 predictPos(class_1309 e) {
        float pr;
        class_243 p = e.method_19538();
        TargetStrafe ts = Manager.FUNCTION_MANAGER.targetStrafe;
        if (ts.state && ts.predictCheck.get() && (pr = ts.predict.get().floatValue()) > 0.0f) {
            class_243 v = e.method_18798();
            p = p.method_1031(v.field_1352 * (double)pr, v.field_1351 * (double)pr, v.field_1350 * (double)pr);
        }
        return p;
    }
}

