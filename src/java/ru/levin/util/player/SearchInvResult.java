/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.Record
 *  java.lang.String
 *  java.lang.invoke.MethodHandle
 *  java.lang.runtime.ObjectMethods
 *  net.minecraft.class_1799
 */
package ru.levin.util.player;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import net.minecraft.class_1799;

public final class SearchInvResult
extends Record {
    private final int slot;
    private final boolean found;
    private final class_1799 stack;
    private static final SearchInvResult NOT_FOUND_RESULT = new SearchInvResult(-1, false, null);

    public SearchInvResult(int slot, boolean found, class_1799 stack) {
        this.slot = slot;
        this.found = found;
        this.stack = stack;
    }

    public static SearchInvResult notFound() {
        return NOT_FOUND_RESULT;
    }

    public final String toString() {
        return ObjectMethods.bootstrap(new MethodHandle[]{SearchInvResult.class, "slot;found;stack", }
    java.lang.ClassCastException: org.benf.cfr.reader.entities.d.e cannot be cast to org.benf.cfr.reader.entities.d.l
    
    