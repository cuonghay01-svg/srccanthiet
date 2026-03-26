/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Float
 *  java.lang.Object
 *  net.minecraft.class_1297
 *  net.minecraft.class_1922
 *  net.minecraft.class_310
 *  net.minecraft.class_4184
 *  net.minecraft.class_746
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.ModifyArgs
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.invoke.arg.Args
 */
package ru.levin.mixin.display;

import net.minecraft.class_1297;
import net.minecraft.class_1922;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.Manager;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.movement.freelook.CameraOverriddenEntity;
import ru.levin.modules.movement.freelook.FreeLookState;
import ru.levin.modules.player.FreeCamera;

@Mixin(value={class_4184.class})
public abstract class MixinCamera
implements IMinecraft {
    @Unique
    private boolean initialized = false;
    @Shadow
    private boolean field_18719;

    @Shadow
    protected abstract void method_19325(float var1, float var2);

    @Inject(method={"update"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/render/Camera;setRotation(FF)V", shift=At.Shift.AFTER)})
    private void onUpdate(CallbackInfo ci) {
        class_746 class_7462;
        if (!FreeLookState.active || !((class_7462 = MixinCamera.mc.field_1724) instanceof CameraOverriddenEntity)) {
            return;
        }
        CameraOverriddenEntity entity = (CameraOverriddenEntity)class_7462;
        if (!this.initialized) {
            entity.setCameraPitch(MixinCamera.mc.field_1724.method_36455());
            entity.setCameraYaw(MixinCamera.mc.field_1724.method_36454());
            this.initialized = true;
        }
        this.method_19325(entity.getCameraYaw(), entity.getCameraPitch());
    }

    @Inject(method={"update"}, at={@At(value="TAIL")})
    private void updateHook(class_1922 area, class_1297 focusedEntity, boolean thirdPerson, boolean inverseView, float tickDelta, CallbackInfo ci) {
        if (Manager.FUNCTION_MANAGER.freeCamera.state) {
            this.field_18719 = true;
        }
    }

    @ModifyArgs(method={"update"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/render/Camera;setRotation(FF)V"))
    private void setRotationHook(Args args) {
        if (Manager.FUNCTION_MANAGER.freeCamera.state) {
            args.setAll(new Object[]{Float.valueOf((float)Manager.FUNCTION_MANAGER.freeCamera.getFakeYaw()), Float.valueOf((float)Manager.FUNCTION_MANAGER.freeCamera.getFakePitch())});
        }
    }

    @ModifyArgs(method={"update"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/render/Camera;setPos(DDD)V"))
    private void setPosHook(Args args) {
        if (Manager.FUNCTION_MANAGER.freeCamera.state) {
            args.setAll(new Object[]{Manager.FUNCTION_MANAGER.freeCamera.getFakeX(), Manager.FUNCTION_MANAGER.freeCamera.getFakeY(), Manager.FUNCTION_MANAGER.freeCamera.getFakeZ()});
        }
    }
}

