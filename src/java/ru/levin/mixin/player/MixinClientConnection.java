/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  io.netty.channel.ChannelHandlerContext
 *  java.lang.Object
 *  net.minecraft.class_2535
 *  net.minecraft.class_2596
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package ru.levin.mixin.player;

import io.netty.channel.ChannelHandlerContext;
import net.minecraft.class_2535;
import net.minecraft.class_2596;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.levin.events.Event;
import ru.levin.events.impl.EventPacket;
import ru.levin.manager.IMinecraft;
import ru.levin.util.move.NetworkUtils;

@Mixin(value={class_2535.class})
public class MixinClientConnection
implements IMinecraft {
    @Inject(method={"channelRead0(Lio/netty/channel/ChannelHandlerContext;Lnet/minecraft/network/packet/Packet;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void onPacketReceived(ChannelHandlerContext ctx, class_2596<?> packet, CallbackInfo ci) {
        EventPacket event = new EventPacket(packet, EventPacket.PacketType.RECEIVE);
        Event.call(event);
        if (event.isCancel()) {
            ci.cancel();
        }
    }

    @Inject(method={"send(Lnet/minecraft/network/packet/Packet;)V"}, at={@At(value="HEAD")}, cancellable=true)
    private void onPacketSend(class_2596<?> packet, CallbackInfo ci) {
        if (NetworkUtils.isSendingSilent()) {
            return;
        }
        EventPacket event = new EventPacket(packet, EventPacket.PacketType.SEND);
        Event.call(event);
        if (event.isCancel()) {
            ci.cancel();
        }
    }
}

