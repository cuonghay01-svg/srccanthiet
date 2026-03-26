/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 */
package ru.levin.screens.dropdown.search;

public class SearchState {
    public String text = "";
    public boolean focused = false;
    public int cursorPosition = 0;
    public long lastCursorBlink = System.currentTimeMillis();
    public boolean cursorVisible = true;
}

