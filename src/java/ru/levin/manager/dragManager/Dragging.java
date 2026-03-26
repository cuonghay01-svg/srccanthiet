/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.Expose
 *  com.google.gson.annotations.SerializedName
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.Collection
 *  java.util.LinkedHashMap
 *  net.minecraft.class_1041
 *  net.minecraft.class_310
 *  net.minecraft.class_3532
 *  net.minecraft.class_408
 *  net.minecraft.class_437
 *  net.minecraft.class_4587
 *  org.lwjgl.glfw.GLFW
 */
package ru.levin.manager.dragManager;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.Collection;
import java.util.LinkedHashMap;
import net.minecraft.class_1041;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_408;
import net.minecraft.class_437;
import net.minecraft.class_4587;
import org.lwjgl.glfw.GLFW;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.dragManager.DragManager;
import ru.levin.manager.fontManager.FontUtils;
import ru.levin.manager.fontManager.RenderFonts;
import ru.levin.modules.Function;
import ru.levin.util.render.RenderUtil;

public class Dragging {
    private static final int SNAP_DISTANCE = 10;
    private static final float FADE_SPEED = 0.01f;
    private static final float DRAG_SMOOTHNESS = 0.1f;
    @Expose
    @SerializedName(value="x")
    private float xPos;
    @Expose
    @SerializedName(value="y")
    private float yPos;
    public float initialXVal;
    public float initialYVal;
    private float startX;
    private float startY;
    private boolean dragging;
    private float width;
    private float height;
    private int defaultX;
    private int defaultY;
    @Expose
    @SerializedName(value="name")
    private final String name;
    private final Function function;
    private float borderAlpha = 0.0f;
    private float borderScale = 0.0f;
    private float guideAlpha = 0.0f;
    private float tipAlpha = 0.0f;
    public float targetX;
    public float targetY;
    private long lastTime = System.currentTimeMillis();

    public Dragging(Function function, String name, float initialXVal, float initialYVal) {
        this.function = function;
        this.name = name;
        this.xPos = initialXVal;
        this.yPos = initialYVal;
        this.initialXVal = initialXVal;
        this.initialYVal = initialYVal;
        this.targetX = initialXVal;
        this.targetY = initialYVal;
        this.defaultX = (int)initialXVal;
        this.defaultY = (int)initialYVal;
        DragManager.draggables.put((Object)name, (Object)this);
    }

    public int getDefaultX() {
        return this.defaultX;
    }

    public int getDefaultY() {
        return this.defaultY;
    }

    public float getX() {
        return this.xPos;
    }

    public void setX(float x) {
        this.xPos = x;
        this.targetX = x;
    }

    public float getY() {
        return this.yPos;
    }

    public void setY(float y) {
        this.yPos = y;
        this.targetY = y;
    }

    public float getWidth() {
        return this.width;
    }

    public void setWidth(float width) {
        this.width = width;
    }

    public float getHeight() {
        return this.height;
    }

    public void setHeight(float height) {
        this.height = height;
    }

    public String getName() {
        return this.name;
    }

    public Function getModule() {
        return this.function;
    }

    public void onDraw(double mouseX, double mouseY, class_1041 window) {
        boolean isShiftDown;
        double scaledMouseX = mouseX;
        double scaledMouseY = mouseY;
        long windowHandle = IMinecraft.mc.method_22683().method_4490();
        boolean bl = isShiftDown = GLFW.glfwGetKey((long)windowHandle, (int)340) == 1;
        if (this.dragging) {
            float newX = (float)(scaledMouseX - (double)this.startX);
            float newY = (float)(scaledMouseY - (double)this.startY);
            float screenWidth = window.method_4486();
            float screenHeight = window.method_4502();
            float screenCenterX = screenWidth / 2.0f;
            float screenCenterY = screenHeight / 2.0f;
            if (isShiftDown) {
                if (Math.abs((float)(newX + this.width / 2.0f - screenCenterX)) <= 10.0f) {
                    newX = screenCenterX - this.width / 2.0f;
                }
                if (Math.abs((float)(newY + this.height / 2.0f - screenCenterY)) <= 10.0f) {
                    newY = screenCenterY - this.height / 2.0f;
                }
                for (Dragging other : DragManager.draggables.values()) {
                    if (other == this) continue;
                    float otherCenterX = other.getX() + other.width / 2.0f;
                    float otherCenterY = other.getY() + other.height / 2.0f;
                    if (Math.abs((float)(newX + this.width / 2.0f - otherCenterX)) <= 10.0f) {
                        newX = otherCenterX - this.width / 2.0f;
                    }
                    if (!(Math.abs((float)(newY + this.height / 2.0f - otherCenterY)) <= 10.0f)) continue;
                    newY = otherCenterY - this.height / 2.0f;
                }
            }
            this.targetX = Math.max((float)0.0f, (float)Math.min((float)newX, (float)(screenWidth - this.width)));
            this.targetY = Math.max((float)0.0f, (float)Math.min((float)newY, (float)(screenHeight - this.height)));
        }
        this.xPos += (this.targetX - this.xPos) * 0.1f;
        this.yPos += (this.targetY - this.yPos) * 0.1f;
        this.borderAlpha = this.dragging ? Math.min((float)(this.borderAlpha + 0.01f), (float)1.0f) : Math.max((float)(this.borderAlpha - 0.01f), (float)0.0f);
        float targetExpand = this.dragging ? 4.0f : 0.0f;
        this.borderScale += (targetExpand - this.borderScale) * 0.1f;
        if (this.borderAlpha > 0.0f) {
            int alphaColor = (int)(this.borderAlpha * 255.0f) << 24 | 16777215;
            float drawX = this.xPos - this.borderScale / 2.0f;
            float drawY = this.yPos - this.borderScale / 2.0f;
            float drawWidth = this.width + this.borderScale;
            float drawHeight = this.height + this.borderScale;
            RenderUtil.drawRoundedBorder(new class_4587(), drawX, drawY, drawWidth, drawHeight, 3.0f, 0.01f, alphaColor);
        }
        float targetTipAlpha = this.dragging ? 1.0f : 0.0f;
        this.tipAlpha += (targetTipAlpha - this.tipAlpha) * 0.1f;
        this.tipAlpha = class_3532.method_15363((float)this.tipAlpha, (float)0.0f, (float)1.0f);
        if (this.tipAlpha > 0.0f) {
            int color = (int)(this.tipAlpha * 255.0f) << 24 | 16777215;
            class_4587 matrix = new class_4587();
            String tip = "Shift - \u0447\u0442\u043e\u0431\u044b \u043f\u0440\u0438\u043b\u0435\u043f\u0438\u0442\u044c \u043a \u0441\u0435\u0442\u043a\u0435";
            FontUtils.durman[12].centeredDraw(matrix, tip, this.xPos + this.width / 2.0f, this.yPos + this.height + 4.0f, color);
        }
    }

    public void renderGuides(class_1041 window) {
        long now = System.currentTimeMillis();
        float delta = (float)(now - this.lastTime) / 16.666f;
        this.lastTime = now;
        float targetAlpha = this.dragging ? 1.0f : 0.0f;
        this.guideAlpha += (targetAlpha - this.guideAlpha) * 1.2f * delta;
        this.guideAlpha = class_3532.method_15363((float)this.guideAlpha, (float)0.0f, (float)1.0f);
        if (this.guideAlpha <= 0.0f) {
            return;
        }
        float screenWidth = window.method_4486();
        float screenHeight = window.method_4502();
        float screenCenterX = screenWidth / 2.0f;
        float screenCenterY = screenHeight / 2.0f;
        int alphaColor = (int)(this.guideAlpha * 255.0f) << 24 | 16777215;
        RenderUtil.drawLine(screenCenterX, 0.0f, screenCenterX, screenHeight, alphaColor);
        RenderUtil.drawLine(0.0f, screenCenterY, screenWidth, screenCenterY, alphaColor);
        for (Dragging other : DragManager.draggables.values()) {
            if (other == this) continue;
            float otherCenterX = other.getX() + other.width / 2.0f;
            float otherCenterY = other.getY() + other.height / 2.0f;
            if (Math.abs((float)(this.xPos + this.width / 2.0f - otherCenterX)) < 10.0f) {
                RenderUtil.drawLine(otherCenterX, 0.0f, otherCenterX, screenHeight, alphaColor);
            }
            if (!(Math.abs((float)(this.yPos + this.height / 2.0f - otherCenterY)) < 10.0f)) continue;
            RenderUtil.drawLine(0.0f, otherCenterY, screenWidth, otherCenterY, alphaColor);
        }
    }

    public boolean onClick(double mouseX, double mouseY, int button) {
        if (!(IMinecraft.mc.field_1755 instanceof class_408)) {
            return false;
        }
        float scaledMouseX = (float)mouseX;
        float scaledMouseY = (float)mouseY;
        if (button == 0 && RenderUtil.isInRegion((double)((int)scaledMouseX), (double)((int)scaledMouseY), this.xPos, this.yPos, this.width, this.height)) {
            this.dragging = true;
            this.startX = scaledMouseX - this.xPos;
            this.startY = scaledMouseY - this.yPos;
            return true;
        }
        return false;
    }

    public void onRelease(int button) {
        if (button == 0) {
            this.dragging = false;
        }
    }
}

