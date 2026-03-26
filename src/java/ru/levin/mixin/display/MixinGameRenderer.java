/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.sugar.Local
 *  com.mojang.blaze3d.systems.RenderSystem
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.util.function.Predicate
 *  net.minecraft.class_1297
 *  net.minecraft.class_1511
 *  net.minecraft.class_1675
 *  net.minecraft.class_238
 *  net.minecraft.class_239
 *  net.minecraft.class_243
 *  net.minecraft.class_310
 *  net.minecraft.class_3532
 *  net.minecraft.class_3965
 *  net.minecraft.class_3966
 *  net.minecraft.class_4184
 *  net.minecraft.class_4587
 *  net.minecraft.class_4587$class_4665
 *  net.minecraft.class_746
 *  net.minecraft.class_757
 *  net.minecraft.class_7833
 *  net.minecraft.class_898
 *  net.minecraft.class_9779
 *  net.minecraft.class_9958
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fStack
 *  org.joml.Matrix4fc
 *  org.joml.Quaternionf
 *  org.joml.Vector2f
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package ru.levin.mixin.display;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.function.Predicate;
import net.minecraft.class_1297;
import net.minecraft.class_1511;
import net.minecraft.class_1675;
import net.minecraft.class_238;
import net.minecraft.class_239;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import net.minecraft.class_757;
import net.minecraft.class_7833;
import net.minecraft.class_898;
import net.minecraft.class_9779;
import net.minecraft.class_9958;
import org.joml.Matrix4f;
import org.joml.Matrix4fStack;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Vector2f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.levin.events.Event;
import ru.levin.events.impl.render.EventRender3D;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.Manager;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.combat.AttackAura;
import ru.levin.modules.combat.CrystalAura;
import ru.levin.modules.combat.SelfTrap;
import ru.levin.modules.combat.rotation.RotationController;
import ru.levin.modules.player.NoRayTrace;
import ru.levin.modules.render.NoRender;
import ru.levin.modules.setting.MultiSetting;
import ru.levin.util.math.RayTraceUtil;
import ru.levin.util.render.Render3DUtil;
import ru.levin.util.render.RenderUtil;
import ru.levin.util.vector.VectorUtil;

@Mixin(value={class_757.class})
public abstract class MixinGameRenderer
implements IMinecraft {
    @Shadow
    public abstract float method_3193();

    @Inject(method={"renderWorld"}, at={@At(value="FIELD", target="Lnet/minecraft/client/render/GameRenderer;renderHand:Z", opcode=180, ordinal=0)})
    private void renderWorld(class_9779 tickCounter, CallbackInfo callbackInfo, @Local(ordinal=2) Matrix4f matrix4f) {
        class_4587 matrixStack = new class_4587();
        matrixStack.method_34425(matrix4f);
        matrixStack.method_61958(MixinGameRenderer.mc.method_1561().field_4686.method_19326().method_22882());
        VectorUtil.previousProjectionMatrix = RenderSystem.getProjectionMatrix();
        VectorUtil.lastWorldSpaceMatrix = matrixStack.method_23760();
        Render3DUtil.setLastProjMat(RenderSystem.getProjectionMatrix());
        Render3DUtil.setLastWorldSpaceMatrix(matrixStack.method_23760());
        EventRender3D event = new EventRender3D(matrixStack, tickCounter);
        Event.call(event);
        Render3DUtil.onWorldRender(event);
    }

    @Inject(at={@At(value="FIELD", target="Lnet/minecraft/client/render/GameRenderer;renderHand:Z", opcode=180, ordinal=0)}, method={"renderWorld"})
    private void render3dHook(class_9779 tickCounter, CallbackInfo ci) {
        class_4587 matrixStack = new class_4587();
        class_4184 camera = MixinGameRenderer.mc.field_1773.method_19418();
        RenderSystem.getModelViewStack().pushMatrix().mul((Matrix4fc)matrixStack.method_23760().method_23761());
        matrixStack.method_22907(class_7833.field_40714.rotationDegrees(camera.method_19329()));
        matrixStack.method_22907(class_7833.field_40716.rotationDegrees(camera.method_19330() + 180.0f));
        RenderSystem.setShaderFog((class_9958)class_9958.field_53065);
        RenderUtil.render3D.setTranslation(matrixStack);
        Event.call(new EventRender3D(matrixStack, tickCounter));
        RenderSystem.getModelViewStack().popMatrix();
        RenderSystem.getModelViewMatrix();
    }

    /*
     * Exception decompiling
     */
    @Inject(method={"getBasicProjectionMatrix"}, at={@At(value="TAIL")}, cancellable=true)
    private void getBasicProjectionMatrixHook(float fov, CallbackInfoReturnable<Matrix4f> cir) {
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

    @Inject(method={"findCrosshairTarget"}, at={@At(value="HEAD")}, cancellable=true)
    private void onFindCrosshairTarget(class_1297 camera, double blockRange, double entityRange, float tickDelta, CallbackInfoReturnable<class_239> cir) {
        float pitch;
        float yaw;
        AttackAura attackAura = Manager.FUNCTION_MANAGER.attackAura;
        CrystalAura crystalAura = Manager.FUNCTION_MANAGER.crystalAura;
        SelfTrap selfTrap = Manager.FUNCTION_MANAGER.selfTrap;
        RotationController rotation = Manager.ROTATION;
        if (attackAura.state || rotation.isControlling()) {
            yaw = rotation.getYaw();
            pitch = rotation.getPitch();
        } else if (crystalAura.state && crystalAura.rotate != null && crystalAura.closestCrystal != null) {
            yaw = crystalAura.rotate.x;
            pitch = crystalAura.rotate.y;
        } else if (selfTrap.state && selfTrap.active) {
            yaw = selfTrap.rotate.x;
            pitch = crystalAura.rotate.y;
        } else {
            yaw = MixinGameRenderer.mc.field_1724.method_36454();
            pitch = MixinGameRenderer.mc.field_1724.method_36455();
        }
        double maxRange = Math.max((double)blockRange, (double)entityRange);
        class_243 cameraPos = camera.method_5836(tickDelta);
        class_3966 entityHit = RayTraceUtil.rayCastEntity(maxRange, yaw, pitch, (Predicate<class_1297>)((Predicate)e -> !e.method_7325() && e.method_5863()));
        class_3965 blockHit = RayTraceUtil.rayCast(maxRange, yaw, pitch, false);
        if (entityHit != null) {
            double blockDistSq;
            double entityDistSq = entityHit.method_17784().method_1025(cameraPos);
            double d = blockDistSq = blockHit != null ? blockHit.method_17784().method_1025(cameraPos) : Double.MAX_VALUE;
            if (entityDistSq <= entityRange * entityRange && entityDistSq < blockDistSq) {
                cir.setReturnValue((Object)entityHit);
                return;
            }
        }
        if (blockHit != null && blockHit.method_17784().method_1025(cameraPos) <= blockRange * blockRange) {
            cir.setReturnValue((Object)blockHit);
        } else {
            cir.setReturnValue((Object)class_3965.method_17778((class_243)cameraPos, null, null));
        }
    }

    @Redirect(method={"findCrosshairTarget"}, at=@At(value="INVOKE", target="Lnet/minecraft/entity/projectile/ProjectileUtil;raycast(Lnet/minecraft/entity/Entity;Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/util/math/Box;Ljava/util/function/Predicate;D)Lnet/minecraft/util/hit/EntityHitResult;"))
    private class_3966 findCrosshairTarget(class_1297 entity, class_243 start, class_243 end, class_238 box, Predicate<class_1297> predicate, double maxDistance) {
        if (!Manager.FUNCTION_MANAGER.noRayTrace.state) {
            return class_1675.method_18075((class_1297)entity, (class_243)start, (class_243)end, (class_238)box, predicate, (double)maxDistance);
        }
        return null;
    }

    @Inject(method={"tiltViewWhenHurt"}, at={@At(value="HEAD")}, cancellable=true)
    private void tiltViewWhenHurtHook(class_4587 matrices, float tickDelta, CallbackInfo ci) {
        if (Manager.FUNCTION_MANAGER.noRender.state && Manager.FUNCTION_MANAGER.noRender.mods.get("\u0422\u0440\u044f\u0441\u043a\u0430 \u043a\u0430\u043c\u0435\u0440\u044b")) {
            ci.cancel();
        }
    }

    @Redirect(method={"renderWorld"}, at=@At(value="INVOKE", target="Lnet/minecraft/util/math/MathHelper;lerp(FFF)F"))
    private float badEffects(float delta, float first, float second) {
        if (Manager.FUNCTION_MANAGER.noRender.state && Manager.FUNCTION_MANAGER.noRender.mods.get("\u041f\u043b\u043e\u0445\u0438\u0435 \u044d\u0444\u0444\u0435\u043a\u0442\u044b")) {
            return 0.0f;
        }
        return class_3532.method_16439((float)delta, (float)first, (float)second);
    }
}

