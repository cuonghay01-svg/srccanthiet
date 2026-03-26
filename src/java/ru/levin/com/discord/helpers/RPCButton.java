/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.Serializable
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  org.jetbrains.annotations.NotNull
 */
package ru.levin.com.discord.helpers;

import java.io.Serializable;
import org.jetbrains.annotations.NotNull;

public class RPCButton
implements Serializable {
    private final String url;
    private final String label;

    public String getLabel() {
        return this.label;
    }

    public String getUrl() {
        return this.url;
    }

    @NotNull
    public static RPCButton create(String substring, String s) {
        substring = substring.substring(0, Math.min((int)substring.length(), (int)31));
        return new RPCButton(substring, s);
    }

    protected RPCButton(String label, String url) {
        this.label = label;
        this.url = url;
    }
}

