/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package ru.levin.manager.themeManager;

public class Style {
    public final String name;
    public final int[] colors;

    public /* varargs */ Style(String name, int ... colors) {
        this.name = name;
        this.colors = colors;
    }
}

