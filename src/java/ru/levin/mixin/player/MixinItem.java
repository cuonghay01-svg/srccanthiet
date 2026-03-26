/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Integer
 *  java.lang.Long
 *  java.lang.Object
 *  java.util.Map
 *  net.minecraft.class_1268
 *  net.minecraft.class_1269
 *  net.minecraft.class_1269$class_9857
 *  net.minecraft.class_1309
 *  net.minecraft.class_1657
 *  net.minecraft.class_1792
 *  net.minecraft.class_1796
 *  net.minecraft.class_1799
 *  net.minecraft.class_1937
 *  net.minecraft.class_746
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package ru.levin.mixin.player;

import java.util.Map;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1792;
import net.minecraft.class_1796;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.levin.manager.ClientManager;
import ru.levin.manager.Manager;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.player.CustomCoolDown;
import ru.levin.modules.setting.BooleanSetting;

@Mixin(value={class_1792.class})
public class MixinItem {
    @Inject(method={"use"}, at={@At(value="HEAD")}, cancellable=true)
    public void use(class_1937 world, class_1657 user, class_1268 hand, CallbackInfoReturnable<class_1269> cir) {
        if (!(user instanceof class_746)) {
            return;
        }
        CustomCoolDown coolDown = Manager.FUNCTION_MANAGER.customCoolDown;
        if (!coolDown.state) {
            return;
        }
        if (coolDown.PVPonly.get() && !ClientManager.playerIsPVP()) {
            return;
        }
        class_1799 stack = user.method_5998(hand);
        if (coolDown.isItemEnabled(stack.method_7909()) && coolDown.lastUseMap.containsKey((Object)stack.method_7909())) {
            cir.setReturnValue((Object)class_1269.field_5814);
            cir.cancel();
        }
    }

    @Inject(method={"finishUsing"}, at={@At(value="RETURN")})
    public void finishUsing(class_1799 stack, class_1937 world, class_1309 user, CallbackInfoReturnable<class_1799> cir) {
        if (!(user instanceof class_746)) {
            return;
        }
        class_746 player = (class_746)user;
        CustomCoolDown coolDown = Manager.FUNCTION_MANAGER.customCoolDown;
        if (!coolDown.state) {
            return;
        }
        if (coolDown.PVPonly.get() && !ClientManager.playerIsPVP()) {
            return;
        }
        if (coolDown.isItemEnabled(stack.method_7909())) {
            coolDown.setCooldown(stack.method_7909());
            int cooldownTicks = (int)(coolDown.getCooldownForItem(stack.method_7909()) * 20.0f);
            player.method_7357().method_62835(stack, cooldownTicks);
        }
    }

    @Inject(method={"getMaxUseTime"}, at={@At(value="HEAD")}, cancellable=true)
    public void getMaxUseTime(class_1799 stack, class_1309 user, CallbackInfoReturnable<Integer> cir) {
        if (!(user instanceof class_746)) {
            return;
        }
        CustomCoolDown coolDown = Manager.FUNCTION_MANAGER.customCoolDown;
        if (!coolDown.state) {
            return;
        }
        if (coolDown.PVPonly.get() && !ClientManager.playerIsPVP()) {
            return;
        }
        if (coolDown.isItemEnabled(stack.method_7909()) && coolDown.lastUseMap.containsKey((Object)stack.method_7909())) {
            cir.setReturnValue((Object)0);
            cir.cancel();
        }
    }

    @Inject(method={"isUsedOnRelease"}, at={@At(value="HEAD")}, cancellable=true)
    public void isUsedOnRelease(class_1799 stack, CallbackInfoReturnable<Boolean> cir) {
        CustomCoolDown coolDown = Manager.FUNCTION_MANAGER.customCoolDown;
        if (!coolDown.state) {
            return;
        }
        if (coolDown.PVPonly.get() && !ClientManager.playerIsPVP()) {
            return;
        }
        if (coolDown.isItemEnabled(stack.method_7909()) && coolDown.lastUseMap.containsKey((Object)stack.method_7909())) {
            cir.setReturnValue((Object)false);
            cir.cancel();
        }
    }
}

