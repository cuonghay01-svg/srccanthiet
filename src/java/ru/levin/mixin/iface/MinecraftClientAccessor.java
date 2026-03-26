/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  net.minecraft.class_310
 *  net.minecraft.class_320
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package ru.levin.mixin.iface;

import net.minecraft.class_310;
import net.minecraft.class_320;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value={class_310.class})
public interface MinecraftClientAccessor {
    @Accessor(value="session")
    @Mutable
    public void setSession(class_320 var1);

    @Accessor(value="itemUseCooldown")
    public int getUseCooldown();

    @Accessor(value="itemUseCooldown")
    public void setUseCooldown(int var1);
}

