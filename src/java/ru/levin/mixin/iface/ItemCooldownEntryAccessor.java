/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.gen.Accessor
 */
package ru.levin.mixin.iface;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(targets={"net.minecraft.entity.player.ItemCooldownManager$Entry"})
public interface ItemCooldownEntryAccessor {
    @Accessor(value="endTick")
    public int getEndTick();
}

