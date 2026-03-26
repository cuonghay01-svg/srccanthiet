/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.String
 *  net.fabricmc.api.EnvType
 *  net.fabricmc.api.Environment
 *  net.minecraft.class_310
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package ru.levin.mixin.client;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.levin.ExosWare;
import ru.levin.manager.ClientManager;
import ru.levin.manager.IMinecraft;

@Environment(value=EnvType.CLIENT)
@Mixin(value={class_310.class})
public abstract class MixinMinecraftClient
implements IMinecraft {
    @Inject(method={"isMultiplayerEnabled"}, at={@At(value="HEAD")}, cancellable=true)
    private void isMultiplayerEnabled(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue((Object)true);
    }

    @Inject(method={"getWindowTitle"}, at={@At(value="HEAD")}, cancellable=true)
    private void getWindowTitle(CallbackInfoReturnable<String> cir) {
        if (!ClientManager.legitMode) {
            cir.setReturnValue((Object)"ExosWare Free");
        }
    }

    @Inject(at={@At(value="HEAD")}, method={"stop"})
    private void stop(CallbackInfo ci) {
        ExosWare.getInstance().shutDown();
    }

    @Inject(method={"<init>"}, at={@At(value="TAIL")})
    private void init(CallbackInfo callbackInfo) {
        ExosWare.getInstance().init();
    }
}

