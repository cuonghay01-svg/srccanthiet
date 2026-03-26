/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package ru.levin.modules;

public final class Type
extends Enum<Type> {
    public static final /* enum */ Type Combat = new Type("f");
    public static final /* enum */ Type Move = new Type("w");
    public static final /* enum */ Type Render = new Type("E");
    public static final /* enum */ Type Player = new Type("r");
    public static final /* enum */ Type Misc = new Type("v");
    public final String icon;
    private static final /* synthetic */ Type[] $VALUES;

    public static Type[] values() {
        return (Type[])$VALUES.clone();
    }

    public static Type valueOf(String name) {
        return (Type)Enum.valueOf(Type.class, (String)name);
    }

    private Type(String icon) {
        this.icon = icon;
    }

    private static /* synthetic */ Type[] $values() {
        return new Type[]{Combat, Move, Render, Player, Misc};
    }

    static {
        $VALUES = Type.$values();
    }
}

