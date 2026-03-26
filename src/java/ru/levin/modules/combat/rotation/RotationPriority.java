/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 */
package ru.levin.modules.combat.rotation;

public final class RotationPriority
extends Enum<RotationPriority> {
    public static final /* enum */ RotationPriority ATTACK_AURA = new RotationPriority(1000);
    public static final /* enum */ RotationPriority DEFAULT = new RotationPriority(500);
    private final int value;
    private static final /* synthetic */ RotationPriority[] $VALUES;

    public static RotationPriority[] values() {
        return (RotationPriority[])$VALUES.clone();
    }

    public static RotationPriority valueOf(String name) {
        return (RotationPriority)Enum.valueOf(RotationPriority.class, (String)name);
    }

    private RotationPriority(int v) {
        this.value = v;
    }

    public int value() {
        return this.value;
    }

    private static /* synthetic */ RotationPriority[] $values() {
        return new RotationPriority[]{ATTACK_AURA, DEFAULT};
    }

    static {
        $VALUES = RotationPriority.$values();
    }
}

