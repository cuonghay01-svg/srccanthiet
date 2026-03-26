/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.awt.Color
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  net.minecraft.class_2561
 *  net.minecraft.class_310
 *  net.minecraft.class_315
 *  net.minecraft.class_332
 *  net.minecraft.class_429
 *  net.minecraft.class_437
 *  net.minecraft.class_4587
 *  net.minecraft.class_500
 *  net.minecraft.class_526
 */
package ru.levin.screens.mainmenu;

import java.awt.Color;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_332;
import net.minecraft.class_429;
import net.minecraft.class_437;
import net.minecraft.class_4587;
import net.minecraft.class_500;
import net.minecraft.class_526;
import ru.levin.manager.fontManager.FontUtils;
import ru.levin.manager.fontManager.RenderFonts;
import ru.levin.screens.altmanager.AltManager;
import ru.levin.util.color.ColorUtil;
import ru.levin.util.render.RenderUtil;

public class MainMenu
extends class_437 {
    private Button singleplayerButton;
    private Button multiplayerButton;
    private Button altmanagerButton;
    private CombinedButton optionsQuitButton;
    private final String title = "ExosWare 1.21.4";
    private int shakeTime = 0;
    private float shakeOffsetY = 0.0f;

    public MainMenu() {
        super((class_2561)class_2561.method_43470((String)"Custom Main Menu"));
    }

    protected void method_25426() {
        int buttonWidth = 200;
        int buttonHeight = 30;
        this.singleplayerButton = new Button(this, "Singleplayer", 0, 0, buttonWidth, buttonHeight);
        this.multiplayerButton = new Button(this, "Multiplayer", 0, 0, buttonWidth, buttonHeight);
        this.altmanagerButton = new Button(this, "AltManager", 0, 0, buttonWidth, buttonHeight);
        this.optionsQuitButton = new CombinedButton(this, 0, 0, buttonWidth, buttonHeight, "Options", "Quit");
    }

    public void method_25394(class_332 context, int mouseX, int mouseY, float delta) {
        int centerX;
        RenderUtil.drawRoundedRect(context.method_51448(), -1.0f, -1.0f, (float)(this.field_22789 + 2), (float)(this.field_22790 + 2), 4.0f, new Color(27, 27, 27, 255).getRGB());
        if (this.shakeTime > 0) {
            --this.shakeTime;
            this.shakeOffsetY = (float)(Math.sin((double)((double)this.shakeTime * 0.5)) * 3.0);
        } else {
            this.shakeOffsetY = 0.0f;
        }
        int titleWidth = (int)FontUtils.sf_bold[54].getWidth("ExosWare 1.21.4");
        float titleX = (float)(this.field_22789 - titleWidth) / 2.0f;
        float titleBaseY = (float)this.field_22790 / 5.0f;
        float titleY = titleBaseY + this.shakeOffsetY;
        float time = (float)(System.currentTimeMillis() % 4000L) / 1500.0f;
        FontUtils.sf_bold[54].renderAnimatedGradientText(context.method_51448(), "ExosWare 1.21.4", titleX, titleY, ColorUtil.getColorStyle(30.0f), ColorUtil.getColorStyle(260.0f), time);
        float titleHeight = 54.0f;
        int spacing = 12;
        int buttonWidth = 200;
        int buttonHeight = 30;
        float buttonsStartY = titleBaseY + titleHeight + (float)(spacing * 2);
        this.singleplayerButton.x = centerX = this.field_22789 / 2 - buttonWidth / 2;
        this.singleplayerButton.y = (int)buttonsStartY;
        this.multiplayerButton.x = centerX;
        this.multiplayerButton.y = (int)(buttonsStartY + (float)buttonHeight + (float)spacing);
        this.altmanagerButton.x = centerX;
        this.altmanagerButton.y = (int)(buttonsStartY + (float)(2 * (buttonHeight + spacing)));
        this.optionsQuitButton.x = centerX;
        this.optionsQuitButton.y = (int)(buttonsStartY + (float)(3 * (buttonHeight + spacing)));
        this.optionsQuitButton.width = buttonWidth;
        this.singleplayerButton.render(context, mouseX, mouseY, delta);
        this.multiplayerButton.render(context, mouseX, mouseY, delta);
        this.altmanagerButton.render(context, mouseX, mouseY, delta);
        this.optionsQuitButton.render(context, mouseX, mouseY, delta);
    }

    public boolean method_25402(double mouseX, double mouseY, int button) {
        int titleWidth = (int)FontUtils.sf_bold[54].getWidth("ExosWare 1.21.4");
        float titleX = (float)(this.field_22789 - titleWidth) / 2.0f;
        float titleY = (float)this.field_22790 / 5.0f;
        if (mouseX >= (double)titleX && mouseX <= (double)(titleX + (float)titleWidth) && mouseY >= (double)titleY && mouseY <= (double)(titleY + 54.0f)) {
            this.shakeTime = 20;
            return true;
        }
        if (this.singleplayerButton.isHovered(mouseX, mouseY)) {
            this.field_22787.method_1507((class_437)new class_526((class_437)this));
            return true;
        }
        if (this.multiplayerButton.isHovered(mouseX, mouseY)) {
            this.field_22787.method_1507((class_437)new class_500((class_437)this));
            return true;
        }
        if (this.altmanagerButton.isHovered(mouseX, mouseY)) {
            this.field_22787.method_1507((class_437)new AltManager(this));
            return true;
        }
        if (this.optionsQuitButton.isOptionHovered(mouseX, mouseY)) {
            this.field_22787.method_1507((class_437)new class_429((class_437)this, this.field_22787.field_1690));
            return true;
        }
        if (this.optionsQuitButton.isQuitHovered(mouseX, mouseY)) {
            this.field_22787.method_1592();
            return true;
        }
        return super.method_25402(mouseX, mouseY, button);
    }

    public boolean method_25422() {
        return false;
    }

    private class Button {
        final String name;
        int x;
        int y;
        int width;
        int height;
        private float hoverAnim = 0.0f;
        private float scale = 1.0f;

        Button(MainMenu mainMenu, String name, int x, int y, int width, int height) {
            this.name = name;
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }

        void render(class_332 context, int mouseX, int mouseY, float delta) {
            boolean hovered = this.isHovered(mouseX, mouseY);
            float animSpeed = 0.04f;
            if (hovered) {
                this.hoverAnim = Math.min((float)1.0f, (float)(this.hoverAnim + animSpeed));
                this.scale = Math.min((float)1.02f, (float)(this.scale + animSpeed * 0.5f));
            } else {
                this.hoverAnim = Math.max((float)0.0f, (float)(this.hoverAnim - animSpeed));
                this.scale = Math.max((float)1.0f, (float)(this.scale - animSpeed * 0.5f));
            }
            int baseColor = new Color(35, 35, 35).getRGB();
            int hoverColor = new Color(55, 55, 55).getRGB();
            int bgColor = ColorUtil.blendColorsInt(baseColor, hoverColor, this.hoverAnim);
            int outlineColor = new Color(60, 60, 60, 180).getRGB();
            float textHeight = 20.0f;
            float textY = (float)this.y + ((float)this.height - textHeight) / 2.0f + 3.0f;
            context.method_51448().method_22903();
            context.method_51448().method_46416((float)this.x + (float)this.width / 2.0f, (float)this.y + (float)this.height / 2.0f, 0.0f);
            context.method_51448().method_22905(this.scale, this.scale, 1.0f);
            context.method_51448().method_46416(-((float)this.x + (float)this.width / 2.0f), -((float)this.y + (float)this.height / 2.0f), 0.0f);
            RenderUtil.drawRoundedRect(context.method_51448(), (float)this.x, (float)this.y, (float)this.width, (float)this.height, 4.0f, bgColor);
            RenderUtil.drawRoundedBorder(context.method_51448(), (float)this.x, (float)this.y, (float)this.width, (float)this.height, 4.0f, 1.0f, outlineColor);
            FontUtils.sf_medium[20].centeredDraw(context.method_51448(), this.name, (float)this.x + (float)this.width / 2.0f, textY, Color.WHITE.getRGB());
            context.method_51448().method_22909();
        }

        boolean isHovered(double mouseX, double mouseY) {
            return mouseX >= (double)this.x && mouseX <= (double)(this.x + this.width) && mouseY >= (double)this.y && mouseY <= (double)(this.y + this.height);
        }
    }

    private class CombinedButton {
        int x;
        int y;
        int width;
        int height;
        final String leftName;
        final String rightName;
        private float leftHoverAnim = 0.0f;
        private float rightHoverAnim = 0.0f;
        private float leftScale = 1.0f;
        private float rightScale = 1.0f;

        CombinedButton(MainMenu mainMenu, int x, int y, int width, int height, String leftName, String rightName) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
            this.leftName = leftName;
            this.rightName = rightName;
        }

        void render(class_332 context, int mouseX, int mouseY, float delta) {
            int buttonGap = 2;
            int halfWidth = this.width / 2;
            int shrink = 4;
            boolean leftHovered = this.isOptionHovered(mouseX, mouseY);
            boolean rightHovered = this.isQuitHovered(mouseX, mouseY);
            float animSpeed = 0.04f;
            if (leftHovered) {
                this.leftHoverAnim = Math.min((float)1.0f, (float)(this.leftHoverAnim + animSpeed));
                this.leftScale = Math.min((float)1.02f, (float)(this.leftScale + animSpeed * 0.5f));
            } else {
                this.leftHoverAnim = Math.max((float)0.0f, (float)(this.leftHoverAnim - animSpeed));
                this.leftScale = Math.max((float)1.0f, (float)(this.leftScale - animSpeed * 0.5f));
            }
            if (rightHovered) {
                this.rightHoverAnim = Math.min((float)1.0f, (float)(this.rightHoverAnim + animSpeed));
                this.rightScale = Math.min((float)1.02f, (float)(this.rightScale + animSpeed * 0.5f));
            } else {
                this.rightHoverAnim = Math.max((float)0.0f, (float)(this.rightHoverAnim - animSpeed));
                this.rightScale = Math.max((float)1.0f, (float)(this.rightScale - animSpeed * 0.5f));
            }
            int baseColor = new Color(35, 35, 35).getRGB();
            int hoverColor = new Color(55, 55, 55).getRGB();
            int outlineColor = new Color(60, 60, 60, 180).getRGB();
            int buttonWidth = halfWidth - shrink;
            int leftX = this.x + buttonGap;
            int leftBg = ColorUtil.blendColorsInt(baseColor, hoverColor, this.leftHoverAnim);
            context.method_51448().method_22903();
            context.method_51448().method_46416((float)leftX + (float)buttonWidth / 2.0f, (float)this.y + (float)this.height / 2.0f, 0.0f);
            context.method_51448().method_22905(this.leftScale, this.leftScale, 1.0f);
            context.method_51448().method_46416(-((float)leftX + (float)buttonWidth / 2.0f), -((float)this.y + (float)this.height / 2.0f), 0.0f);
            RenderUtil.drawRoundedRect(context.method_51448(), (float)leftX, (float)this.y, (float)buttonWidth, (float)this.height, 4.0f, leftBg);
            RenderUtil.drawRoundedBorder(context.method_51448(), (float)leftX, (float)this.y, (float)buttonWidth, (float)this.height, 4.0f, 1.0f, outlineColor);
            FontUtils.sf_medium[20].centeredDraw(context.method_51448(), this.leftName, (float)leftX + (float)buttonWidth / 2.0f, (float)this.y + (float)(this.height - 10) / 2.2f, Color.WHITE.getRGB());
            context.method_51448().method_22909();
            int rightX = this.x + halfWidth + buttonGap;
            int rightBg = ColorUtil.blendColorsInt(baseColor, hoverColor, this.rightHoverAnim);
            context.method_51448().method_22903();
            context.method_51448().method_46416((float)rightX + (float)buttonWidth / 2.0f, (float)this.y + (float)this.height / 2.0f, 0.0f);
            context.method_51448().method_22905(this.rightScale, this.rightScale, 1.0f);
            context.method_51448().method_46416(-((float)rightX + (float)buttonWidth / 2.0f), -((float)this.y + (float)this.height / 2.0f), 0.0f);
            RenderUtil.drawRoundedRect(context.method_51448(), (float)rightX, (float)this.y, (float)buttonWidth, (float)this.height, 4.0f, rightBg);
            RenderUtil.drawRoundedBorder(context.method_51448(), (float)rightX, (float)this.y, (float)buttonWidth, (float)this.height, 4.0f, 1.0f, outlineColor);
            FontUtils.sf_medium[20].centeredDraw(context.method_51448(), this.rightName, (float)rightX + (float)buttonWidth / 2.0f, (float)this.y + (float)(this.height - 10) / 2.2f, Color.WHITE.getRGB());
            context.method_51448().method_22909();
        }

        boolean isOptionHovered(double mouseX, double mouseY) {
            return mouseX >= (double)this.x && mouseX < (double)(this.x + this.width / 2 - 1) && mouseY >= (double)this.y && mouseY <= (double)(this.y + this.height);
        }

        boolean isQuitHovered(double mouseX, double mouseY) {
            return mouseX > (double)(this.x + this.width / 2 + 1) && mouseX <= (double)(this.x + this.width) && mouseY >= (double)this.y && mouseY <= (double)(this.y + this.height);
        }
    }

}

