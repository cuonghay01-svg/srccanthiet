/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.awt.Color
 *  java.lang.CharSequence
 *  java.lang.Character
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.time.LocalDate
 *  java.time.format.DateTimeFormatter
 *  java.util.List
 *  java.util.function.Predicate
 *  java.util.stream.Stream
 *  net.minecraft.class_1041
 *  net.minecraft.class_2561
 *  net.minecraft.class_310
 *  net.minecraft.class_320
 *  net.minecraft.class_332
 *  net.minecraft.class_437
 *  net.minecraft.class_4587
 *  org.lwjgl.glfw.GLFW
 */
package ru.levin.screens.altmanager;

import java.awt.Color;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.class_1041;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_320;
import net.minecraft.class_332;
import net.minecraft.class_437;
import net.minecraft.class_4587;
import org.lwjgl.glfw.GLFW;
import ru.levin.manager.ClientManager;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.Manager;
import ru.levin.manager.accountManager.AccountManager;
import ru.levin.manager.fontManager.FontUtils;
import ru.levin.manager.fontManager.RenderFonts;
import ru.levin.util.color.ColorUtil;
import ru.levin.util.math.MathUtil;
import ru.levin.util.render.RenderUtil;
import ru.levin.util.render.Scissor;

public class AltManager
extends class_437
implements IMinecraft {
    private final class_437 parent;
    private boolean isTyping = false;
    private final StringBuilder inputText = new StringBuilder();
    private final List<String> accounts = Manager.ACCOUNT_MANAGER.getAccounts();
    private float scrollOffset = 0.0f;
    private float targetScrollOffset = 0.0f;
    private float hoverAnimationInput = 0.0f;
    private float[] hoverAnimations1;
    private float[] hoverAnimations2;
    private int selectedAccountIndex = -1;
    private static final float SCALE = 1.5f;
    private float createHoverAnim = 0.0f;
    private float clearHoverAnim = 0.0f;
    private float randomHoverAnim = 0.0f;
    private float createScale = 1.0f;
    private float clearScale = 1.0f;
    private float randomScale = 1.0f;
    private final String title = "AltManager";
    private int shakeTime = 0;
    private float shakeOffsetY = 0.0f;
    private boolean showConfirmDialog = false;

    public AltManager(class_437 parent) {
        super(class_2561.method_30163((String)"Account Manager"));
        this.parent = parent;
    }

    protected void method_25426() {
        super.method_25426();
    }

    public void method_25394(class_332 drawContext, int mouseX, int mouseY, float delta) {
        this.scrollOffset = MathUtil.lerp(this.scrollOffset, this.targetScrollOffset, 8.0f);
        RenderUtil.drawRoundedRect(drawContext.method_51448(), -1.0f, -1.0f, (float)(this.field_22789 + 2), (float)(this.field_22790 + 2), 4.0f, new Color(27, 27, 27, 255).getRGB());
        if (this.shakeTime > 0) {
            --this.shakeTime;
            this.shakeOffsetY = (float)(Math.sin((double)((double)this.shakeTime * 0.5)) * 3.0);
        } else {
            this.shakeOffsetY = 0.0f;
        }
        int titleWidth = (int)FontUtils.sf_bold[48].getWidth("AltManager");
        float titleX = (float)(this.field_22789 - titleWidth) / 2.0f;
        float titleBaseY = (float)this.field_22790 / 7.0f;
        float titleY = titleBaseY + this.shakeOffsetY;
        float time = (float)(System.currentTimeMillis() % 4000L) / 1500.0f;
        FontUtils.sf_bold[48].renderAnimatedGradientText(drawContext.method_51448(), "AltManager", titleX, titleY, ColorUtil.getColorStyle(30.0f), ColorUtil.getColorStyle(260.0f), time);
        int centerX = this.field_22789 / 2;
        int centerY = this.field_22790 / 2;
        int inputWidth = 330;
        int inputHeight = 25;
        int inputX = centerX - 165;
        int inputY = centerY - 138;
        boolean isHoveredInput = RenderUtil.isInRegion(mouseX, mouseY, inputX, inputY, inputWidth, inputHeight);
        this.hoverAnimationInput = MathUtil.lerp(this.hoverAnimationInput, isHoveredInput ? 1.0f : 0.0f, 10.0f);
        int nameColor = ColorUtil.interpolateColor(ColorUtil.rgba(180, 180, 180, 255), ColorUtil.rgba(230, 230, 230, 255), this.hoverAnimationInput);
        RenderUtil.drawRoundedRect(drawContext.method_51448(), (float)inputX, (float)inputY, (float)inputWidth, (float)inputHeight, 4.0f, ColorUtil.rgba(35, 35, 35, 255));
        if (!this.isTyping) {
            StringBuilder placeholder = new StringBuilder("Enter your name");
            int i = 0;
            while ((long)i < System.currentTimeMillis() / 500L % 4L) {
                placeholder.append(".");
                ++i;
            }
            FontUtils.durman[21].drawLeftAligned(drawContext.method_51448(), placeholder.toString(), inputX + 6, (float)inputY + (float)inputHeight / 2.0f - 7.0f, nameColor);
        } else {
            StringBuilder builder = new StringBuilder((CharSequence)this.inputText);
            builder.append(System.currentTimeMillis() / 500L % 2L == 0L ? "_" : "");
            FontUtils.durman[21].drawLeftAligned(drawContext.method_51448(), builder.toString(), inputX + 6, (float)inputY + (float)inputHeight / 2.0f - 7.0f, nameColor);
        }
        int listX = inputX;
        int listY = centerY - 105;
        int listWidth = 330;
        int listHeight = 210;
        RenderUtil.drawRoundedRect(drawContext.method_51448(), (float)listX, (float)listY, (float)listWidth, (float)listHeight, 4.0f, new Color(35, 35, 35, 255).getRGB());
        Scissor.push();
        Scissor.setFromComponentCoordinates(listX, listY, listWidth, listHeight);
        if (this.hoverAnimations1 == null || this.hoverAnimations1.length != this.accounts.size()) {
            this.hoverAnimations1 = new float[this.accounts.size()];
        }
        if (this.hoverAnimations2 == null || this.hoverAnimations2.length != this.accounts.size()) {
            this.hoverAnimations2 = new float[this.accounts.size()];
        }
        float startY = listY + 5;
        float itemHeight = 52.5f;
        for (int i = 0; i < this.accounts.size(); ++i) {
            float y = startY - this.scrollOffset + (float)i * itemHeight;
            int entryX = centerX - 157;
            int entryWidth = 210;
            int entryHeight = 45;
            RenderUtil.drawRoundedRect(drawContext.method_51448(), (float)entryX, y, (float)(entryWidth + 10), (float)entryHeight, 4.0f, ColorUtil.rgba(23, 23, 23, 255));
            int bgColor = i == this.selectedAccountIndex ? ColorUtil.rgba(50, 50, 80, 255) : ColorUtil.rgba(23, 23, 23, 255);
            RenderUtil.drawRoundedBorder(drawContext.method_51448(), (float)entryX, y, (float)(entryWidth + 10), (float)entryHeight, 4.0f, 0.3f, bgColor);
            FontUtils.durman[21].drawLeftAligned(drawContext.method_51448(), (String)this.accounts.get(i), entryX + 10, y + 5.0f, ColorUtil.rgba(200, 200, 200, 255));
            FontUtils.durman[16].drawLeftAligned(drawContext.method_51448(), "Date " + LocalDate.now().format(DateTimeFormatter.ofPattern((String)"dd/MM/yyyy")), entryX + 10, y + 30.0f, ColorUtil.rgba(140, 140, 140, 255));
            int btnWidth = 90;
            int btnHeight = 19;
            int selectBtnX = entryX + entryWidth + 15;
            int selectBtnY = (int)y;
            boolean accountHovered1 = RenderUtil.isInRegion(mouseX, mouseY, selectBtnX, selectBtnY, btnWidth, btnHeight);
            this.hoverAnimations1[i] = MathUtil.lerp(this.hoverAnimations1[i], accountHovered1 ? 1.0f : 0.0f, 12.0f);
            int selectBgColor = ColorUtil.blendColorsInt(new Color(35, 35, 35).getRGB(), new Color(55, 55, 55).getRGB(), this.hoverAnimations1[i]);
            int outlineColor = new Color(60, 60, 60, 180).getRGB();
            RenderUtil.drawRoundedRect(drawContext.method_51448(), (float)selectBtnX, (float)selectBtnY, (float)btnWidth, (float)(btnHeight + 2), 4.0f, selectBgColor);
            RenderUtil.drawRoundedBorder(drawContext.method_51448(), (float)selectBtnX, (float)selectBtnY, (float)btnWidth, (float)(btnHeight + 2), 4.0f, 1.0f, outlineColor);
            FontUtils.sf_medium[20].centeredDraw(drawContext.method_51448(), "Select", (float)selectBtnX + (float)btnWidth / 2.0f, (float)selectBtnY + (float)btnHeight / 2.0f - 6.0f, Color.WHITE.getRGB());
            int deleteBtnX = selectBtnX;
            int deleteBtnY = selectBtnY + btnHeight + 4;
            boolean accountHovered2 = RenderUtil.isInRegion(mouseX, mouseY, deleteBtnX, deleteBtnY, btnWidth, btnHeight);
            this.hoverAnimations2[i] = MathUtil.lerp(this.hoverAnimations2[i], accountHovered2 ? 1.0f : 0.0f, 12.0f);
            int deleteBgColor = ColorUtil.blendColorsInt(new Color(35, 35, 35).getRGB(), new Color(55, 55, 55).getRGB(), this.hoverAnimations2[i]);
            RenderUtil.drawRoundedRect(drawContext.method_51448(), (float)deleteBtnX, (float)deleteBtnY, (float)btnWidth, (float)(btnHeight + 2), 4.0f, deleteBgColor);
            RenderUtil.drawRoundedBorder(drawContext.method_51448(), (float)deleteBtnX, (float)deleteBtnY, (float)btnWidth, (float)(btnHeight + 2), 4.0f, 1.0f, outlineColor);
            FontUtils.sf_medium[20].centeredDraw(drawContext.method_51448(), "Delete", (float)deleteBtnX + (float)btnWidth / 2.0f, (float)deleteBtnY + (float)btnHeight / 2.0f - 6.0f, Color.WHITE.getRGB());
        }
        Scissor.unset();
        Scissor.pop();
        int buttonsY = listY + listHeight + 15;
        int buttonWidth = 105;
        int buttonHeight = inputHeight;
        int createX = centerX - buttonWidth - 60;
        int clearX = centerX - buttonWidth / 2;
        int randomX = centerX + buttonWidth + -45;
        float animSpeed = 0.04f;
        boolean isHoveredCreate = RenderUtil.isInRegion(mouseX, mouseY, createX, buttonsY, buttonWidth, buttonHeight);
        if (isHoveredCreate) {
            this.createHoverAnim = Math.min((float)1.0f, (float)(this.createHoverAnim + animSpeed));
            this.createScale = Math.min((float)1.04f, (float)(this.createScale + animSpeed * 0.5f));
        } else {
            this.createHoverAnim = Math.max((float)0.0f, (float)(this.createHoverAnim - animSpeed));
            this.createScale = Math.max((float)1.0f, (float)(this.createScale - animSpeed * 0.5f));
        }
        int createBgColor = ColorUtil.blendColorsInt(new Color(35, 35, 35).getRGB(), new Color(55, 55, 55).getRGB(), this.createHoverAnim);
        drawContext.method_51448().method_22903();
        drawContext.method_51448().method_46416((float)createX + (float)buttonWidth / 2.0f, (float)buttonsY + (float)buttonHeight / 2.0f, 0.0f);
        drawContext.method_51448().method_22905(this.createScale, this.createScale, 1.0f);
        drawContext.method_51448().method_46416(-((float)createX + (float)buttonWidth / 2.0f), -((float)buttonsY + (float)buttonHeight / 2.0f), 0.0f);
        RenderUtil.drawRoundedRect(drawContext.method_51448(), (float)createX, (float)buttonsY, (float)buttonWidth, (float)buttonHeight, 4.0f, createBgColor);
        RenderUtil.drawRoundedBorder(drawContext.method_51448(), (float)createX, (float)buttonsY, (float)buttonWidth, (float)buttonHeight, 4.0f, 1.0f, new Color(60, 60, 60, 180).getRGB());
        FontUtils.sf_medium[20].centeredDraw(drawContext.method_51448(), "Create", (float)createX + (float)buttonWidth / 2.0f, (float)buttonsY + (float)buttonHeight / 2.0f - 7.0f, Color.WHITE.getRGB());
        drawContext.method_51448().method_22909();
        boolean isHoveredClear = RenderUtil.isInRegion(mouseX, mouseY, clearX, buttonsY, buttonWidth, buttonHeight);
        if (isHoveredClear) {
            this.clearHoverAnim = Math.min((float)1.0f, (float)(this.clearHoverAnim + animSpeed));
            this.clearScale = Math.min((float)1.04f, (float)(this.clearScale + animSpeed * 0.5f));
        } else {
            this.clearHoverAnim = Math.max((float)0.0f, (float)(this.clearHoverAnim - animSpeed));
            this.clearScale = Math.max((float)1.0f, (float)(this.clearScale - animSpeed * 0.5f));
        }
        int clearBgColor = ColorUtil.blendColorsInt(new Color(35, 35, 35).getRGB(), new Color(55, 55, 55).getRGB(), this.clearHoverAnim);
        drawContext.method_51448().method_22903();
        drawContext.method_51448().method_46416((float)clearX + (float)buttonWidth / 2.0f, (float)buttonsY + (float)buttonHeight / 2.0f, 0.0f);
        drawContext.method_51448().method_22905(this.clearScale, this.clearScale, 1.0f);
        drawContext.method_51448().method_46416(-((float)clearX + (float)buttonWidth / 2.0f), -((float)buttonsY + (float)buttonHeight / 2.0f), 0.0f);
        RenderUtil.drawRoundedRect(drawContext.method_51448(), (float)clearX, (float)buttonsY, (float)buttonWidth, (float)buttonHeight, 4.0f, clearBgColor);
        RenderUtil.drawRoundedBorder(drawContext.method_51448(), (float)clearX, (float)buttonsY, (float)buttonWidth, (float)buttonHeight, 4.0f, 1.0f, new Color(60, 60, 60, 180).getRGB());
        FontUtils.sf_medium[20].centeredDraw(drawContext.method_51448(), "Clear all", (float)clearX + (float)buttonWidth / 2.0f, (float)buttonsY + (float)buttonHeight / 2.0f - 7.0f, Color.WHITE.getRGB());
        drawContext.method_51448().method_22909();
        boolean isHoveredRandom = RenderUtil.isInRegion(mouseX, mouseY, randomX, buttonsY, buttonWidth, buttonHeight);
        if (isHoveredRandom) {
            this.randomHoverAnim = Math.min((float)1.0f, (float)(this.randomHoverAnim + animSpeed));
            this.randomScale = Math.min((float)1.04f, (float)(this.randomScale + animSpeed * 0.5f));
        } else {
            this.randomHoverAnim = Math.max((float)0.0f, (float)(this.randomHoverAnim - animSpeed));
            this.randomScale = Math.max((float)1.0f, (float)(this.randomScale - animSpeed * 0.5f));
        }
        int randomBgColor = ColorUtil.blendColorsInt(new Color(35, 35, 35).getRGB(), new Color(55, 55, 55).getRGB(), this.randomHoverAnim);
        drawContext.method_51448().method_22903();
        drawContext.method_51448().method_46416((float)randomX + (float)buttonWidth / 2.0f, (float)buttonsY + (float)buttonHeight / 2.0f, 0.0f);
        drawContext.method_51448().method_22905(this.randomScale, this.randomScale, 1.0f);
        drawContext.method_51448().method_46416(-((float)randomX + (float)buttonWidth / 2.0f), -((float)buttonsY + (float)buttonHeight / 2.0f), 0.0f);
        RenderUtil.drawRoundedRect(drawContext.method_51448(), (float)randomX, (float)buttonsY, (float)buttonWidth, (float)buttonHeight, 4.0f, randomBgColor);
        RenderUtil.drawRoundedBorder(drawContext.method_51448(), (float)randomX, (float)buttonsY, (float)buttonWidth, (float)buttonHeight, 4.0f, 1.0f, new Color(60, 60, 60, 180).getRGB());
        FontUtils.sf_medium[20].centeredDraw(drawContext.method_51448(), "Random", (float)randomX + (float)buttonWidth / 2.0f, (float)buttonsY + (float)buttonHeight / 2.0f - 7.0f, Color.WHITE.getRGB());
        drawContext.method_51448().method_22909();
        String accountName = mc.method_1548().method_1676();
        FontUtils.sf_medium[18].centeredDraw(drawContext.method_51448(), "Selected account: " + accountName, centerX, buttonsY + buttonHeight + 30, -1);
        FontUtils.sf_medium[18].centeredDraw(drawContext.method_51448(), "Quantity: " + this.accounts.size(), centerX, buttonsY + buttonHeight + 60, -1);
        if (this.showConfirmDialog) {
            this.drawConfirmDialog(drawContext);
            return;
        }
    }

    public boolean method_25402(double mouseX, double mouseY, int button) {
        int centerX = this.field_22789 / 2;
        int centerY = this.field_22790 / 2;
        int inputWidth = 330;
        int inputHeight = 25;
        int inputX = centerX - 165;
        int inputY = centerY - 138;
        int buttonWidth = 105;
        int buttonsY = centerY - 105 + 210 + 15;
        int createX = centerX - buttonWidth - 60;
        int clearX = centerX - buttonWidth / 2;
        int randomX = centerX + buttonWidth + -45;
        if (RenderUtil.isInRegion(mouseX, mouseY, (double)inputX, (double)inputY, (double)inputWidth, (double)inputHeight) && !this.isTyping && button == 0) {
            this.isTyping = true;
            return true;
        }
        if (!(RenderUtil.isInRegion(mouseX, mouseY, (double)inputX, (double)inputY, (double)inputWidth, (double)inputHeight) || RenderUtil.isInRegion(mouseX, mouseY, (double)createX, (double)buttonsY, (double)buttonWidth, (double)inputHeight) || RenderUtil.isInRegion(mouseX, mouseY, (double)clearX, (double)buttonsY, (double)buttonWidth, (double)inputHeight) || RenderUtil.isInRegion(mouseX, mouseY, (double)randomX, (double)buttonsY, (double)buttonWidth, (double)inputHeight) || !this.isTyping || button != 0)) {
            this.isTyping = false;
            return true;
        }
        int titleWidth = (int)FontUtils.sf_bold[48].getWidth("AltManager");
        float titleX = (float)(this.field_22789 - titleWidth) / 2.0f;
        float titleY = (float)this.field_22790 / 7.0f;
        if (mouseX >= (double)titleX && mouseX <= (double)(titleX + (float)titleWidth) && mouseY >= (double)titleY && mouseY <= (double)(titleY + 25.0f)) {
            this.shakeTime = 20;
            return true;
        }
        if (RenderUtil.isInRegion(mouseX, mouseY, (double)createX, (double)buttonsY, (double)buttonWidth, (double)inputHeight) && this.isTyping && button == 0) {
            String newAccount = this.inputText.toString().trim();
            if (!newAccount.isEmpty() && this.accounts.stream().noneMatch(a -> a.equalsIgnoreCase(newAccount))) {
                this.isTyping = false;
                this.accounts.add((Object)newAccount);
                Manager.ACCOUNT_MANAGER.addAccount(newAccount);
                this.inputText.setLength(0);
            }
            return true;
        }
        if (this.showConfirmDialog) {
            int boxWidth = 300;
            int boxHeight = 130;
            int boxX = (this.field_22789 - boxWidth) / 2;
            int boxY = (this.field_22790 - boxHeight) / 2;
            int btnWidth = 90;
            int btnHeight = 28;
            int yesX = boxX + 35;
            int noX = boxX + boxWidth - 35 - btnWidth;
            int btnY = boxY + boxHeight - 50;
            if (RenderUtil.isInRegion(mouseX, mouseY, (double)yesX, (double)btnY, (double)btnWidth, (double)btnHeight)) {
                this.accounts.clear();
                Manager.ACCOUNT_MANAGER.clearAll();
                this.selectedAccountIndex = -1;
                this.showConfirmDialog = false;
                return true;
            }
            if (RenderUtil.isInRegion(mouseX, mouseY, (double)noX, (double)btnY, (double)btnWidth, (double)btnHeight)) {
                this.showConfirmDialog = false;
                return true;
            }
            return true;
        }
        if (RenderUtil.isInRegion(mouseX, mouseY, (double)clearX, (double)buttonsY, (double)buttonWidth, 25.0) && button == 0) {
            this.showConfirmDialog = true;
            return true;
        }
        if (RenderUtil.isInRegion(mouseX, mouseY, (double)randomX, (double)buttonsY, (double)buttonWidth, (double)inputHeight) && button == 0) {
            int maxNumber = 9999999;
            String prefix = "exosware_";
            String randomNumberStr = String.valueOf((int)((int)(Math.random() * (double)(maxNumber + 1))));
            String randomName = prefix + randomNumberStr;
            if (randomName.length() > 16) {
                randomName = randomName.substring(0, 16);
            }
            if (!this.accounts.contains((Object)randomName)) {
                this.accounts.add((Object)randomName);
                Manager.ACCOUNT_MANAGER.addAccount(randomName);
            }
            ClientManager.loginAccount(randomName);
            this.selectedAccountIndex = this.accounts.indexOf((Object)randomName);
            Manager.ACCOUNT_MANAGER.setLastSelectedAccount(randomName);
            return true;
        }
        int listX = inputX;
        int listY = centerY - 105;
        int listWidth = 330;
        int listHeight = 210;
        if (RenderUtil.isInRegion(mouseX, mouseY, (double)listX, (double)listY, (double)listWidth, (double)listHeight)) {
            float startY = listY + 5;
            float itemHeight = 52.5f;
            int btnWidth = 90;
            int btnHeight = 19;
            int entryX = centerX - 157;
            int entryWidth = 210;
            int entryHeight = 45;
            for (int i = 0; i < this.accounts.size(); ++i) {
                float y = startY - this.scrollOffset + (float)i * itemHeight;
                if (RenderUtil.isInRegion(mouseX, mouseY, (double)entryX, (double)((int)y), (double)(entryWidth + 10), (double)entryHeight) && button == 0) {
                    String selected = (String)this.accounts.get(i);
                    ClientManager.loginAccount(selected);
                    this.selectedAccountIndex = i;
                    Manager.ACCOUNT_MANAGER.setLastSelectedAccount(selected);
                    return true;
                }
                int selectBtnX = entryX + entryWidth + 15;
                int selectBtnY = (int)y;
                if (RenderUtil.isInRegion(mouseX, mouseY, (double)selectBtnX, (double)selectBtnY, (double)btnWidth, (double)btnHeight) && button == 0) {
                    String selected = (String)this.accounts.get(i);
                    ClientManager.loginAccount(selected);
                    this.selectedAccountIndex = i;
                    Manager.ACCOUNT_MANAGER.setLastSelectedAccount(selected);
                    return true;
                }
                int deleteBtnX = selectBtnX;
                int deleteBtnY = selectBtnY + btnHeight + 4;
                if (!RenderUtil.isInRegion(mouseX, mouseY, (double)deleteBtnX, (double)deleteBtnY, (double)btnWidth, (double)btnHeight) || button != 0) continue;
                if (this.selectedAccountIndex == i) {
                    this.selectedAccountIndex = -1;
                }
                Manager.ACCOUNT_MANAGER.removeAccount((String)this.accounts.get(i));
                this.accounts.remove(i);
                int maxOffset = Math.max((int)0, (int)(this.accounts.size() * 57 - 202));
                this.targetScrollOffset = Math.max((float)0.0f, (float)Math.min((float)this.targetScrollOffset, (float)maxOffset));
                return true;
            }
        }
        return super.method_25402(mouseX, mouseY, button);
    }

    public boolean method_25401(double mouseX, double mouseY, double scrollX, double scrollY) {
        int centerY = this.field_22790 / 2;
        int listY = centerY - 105;
        int listHeight = 210;
        if (mouseY >= (double)listY && mouseY <= (double)(listY + listHeight)) {
            this.targetScrollOffset = (float)((double)this.targetScrollOffset - scrollY * 45.0);
            int maxOffset = Math.max((int)0, (int)(this.accounts.size() * 54 - listHeight));
            this.targetScrollOffset = Math.max((float)0.0f, (float)Math.min((float)this.targetScrollOffset, (float)maxOffset));
            return true;
        }
        return super.method_25401(mouseX, mouseY, scrollX, scrollY);
    }

    public boolean method_25404(int keyCode, int scanCode, int modifiers) {
        if (this.isTyping) {
            boolean ctrl;
            boolean bl = ctrl = GLFW.glfwGetKey((long)mc.method_22683().method_4490(), (int)341) == 1 || GLFW.glfwGetKey((long)mc.method_22683().method_4490(), (int)345) == 1;
            if (ctrl && keyCode == 86) {
                String clipboard = GLFW.glfwGetClipboardString((long)mc.method_22683().method_4490());
                if (clipboard != null && !clipboard.isEmpty()) {
                    String filtered = clipboard.replaceAll("[^\\w]", "");
                    int maxLength = 16 - this.inputText.length();
                    if (maxLength > 0) {
                        if (filtered.length() > maxLength) {
                            filtered = filtered.substring(0, maxLength);
                        }
                        this.inputText.append(filtered);
                    }
                }
                return true;
            }
            if (keyCode == 257 || keyCode == 335) {
                String newAccount = this.inputText.toString().trim();
                if (!newAccount.isEmpty() && this.accounts.stream().noneMatch(a -> a.equalsIgnoreCase(newAccount))) {
                    this.isTyping = false;
                    this.accounts.add((Object)newAccount);
                    Manager.ACCOUNT_MANAGER.addAccount(newAccount);
                    this.inputText.setLength(0);
                }
                return true;
            }
            if (keyCode == 259 && this.inputText.length() > 0) {
                this.inputText.deleteCharAt(this.inputText.length() - 1);
                return true;
            }
        }
        return super.method_25404(keyCode, scanCode, modifiers);
    }

    public boolean method_25400(char chr, int modifiers) {
        if (this.isTyping) {
            if (chr == '\n' || chr == '\r') {
                return false;
            }
            if (this.inputText.length() < 16 && (Character.isLetterOrDigit((char)chr) || chr == '_')) {
                this.inputText.append(chr);
                return true;
            }
        }
        return super.method_25400(chr, modifiers);
    }

    public void method_25419() {
        if (this.parent != null) {
            mc.method_1507(this.parent);
        }
        super.method_25419();
    }

    private void drawConfirmDialog(class_332 drawContext) {
        int boxWidth = 300;
        int boxHeight = 130;
        int boxX = (this.field_22789 - boxWidth) / 2;
        int boxY = (this.field_22790 - boxHeight) / 2;
        RenderUtil.drawRoundedRect(drawContext.method_51448(), 0.0f, 0.0f, (float)this.field_22789, (float)this.field_22790, 0.0f, new Color(0, 0, 0, 120).getRGB());
        RenderUtil.drawRoundedRect(drawContext.method_51448(), (float)boxX, (float)boxY, (float)boxWidth, (float)boxHeight, 6.0f, new Color(40, 40, 40, 240).getRGB());
        FontUtils.sf_bold[22].centeredDraw(drawContext.method_51448(), "\u0412\u044b \u0442\u043e\u0447\u043d\u043e \u0445\u043e\u0442\u0438\u0442\u0435 \u043e\u0447\u0438\u0441\u0442\u0438\u0442\u044c \u0432\u0441\u0435 \u0430\u043a\u043a\u0430\u0443\u043d\u0442\u044b?", (float)this.field_22789 / 2.0f, boxY + 30, Color.WHITE.getRGB());
        int btnWidth = 90;
        int btnHeight = 28;
        int yesX = boxX + 35;
        int noX = boxX + boxWidth - 35 - btnWidth;
        int btnY = boxY + boxHeight - 50;
        RenderUtil.drawRoundedRect(drawContext.method_51448(), (float)yesX, (float)btnY, (float)btnWidth, (float)btnHeight, 5.0f, new Color(60, 180, 75).getRGB());
        FontUtils.sf_medium[20].centeredDraw(drawContext.method_51448(), "\u0414\u0430", (float)yesX + (float)btnWidth / 2.0f, (float)btnY + (float)btnHeight / 2.0f - 6.0f, Color.WHITE.getRGB());
        RenderUtil.drawRoundedRect(drawContext.method_51448(), (float)noX, (float)btnY, (float)btnWidth, (float)btnHeight, 5.0f, new Color(200, 60, 60).getRGB());
        FontUtils.sf_medium[20].centeredDraw(drawContext.method_51448(), "\u041d\u0435\u0442", (float)noX + (float)btnWidth / 2.0f, (float)btnY + (float)btnHeight / 2.0f - 6.0f, Color.WHITE.getRGB());
    }
}

