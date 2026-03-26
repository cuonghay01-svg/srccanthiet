/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.awt.Color
 *  java.lang.Float
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.HashMap
 *  java.util.Map
 *  net.minecraft.class_1041
 *  net.minecraft.class_310
 *  net.minecraft.class_312
 *  net.minecraft.class_332
 *  net.minecraft.class_4587
 */
package ru.levin.screens.dropdown.impl;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_1041;
import net.minecraft.class_310;
import net.minecraft.class_312;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import ru.levin.manager.ClientManager;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.fontManager.FontUtils;
import ru.levin.manager.fontManager.RenderFonts;
import ru.levin.modules.setting.BindSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.screens.dropdown.SettingRenderer;
import ru.levin.util.render.RenderUtil;
import ru.levin.util.render.Scissor;

public class BindSettingRenderer
implements SettingRenderer<BindSetting>,
IMinecraft {
    private static final int HEIGHT = 15;
    private static final int BUTTON_WIDTH = 12;
    private static final int BUTTON_HEIGHT = 12;
    private static final int BUTTON_RADIUS = 3;
    private static final int PADDING = 0;
    private final Map<BindSetting, Float> nameScrollOffsetMap = new HashMap();

    @Override
    public void render(class_332 ctx, BindSetting setting, int x, int y, int width, int height) {
        String displayText;
        if (setting.isBinding()) {
            long dots = System.currentTimeMillis() / 400L % 4L;
            displayText = "Binding" + ".".repeat((int)dots);
        } else {
            displayText = setting.getKey() != -1 ? ClientManager.getKey(setting.getKey()) : "NONE";
        }
        int fontSizeName = 13;
        int fontSizeButton = 13;
        int textWidthButton = (int)FontUtils.durman[fontSizeButton].getWidth(displayText);
        int paddingButton = 10;
        int buttonWidth = Math.max((int)12, (int)(textWidthButton + paddingButton));
        int buttonHeight = 12;
        int buttonX = x + width - buttonWidth - 0;
        int buttonY = y + (15 - buttonHeight) / 2;
        int nameAreaX = x + 0;
        int nameAreaWidth = buttonX - nameAreaX - 4;
        String name = setting.getName();
        float nameTextWidth = FontUtils.durman[fontSizeName].getWidth(name);
        double mouseX = BindSettingRenderer.mc.field_1729.method_1603() / mc.method_22683().method_4495();
        double mouseY = BindSettingRenderer.mc.field_1729.method_1604() / mc.method_22683().method_4495();
        boolean hoveredNameArea = RenderUtil.isInRegion(mouseX, mouseY, (double)nameAreaX, (double)y, (double)nameAreaWidth, 15.0);
        float scrollOffset = ((Float)this.nameScrollOffsetMap.getOrDefault((Object)setting, (Object)Float.valueOf((float)0.0f))).floatValue();
        float overflow = nameTextWidth - (float)nameAreaWidth;
        scrollOffset = hoveredNameArea && overflow > 0.0f ? Math.min((float)(scrollOffset + 1.0f), (float)overflow) : Math.max((float)(scrollOffset - 1.0f), (float)0.0f);
        this.nameScrollOffsetMap.put((Object)setting, (Object)Float.valueOf((float)scrollOffset));
        Scissor.push();
        Scissor.setFromComponentCoordinates(nameAreaX, (float)y + (15.0f - FontUtils.durman[fontSizeName].getHeight()) / 2.0f - 1.0f, nameAreaWidth, FontUtils.durman[fontSizeName].getHeight() + 2.0f);
        FontUtils.durman[fontSizeName].drawLeftAligned(ctx.method_51448(), name, (float)nameAreaX - scrollOffset, (float)y + (15.0f - FontUtils.durman[fontSizeName].getHeight()) / 2.0f, Color.WHITE.getRGB());
        Scissor.pop();
        RenderUtil.drawRoundedRect(ctx.method_51448(), (float)buttonX, (float)buttonY, (float)buttonWidth, (float)buttonHeight, 3.0f, new Color(40, 40, 40, 200).getRGB());
        FontUtils.durman[fontSizeButton].centeredDraw(ctx.method_51448(), displayText, (float)buttonX + (float)buttonWidth / 2.0f, (float)buttonY + ((float)buttonHeight - FontUtils.durman[fontSizeButton].getHeight()) / 2.0f, Color.WHITE.getRGB());
    }

    @Override
    public boolean mouseClicked(BindSetting setting, double mouseX, double mouseY, int button, int x, int y, int width, int height) {
        int paddingButton;
        int buttonY;
        int buttonHeight;
        if (button != 0) {
            return false;
        }
        int fontSizeButton = 13;
        String displayText = setting.isBinding() ? "Binding" : (setting.getKey() != -1 ? ClientManager.getKey(setting.getKey()) : "NONE");
        int textWidthButton = (int)FontUtils.durman[fontSizeButton].getWidth(displayText);
        int buttonWidth = Math.max((int)12, (int)(textWidthButton + (paddingButton = 10)));
        int buttonX = x + width - buttonWidth - 0;
        if (RenderUtil.isInRegion(mouseX, mouseY, (double)buttonX, (double)(buttonY = y + (15 - (buttonHeight = 12)) / 2), (double)buttonWidth, (double)buttonHeight)) {
            setting.setBinding(!setting.isBinding());
            return true;
        }
        return false;
    }

    @Override
    public int getHeight() {
        return 15;
    }
}

