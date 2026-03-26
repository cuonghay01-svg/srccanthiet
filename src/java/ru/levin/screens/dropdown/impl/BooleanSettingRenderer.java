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
import ru.levin.manager.IMinecraft;
import ru.levin.manager.Manager;
import ru.levin.manager.fontManager.FontUtils;
import ru.levin.manager.fontManager.RenderFonts;
import ru.levin.manager.themeManager.StyleManager;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.screens.dropdown.DescriptionRenderQueue;
import ru.levin.screens.dropdown.SettingRenderer;
import ru.levin.util.color.ColorUtil;
import ru.levin.util.render.RenderUtil;
import ru.levin.util.render.Scissor;

public class BooleanSettingRenderer
implements SettingRenderer<BooleanSetting>,
IMinecraft {
    private static final int HEIGHT = 16;
    private static final int WIDTH = 22;
    private static final int SWITCH_HEIGHT = 12;
    private static final int KNOB_RADIUS = 8;
    private final Map<BooleanSetting, Float> toggleMap = new HashMap();
    private final Map<BooleanSetting, Float> scrollMap = new HashMap();

    @Override
    public int getHeight() {
        return 16;
    }

    @Override
    public void render(class_332 ctx, BooleanSetting setting, int x, int y, int width, int height) {
        boolean isHovered;
        float progress = ((Float)this.toggleMap.getOrDefault((Object)setting, (Object)Float.valueOf((float)(setting.get() ? 1.0f : 0.0f)))).floatValue();
        progress += ((setting.get() ? 1.0f : 0.0f) - progress) * 0.15f;
        this.toggleMap.put((Object)setting, (Object)Float.valueOf((float)progress));
        int switchX = x + width - 22 + 4;
        int switchY = y + 2 - 2;
        Color offColor = new Color(50, 50, 50, 200);
        int onColor = Manager.STYLE_MANAGER.getFirstColor();
        int bgColor = ColorUtil.interpolateColor(offColor.getRGB(), onColor, progress);
        RenderUtil.drawRoundedRect(ctx.method_51448(), (float)switchX, (float)switchY, 22.0f, 12.0f, 5.0f, bgColor);
        RenderUtil.drawCircle(ctx.method_51448(), (float)(switchX + 3) + 9.0f * progress + 4.0f, (float)switchY + 2.0f + 4.0f, 8.0f, Color.WHITE.getRGB());
        RenderFonts font = FontUtils.durman[13];
        String text = setting.getName();
        int textY = (int)((float)y + (16.0f - font.getHeight()) / 2.0f) - 2;
        float maxTextWidth = switchX - x - 4;
        float textWidth = font.getWidth(text);
        double scale = mc.method_22683().method_4495();
        double mX = BooleanSettingRenderer.mc.field_1729.method_1603() / scale;
        double mY = BooleanSettingRenderer.mc.field_1729.method_1604() / scale;
        float overflow = textWidth - maxTextWidth;
        float offset = ((Float)this.scrollMap.getOrDefault((Object)setting, (Object)Float.valueOf((float)0.0f))).floatValue();
        boolean textHovered = RenderUtil.isHovered((int)mX, (int)mY, x, textY - 1, maxTextWidth, font.getHeight() + 2.0f);
        offset = textHovered && overflow > 0.0f ? Math.min((float)(offset + 0.5f), (float)overflow) : Math.max((float)(offset - 0.5f), (float)0.0f);
        this.scrollMap.put((Object)setting, (Object)Float.valueOf((float)offset));
        Scissor.push();
        Scissor.setFromComponentCoordinates(x, textY - 1, maxTextWidth, font.getHeight() + 2.0f);
        font.drawLeftAligned(ctx.method_51448(), text, (float)x - offset, textY, Color.WHITE.getRGB());
        Scissor.pop();
        boolean bl = isHovered = mX >= (double)switchX && mX <= (double)(switchX + 22) && mY >= (double)switchY && mY <= (double)(switchY + 12);
        if (isHovered && setting.getDesc() != null && !setting.getDesc().isEmpty()) {
            DescriptionRenderQueue.add(setting.getDesc(), (float)mX + 6.0f, (float)mY + 6.0f);
        }
    }

    @Override
    public boolean mouseClicked(BooleanSetting setting, double mouseX, double mouseY, int button, int x, int y, int width, int height) {
        if (button != 0) {
            return false;
        }
        int switchX = x + width - 22 + 4;
        int switchY = y + 2 - 2;
        if (mouseX >= (double)switchX && mouseX <= (double)(switchX + 22) && mouseY >= (double)switchY && mouseY <= (double)(switchY + 12)) {
            setting.set(!setting.get());
            return true;
        }
        return false;
    }
}

