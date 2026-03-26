/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.awt.Color
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 *  net.minecraft.class_332
 *  net.minecraft.class_4587
 */
package ru.levin.screens.dropdown;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import ru.levin.manager.fontManager.FontUtils;
import ru.levin.manager.fontManager.RenderFonts;
import ru.levin.util.render.RenderUtil;

public class DescriptionRenderQueue {
    private static final List<QueuedDescription> DESCRIPTIONS = new ArrayList();

    public static void add(String text, float x, float y) {
        if (text == null || text.isEmpty()) {
            return;
        }
        DESCRIPTIONS.add((Object)new QueuedDescription(text, x, y));
    }

    public static void renderAll(class_332 context) {
        for (QueuedDescription desc : DESCRIPTIONS) {
            float width = FontUtils.durman[14].getWidth(desc.text) + 8.0f;
            float height = 12.0f;
            RenderUtil.drawRoundedRect(context.method_51448(), desc.x, desc.y, width, 12.0f, 2.0f, new Color(0, 0, 0, 255).getRGB());
            FontUtils.durman[14].drawLeftAligned(context.method_51448(), desc.text, desc.x + 4.0f, desc.y + 1.5f, Color.WHITE.getRGB());
        }
        DESCRIPTIONS.clear();
    }

    private static class QueuedDescription {
        final String text;
        final float x;
        final float y;

        QueuedDescription(String text, float x, float y) {
            this.text = text;
            this.x = x;
            this.y = y;
        }
    }

}

