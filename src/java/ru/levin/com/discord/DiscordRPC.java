/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.sun.jna.Library
 *  java.lang.Object
 *  java.lang.String
 */
package ru.levin.com.discord;

import com.sun.jna.Library;

public interface DiscordRPC
extends Library {
    public static final DiscordRPC INSTANCE = null;

    public void Discord_UpdatePresence(Object var1);

    public void Discord_Shutdown();

    public void Discord_RunCallbacks();

    public void Discord_Initialize(String var1, Object var2, boolean var3, String var4);
}

