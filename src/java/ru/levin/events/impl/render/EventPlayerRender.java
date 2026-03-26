/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Float
 *  java.lang.Object
 *  java.lang.String
 *  net.minecraft.class_1309
 */
package ru.levin.events.impl.render;

import net.minecraft.class_1309;
import ru.levin.events.Event;

public class EventPlayerRender
extends Event {
    private final class_1309 livingEntity;
    private float prevYaw;
    private float yaw;
    private float prevPitch;
    private float pitch;
    private float prevBodyYaw;
    private float bodyYaw;

    public EventPlayerRender(class_1309 entity) {
        this.livingEntity = entity;
        this.yaw = entity.field_6241;
        this.prevYaw = entity.field_6259;
        this.pitch = entity.method_36455();
        this.prevPitch = entity.field_6004;
        this.bodyYaw = entity.field_6283;
        this.prevBodyYaw = entity.field_6220;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof EventPlayerRender)) {
            return false;
        }
        EventPlayerRender other = (EventPlayerRender)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (!Object.super.equals(o)) {
            return false;
        }
        if (Float.compare((float)this.getPrevYaw(), (float)other.getPrevYaw()) != 0) {
            return false;
        }
        if (Float.compare((float)this.getYaw(), (float)other.getYaw()) != 0) {
            return false;
        }
        if (Float.compare((float)this.getPrevPitch(), (float)other.getPrevPitch()) != 0) {
            return false;
        }
        if (Float.compare((float)this.getPitch(), (float)other.getPitch()) != 0) {
            return false;
        }
        if (Float.compare((float)this.getPrevBodyYaw(), (float)other.getPrevBodyYaw()) != 0) {
            return false;
        }
        if (Float.compare((float)this.getBodyYaw(), (float)other.getBodyYaw()) != 0) {
            return false;
        }
        class_1309 this$livingEntity = this.getLivingEntity();
        class_1309 other$livingEntity = other.getLivingEntity();
        return !(this$livingEntity == null ? other$livingEntity != null : !this$livingEntity.equals((Object)other$livingEntity));
    }

    protected boolean canEqual(Object other) {
        return other instanceof EventPlayerRender;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = Object.super.hashCode();
        result = result * 59 + Float.floatToIntBits((float)this.getPrevYaw());
        result = result * 59 + Float.floatToIntBits((float)this.getYaw());
        result = result * 59 + Float.floatToIntBits((float)this.getPrevPitch());
        result = result * 59 + Float.floatToIntBits((float)this.getPitch());
        result = result * 59 + Float.floatToIntBits((float)this.getPrevBodyYaw());
        result = result * 59 + Float.floatToIntBits((float)this.getBodyYaw());
        class_1309 $livingEntity = this.getLivingEntity();
        result = result * 59 + ($livingEntity == null ? 43 : $livingEntity.hashCode());
        return result;
    }

    public class_1309 getLivingEntity() {
        return this.livingEntity;
    }

    public float getPrevYaw() {
        return this.prevYaw;
    }

    public float getYaw() {
        return this.yaw;
    }

    public float getPrevPitch() {
        return this.prevPitch;
    }

    public float getPitch() {
        return this.pitch;
    }

    public float getPrevBodyYaw() {
        return this.prevBodyYaw;
    }

    public float getBodyYaw() {
        return this.bodyYaw;
    }

    public void setPrevYaw(float prevYaw) {
        this.prevYaw = prevYaw;
    }

    public void setYaw(float yaw) {
        this.yaw = yaw;
    }

    public void setPrevPitch(float prevPitch) {
        this.prevPitch = prevPitch;
    }

    public void setPitch(float pitch) {
        this.pitch = pitch;
    }

    public void setPrevBodyYaw(float prevBodyYaw) {
        this.prevBodyYaw = prevBodyYaw;
    }

    public void setBodyYaw(float bodyYaw) {
        this.bodyYaw = bodyYaw;
    }

    public String toString() {
        return "EventPlayerRender(livingEntity=" + String.valueOf((Object)this.getLivingEntity()) + ", prevYaw=" + this.getPrevYaw() + ", yaw=" + this.getYaw() + ", prevPitch=" + this.getPrevPitch() + ", pitch=" + this.getPitch() + ", prevBodyYaw=" + this.getPrevBodyYaw() + ", bodyYaw=" + this.getBodyYaw() + ")";
    }
}

