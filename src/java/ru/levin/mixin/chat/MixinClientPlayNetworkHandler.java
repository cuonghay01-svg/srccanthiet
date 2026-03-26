/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.CommandDispatcher
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  java.lang.Object
 *  java.lang.String
 *  net.minecraft.class_2172
 *  net.minecraft.class_634
 *  org.jetbrains.annotations.NotNull
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package ru.levin.mixin.chat;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.class_2172;
import net.minecraft.class_634;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.levin.manager.ClientManager;
import ru.levin.manager.Manager;
import ru.levin.manager.commandManager.CommandManager;

@Mixin(value={class_634.class})
public class MixinClientPlayNetworkHandler {
    @Inject(method={"sendChatMessage"}, at={@At(value="HEAD")}, cancellable=true)
    private void sendChatMessageHook(@NotNull String message, CallbackInfo ci) {
        CommandManager commandManager;
        if (!ClientManager.legitMode && message.startsWith((commandManager = Manager.COMMAND_MANAGER).getPrefix())) {
            try {
                commandManager.getDispatcher().execute(message.substring(commandManager.getPrefix().length()), (Object)commandManager.getSource());
            }
            catch (CommandSyntaxException commandSyntaxException) {
                // empty catch block
            }
            ci.cancel();
        }
    }
}

