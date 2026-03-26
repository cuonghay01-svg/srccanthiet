/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.LinkedHashMap
 *  java.util.function.Consumer
 *  net.minecraft.class_310
 *  net.minecraft.class_312
 *  net.minecraft.class_408
 *  net.minecraft.class_437
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package ru.levin.mixin.player;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.function.Consumer;
import net.minecraft.class_310;
import net.minecraft.class_312;
import net.minecraft.class_408;
import net.minecraft.class_437;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.levin.ExosWare;
import ru.levin.events.Event;
import ru.levin.events.impl.input.EventMouse;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.dragManager.DragManager;
import ru.levin.manager.dragManager.Dragging;
import ru.levin.modules.Function;

@Mixin(value={class_312.class})
public class MixinMouse
implements IMinecraft {
    @Inject(method={"onMouseButton"}, at={@At(value="FIELD", target="Lnet/minecraft/client/MinecraftClient;player:Lnet/minecraft/client/network/ClientPlayerEntity;", ordinal=0)})
    private void beforeSpectatorCheck(long window, int button, int action, int mods, CallbackInfo ci) {
        boolean bl;
        boolean bl2 = bl = action == 1;
        if (!bl) {
            return;
        }
        ExosWare main = new ExosWare();
        main.keyPress(-100 + button);
        Event.call(new EventMouse(button));
    }

    @Inject(method={"onMouseButton"}, at={@At(value="HEAD")})
    private void onMouseButton(long window, int button, int action, int mods, CallbackInfo ci) {
        if (MixinMouse.mc.field_1755 instanceof class_408) {
            DragManager.draggables.values().forEach(dragging -> {
                if (dragging.getModule() != null && dragging.getModule().state) {
                    dragging.onRelease(button);
                }
            });
        }
    }
}

