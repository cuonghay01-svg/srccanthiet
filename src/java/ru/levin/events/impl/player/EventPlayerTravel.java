/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  net.minecraft.class_243
 */
package ru.levin.events.impl.player;

import net.minecraft.class_243;
import ru.levin.events.Event;

public class EventPlayerTravel
extends Event {
    private class_243 mVec;
    private boolean pre;

    public EventPlayerTravel(class_243 mVec, boolean pre) {
        this.mVec = mVec;
        this.pre = pre;
    }

    public class_243 getmVec() {
        return this.mVec;
    }

    public boolean isPre() {
        return this.pre;
    }
}

