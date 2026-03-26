/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Float
 *  java.lang.Object
 *  java.lang.String
 *  net.minecraft.class_1792
 */
package ru.levin.events.impl.player;

import net.minecraft.class_1792;
import ru.levin.events.Event;

public class EventCooldown
extends Event {
    public class_1792 itemStack;
    public float cooldown;

    public EventCooldown(class_1792 item) {
        this.itemStack = item;
    }

    public class_1792 getItemStack() {
        return this.itemStack;
    }

    public float getCooldown() {
        return this.cooldown;
    }

    public void setItemStack(class_1792 itemStack) {
        this.itemStack = itemStack;
    }

    public void setCooldown(float cooldown) {
        this.cooldown = cooldown;
    }

    public String toString() {
        return "EventCooldown(itemStack=" + String.valueOf((Object)this.getItemStack()) + ", cooldown=" + this.getCooldown() + ")";
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof EventCooldown)) {
            return false;
        }
        EventCooldown other = (EventCooldown)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (!Object.super.equals(o)) {
            return false;
        }
        if (Float.compare((float)this.getCooldown(), (float)other.getCooldown()) != 0) {
            return false;
        }
        class_1792 this$itemStack = this.getItemStack();
        class_1792 other$itemStack = other.getItemStack();
        return !(this$itemStack == null ? other$itemStack != null : !this$itemStack.equals((Object)other$itemStack));
    }

    protected boolean canEqual(Object other) {
        return other instanceof EventCooldown;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = Object.super.hashCode();
        result = result * 59 + Float.floatToIntBits((float)this.getCooldown());
        class_1792 $itemStack = this.getItemStack();
        result = result * 59 + ($itemStack == null ? 43 : $itemStack.hashCode());
        return result;
    }
}

