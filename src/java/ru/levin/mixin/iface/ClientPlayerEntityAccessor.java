/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  net.minecraft.class_746
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 *  org.spongepowered.asm.mixin.gen.Invoker
 */
package ru.levin.mixin.iface;

import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(value={class_746.class})
public interface ClientPlayerEntityAccessor {
    @Accessor(value="lastYaw")
    public float getLastYaw();

    @Accessor(value="lastPitch")
    public float getLastPitch();

    @Invoker(value="isBlind")
    public boolean invokeIsBlind();

    @Invoker(value="isWalking")
    public boolean invokeIsWalking();

    @Invoker(value="canSprint")
    public boolean invokeCanSprint();

    @Accessor(value="lastSprinting")
    public boolean getLastSprinting();
}

