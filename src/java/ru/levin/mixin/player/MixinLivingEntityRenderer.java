/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  net.minecraft.class_10042
 *  net.minecraft.class_1309
 *  net.minecraft.class_310
 *  net.minecraft.class_437
 *  net.minecraft.class_490
 *  net.minecraft.class_746
 *  net.minecraft.class_922
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package ru.levin.mixin.player;

import net.minecraft.class_10042;
import net.minecraft.class_1309;
import net.minecraft.class_310;
import net.minecraft.class_437;
import net.minecraft.class_490;
import net.minecraft.class_746;
import net.minecraft.class_922;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.levin.events.Event;
import ru.levin.events.impl.render.EventPlayerRender;
import ru.levin.manager.IMinecraft;

@Mixin(value={class_922.class})
public abstract class MixinLivingEntityRenderer<T extends class_1309, S extends class_10042>
implements IMinecraft {
    @Unique
    private float originalPrevHeadYaw;
    @Unique
    private float originalHeadYaw;
    @Unique
    private float originalPrevHeadPitch;
    @Unique
    private float originalHeadPitch;
    @Unique
    private float originalBodyYaw;
    @Unique
    private float originalPrevBodyYaw;
    @Unique
    private boolean replaced;

    @Inject(method={"updateRenderState(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;F)V"}, at={@At(value="HEAD")})
    private void onUpdateRenderStatePre(T livingEntity, S state, float tickDelta, CallbackInfo ci) {
        if (mc == null || MixinLivingEntityRenderer.mc.field_1724 == null || livingEntity != MixinLivingEntityRenderer.mc.field_1724) {
            return;
        }
        if (MixinLivingEntityRenderer.mc.field_1755 instanceof class_490) {
            return;
        }
        EventPlayerRender playerRender = new EventPlayerRender((class_1309)livingEntity);
        Event.call(playerRender);
        this.originalPrevHeadYaw = ((class_1309)livingEntity).field_6259;
        this.originalHeadYaw = ((class_1309)livingEntity).field_6241;
        this.originalPrevHeadPitch = ((class_1309)livingEntity).field_6004;
        this.originalHeadPitch = livingEntity.method_36455();
        this.originalBodyYaw = ((class_1309)livingEntity).field_6283;
        this.originalPrevBodyYaw = ((class_1309)livingEntity).field_6220;
        ((class_1309)livingEntity).field_6259 = playerRender.getPrevYaw();
        ((class_1309)livingEntity).field_6241 = playerRender.getYaw();
        ((class_1309)livingEntity).field_6004 = playerRender.getPrevPitch();
        livingEntity.method_36457(playerRender.getPitch());
        ((class_1309)livingEntity).field_6220 = playerRender.getPrevBodyYaw();
        ((class_1309)livingEntity).field_6283 = playerRender.getBodyYaw();
        this.replaced = true;
    }

    @Inject(method={"updateRenderState(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/client/render/entity/state/LivingEntityRenderState;F)V"}, at={@At(value="TAIL")})
    private void onUpdateRenderStatePost(T livingEntity, S state, float tickDelta, CallbackInfo ci) {
        if (!this.replaced || mc == null || MixinLivingEntityRenderer.mc.field_1724 == null || livingEntity != MixinLivingEntityRenderer.mc.field_1724) {
            return;
        }
        ((class_1309)livingEntity).field_6259 = this.originalPrevHeadYaw;
        ((class_1309)livingEntity).field_6241 = this.originalHeadYaw;
        ((class_1309)livingEntity).field_6004 = this.originalPrevHeadPitch;
        livingEntity.method_36457(this.originalHeadPitch);
        ((class_1309)livingEntity).field_6220 = this.originalPrevBodyYaw;
        ((class_1309)livingEntity).field_6283 = this.originalBodyYaw;
        this.replaced = false;
    }
}

