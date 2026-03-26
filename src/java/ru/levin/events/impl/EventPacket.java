/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  net.minecraft.class_2596
 */
package ru.levin.events.impl;

import net.minecraft.class_2596;
import ru.levin.events.Event;

public class EventPacket
extends Event {
    private class_2596 packet;
    private final PacketType packetType;

    public EventPacket(class_2596 packet, PacketType packetType) {
        this.packet = packet;
        this.packetType = packetType;
    }

    public class_2596 getPacket() {
        return this.packet;
    }

    public void setPacket(class_2596 packet) {
        this.packet = packet;
    }

    public boolean isReceivePacket() {
        return this.packetType == PacketType.RECEIVE;
    }

    public boolean isSendPacket() {
        return this.packetType == PacketType.SEND;
    }

    public static final class PacketType
    extends Enum<PacketType> {
        public static final /* enum */ PacketType SEND = new PacketType();
        public static final /* enum */ PacketType RECEIVE = new PacketType();
        private static final /* synthetic */ PacketType[] $VALUES;

        public static PacketType[] values() {
            return (PacketType[])$VALUES.clone();
        }

        public static PacketType valueOf(String name) {
            return (PacketType)Enum.valueOf(PacketType.class, (String)name);
        }

        private static /* synthetic */ PacketType[] $values() {
            return new PacketType[]{SEND, RECEIVE};
        }

        static {
            $VALUES = PacketType.$values();
        }
    }

}

