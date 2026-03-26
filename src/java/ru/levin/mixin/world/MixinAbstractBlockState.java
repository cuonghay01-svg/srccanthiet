/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  net.minecraft.class_1922
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350
 *  net.minecraft.class_2350$class_2351
 *  net.minecraft.class_259
 *  net.minecraft.class_265
 *  net.minecraft.class_3726
 *  net.minecraft.class_4970
 *  net.minecraft.class_4970$class_4971
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package ru.levin.mixin.world;

import net.minecraft.class_1922;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_259;
import net.minecraft.class_265;
import net.minecraft.class_3726;
import net.minecraft.class_4970;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.levin.manager.Manager;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.movement.Phase;

@Mixin(value={class_4970.class_4971.class})
public abstract class MixinAbstractBlockState {
    @Inject(method={"getCollisionShape(Lnet/minecraft/world/BlockView;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/ShapeContext;)Lnet/minecraft/util/shape/VoxelShape;"}, at={@At(value="RETURN")}, cancellable=true)
    private void removeXZCollision(class_1922 world, class_2338 pos, class_3726 context, CallbackInfoReturnable<class_265> cir) {
        if (Manager.FUNCTION_MANAGER != null && Manager.FUNCTION_MANAGER.phase.state) {
            double maxY;
            class_265 original = (class_265)cir.getReturnValue();
            double minY = original.method_1091(class_2350.class_2351.field_11052);
            if (minY >= (maxY = original.method_1105(class_2350.class_2351.field_11052))) {
                maxY = minY + 0.001;
            }
            class_265 finalShape = class_259.method_17786((class_265)class_259.method_1081((double)0.0, (double)minY, (double)0.0, (double)0.0, (double)maxY, (double)0.0), (class_265[])new class_265[0]);
            cir.setReturnValue((Object)finalShape);
        }
    }
}

