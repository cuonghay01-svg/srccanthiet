/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.awt.Color
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  net.minecraft.class_2350
 *  net.minecraft.class_2350$class_2352
 *  net.minecraft.class_332
 *  net.minecraft.class_4587
 */
package ru.levin.manager.notificationManager;

import java.awt.Color;
import net.minecraft.class_2350;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.fontManager.FontUtils;
import ru.levin.manager.fontManager.RenderFonts;
import ru.levin.manager.notificationManager.NotificationType;
import ru.levin.util.animations.Animation;
import ru.levin.util.animations.impl.DecelerateAnimation;
import ru.levin.util.color.ColorUtil;
import ru.levin.util.render.RenderUtil;

public class Notification
implements IMinecraft {
    private float x;
    private float y;
    private String name;
    private String desc;
    private NotificationType type;
    private long time = System.currentTimeMillis();
    public Animation animation = new DecelerateAnimation(500, 1.0, class_2350.class_2352.field_11056);
    public Animation animationy = new DecelerateAnimation(500, 1.0, class_2350.class_2352.field_11056);
    float alpha;
    int times;
    private float width;

    public Notification(NotificationType type, String name, String desc, int time) {
        this.type = type;
        this.name = name;
        this.desc = desc;
        this.times = time;
    }

    public float draw(class_332 context) {
        float widthName = FontUtils.durman[13].getWidth(this.name);
        float widthDesc = FontUtils.durman[12].getWidth(this.desc);
        this.width = Math.max((float)widthName, (float)widthDesc) + 40.0f;
        RenderUtil.drawRoundedRect(context.method_51448(), this.x, this.y, this.width, 24.0f, 4.0f, ColorUtil.reAlphaInt(ColorUtil.interpolateColor(new Color(17, 15, 28, 255).getRGB(), new Color(17, 15, 28, 255).getRGB(), 0.05f), (int)(170.0f * this.alpha)));
        RenderUtil.drawRoundedRect(context.method_51448(), this.x + 22.0f, this.y + 3.0f, 1.0f, 18.0f, 0.0f, ColorUtil.reAlphaInt(ColorUtil.interpolateColor(new Color(255, 255, 255, 255).getRGB(), new Color(255, 255, 255, 255).getRGB(), 0.05f), (int)(170.0f * this.alpha)));
        this.type.renderIcon(context.method_51448(), this.x + 3.5f, this.y + 4.0f, ColorUtil.rgba(255, 255, 255, (int)(240.0f * this.alpha)));
        FontUtils.durman[13].drawLeftAligned(context.method_51448(), this.name, this.x + 28.0f, this.y + 3.0f, ColorUtil.rgba(255, 255, 255, (int)(240.0f * this.alpha)));
        FontUtils.durman[12].drawLeftAligned(context.method_51448(), this.desc, this.x + 28.0f, this.y + 13.0f, ColorUtil.rgba(210, 210, 210, (int)(240.0f * this.alpha)));
        return 24.0f;
    }

    public float getWidth() {
        return this.width;
    }

    public float getX() {
        return this.x;
    }

    public float getY() {
        return this.y;
    }

    public void setX(float x) {
        this.x = x;
    }

    public void setY(float y) {
        this.y = y;
    }

    public String getName() {
        return this.name;
    }

    public String getDesc() {
        return this.desc;
    }

    public NotificationType getType() {
        return this.type;
    }

    public long getTime() {
        return this.time;
    }
}

