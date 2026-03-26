/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package ru.levin.util.animations;

public final class Direction
extends Enum<Direction> {
    public static final /* enum */ Direction FORWARDS = new Direction();
    public static final /* enum */ Direction BACKWARDS = new Direction();
    private static final /* synthetic */ Direction[] $VALUES;

    public static Direction[] values() {
        return (Direction[])$VALUES.clone();
    }

    public static Direction valueOf(String name) {
        return (Direction)Enum.valueOf(Direction.class, (String)name);
    }

    public Direction opposite() {
        if (this == FORWARDS) {
            return BACKWARDS;
        }
        return FORWARDS;
    }

    private static /* synthetic */ Direction[] $values() {
        return new Direction[]{FORWARDS, BACKWARDS};
    }

    static {
        $VALUES = Direction.$values();
    }
}

