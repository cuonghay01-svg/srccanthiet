/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.sun.jna.Callback
 *  java.lang.Object
 *  java.lang.String
 */
package ru.levin.com.discord.callbacks;

import com.sun.jna.Callback;

public interface DisconnectedCallback
extends Callback {
    public void apply(int var1, String var2);
}

