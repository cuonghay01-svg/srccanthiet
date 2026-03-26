/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Float
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Number
 *  java.lang.Object
 *  net.minecraft.class_1309
 *  net.minecraft.class_243
 *  net.minecraft.class_310
 *  net.minecraft.class_3532
 *  net.minecraft.class_746
 *  org.joml.Vector2f
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package ru.levin.mixin.player;

import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_746;
import org.joml.Vector2f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.Manager;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.combat.AttackAura;
import ru.levin.modules.combat.AutoExplosion;
import ru.levin.modules.combat.CrystalAura;
import ru.levin.modules.combat.rotation.RotationController;
import ru.levin.modules.render.SwingAnimations;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.SliderSetting;

@Mixin(value={class_1309.class})
public abstract class MixinLivingEntity
implements IMinecraft {
    @Inject(method={"getHandSwingDuration"}, at={@At(value="HEAD")}, cancellable=true)
    private void getArmSwingAnimationEnd(CallbackInfoReturnable<Integer> info) {
        SwingAnimations swingAnimations = Manager.FUNCTION_MANAGER.swingAnimations;
        if (swingAnimations.state && swingAnimations.slowAnimation.get()) {
            info.setReturnValue((Object)swingAnimations.slowAnimationSpeed.get().intValue());
        }
    }

    @Shadow
    public abstract float method_6106();

    @Shadow
    protected abstract double method_7490();

    @Inject(method={"jump"}, at={@At(value="HEAD")}, cancellable=true)
    private void onJump(CallbackInfo ci) {
        if (this != MixinLivingEntity.mc.field_1724) {
            return;
        }
        AttackAura attackAura = Manager.FUNCTION_MANAGER.attackAura;
        AutoExplosion autoExplosion = Manager.FUNCTION_MANAGER.autoExplosion;
        RotationController rotationController = Manager.ROTATION;
        CrystalAura crystalAura = Manager.FUNCTION_MANAGER.crystalAura;
        Float yaw = null;
        if (attackAura.state && attackAura.correction.get() || rotationController.isControlling()) {
            yaw = Float.valueOf((float)rotationController.getYaw());
        } else if (autoExplosion.check()) {
            yaw = Float.valueOf((float)autoExplosion.serverRot.x);
        } else if (crystalAura.check()) {
            yaw = Float.valueOf((float)crystalAura.rotate.x);
        }
        if (yaw == null) {
            return;
        }
        float jumpVelocity = this.method_6106();
        if (jumpVelocity <= 1.0E-5f) {
            ci.cancel();
            return;
        }
        class_243 currentVelocity = MixinLivingEntity.mc.field_1724.method_18798();
        MixinLivingEntity.mc.field_1724.method_18800(currentVelocity.field_1352, Math.max((double)jumpVelocity, (double)currentVelocity.field_1351), currentVelocity.field_1350);
        if (MixinLivingEntity.mc.field_1724.method_5624()) {
            float yawRad = yaw.floatValue() * 0.017453292f;
            double x = (double)(-class_3532.method_15374((float)yawRad)) * 0.2;
            double z = (double)class_3532.method_15362((float)yawRad) * 0.2;
            MixinLivingEntity.mc.field_1724.method_45319(new class_243(x, 0.0, z));
        }
        MixinLivingEntity.mc.field_1724.field_6007 = true;
        ci.cancel();
    }

    @Inject(method={"calcGlidingVelocity"}, at={@At(value="HEAD")}, cancellable=true)
    private void onCalcGlidingVelocity(class_243 oldVelocity, CallbackInfoReturnable<class_243> cir) {
        if (this != MixinLivingEntity.mc.field_1724) {
            return;
        }
        AttackAura attackAura = Manager.FUNCTION_MANAGER.attackAura;
        RotationController rotationController = Manager.ROTATION;
        if (attackAura.state && attackAura.correction.get() || rotationController.isControlling()) {
            float customYaw = rotationController.getYaw();
            float customPitch = rotationController.getPitch();
            class_243 rotationVec = class_243.method_1030((float)customPitch, (float)customYaw);
            float pitchRad = customPitch * 0.017453292f;
            double horizontalLength = Math.sqrt((double)(rotationVec.field_1352 * rotationVec.field_1352 + rotationVec.field_1350 * rotationVec.field_1350));
            double oldHorizontalLength = oldVelocity.method_37267();
            double gravity = this.method_7490();
            double cosSquared = class_3532.method_33723((double)Math.cos((double)pitchRad));
            class_243 newVelocity = oldVelocity.method_1031(0.0, gravity * (-1.0 + cosSquared * 0.75), 0.0);
            if (newVelocity.field_1351 < 0.0 && horizontalLength > 0.0) {
                double lift = newVelocity.field_1351 * -0.1 * cosSquared;
                newVelocity = newVelocity.method_1031(rotationVec.field_1352 * lift / horizontalLength, lift, rotationVec.field_1350 * lift / horizontalLength);
            }
            if (pitchRad < 0.0f && horizontalLength > 0.0) {
                double acceleration = oldHorizontalLength * (double)(-class_3532.method_15374((float)pitchRad)) * 0.04;
                newVelocity = newVelocity.method_1031(-rotationVec.field_1352 * acceleration / horizontalLength, acceleration * 3.2, -rotationVec.field_1350 * acceleration / horizontalLength);
            }
            if (horizontalLength > 0.0) {
                newVelocity = newVelocity.method_1031((rotationVec.field_1352 / horizontalLength * oldHorizontalLength - newVelocity.field_1352) * 0.1, 0.0, (rotationVec.field_1350 / horizontalLength * oldHorizontalLength - newVelocity.field_1350) * 0.1);
            }
            newVelocity = newVelocity.method_18805(0.99, 0.98, 0.99);
            cir.setReturnValue((Object)newVelocity);
            cir.cancel();
        }
    }
}

