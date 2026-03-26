/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Integer
 *  java.lang.Object
 *  net.minecraft.class_9779
 *  net.minecraft.class_9779$class_9781
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package ru.levin.mixin.client;

import net.minecraft.class_9779;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.levin.manager.ClientManager;

@Mixin(value={class_9779.class_9781.class})
public class RenderTickCounterDynamicAccessor {
    @Shadow
    private float field_51958;
    @Shadow
    private float field_51959;
    @Shadow
    private long field_51962;
    @Final
    @Shadow
    private float field_51964;

    @Inject(method={"Lnet/minecraft/client/render/RenderTickCounter$Dynamic;beginRenderTick(J)I"}, at={@At(value="HEAD")}, cancellable=true)
    private void beginRenderTickHook(long timeMillis, CallbackInfoReturnable<Integer> cir) {
        if (ClientManager.TICK_TIMER == 1.0f) {
            return;
        }
        this.field_51958 = (float)(timeMillis - this.field_51962) / this.field_51964 * ClientManager.TICK_TIMER;
        this.field_51962 = timeMillis;
        this.field_51959 += this.field_51958;
        int i = (int)this.field_51959;
        this.field_51959 -= (float)i;
        cir.setReturnValue((Object)i);
    }
}

