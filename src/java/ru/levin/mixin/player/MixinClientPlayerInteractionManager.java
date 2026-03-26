/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  net.minecraft.class_2596
 *  net.minecraft.class_2813
 *  net.minecraft.class_310
 *  net.minecraft.class_437
 *  net.minecraft.class_465
 *  net.minecraft.class_634
 *  net.minecraft.class_636
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Redirect
 */
package ru.levin.mixin.player;

import net.minecraft.class_2596;
import net.minecraft.class_2813;
import net.minecraft.class_310;
import net.minecraft.class_437;
import net.minecraft.class_465;
import net.minecraft.class_634;
import net.minecraft.class_636;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import ru.levin.manager.Manager;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.player.GuiWalk;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.util.move.MoveUtil;

@Mixin(value={class_636.class})
public class MixinClientPlayerInteractionManager {
    @Shadow
    @Final
    private class_310 field_3712;

    @Redirect(method={"clickSlot"}, at=@At(value="INVOKE", target="Lnet/minecraft/client/network/ClientPlayNetworkHandler;sendPacket(Lnet/minecraft/network/packet/Packet;)V"))
    private void redirectSendPacket(class_634 networkHandler, class_2596<?> packet) {
        if (packet instanceof class_2813) {
            class_2813 clickPacket = (class_2813)packet;
            if (Manager.FUNCTION_MANAGER.guiWalk.state && Manager.FUNCTION_MANAGER.guiWalk.bypass.is("FunTime") && clickPacket.method_12194() == 0 && MoveUtil.isMoving() && this.field_3712.field_1755 instanceof class_465) {
                Manager.FUNCTION_MANAGER.guiWalk.queuePacket(clickPacket);
                return;
            }
        }
        networkHandler.method_52787(packet);
    }
}

