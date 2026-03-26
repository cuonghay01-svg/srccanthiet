/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.awt.Color
 *  java.lang.Float
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.List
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
import java.util.List;
import java.util.Map;
import net.minecraft.class_1041;
import net.minecraft.class_310;
import net.minecraft.class_312;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.Manager;
import ru.levin.manager.fontManager.FontUtils;
import ru.levin.manager.fontManager.RenderFonts;
import ru.levin.manager.themeManager.StyleManager;
import ru.levin.modules.setting.MultiSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.screens.dropdown.SettingRenderer;
import ru.levin.util.color.ColorUtil;
import ru.levin.util.render.RenderUtil;
import ru.levin.util.render.Scissor;

public class MultiSettingRenderer
implements SettingRenderer<MultiSetting>,
IMinecraft {
    private static final int TITLE_HEIGHT = 14;
    private static final int MODS_Y_OFFSET = 1;
    private static final int BOX_HEIGHT = 12;
    private static final int LINE_SPACING = 2;
    private static final int PADDING_HORIZONTAL = 3;
    private static final int START_X_OFFSET = 0;
    private final Map<String, Float> scrollOffsets = new HashMap();
    private final Map<String, Float> hoverProgress = new HashMap();

    public int getHeight(MultiSetting setting, int width) {
        int lineHeight = 14;
        int currentX = 0;
        int lines = 1;
        for (String mode : setting.getAvailableModes()) {
            int textWidth = (int)FontUtils.durman[13].getWidth(mode);
            int boxWidth = textWidth + 6;
            if (currentX + boxWidth > width) {
                currentX = 0;
                ++lines;
            }
            currentX += boxWidth + 4;
        }
        return 14 + lines * lineHeight;
    }

    @Override
    public int getHeight() {
        return 28;
    }

    @Override
    public void render(class_332 ctx, MultiSetting setting, int x, int y, int width, int height) {
        double mouseX = MultiSettingRenderer.mc.field_1729.method_1603() / mc.method_22683().method_4495();
        double mouseY = MultiSettingRenderer.mc.field_1729.method_1604() / mc.method_22683().method_4495();
        FontUtils.durman[13].drawLeftAligned(ctx.method_51448(), setting.getName(), x, y, Color.WHITE.getRGB());
        String counter = setting.getAllSelected() + "/" + setting.getAvailableModes().size();
        float counterWidth = FontUtils.durman[13].getWidth(counter);
        FontUtils.durman[13].drawLeftAligned(ctx.method_51448(), counter, (float)(x + width) - counterWidth - 2.0f, y, new Color(180, 180, 180).getRGB());
        int startX = x + 0;
        int spacing = 4;
        int lineHeight = 14;
        int currentX = startX;
        int currentY = y + 14 - 1;
        for (String mode : setting.getAvailableModes()) {
            int textWidth = (int)FontUtils.durman[13].getWidth(mode);
            int boxWidth = textWidth + 6;
            if (currentX + boxWidth > x + width) {
                currentX = startX;
                currentY += lineHeight;
            }
            boolean selected = setting.get(mode);
            boolean hovered = RenderUtil.isInRegion(mouseX, mouseY, (double)currentX, (double)currentY, (double)boxWidth, 12.0);
            float hoverProg = ((Float)this.hoverProgress.getOrDefault((Object)mode, (Object)Float.valueOf((float)0.0f))).floatValue();
            hoverProg = selected ? 1.0f : (hoverProg += (hovered ? 1.0f : 0.0f - hoverProg) * 0.08f);
            this.hoverProgress.put((Object)mode, (Object)Float.valueOf((float)hoverProg));
            Color baseColor = new Color(30, 30, 30, 180);
            int selectedColor = Manager.STYLE_MANAGER.getFirstColor();
            int bgColor = selected ? selectedColor : baseColor.getRGB();
            Color baseTextColor = new Color(200, 200, 200);
            Color hoverTextColor = Color.WHITE;
            int textColor = ColorUtil.interpolateColor(baseTextColor.getRGB(), hoverTextColor.getRGB(), hoverProg);
            RenderUtil.drawRoundedRect(ctx.method_51448(), (float)currentX, (float)currentY, (float)boxWidth, 12.0f, 1.0f, bgColor);
            float maxTextWidth = boxWidth - 6;
            float overflow = (float)textWidth - maxTextWidth;
            float offset = ((Float)this.scrollOffsets.getOrDefault((Object)mode, (Object)Float.valueOf((float)0.0f))).floatValue();
            offset = hovered && overflow > 0.0f ? Math.min((float)(offset + 0.5f), (float)overflow) : Math.max((float)(offset - 0.5f), (float)0.0f);
            this.scrollOffsets.put((Object)mode, (Object)Float.valueOf((float)offset));
            Scissor.push();
            Scissor.setFromComponentCoordinates(currentX + 3, currentY, maxTextWidth, 12.0);
            FontUtils.durman[13].drawLeftAligned(ctx.method_51448(), mode, (float)(currentX + 3) - offset, (float)currentY + (12.0f - FontUtils.durman[13].getHeight()) / 2.0f, textColor);
            Scissor.pop();
            currentX += boxWidth + spacing;
        }
    }

    @Override
    public boolean mouseClicked(MultiSetting setting, double mouseX, double mouseY, int button, int x, int y, int width, int height) {
        if (button != 0) {
            return false;
        }
        int startX = x + 0;
        int spacing = 4;
        int lineHeight = 14;
        int currentX = startX;
        int currentY = y + 14 - 1;
        for (String mode : setting.getAvailableModes()) {
            int textWidth = (int)FontUtils.durman[13].getWidth(mode);
            int boxWidth = textWidth + 6;
            if (currentX + boxWidth > x + width) {
                currentX = startX;
                currentY += lineHeight;
            }
            if (RenderUtil.isInRegion(mouseX, mouseY, (double)currentX, (double)currentY, (double)boxWidth, 12.0)) {
                setting.toggle(mode);
                return true;
            }
            currentX += boxWidth + spacing;
        }
        return false;
    }
}

