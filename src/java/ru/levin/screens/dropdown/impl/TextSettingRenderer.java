/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.awt.Color
 *  java.lang.Character
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  net.minecraft.class_332
 *  net.minecraft.class_4587
 */
package ru.levin.screens.dropdown.impl;

import java.awt.Color;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import ru.levin.manager.fontManager.FontUtils;
import ru.levin.manager.fontManager.RenderFonts;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.TextSetting;
import ru.levin.screens.dropdown.SettingRenderer;
import ru.levin.util.render.RenderUtil;
import ru.levin.util.render.Scissor;

public class TextSettingRenderer
implements SettingRenderer<TextSetting> {
    private static final int PADDING = 0;
    private static final int HORIZONTAL_PADDING = 6;
    private static final int VERTICAL_PADDING = 3;
    private static final int FIELD_RADIUS = 3;
    private static final int MIN_FIELD_WIDTH = 60;
    private static final int MAX_FIELD_WIDTH = 105;
    private long lastBlinkTime = 0L;
    private float scrollOffset = 0.0f;

    @Override
    public void render(class_332 ctx, TextSetting setting, int x, int y, int width, int height) {
        int fontSizeName = 13;
        int fontSizeField = 13;
        int nameHeight = (int)FontUtils.durman[fontSizeName].getHeight();
        FontUtils.durman[fontSizeName].drawLeftAligned(ctx.method_51448(), setting.getName(), x + 0, y, Color.WHITE.getRGB());
        String value = setting.getValue();
        int textWidth = (int)FontUtils.durman[fontSizeField].getWidth(value) + 12;
        int fieldWidth = Math.max((int)60, (int)Math.min((int)textWidth, (int)105));
        int fieldHeight = (int)(FontUtils.durman[fontSizeField].getHeight() + 6.0f);
        int fieldX = x + 0;
        int fieldY = y + nameHeight + 3;
        int bgColor = setting.isFocused() ? new Color(60, 60, 60, 200).getRGB() : new Color(40, 40, 40, 200).getRGB();
        RenderUtil.drawRoundedRect(ctx.method_51448(), (float)fieldX, (float)fieldY, (float)fieldWidth, (float)(fieldHeight - 1), 3.0f, bgColor);
        float targetScroll = 0.0f;
        int cursorX = (int)FontUtils.durman[fontSizeField].getWidth(value.substring(0, setting.getCursorPosition()));
        if (cursorX + 6 > fieldWidth) {
            targetScroll = fieldWidth - (cursorX + 6);
        } else if (cursorX + 6 < 0) {
            targetScroll = -cursorX + 6;
        }
        this.scrollOffset += (targetScroll - this.scrollOffset) * 0.2f;
        Scissor.push();
        Scissor.setFromComponentCoordinates(fieldX + 6, fieldY, fieldWidth - 12, fieldHeight);
        FontUtils.durman[fontSizeField].drawLeftAligned(ctx.method_51448(), value, (float)(fieldX + 6) + this.scrollOffset, (float)(fieldY + 3) - 0.6f, Color.WHITE.getRGB());
        Scissor.pop();
        if (setting.isFocused()) {
            long now = System.currentTimeMillis();
            if (now - this.lastBlinkTime > 500L) {
                setting.cursorVisible = !setting.cursorVisible;
                this.lastBlinkTime = now;
            }
            if (setting.cursorVisible) {
                float cursorPos = FontUtils.durman[fontSizeField].getWidth(value.substring(0, setting.getCursorPosition()));
                RenderUtil.drawRoundedRect(ctx.method_51448(), (float)(fieldX + 6) + cursorPos + this.scrollOffset, (float)(fieldY + 3), 1.0f, FontUtils.durman[fontSizeField].getHeight(), 0.0f, Color.WHITE.getRGB());
            }
        }
    }

    @Override
    public boolean mouseClicked(TextSetting setting, double mouseX, double mouseY, int button, int x, int y, int width, int height) {
        if (button != 0) {
            return false;
        }
        int fontSizeField = 13;
        int nameHeight = (int)FontUtils.durman[fontSizeField].getHeight();
        int fieldY = y + nameHeight + 2;
        String value = setting.getValue();
        int fieldWidth = Math.max((int)60, (int)Math.min((int)((int)FontUtils.durman[fontSizeField].getWidth(value) + 12), (int)105));
        int fieldHeight = (int)(FontUtils.durman[fontSizeField].getHeight() + 6.0f);
        int fieldX = x + 0;
        boolean inside = mouseX >= (double)fieldX && mouseX <= (double)(fieldX + fieldWidth) && mouseY >= (double)fieldY && mouseY <= (double)(fieldY + fieldHeight);
        setting.setFocused(inside);
        if (inside) {
            setting.setCursorPosition(value.length());
        }
        return inside;
    }

    @Override
    public boolean keyPressed(TextSetting setting, int keyCode, int scanCode, int modifiers) {
        if (!setting.isFocused()) {
            return false;
        }
        String value = setting.getValue();
        if (keyCode == 257) {
            setting.setFocused(false);
        } else {
            if (keyCode == 259 && setting.getCursorPosition() > 0) {
                value = value.substring(0, setting.getCursorPosition() - 1) + value.substring(setting.getCursorPosition());
                setting.setCursorPosition(setting.getCursorPosition() - 1);
                setting.setValue(value);
                return true;
            }
            if (keyCode == 261 && setting.getCursorPosition() < value.length()) {
                value = value.substring(0, setting.getCursorPosition()) + value.substring(setting.getCursorPosition() + 1);
                setting.setValue(value);
                return true;
            }
            if (keyCode == 263) {
                setting.setCursorPosition(Math.max((int)0, (int)(setting.getCursorPosition() - 1)));
            } else if (keyCode == 262) {
                setting.setCursorPosition(Math.min((int)value.length(), (int)(setting.getCursorPosition() + 1)));
            } else if (keyCode == 256) {
                setting.setFocused(false);
            }
        }
        return true;
    }

    @Override
    public boolean charTyped(TextSetting setting, char c, int modifiers) {
        if (!setting.isFocused() || Character.isISOControl((char)c)) {
            return false;
        }
        String value = setting.getValue();
        value = value.substring(0, setting.getCursorPosition()) + c + value.substring(setting.getCursorPosition());
        setting.setCursorPosition(setting.getCursorPosition() + 1);
        setting.setValue(value);
        return true;
    }

    @Override
    public int getHeight() {
        int fontSizeName = 13;
        int nameHeight = (int)FontUtils.durman[fontSizeName].getHeight();
        int fieldHeight = (int)(FontUtils.durman[13].getHeight() + 10.5f);
        return nameHeight + 2 + fieldHeight;
    }
}

