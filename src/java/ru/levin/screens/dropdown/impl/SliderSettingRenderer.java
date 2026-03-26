/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.awt.Color
 *  java.lang.Math
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Locale
 *  net.minecraft.class_332
 *  net.minecraft.class_4587
 */
package ru.levin.screens.dropdown.impl;

import java.awt.Color;
import java.util.Locale;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import ru.levin.manager.Manager;
import ru.levin.manager.fontManager.FontUtils;
import ru.levin.manager.fontManager.RenderFonts;
import ru.levin.manager.themeManager.StyleManager;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;
import ru.levin.screens.dropdown.SettingRenderer;
import ru.levin.util.render.RenderUtil;

public class SliderSettingRenderer
implements SettingRenderer<SliderSetting> {
    private static final int HEIGHT = 20;
    private static final int BAR_HEIGHT = 4;
    private static final int PADDING = 0;
    private static final float CIRCLE_RADIUS = 6.0f;
    private static final float CIRCLE_SCALE_MAX = 1.2f;
    private static final float CIRCLE_SCALE_MIN = 1.0f;
    private static final float SCALE_STEP = 0.05f;

    @Override
    public void render(class_332 ctx, SliderSetting setting, int x, int y, int width, int height) {
        int barWidth = width - 0;
        int barX = x + 0;
        int barY = y + height - 4 - 4;
        RenderUtil.drawRoundedRect(ctx.method_51448(), (float)barX, (float)barY, (float)barWidth, 4.0f, 1.0f, new Color(50, 50, 50, 180).getRGB());
        double increment = setting.getIncrement();
        double rawValue = setting.get().doubleValue();
        double roundedValue = (double)Math.round((double)(rawValue / increment)) * increment;
        double progress = (roundedValue - setting.getMin()) / (setting.getMax() - setting.getMin());
        int targetProgressWidth = (int)((double)barWidth * progress);
        if (setting.circlePos == -1.0) {
            setting.circlePos = targetProgressWidth;
        }
        setting.circlePos += ((double)targetProgressWidth - setting.circlePos) * 0.2;
        RenderUtil.drawRoundedRect(ctx.method_51448(), (float)barX, (float)barY, (float)((int)setting.circlePos), 4.0f, 1.0f, Manager.STYLE_MANAGER.getFirstColor());
        FontUtils.durman[13].drawLeftAligned(ctx.method_51448(), setting.getName(), x + 0, y + 2, Color.WHITE.getRGB());
        String valueText = this.formatValue(roundedValue, increment);
        int valueWidth = (int)FontUtils.durman[13].getWidth(valueText);
        FontUtils.durman[13].drawLeftAligned(ctx.method_51448(), valueText, x + width - valueWidth - 0, y + 2, Color.WHITE.getRGB());
        if (setting.dragging) {
            setting.circleScale += 0.05f;
            if (setting.circleScale > 1.2f) {
                setting.circleScale = 1.2f;
            }
        } else {
            setting.circleScale -= 0.05f;
            if (setting.circleScale < 1.0f) {
                setting.circleScale = 1.0f;
            }
        }
        float circleX = (float)barX + (float)setting.circlePos;
        float circleY = (float)barY + 2.0f;
        class_4587 matrices = ctx.method_51448();
        matrices.method_22903();
        matrices.method_46416(circleX, circleY, 0.0f);
        matrices.method_22905(setting.circleScale, setting.circleScale, 1.0f);
        matrices.method_46416(-circleX, -circleY, 0.0f);
        RenderUtil.drawCircle(matrices, circleX, circleY, 6.0f, Color.WHITE.getRGB());
        matrices.method_22909();
    }

    private String formatValue(double val, double increment) {
        if (increment >= 1.0) {
            return String.format((Locale)Locale.US, (String)"%d", (Object[])new Object[]{(long)val});
        }
        if (increment >= 0.1) {
            return String.format((Locale)Locale.US, (String)"%.1f", (Object[])new Object[]{val});
        }
        return String.format((Locale)Locale.US, (String)"%.2f", (Object[])new Object[]{val});
    }

    @Override
    public boolean mouseClicked(SliderSetting setting, double mouseX, double mouseY, int button, int x, int y, int width, int height) {
        if (button != 0) {
            return false;
        }
        int barX = x + 0;
        int barY = y + height - 4 - 4;
        int barWidth = width - 0;
        if (RenderUtil.isInRegion(mouseX, mouseY, (double)barX, (double)(barY - 3), (double)barWidth, 10.0)) {
            this.updateValue(setting, mouseX, barX, barWidth);
            setting.dragging = true;
            return true;
        }
        return false;
    }

    public void mouseReleased(SliderSetting setting) {
        setting.dragging = false;
    }

    public void mouseDragged(SliderSetting setting, double mouseX, int x, int width) {
        if (!setting.dragging) {
            return;
        }
        int barWidth = width - 0;
        int barX = x + 0;
        this.updateValue(setting, mouseX, barX, barWidth);
    }

    private void updateValue(SliderSetting setting, double mouseX, int barX, int barWidth) {
        double relX = mouseX - (double)barX;
        double percent = Math.min((double)Math.max((double)(relX / (double)barWidth), (double)0.0), (double)1.0);
        double newValue = setting.getMin() + percent * (setting.getMax() - setting.getMin());
        double increment = setting.getIncrement();
        newValue = (double)Math.round((double)(newValue / increment)) * increment;
        newValue = Math.min((double)Math.max((double)newValue, (double)setting.getMin()), (double)setting.getMax());
        setting.set(newValue);
    }

    @Override
    public int getHeight() {
        return 20;
    }
}

