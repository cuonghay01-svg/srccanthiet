/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Number
 *  net.minecraft.class_1041
 *  net.minecraft.class_1703
 *  net.minecraft.class_1713
 *  net.minecraft.class_1735
 *  net.minecraft.class_2561
 *  net.minecraft.class_310
 *  net.minecraft.class_332
 *  net.minecraft.class_3675
 *  net.minecraft.class_3936
 *  net.minecraft.class_437
 *  net.minecraft.class_465
 *  org.jetbrains.annotations.Nullable
 *  org.lwjgl.glfw.GLFW
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package ru.levin.mixin.display;

import net.minecraft.class_1041;
import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3675;
import net.minecraft.class_3936;
import net.minecraft.class_437;
import net.minecraft.class_465;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.glfw.GLFW;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.Manager;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.player.ItemScroller;
import ru.levin.modules.setting.SliderSetting;
import ru.levin.util.player.TimerUtil;

@Mixin(value={class_465.class})
public abstract class MixinHandledScreen<T extends class_1703>
extends class_437
implements class_3936<T>,
IMinecraft {
    @Unique
    private final TimerUtil timerUtil = new TimerUtil();
    @Shadow
    @Nullable
    protected class_1735 field_2787;

    protected MixinHandledScreen(class_2561 title) {
        super(title);
    }

    @Shadow
    protected abstract void method_2383(class_1735 var1, int var2, int var3, class_1713 var4);

    @Inject(method={"drawMouseoverTooltip"}, at={@At(value="HEAD")})
    private void onDrawMouseoverTooltip(class_332 context, int x, int y, CallbackInfo ci) {
        boolean shiftPressed;
        if (this.field_2787 == null || !this.field_2787.method_7681()) {
            return;
        }
        long windowHandle = mc.method_22683().method_4490();
        boolean leftMousePressed = GLFW.glfwGetMouseButton((long)windowHandle, (int)0) == 1;
        boolean bl = shiftPressed = class_3675.method_15987((long)windowHandle, (int)340) || class_3675.method_15987((long)windowHandle, (int)344);
        if (Manager.FUNCTION_MANAGER.itemScroller != null && Manager.FUNCTION_MANAGER.itemScroller.state && leftMousePressed && shiftPressed && this.field_22787.field_1755 != null && this.timerUtil.hasTimeElapsed(Manager.FUNCTION_MANAGER.itemScroller.scroll.get().longValue()) && this.field_2787.method_7681()) {
            this.method_2383(this.field_2787, this.field_2787.field_7874, 0, class_1713.field_7794);
            this.timerUtil.reset();
        }
    }
}

