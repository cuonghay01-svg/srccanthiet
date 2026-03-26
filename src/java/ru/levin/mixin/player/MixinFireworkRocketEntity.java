/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Math
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Iterator
 *  java.util.List
 *  net.minecraft.class_1297
 *  net.minecraft.class_1309
 *  net.minecraft.class_1657
 *  net.minecraft.class_1671
 *  net.minecraft.class_243
 *  net.minecraft.class_310
 *  net.minecraft.class_742
 *  net.minecraft.class_746
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Redirect
 */
package ru.levin.mixin.player;

import java.util.Iterator;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1671;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_742;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.Manager;
import ru.levin.manager.SyncManager;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.combat.AttackAura;
import ru.levin.modules.combat.rotation.RotationController;
import ru.levin.modules.movement.SuperFirework;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.SliderSetting;

@Mixin(value={class_1671.class})
public abstract class MixinFireworkRocketEntity
implements IMinecraft {
    @Redirect(method={"tick"}, at=@At(value="INVOKE", target="Lnet/minecraft/entity/LivingEntity;setVelocity(Lnet/minecraft/util/math/Vec3d;)V"))
    private void tick(class_1309 shooter, class_243 originalVelocity) {
        if (shooter.method_6128() && shooter == MixinFireworkRocketEntity.mc.field_1724) {
            SuperFirework superFirework = Manager.FUNCTION_MANAGER.superFirework;
            AttackAura attackAura = Manager.FUNCTION_MANAGER.attackAura;
            RotationController rotationController = Manager.ROTATION;
            class_243 rotationVector = attackAura.state && attackAura.target != null && attackAura.correction.get() || rotationController.isControlling() ? class_243.method_1030((float)Manager.ROTATION.getPitch(), (float)Manager.ROTATION.getYaw()) : shooter.method_5663();
            double speedXZ = 1.5;
            double speedY = 1.5;
            if (superFirework.state) {
                float yaw = attackAura.state && attackAura.target != null || rotationController.isControlling() ? Manager.ROTATION.getYaw() % 360.0f : MixinFireworkRocketEntity.mc.field_1724.method_36454() % 360.0f;
                boolean isDiagonal = false;
                boolean nearPlayer = false;
                if (yaw < 0.0f) {
                    yaw += 360.0f;
                }
                if (superFirework.mode.is("ReallyWorld")) {
                    Iterator diagonals = new Iterator[]{45.0f, 135.0f, 225.0f, 315.0f};
                    float closestDiff = 180.0f;
                    for (float d : diagonals) {
                        float diff = Math.abs((float)(yaw - d));
                        if (!((diff = Math.min((float)diff, (float)(360.0f - diff))) < closestDiff)) continue;
                        closestDiff = diff;
                    }
                    if (closestDiff <= superFirework.diag1) {
                        speedXZ = superFirework.speedD_1;
                    } else if (closestDiff <= superFirework.diag2) {
                        speedXZ = superFirework.speedD_2;
                    } else if (closestDiff <= superFirework.diag3) {
                        speedXZ = superFirework.speedD_3;
                    } else if (closestDiff <= superFirework.diag4) {
                        speedXZ = superFirework.speedD_4;
                    } else if (closestDiff <= superFirework.diag5) {
                        speedXZ = superFirework.speedD_5;
                    } else if (closestDiff <= superFirework.diag6) {
                        speedXZ = superFirework.speedD_6;
                    } else if (closestDiff <= superFirework.diag7) {
                        speedXZ = superFirework.speedD_7;
                    } else if (closestDiff <= superFirework.diag8) {
                        speedXZ = superFirework.speedD_8;
                    } else if (closestDiff <= superFirework.diag9) {
                        speedXZ = superFirework.speedD_9;
                    } else {
                        speedXZ = superFirework.speedXZ;
                        speedY = superFirework.speedY;
                    }
                }
                if (superFirework.mode.is("BravoHvH")) {
                    for (float d : new float[]{45.0f, 135.0f, 225.0f, 315.0f}) {
                        float diff = Math.abs((float)(yaw - d));
                        if (!((diff = Math.min((float)diff, (float)(360.0f - diff))) <= 16.0f)) continue;
                        isDiagonal = true;
                        break;
                    }
                    if (superFirework.nearBoost.get()) {
                        for (class_1657 p : Manager.SYNC_MANAGER.getPlayers()) {
                            if (p == MixinFireworkRocketEntity.mc.field_1724 || !(p.method_5739((class_1297)MixinFireworkRocketEntity.mc.field_1724) <= 4.0f)) continue;
                            nearPlayer = true;
                            break;
                        }
                    }
                    if (isDiagonal) {
                        speedXZ = 1.963;
                    } else if (superFirework.nearBoost.get() && nearPlayer) {
                        speedXZ = 1.82;
                        speedY = 1.67;
                    } else {
                        speedXZ = 1.675;
                        speedY = 1.66;
                    }
                }
                if (superFirework.mode.is("PulseHVH")) {
                    for (Iterator d : new float[]{45.0f, 135.0f, 225.0f, 315.0f}) {
                        float diff = Math.abs((float)(yaw - d));
                        if (!((diff = Math.min((float)diff, (float)(360.0f - diff))) <= 16.0f)) continue;
                        isDiagonal = true;
                        break;
                    }
                    if (superFirework.nearBoost.get()) {
                        for (class_1657 p : Manager.SYNC_MANAGER.getPlayers()) {
                            if (p == MixinFireworkRocketEntity.mc.field_1724 || !(p.method_5739((class_1297)MixinFireworkRocketEntity.mc.field_1724) <= 5.0f)) continue;
                            nearPlayer = true;
                            break;
                        }
                    }
                    if (isDiagonal) {
                        speedXZ = 1.963;
                    } else if (superFirework.nearBoost.get() && nearPlayer) {
                        speedXZ = 1.82;
                        speedY = 1.67;
                    } else {
                        speedXZ = 1.675;
                        speedY = 1.66;
                    }
                }
                if (superFirework.mode.is("Custom")) {
                    for (Iterator d : new float[]{45.0f, 135.0f, 225.0f, 315.0f}) {
                        float diff = Math.abs((float)(yaw - d));
                        if (!((diff = Math.min((float)diff, (float)(360.0f - diff))) <= 16.0f)) continue;
                        isDiagonal = true;
                        break;
                    }
                    if (superFirework.nearBoost.get()) {
                        for (class_1657 p : Manager.SYNC_MANAGER.getPlayers()) {
                            if (p == MixinFireworkRocketEntity.mc.field_1724 || !(p.method_5739((class_1297)MixinFireworkRocketEntity.mc.field_1724) <= 5.0f)) continue;
                            nearPlayer = true;
                            break;
                        }
                    }
                    if (isDiagonal) {
                        speedXZ = superFirework.speed.get().floatValue();
                    } else if (superFirework.nearBoost.get() && nearPlayer) {
                        speedXZ = superFirework.speed.get().floatValue() - 0.1f;
                        speedY = 1.67;
                    } else {
                        speedXZ = 1.675;
                        speedY = 1.66;
                    }
                }
            }
            class_243 vec3d = shooter.method_18798();
            shooter.method_18799(vec3d.method_1031(rotationVector.field_1352 * 0.1 + (rotationVector.field_1352 * speedXZ - vec3d.field_1352) * 0.5, rotationVector.field_1351 * 0.1 + (rotationVector.field_1351 * speedY - vec3d.field_1351) * 0.5, rotationVector.field_1350 * 0.1 + (rotationVector.field_1350 * speedXZ - vec3d.field_1350) * 0.5));
        } else {
            shooter.method_18799(originalVelocity);
        }
    }
}

