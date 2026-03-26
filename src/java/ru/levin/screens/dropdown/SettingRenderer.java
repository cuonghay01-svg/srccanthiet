/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  net.minecraft.class_332
 */
package ru.levin.screens.dropdown;

import net.minecraft.class_332;
import ru.levin.modules.setting.Setting;

public interface SettingRenderer<T extends Setting> {
    public void render(class_332 var1, T var2, int var3, int var4, int var5, int var6);

    public boolean mouseClicked(T var1, double var2, double var4, int var6, int var7, int var8, int var9, int var10);

    default public boolean mouseReleased(T setting, double mouseX, double mouseY, int button, int x, int y, int width, int height) {
        return false;
    }

    default public boolean mouseScrolled(T setting, double mouseX, double mouseY, double scrollX, double scrollY, int x, int y, int width, int height) {
        return false;
    }

    default public boolean keyPressed(T setting, int keyCode, int scanCode, int modifiers) {
        return false;
    }

    default public boolean charTyped(T setting, char c, int modifiers) {
        return false;
    }

    default public boolean keyReleased(T setting, int keyCode, int scanCode, int modifiers) {
        return false;
    }

    default public void tick(T setting, float delta) {
    }

    public int getHeight();
}

