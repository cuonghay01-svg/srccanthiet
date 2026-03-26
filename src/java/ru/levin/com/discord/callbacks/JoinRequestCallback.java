/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.sun.jna.Callback
 *  java.lang.Object
 */
package ru.levin.com.discord.callbacks;

import com.sun.jna.Callback;
import ru.levin.com.discord.DiscordUser;

public interface JoinRequestCallback
extends Callback {
    public void apply(DiscordUser var1);
}

