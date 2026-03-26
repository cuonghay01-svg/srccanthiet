/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.LinkedHashMap
 *  java.util.function.Consumer
 *  net.minecraft.class_1041
 *  net.minecraft.class_310
 *  net.minecraft.class_332
 *  net.minecraft.class_408
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.At$Shift
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package ru.levin.mixin.chat;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.function.Consumer;
import net.minecraft.class_1041;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_408;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.dragManager.DragManager;
import ru.levin.manager.dragManager.Dragging;
import ru.levin.modules.Function;

@Mixin(value={class_408.class})
public abstract class MixinChatScreen
implements IMinecraft {
    @Inject(method={"render"}, at={@At(value="HEAD")}, cancellable=true)
    public void render(class_332 context, int mouseX, int mouseY, float delta, CallbackInfo ci) {
        DragManager.draggables.values().forEach(dragging -> {
            if (dragging.getModule() != null && dragging.getModule().state) {
                dragging.onDraw(mouseX, mouseY, mc.method_22683());
                dragging.renderGuides(mc.method_22683());
            }
        });
    }

    @Inject(method={"mouseClicked"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/screen/ChatInputSuggestor;mouseClicked(DDI)Z", shift=At.Shift.AFTER)}, cancellable=true)
    private void afterSuggestionsClick(double mouseX, double mouseY, int button, CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValueZ()) {
            DragManager.draggables.values().forEach(dragging -> {
                if (dragging.getModule() != null && dragging.getModule().state) {
                    dragging.onClick(mouseX, mouseY, button);
                }
            });
        }
    }
}

