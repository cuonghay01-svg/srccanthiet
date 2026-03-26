/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.sun.jna.Structure
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Arrays
 *  java.util.List
 */
package ru.levin.com.discord;

import com.sun.jna.Structure;
import java.util.Arrays;
import java.util.List;

public class DiscordUser
extends Structure {
    public String userId;
    public String username;
    public String discriminator;
    public String avatar;

    protected List<String> getFieldOrder() {
        return Arrays.asList((Object[])new String[]{"userId", "username", "discriminator", "avatar"});
    }
}

