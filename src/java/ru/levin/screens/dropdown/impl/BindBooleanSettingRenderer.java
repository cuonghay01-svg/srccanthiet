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
import ru.levin.manager.Manager;
import ru.levin.manager.fontManager.FontUtils;
import ru.levin.manager.fontManager.RenderFonts;
import ru.levin.manager.themeManager.StyleManager;
import ru.levin.modules.setting.BindBooleanSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.screens.dropdown.DescriptionRenderQueue;
import ru.levin.screens.dropdown.SettingRenderer;
import ru.levin.util.color.ColorUtil;
import ru.levin.util.render.RenderUtil;
import ru.levin.util.render.Scissor;

public class BindBooleanSettingRenderer
implements SettingRenderer<BindBooleanSetting>,
IMinecraft {
    private static final int HEIGHT = 16;
    private static final int SWITCH_WIDTH = 22;
    private static final int SWITCH_HEIGHT = 12;
    private final Map<BindBooleanSetting, Float> toggleProgressMap = new HashMap();
    private final Map<BindBooleanSetting, Float> scrollOffsetMap = new HashMap();
    private final Map<BindBooleanSetting, Float> bindBoxProgressMap = new HashMap();

    @Override
    public int getHeight() {
        return 16;
    }

    @Override
    public void render(class_332 ctx, BindBooleanSetting setting, int x, int y, int width, int height) {
        boolean isHovered;
        float progress = ((Float)this.toggleProgressMap.getOrDefault((Object)setting, (Object)Float.valueOf((float)(setting.get() ? 1.0f : 0.0f)))).floatValue();
        float target = setting.get() ? 1.0f : 0.0f;
        progress += (target - progress) * 0.15f;
        this.toggleProgressMap.put((Object)setting, (Object)Float.valueOf((float)progress));
        double mouseX = BindBooleanSettingRenderer.mc.field_1729.method_1603() / mc.method_22683().method_4495();
        double mouseY = BindBooleanSettingRenderer.mc.field_1729.method_1604() / mc.method_22683().method_4495();
        if (setting.expanded) {
            String dots;
            float bindBoxProgress = ((Float)this.bindBoxProgressMap.getOrDefault((Object)setting, (Object)Float.valueOf((float)0.0f))).floatValue();
            if ((bindBoxProgress += (1.0f - bindBoxProgress) * 0.2f) > 0.99f) {
                bindBoxProgress = 1.0f;
            }
            this.bindBoxProgressMap.put((Object)setting, (Object)Float.valueOf((float)bindBoxProgress));
            long now = System.currentTimeMillis();
            if (now - setting.lastDotUpdate >= 400L) {
                setting.dotState = (setting.dotState + 1) % 4;
                setting.lastDotUpdate = now;
            }
            String string = dots = setting.isListeningForBind() ? ".".repeat(setting.dotState) : "";
            String displayText = setting.isListeningForBind() ? "Binding" + dots : (setting.getBindKey() != -1 ? ClientManager.getKey(setting.getBindKey()) : "NONE" + dots);
            float textWidth = FontUtils.durman[13].getWidth(displayText);
            int bindBoxWidth = (int)(10.0f + textWidth);
            int bindBoxHeight = 14;
            int bindBoxTargetX = x - 2;
            int bindBoxY = y + (16 - bindBoxHeight) / 2;
            int bindBoxX = (int)((float)bindBoxTargetX - (float)(bindBoxWidth + 10) * (1.0f - bindBoxProgress));
            RenderUtil.drawRoundedRect(ctx.method_51448(), (float)bindBoxX, (float)bindBoxY, (float)bindBoxWidth, (float)bindBoxHeight, 3.0f, new Color(40, 40, 40, 200).getRGB());
            float maxTextWidth = bindBoxWidth - 10;
            boolean isTextHovered = RenderUtil.isInRegion(mouseX, mouseY, (double)bindBoxX, (double)bindBoxY, (double)bindBoxWidth, (double)bindBoxHeight);
            float offset = ((Float)this.scrollOffsetMap.getOrDefault((Object)setting, (Object)Float.valueOf((float)0.0f))).floatValue();
            float overflow = textWidth - maxTextWidth;
            offset = isTextHovered && overflow > 0.0f ? Math.min((float)(offset + 0.1f), (float)overflow) : Math.max((float)(offset - 0.1f), (float)0.0f);
            this.scrollOffsetMap.put((Object)setting, (Object)Float.valueOf((float)offset));
            FontUtils.durman[13].drawLeftAligned(ctx.method_51448(), displayText, (float)(bindBoxX + 5) - offset, (float)bindBoxY + ((float)bindBoxHeight - FontUtils.durman[13].getHeight()) / 2.0f, Color.WHITE.getRGB());
            int closeSize = 12;
            int paddingRightClose = 8;
            int closeX = x + width - closeSize - paddingRightClose + 10;
            int closeY = bindBoxY + (bindBoxHeight - closeSize) / 2 - 1;
            RenderUtil.drawTexture(ctx.method_51448(), "images/gui/fl.png", closeX, closeY, closeSize, closeSize, 0.0f, Color.RED.getRGB());
            return;
        }
        float bindBoxProgress = ((Float)this.bindBoxProgressMap.getOrDefault((Object)setting, (Object)Float.valueOf((float)0.0f))).floatValue();
        if ((bindBoxProgress += (0.0f - bindBoxProgress) * 0.2f) < 0.01f) {
            bindBoxProgress = 0.0f;
        }
        this.bindBoxProgressMap.put((Object)setting, (Object)Float.valueOf((float)bindBoxProgress));
        int switchX = x + width - 22 + 4;
        int switchY = y + 2 - 2;
        Color offColor = new Color(50, 50, 50, 200);
        int onColor = Manager.STYLE_MANAGER.getFirstColor();
        int bgColor = ColorUtil.interpolateColor(offColor.getRGB(), onColor, progress);
        RenderUtil.drawRoundedRect(ctx.method_51448(), (float)switchX, (float)switchY, 22.0f, 12.0f, 5.0f, bgColor);
        int knobRadius = 8;
        float knobX = (float)(switchX + 3) + (float)(22 - knobRadius - 5) * progress;
        float knobY = (float)switchY + (float)(12 - knobRadius) / 2.0f;
        RenderUtil.drawCircle(ctx.method_51448(), knobX + (float)knobRadius / 2.0f, knobY + (float)knobRadius / 2.0f, knobRadius, Color.WHITE.getRGB());
        int textX = x;
        int textY = (int)((float)y + (16.0f - FontUtils.durman[13].getHeight()) / 2.0f) - 2;
        String text = setting.getName();
        float textWidth = FontUtils.durman[13].getWidth(text);
        float maxTextWidth = switchX - textX - 15;
        float overflow = textWidth - maxTextWidth;
        boolean shouldScroll = RenderUtil.isInRegion(mouseX, mouseY, (double)x, (double)y, (double)width, (double)height) && overflow > 0.0f;
        float offset = ((Float)this.scrollOffsetMap.getOrDefault((Object)setting, (Object)Float.valueOf((float)0.0f))).floatValue();
        offset = shouldScroll ? Math.min((float)(offset + 0.5f), (float)overflow) : Math.max((float)(offset - 0.5f), (float)0.0f);
        this.scrollOffsetMap.put((Object)setting, (Object)Float.valueOf((float)offset));
        Scissor.push();
        Scissor.setFromComponentCoordinates(textX, textY - 1, maxTextWidth, FontUtils.durman[13].getHeight() + 2.0f);
        FontUtils.durman[13].drawLeftAligned(ctx.method_51448(), text, (float)textX - offset, textY, Color.WHITE.getRGB());
        Scissor.pop();
        FontUtils.iconsWex[24].centeredDraw(ctx.method_51448(), "H", x + width - 25, (float)y + 8.0f - 6.0f, Color.WHITE.getRGB());
        double scale = mc.method_22683().method_4495();
        double mX = BindBooleanSettingRenderer.mc.field_1729.method_1603() / scale;
        double mY = BindBooleanSettingRenderer.mc.field_1729.method_1604() / scale;
        boolean bl = isHovered = mX >= (double)switchX && mX <= (double)(switchX + 22) && mY >= (double)switchY && mY <= (double)(switchY + 12);
        if (isHovered && setting.getDesc() != null && !setting.getDesc().isEmpty()) {
            DescriptionRenderQueue.add(setting.getDesc(), (float)mX + 6.0f, (float)mY + 6.0f);
        }
    }

    @Override
    public boolean mouseClicked(BindBooleanSetting setting, double mouseX, double mouseY, int button, int x, int y, int width, int height) {
        if (button != 0) {
            return false;
        }
        int switchX = x + width - 22 + 4;
        int switchY = y + 2 - 2;
        if (!setting.expanded && RenderUtil.isInRegion(mouseX, mouseY, (double)switchX, (double)switchY, 22.0, 12.0)) {
            setting.set(!setting.get());
            return true;
        }
        int gearSize = 16;
        int gearX = x + width - 25 - gearSize / 2;
        int gearY = y + 8 - gearSize / 2 - 2;
        if (RenderUtil.isInRegion(mouseX, mouseY, (double)gearX, (double)gearY, (double)gearSize, (double)gearSize)) {
            setting.expanded = true;
            setting.setListeningForBind(false);
            return true;
        }
        if (setting.expanded) {
            int bindBoxHeight;
            int bindBoxY;
            float bindBoxProgress = ((Float)this.bindBoxProgressMap.getOrDefault((Object)setting, (Object)Float.valueOf((float)1.0f))).floatValue();
            int bindBoxTargetX = x - 2;
            float textWidth = FontUtils.durman[13].getWidth(setting.isListeningForBind() ? "Binding" : (setting.getBindKey() != -1 ? ClientManager.getKey(setting.getBindKey()) : "NONE"));
            int bindBoxWidth = (int)(10.0f + textWidth);
            int bindBoxX = (int)((float)bindBoxTargetX - (float)(bindBoxWidth + 10) * (1.0f - bindBoxProgress));
            if (RenderUtil.isInRegion(mouseX, mouseY, (double)bindBoxX, (double)(bindBoxY = y + (16 - (bindBoxHeight = 14)) / 2 - 2), (double)bindBoxWidth, (double)bindBoxHeight)) {
                setting.setListeningForBind(true);
                return true;
            }
            int closeSize = 12;
            int paddingRightClose = 8;
            int closeX = x + width - closeSize - paddingRightClose + 10;
            int closeY = bindBoxY + (bindBoxHeight - closeSize) / 2 - 2;
            if (RenderUtil.isInRegion(mouseX, mouseY, (double)closeX, (double)closeY, (double)closeSize, (double)closeSize)) {
                setting.expanded = false;
                setting.setListeningForBind(false);
                return true;
            }
        }
        return false;
    }
}

