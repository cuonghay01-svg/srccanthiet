/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  net.minecraft.class_2248
 *  net.minecraft.class_2338
 */
package ru.levin.events.impl.world;

import net.minecraft.class_2248;
import net.minecraft.class_2338;
import ru.levin.events.Event;

public class EventObsidianPlace
extends Event {
    private final class_2248 block;
    private final class_2338 pos;

    public class_2248 getBlock() {
        return this.block;
    }

    public class_2338 getPos() {
        return this.pos;
    }

    public String toString() {
        return "EventObsidianPlace(block=" + String.valueOf((Object)this.getBlock()) + ", pos=" + String.valueOf((Object)this.getPos()) + ")";
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof EventObsidianPlace)) {
            return false;
        }
        EventObsidianPlace other = (EventObsidianPlace)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (!Object.super.equals(o)) {
            return false;
        }
        class_2248 this$block = this.getBlock();
        class_2248 other$block = other.getBlock();
        if (this$block == null ? other$block != null : !this$block.equals((Object)other$block)) {
            return false;
        }
        class_2338 this$pos = this.getPos();
        class_2338 other$pos = other.getPos();
        return !(this$pos == null ? other$pos != null : !this$pos.equals((Object)other$pos));
    }

    protected boolean canEqual(Object other) {
        return other instanceof EventObsidianPlace;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = Object.super.hashCode();
        class_2248 $block = this.getBlock();
        result = result * 59 + ($block == null ? 43 : $block.hashCode());
        class_2338 $pos = this.getPos();
        result = result * 59 + ($pos == null ? 43 : $pos.hashCode());
        return result;
    }

    public EventObsidianPlace(class_2248 block, class_2338 pos) {
        this.block = block;
        this.pos = pos;
    }
}

