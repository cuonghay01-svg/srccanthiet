/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.awt.Color
 *  java.lang.CharSequence
 *  java.lang.Enum
 *  java.lang.Float
 *  java.lang.Math
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.EnumSet
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.List
 *  java.util.Map
 *  java.util.Set
 *  java.util.function.BiFunction
 *  java.util.function.Consumer
 *  net.minecraft.class_1041
 *  net.minecraft.class_2350
 *  net.minecraft.class_2350$class_2352
 *  net.minecraft.class_2561
 *  net.minecraft.class_2960
 *  net.minecraft.class_310
 *  net.minecraft.class_332
 *  net.minecraft.class_3532
 *  net.minecraft.class_437
 *  net.minecraft.class_4587
 *  org.joml.Quaternionf
 *  org.joml.Vector3f
 *  org.joml.Vector3fc
 *  org.joml.Vector4f
 *  org.joml.Vector4i
 *  ru.levin.manager.themeManager.Style
 *  ru.levin.modules.Type
 *  ru.levin.modules.setting.BooleanSetting
 *  ru.levin.modules.setting.ModeSetting
 *  ru.levin.modules.setting.SliderSetting
 *  ru.levin.modules.setting.TextSetting
 *  ru.levin.screens.dropdown.DescriptionRenderQueue
 *  ru.levin.screens.dropdown.impl.BindBooleanSettingRenderer
 *  ru.levin.screens.dropdown.impl.BindSettingRenderer
 *  ru.levin.screens.dropdown.impl.BooleanSettingRenderer
 *  ru.levin.screens.dropdown.impl.ModeSettingRenderer
 *  ru.levin.screens.dropdown.impl.MultiSettingRenderer
 *  ru.levin.screens.dropdown.impl.SliderSettingRenderer
 *  ru.levin.screens.dropdown.impl.TextSettingRenderer
 *  ru.levin.screens.dropdown.search.SearchState
 *  ru.levin.util.animations.impl.EaseInOutQuad
 *  ru.levin.util.render.RenderAddon
 *  ru.levin.util.render.Scissor
 */
package ru.levin.screens.dropdown;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;
import java.util.function.Consumer;
import net.minecraft.class_1041;
import net.minecraft.class_2350;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_437;
import net.minecraft.class_4587;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector3fc;
import org.joml.Vector4f;
import org.joml.Vector4i;
import ru.levin.manager.ClientManager;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.Manager;
import ru.levin.manager.fontManager.FontUtils;
import ru.levin.manager.fontManager.RenderFonts;
import ru.levin.manager.themeManager.Style;
import ru.levin.manager.themeManager.StyleManager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.Type;
import ru.levin.modules.setting.BindBooleanSetting;
import ru.levin.modules.setting.BindSetting;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.MultiSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;
import ru.levin.modules.setting.TextSetting;
import ru.levin.protect.UserProfile;
import ru.levin.screens.dropdown.DescriptionRenderQueue;
import ru.levin.screens.dropdown.impl.BindBooleanSettingRenderer;
import ru.levin.screens.dropdown.impl.BindSettingRenderer;
import ru.levin.screens.dropdown.impl.BooleanSettingRenderer;
import ru.levin.screens.dropdown.impl.ModeSettingRenderer;
import ru.levin.screens.dropdown.impl.MultiSettingRenderer;
import ru.levin.screens.dropdown.impl.SliderSettingRenderer;
import ru.levin.screens.dropdown.impl.TextSettingRenderer;
import ru.levin.screens.dropdown.search.SearchState;
import ru.levin.util.animations.impl.EaseInOutQuad;
import ru.levin.util.color.ColorUtil;
import ru.levin.util.math.MathUtil;
import ru.levin.util.render.RenderAddon;
import ru.levin.util.render.RenderUtil;
import ru.levin.util.render.Scissor;
import ru.levin.util.render.providers.ResourceProvider;

public class ClickGUI
extends class_437
implements IMinecraft {
    private boolean isClose;
    private final int PANEL_WIDTH = 125;
    private final int PANEL_HEIGHT = 280;
    private final int PANEL_MARGIN = 8;
    private final Color GUI_COLOR;
    private final int TITLE_MARGIN_TOP = 5;
    private final int TITLE_HEIGHT = 20;
    private final int FUNCTION_HEIGHT = 20;
    private final int SCROLL_AREA_Y_OFFSET = 25;
    private final int SCROLL_AREA_HEIGHT = 250;
    private final Set<Type> renderCategories;
    private static final Map<Type, Float> scrollOffsets = new HashMap();
    private static final Map<Type, Float> scrollTargets = new HashMap();
    private final Map<Function, Float> arrowRotationProgress;
    private final EaseInOutQuad animationOpen;
    private double animation;
    private final Map<Function, Float> expandProgress;
    private final SearchState searchState;
    private boolean functionBinding;
    private Function functions;
    private SliderSetting draggingSlider;
    private int draggingSliderX;
    private int draggingSliderWidth;
    private final BooleanSettingRenderer booleanSettingRenderer;
    private final BindBooleanSettingRenderer bindbooleanSettingRenderer;
    private final BindSettingRenderer bindSettingRenderer;
    private final ModeSettingRenderer modeSettingRenderer;
    private final MultiSettingRenderer multiSettingRenderer;
    private final SliderSettingRenderer sliderSettingRenderer;
    private final TextSettingRenderer textSettingRenderer;
    private final int SEARCH_HEIGHT = 20;
    private final int SEARCH_MARGIN_BOTTOM = 10;
    private final int SEARCH_MAX_WIDTH = 180;
    private final int THEME_HEIGHT = 16;
    private final int THEME_MARGIN_BOTTOM = 40;
    private final int THEME_MAX_WIDTH = 180;
    private static float themeScrollOffset = 0.0f;
    private static float themeScrollTarget = 0.0f;
    private final int VISIBLE_THEMES = 11;
    private float themeMenuAnim;
    private float themeMenuTarget;
    private float themeAlphaAnim;
    private static final float THEME_ANIM_SPEED = 0.2f;
    private static boolean themeMenu;
    private float themeNameAnim;
    private final float SCROLL_SPEED = 12.0f;
    private final float SCROLL_LERP_FACTOR = 20.0f;
    private final float SCROLL_SMOOTH_FACTOR = 12.0f;
    private final float THEME_SCROLL_SPEED = 15.0f;
    private final float THEME_SCROLL_LERP_FACTOR = 15.0f;
    private static boolean colorPickerOpen;
    private static int selectedColor1;
    private static int selectedColor2;
    private float picker1CursorX;
    private float picker1CursorY;
    private float picker2CursorX;
    private float picker2CursorY;
    private boolean draggingPicker1;
    private boolean draggingPicker2;
    private float colorPickerAnim;

    public ClickGUI() {
        super((class_2561)class_2561.method_43470((String)"ClickGUI"));
        this.GUI_COLOR = Manager.FUNCTION_MANAGER.clickGUI.getGuiColor();
        this.TITLE_MARGIN_TOP = 5;
        this.TITLE_HEIGHT = 20;
        this.FUNCTION_HEIGHT = 20;
        this.SCROLL_AREA_Y_OFFSET = 25;
        this.SCROLL_AREA_HEIGHT = 250;
        this.renderCategories = EnumSet.of((Enum)Type.Combat, (Enum)Type.Move, (Enum)Type.Render, (Enum)Type.Player, (Enum)Type.Misc);
        this.arrowRotationProgress = new HashMap();
        this.animationOpen = new EaseInOutQuad(250, 1.0);
        this.expandProgress = new HashMap();
        this.functionBinding = false;
        this.functions = null;
        this.draggingSlider = null;
        this.draggingSliderX = 0;
        this.draggingSliderWidth = 0;
        this.booleanSettingRenderer = new BooleanSettingRenderer();
        this.bindbooleanSettingRenderer = new BindBooleanSettingRenderer();
        this.bindSettingRenderer = new BindSettingRenderer();
        this.modeSettingRenderer = new ModeSettingRenderer();
        this.multiSettingRenderer = new MultiSettingRenderer();
        this.sliderSettingRenderer = new SliderSettingRenderer();
        this.textSettingRenderer = new TextSettingRenderer();
        this.SEARCH_HEIGHT = 20;
        this.SEARCH_MARGIN_BOTTOM = 10;
        this.SEARCH_MAX_WIDTH = 180;
        this.THEME_HEIGHT = 16;
        this.THEME_MARGIN_BOTTOM = 40;
        this.THEME_MAX_WIDTH = 180;
        this.VISIBLE_THEMES = 11;
        this.themeMenuAnim = 0.0f;
        this.themeMenuTarget = 0.0f;
        this.themeAlphaAnim = 0.0f;
        this.themeNameAnim = 0.0f;
        this.SCROLL_SPEED = 12.0f;
        this.SCROLL_LERP_FACTOR = 20.0f;
        this.SCROLL_SMOOTH_FACTOR = 12.0f;
        this.THEME_SCROLL_SPEED = 15.0f;
        this.THEME_SCROLL_LERP_FACTOR = 15.0f;
        this.picker1CursorX = 0.5f;
        this.picker1CursorY = 0.5f;
        this.picker2CursorX = 0.5f;
        this.picker2CursorY = 0.5f;
        this.draggingPicker1 = false;
        this.draggingPicker2 = false;
        this.colorPickerAnim = 0.0f;
        this.searchState = new SearchState();
        if (scrollOffsets.isEmpty() && scrollTargets.isEmpty()) {
            this.renderCategories.forEach(cat -> {
                scrollOffsets.put(cat, (Object)Float.valueOf((float)0.0f));
                scrollTargets.put(cat, (Object)Float.valueOf((float)0.0f));
            });
        }
    }

    public void method_25426() {
        super.method_25426();
        this.isClose = false;
        this.animationOpen.setDirection(class_2350.class_2352.field_11056);
        this.animationOpen.reset();
    }

    public void method_25394(class_332 ctx, int mouseX, int mouseY, float delta) {
        this.animation = this.animationOpen.getOutput();
        if (this.isClose && this.animationOpen.finished(class_2350.class_2352.field_11060)) {
            super.method_25419();
            return;
        }
        if (this.animation <= 0.01) {
            return;
        }
        super.method_25394(ctx, mouseX, mouseY, delta);
        ctx.method_51448().method_22903();
        for (Type category : this.renderCategories) {
            float target = ((Float)scrollTargets.get((Object)category)).floatValue();
            float current = ((Float)scrollOffsets.get((Object)category)).floatValue();
            float newOffset = MathUtil.lerp(current, target, 20.0f);
            scrollOffsets.put((Object)category, (Object)Float.valueOf((float)newOffset));
        }
        int totalWidth = this.renderCategories.size() * 133 - 8;
        int startX = (this.field_22789 - totalWidth) / 2;
        int startY = (this.field_22790 - 280) / 2;
        RenderAddon.sizeAnimation((class_4587)ctx.method_51448(), (double)(this.field_22789 / 2), (double)(this.field_22790 / 2), (double)this.animation);
        int idx = 0;
        for (Type category : this.renderCategories) {
            this.renderPanel(ctx, startX + idx++ * 133, startY, category, mouseX, mouseY);
        }
        Function hoveredFunction = this.getHoveredFunction(mouseX, mouseY, startX, startY);
        if (hoveredFunction != null && hoveredFunction.desc != null && !hoveredFunction.desc.isEmpty()) {
            this.drawDescription(ctx, hoveredFunction.desc, startY);
        }
        DescriptionRenderQueue.renderAll((class_332)ctx);
        this.renderSearchField(ctx);
        this.renderButtomTheme(ctx, mouseX, mouseY);
        this.renderTheme(ctx, mouseX, mouseY);
        this.renderExpiryText(ctx);
        ctx.method_51448().method_22909();
    }

    private Function getHoveredFunction(int mouseX, int mouseY, int startX, int startY) {
        int idx = 0;
        for (Type category : this.renderCategories) {
            int panelX;
            if (mouseX < (panelX = startX + idx++ * 133) || mouseX > panelX + 125 || mouseY < startY || mouseY > startY + 280) continue;
            float offset = ((Float)scrollOffsets.get((Object)category)).floatValue();
            float currentY = (float)(startY + 25) - offset;
            for (Function function : Manager.FUNCTION_MANAGER.getFunctions(category)) {
                if (!this.isFunctionVisible(function)) continue;
                int functionHeight = 20;
                int fullSettingsHeight = this.computeSettingsHeight(function);
                float progress = ((Float)this.expandProgress.getOrDefault((Object)function, (Object)Float.valueOf((float)(function.expanded ? 1.0f : 0.0f)))).floatValue();
                int animatedSettingsHeight = Math.round((float)((float)fullSettingsHeight * progress));
                int totalHeight = functionHeight + animatedSettingsHeight;
                if (mouseX >= panelX && mouseX <= panelX + 125 && (float)mouseY >= currentY && (float)mouseY <= currentY + (float)functionHeight && mouseY >= startY + 25 && mouseY <= startY + 25 + 250) {
                    return function;
                }
                if (animatedSettingsHeight > 0) {
                    float settingY = currentY + (float)functionHeight;
                    int remaining = animatedSettingsHeight;
                    for (Setting setting : function.getSettings()) {
                        int settingHeight;
                        if (!setting.isVisible() || (settingHeight = this.getSettingRendererHeight(setting, 105)) <= 0) continue;
                        int visible = Math.max((int)0, (int)Math.min((int)settingHeight, (int)remaining));
                        if (visible <= 0) break;
                        if (mouseX >= panelX && mouseX <= panelX + 125 && (float)mouseY >= settingY && (float)mouseY <= settingY + (float)visible && mouseY >= startY + 25 && mouseY <= startY + 25 + 250) {
                            return function;
                        }
                        settingY += (float)(settingHeight + 1);
                        if ((remaining -= settingHeight + 1) > 0) continue;
                        break;
                    }
                }
                currentY += (float)totalHeight;
            }
        }
        return null;
    }

    private void drawDescription(class_332 ctx, String desc, int startY) {
        int descWidth = (int)FontUtils.durman[19].getWidth(desc);
        int descHeight = 20;
        int descX = (this.field_22789 - descWidth) / 2;
        int descY = startY - descHeight - 10;
        if (Manager.FUNCTION_MANAGER.clickGUI.blur.get() && Manager.FUNCTION_MANAGER.clickGUI.blurSetting.get("\u041e\u043f\u0438\u0441\u0430\u043d\u0438\u0435")) {
            RenderUtil.drawBlur(ctx.method_51448(), (float)(descX - 6), (float)descY - 3.5f, (float)(descWidth + 12), (float)descHeight, 12.0f, 8.0f, -1);
        }
        RenderUtil.drawRoundedRect(ctx.method_51448(), (float)(descX - 6), (float)descY - 3.5f, (float)(descWidth + 12), (float)descHeight, 6.0f, this.GUI_COLOR.getRGB());
        FontUtils.durman[19].drawLeftAligned(ctx.method_51448(), desc, descX, descY, Color.WHITE.getRGB());
    }

    private float updateExpandAnimation(Function f) {
        float target = f.expanded ? 1.0f : 0.0f;
        float prog = ((Float)this.expandProgress.getOrDefault((Object)f, (Object)Float.valueOf((float)target))).floatValue();
        if (Math.abs((float)(target - (prog = MathUtil.lerp(prog, target, 15.0f)))) < 0.001f) {
            prog = target;
        }
        this.expandProgress.put((Object)f, (Object)Float.valueOf((float)prog));
        return prog;
    }

    private void renderPanel(class_332 ctx, int x, int y, Type category, int mouseX, int mouseY) {
        if (Manager.FUNCTION_MANAGER.clickGUI.blur.get() && Manager.FUNCTION_MANAGER.clickGUI.blurSetting.get("\u041f\u0430\u043d\u0435\u043b\u0438")) {
            RenderUtil.drawBlur(ctx.method_51448(), (float)x, (float)y, 125.0f, 280.0f, 12.0f, 8.0f, -1);
        }
        RenderUtil.drawRoundedRect(ctx.method_51448(), (float)x, (float)y, 125.0f, 280.0f, 12.0f, this.GUI_COLOR.getRGB());
        String title = category.name();
        String icon = category.icon;
        FontUtils.sf_bold[20].drawLeftAligned(ctx.method_51448(), title, x + (125 - (int)FontUtils.sf_bold[20].getWidth(title)) / 2, y + 5 + 2, Color.WHITE.getRGB());
        FontUtils.icomoon[20].drawLeftAligned(ctx.method_51448(), icon, x + (125 - (int)FontUtils.sf_bold[20].getWidth(icon)) / 2 - 50, y + 5 + 2, Color.WHITE.getRGB());
        int maxBefore = this.calculateMaxScroll(category);
        float clampedTarget = class_3532.method_15363((float)((Float)scrollTargets.get((Object)category)).floatValue(), (float)0.0f, (float)maxBefore);
        float clampedOffset = class_3532.method_15363((float)((Float)scrollOffsets.get((Object)category)).floatValue(), (float)0.0f, (float)maxBefore);
        scrollTargets.put((Object)category, (Object)Float.valueOf((float)clampedTarget));
        scrollOffsets.put((Object)category, (Object)Float.valueOf((float)clampedOffset));
        float offset = ((Float)scrollOffsets.compute((Object)category, (k, v) -> {
            float target = ((Float)scrollTargets.get(k)).floatValue();
            float current = v.floatValue();
            float lerped = MathUtil.lerp(current, target, 20.0f);
            float smoothed = MathUtil.lerp(current, lerped, 12.0f);
            return Float.valueOf((float)smoothed);
        })).floatValue();
        this.renderScrollbar(ctx, x, y, category, offset);
        ctx.method_51448().method_22903();
        Scissor.push();
        Scissor.setFromComponentCoordinates((double)x, (double)(y + 25), (double)125.0, (double)250.0);
        float currentY = (float)(y + 25) - offset;
        for (Function f : Manager.FUNCTION_MANAGER.getFunctions(category)) {
            boolean hasSettings;
            int colorModule2;
            String textToRender;
            if (!this.isFunctionVisible(f)) continue;
            int functionHeight = 20;
            float prog = this.updateExpandAnimation(f);
            int fullSettingsHeight = this.computeSettingsHeight(f);
            int animatedSettingsHeight = (int)((float)fullSettingsHeight * prog);
            int totalHeight = functionHeight + animatedSettingsHeight;
            if (currentY + (float)totalHeight < (float)(y + 25) || currentY > (float)(y + 280)) {
                currentY += (float)totalHeight;
                continue;
            }
            ru.levin.modules.render.ClickGUI clickGUI = Manager.FUNCTION_MANAGER.clickGUI;
            int col1 = f.state ? ColorUtil.getColorStyle(30.0f) : new Color(198, 198, 198).getRGB();
            int col2 = f.state ? ColorUtil.getColorStyle(120.0f) : col1;
            int colorModule = f.state ? ColorUtil.getColorStyle(30.0f, clickGUI.alphaModules.get().intValue()) : new Color(198, 198, 198, clickGUI.alphaModules.get().intValue()).getRGB();
            int n = colorModule2 = f.state ? ColorUtil.getColorStyle(120.0f, clickGUI.alphaModules.get().intValue()) : colorModule;
            if (clickGUI.filling.get()) {
                RenderUtil.rectRGB(ctx.method_51448(), (float)(x + 4), currentY - 1.0f, 117.0f, (float)(totalHeight - 1), clickGUI.rounding.get().intValue(), colorModule2, colorModule2, colorModule2, colorModule2);
            }
            if (clickGUI.strike.get()) {
                RenderUtil.drawRoundedBorder(ctx.method_51448(), (float)(x + 4), currentY - 1.0f, 117.0f, (float)(totalHeight - 1), clickGUI.rounding.get().intValue(), 0.0f, colorModule2);
            }
            if (this.functionBinding && this.functions == f) {
                int bindCode = f.getBindCode();
                String keyName = bindCode != 0 ? ClientManager.getKey(bindCode) : "";
                textToRender = bindCode == 0 ? "Binding..." : "Binding... [" + keyName + "]";
            } else {
                textToRender = f.name;
            }
            FontUtils.sf_medium[16].renderGradientText(ctx.method_51448(), textToRender, x + 10, currentY + 3.0f, col1, col2);
            if (animatedSettingsHeight > 0) {
                float settingY = currentY + (float)functionHeight;
                ctx.method_51448().method_22903();
                Scissor.push();
                Scissor.setFromComponentCoordinates((double)(x + 1), (double)((int)settingY), (double)123.0, (double)animatedSettingsHeight);
                for (Setting setting : f.getSettings()) {
                    if (!setting.isVisible()) continue;
                    int settingHeight = 0;
                    if (setting instanceof BooleanSetting) {
                        BooleanSetting booleanSetting = (BooleanSetting)setting;
                        settingHeight = this.booleanSettingRenderer.getHeight();
                        this.booleanSettingRenderer.render(ctx, booleanSetting, x + 10, (int)settingY, 105, settingHeight);
                    } else if (setting instanceof BindBooleanSetting) {
                        BindBooleanSetting bindBooleanSetting = (BindBooleanSetting)setting;
                        settingHeight = this.bindbooleanSettingRenderer.getHeight();
                        this.bindbooleanSettingRenderer.render(ctx, bindBooleanSetting, x + 10, (int)settingY, 105, settingHeight);
                    } else if (setting instanceof BindSetting) {
                        BindSetting bindSetting = (BindSetting)setting;
                        settingHeight = this.bindSettingRenderer.getHeight();
                        this.bindSettingRenderer.render(ctx, bindSetting, x + 10, (int)settingY - 2, 105, settingHeight);
                    } else if (setting instanceof ModeSetting) {
                        ModeSetting modeSetting = (ModeSetting)setting;
                        settingHeight = this.modeSettingRenderer.getHeight(modeSetting, 105);
                        this.modeSettingRenderer.render(ctx, modeSetting, x + 10, (int)settingY, 105, settingHeight);
                    } else if (setting instanceof MultiSetting) {
                        MultiSetting multiSetting = (MultiSetting)setting;
                        settingHeight = this.multiSettingRenderer.getHeight(multiSetting, 105);
                        this.multiSettingRenderer.render(ctx, multiSetting, x + 10, (int)settingY, 105, settingHeight);
                    } else if (setting instanceof SliderSetting) {
                        SliderSetting sliderSetting = (SliderSetting)setting;
                        settingHeight = this.sliderSettingRenderer.getHeight();
                        this.sliderSettingRenderer.render(ctx, sliderSetting, x + 10, (int)settingY - 2, 105, settingHeight);
                    } else if (setting instanceof TextSetting) {
                        TextSetting textSetting = (TextSetting)setting;
                        settingHeight = this.textSettingRenderer.getHeight();
                        this.textSettingRenderer.render(ctx, textSetting, x + 10, (int)settingY, 105, settingHeight);
                    }
                    settingY += (float)(settingHeight + 1);
                }
                Scissor.pop();
                ctx.method_51448().method_22909();
            }
            boolean bl = hasSettings = !f.getSettings().isEmpty();
            if (hasSettings) {
                float currentProgress = ((Float)this.arrowRotationProgress.getOrDefault((Object)f, (Object)Float.valueOf((float)(f.expanded ? 1.0f : 0.0f)))).floatValue();
                currentProgress = MathUtil.lerp(currentProgress, f.expanded ? 1.0f : 0.0f, 15.0f);
                float f2 = f.expanded ? 1.0f : 0.0f;
                if (Math.abs((float)(f2 - currentProgress)) < 0.001f) {
                    currentProgress = f.expanded ? 1.0f : 0.0f;
                }
                this.arrowRotationProgress.put((Object)f, (Object)Float.valueOf((float)currentProgress));
                int arrowX = x + 125 - 15;
                int arrowY = (int)(currentY + 10.0f - 2.0f);
                ctx.method_51448().method_22903();
                ctx.method_51448().method_46416((float)arrowX, (float)arrowY, 0.0f);
                float angleRad = (float)Math.toRadians((double)(90.0f * currentProgress));
                Quaternionf rotation = new Quaternionf().fromAxisAngleRad((Vector3fc)new Vector3f(0.0f, 0.0f, 1.0f), angleRad);
                ctx.method_51448().method_22907(rotation);
                FontUtils.sf_medium[16].drawLeftAligned(ctx.method_51448(), "\u2192", -4.0f, -FontUtils.sf_medium[16].getHeight() / 2.0f, col1);
                ctx.method_51448().method_22909();
            }
            currentY += (float)totalHeight;
        }
        this.clampScrollForCategory(category);
        Scissor.pop();
        ctx.method_51448().method_22909();
    }

    private void renderScrollbar(class_332 ctx, int x, int y, Type category, float offset) {
        int maxScroll = this.calculateMaxScroll(category);
        if (maxScroll <= 0) {
            return;
        }
        int scrollbarWidth = 3;
        int scrollbarX = x + 125 - scrollbarWidth - 1;
        int scrollbarHeight = 220;
        int scrollbarY = y + 25 + 15;
        int scrollbarBgColor = new Color(0, 0, 0, 50).getRGB();
        RenderUtil.drawRoundedRect(ctx.method_51448(), (float)scrollbarX, (float)scrollbarY, (float)scrollbarWidth, (float)scrollbarHeight, 1.0f, scrollbarBgColor);
        float scrollProgress = offset / (float)maxScroll;
        int thumbHeight = Math.max((int)6, (int)((int)((float)scrollbarHeight * (250.0f / (float)(250 + maxScroll)))));
        int thumbY = scrollbarY + (int)(scrollProgress * (float)(scrollbarHeight - thumbHeight));
        int thumbColor = new Color(255, 255, 255, 150).getRGB();
        RenderUtil.drawRoundedRect(ctx.method_51448(), (float)scrollbarX, (float)thumbY, (float)scrollbarWidth, (float)thumbHeight, 1.0f, thumbColor);
    }

    public boolean method_25401(double mouseX, double mouseY, double scrollX, double scrollY) {
        int themeWidth = this.getThemeWidth();
        int themeX = this.getThemeX(themeWidth);
        int themeY = this.getThemeY();
        if (mouseX >= (double)themeX && mouseX <= (double)(themeX + themeWidth) && mouseY >= (double)themeY && mouseY <= (double)(themeY + 16)) {
            themeScrollTarget += (float)(-scrollY * 15.0);
            return true;
        }
        int totalWidth = this.renderCategories.size() * 133 - 8;
        int startX = (this.field_22789 - totalWidth) / 2;
        int startY = (this.field_22790 - 280) / 2;
        int i = 0;
        for (Type category : this.renderCategories) {
            int n = i++;
            int px = startX + n * 133;
            if (!(mouseX >= (double)px) || !(mouseX <= (double)(px + 125)) || !(mouseY >= (double)(startY + 25)) || !(mouseY <= (double)(startY + 25 + 250))) continue;
            int maxScroll = this.calculateMaxScroll(category);
            if (maxScroll > 0) {
                scrollTargets.compute((Object)category, (k, v) -> Float.valueOf((float)Math.max((float)0.0f, (float)Math.min((float)(v.floatValue() - (float)scrollY * 12.0f), (float)maxScroll))));
                return true;
            }
            return false;
        }
        return super.method_25401(mouseX, mouseY, scrollX, scrollY);
    }

    private int calculateMaxScroll(Type category) {
        int totalHeight = 0;
        for (Function f : Manager.FUNCTION_MANAGER.getFunctions(category)) {
            if (!this.isFunctionVisible(f)) continue;
            int functionHeight = 20;
            int fullSettingsHeight = this.computeSettingsHeight(f);
            float prog = ((Float)this.expandProgress.getOrDefault((Object)f, (Object)Float.valueOf((float)(f.expanded ? 1.0f : 0.0f)))).floatValue();
            int animated = Math.round((float)((float)fullSettingsHeight * prog));
            totalHeight += functionHeight + animated;
        }
        int maxScroll = totalHeight - 250;
        return Math.max((int)0, (int)maxScroll);
    }

    public boolean method_25400(char c, int keyCode) {
        if (this.searchState.focused) {
            String prevText = this.searchState.text;
            if (this.searchState.text.length() < 30) {
                String before = this.searchState.text.substring(0, this.searchState.cursorPosition);
                String after = this.searchState.text.substring(this.searchState.cursorPosition);
                this.searchState.text = before + c + after;
                ++this.searchState.cursorPosition;
            }
            if (!prevText.equals((Object)this.searchState.text)) {
                this.resetScrollForAllCategories();
            }
            return true;
        }
        for (Type category : this.renderCategories) {
            for (Function function : Manager.FUNCTION_MANAGER.getFunctions(category)) {
                if (!function.expanded) continue;
                for (Setting setting : function.getSettings()) {
                    TextSetting textSetting;
                    if (!(setting instanceof TextSetting) || !(textSetting = (TextSetting)setting).isFocused() || !this.textSettingRenderer.charTyped(textSetting, c, keyCode)) continue;
                    return true;
                }
            }
        }
        return super.method_25400(c, keyCode);
    }

    public boolean method_25404(int keyCode, int scanCode, int modifiers) {
        if (this.isClose) {
            return true;
        }
        for (Type category : this.renderCategories) {
            for (Function function : Manager.FUNCTION_MANAGER.getFunctions(category)) {
                if (!this.isFunctionVisible(function) || !function.expanded) continue;
                for (Setting setting : function.getSettings()) {
                    BindBooleanSetting bindBooleanSetting;
                    TextSetting textSetting;
                    BindSetting bindSetting;
                    if (!setting.isVisible()) continue;
                    if (setting instanceof BindBooleanSetting && (bindBooleanSetting = (BindBooleanSetting)setting).isListeningForBind()) {
                        if (keyCode == 256 || keyCode == 261) {
                            bindBooleanSetting.setKey(0);
                        } else {
                            bindBooleanSetting.setKey(keyCode);
                        }
                        bindBooleanSetting.setListeningForBind(false);
                        return true;
                    }
                    if (setting instanceof BindSetting && (bindSetting = (BindSetting)setting).isBinding()) {
                        if (keyCode == 256 || keyCode == 261) {
                            bindSetting.setKey(-1);
                        } else {
                            bindSetting.setKey(keyCode);
                        }
                        bindSetting.setBinding(false);
                        return true;
                    }
                    if (!(setting instanceof TextSetting) || !(textSetting = (TextSetting)setting).isFocused() || !this.textSettingRenderer.keyPressed(textSetting, keyCode, scanCode, modifiers)) continue;
                    return true;
                }
            }
        }
        if (this.functionBinding && this.functions != null) {
            if (keyCode == 256 || keyCode == 261) {
                this.functions.setBindCode(0);
            } else {
                this.functions.setBindCode(keyCode);
            }
            this.functionBinding = false;
            this.functions = null;
            return true;
        }
        if (this.searchState.focused) {
            String prevText = this.searchState.text;
            switch (keyCode) {
                case 259: {
                    if (this.searchState.cursorPosition > 0 && !this.searchState.text.isEmpty()) {
                        this.searchState.text = this.searchState.text.substring(0, this.searchState.cursorPosition - 1) + this.searchState.text.substring(this.searchState.cursorPosition);
                        --this.searchState.cursorPosition;
                    }
                    if (!prevText.equals((Object)this.searchState.text)) {
                        this.resetScrollForAllCategories();
                    }
                    return true;
                }
                case 261: {
                    if (this.searchState.cursorPosition < this.searchState.text.length()) {
                        this.searchState.text = this.searchState.text.substring(0, this.searchState.cursorPosition) + this.searchState.text.substring(this.searchState.cursorPosition + 1);
                    }
                    if (!prevText.equals((Object)this.searchState.text)) {
                        this.resetScrollForAllCategories();
                    }
                    return true;
                }
                case 263: {
                    if (this.searchState.cursorPosition > 0) {
                        --this.searchState.cursorPosition;
                    }
                    return true;
                }
                case 262: {
                    if (this.searchState.cursorPosition < this.searchState.text.length()) {
                        ++this.searchState.cursorPosition;
                    }
                    return true;
                }
                case 256: 
                case 257: {
                    this.searchState.focused = false;
                    return true;
                }
            }
        }
        return super.method_25404(keyCode, scanCode, modifiers);
    }

    private void resetScrollForAllCategories() {
        for (Type category : this.renderCategories) {
            scrollTargets.put((Object)category, (Object)Float.valueOf((float)0.0f));
            scrollOffsets.put((Object)category, (Object)Float.valueOf((float)0.0f));
        }
    }

    public void method_25393() {
        super.method_25393();
        long currentTime = System.currentTimeMillis();
        if (currentTime - this.searchState.lastCursorBlink >= 500L) {
            this.searchState.cursorVisible = !this.searchState.cursorVisible;
            this.searchState.lastCursorBlink = currentTime;
        }
    }

    public void method_25419() {
        if (this.isClose) {
            return;
        }
        this.draggingPicker1 = false;
        this.draggingPicker2 = false;
        this.isClose = true;
        this.animationOpen.setDirection(class_2350.class_2352.field_11060);
        this.animationOpen.reset();
    }

    private int getSearchWidth() {
        return 180;
    }

    private int getSearchX(int searchWidth) {
        return (this.field_22789 - searchWidth) / 2;
    }

    private int getSearchY() {
        return (this.field_22790 + 280) / 2 + 10;
    }

    private void renderSearchField(class_332 ctx) {
        int textX;
        String displayText;
        int textColor;
        int searchWidth = this.getSearchWidth();
        int searchX = this.getSearchX(searchWidth);
        int searchY = this.getSearchY();
        ru.levin.modules.render.ClickGUI clickGUI = Manager.FUNCTION_MANAGER.clickGUI;
        if (clickGUI.blur.get() && clickGUI.blurSetting.get("\u041f\u043e\u0438\u0441\u043a")) {
            RenderUtil.drawBlur(ctx.method_51448(), (float)searchX, (float)searchY, (float)searchWidth, 20.0f, 6.0f, 12.0f, -1);
        }
        RenderUtil.drawRoundedRect(ctx.method_51448(), (float)searchX, (float)searchY, (float)searchWidth, 20.0f, 6.0f, this.GUI_COLOR.getRGB());
        if (this.searchState.text.isEmpty() && !this.searchState.focused) {
            displayText = "\u041f\u043e\u0438\u0441\u043a...";
            textColor = new Color(255, 255, 255, 120).getRGB();
            int textWidth = (int)FontUtils.sf_medium[18].getWidth(displayText);
            textX = searchX + (searchWidth - textWidth) / 2;
        } else {
            String text = this.searchState.text;
            if (this.searchState.focused && this.searchState.cursorVisible) {
                int pos = Math.min((int)this.searchState.cursorPosition, (int)text.length());
                text = text.substring(0, pos) + "|" + text.substring(pos);
            }
            displayText = text;
            textColor = Color.WHITE.getRGB();
            textX = searchX + 6;
        }
        int textY = (int)((float)searchY + (20.0f - FontUtils.sf_medium[18].getHeight()) / 2.0f);
        FontUtils.sf_medium[18].drawLeftAligned(ctx.method_51448(), displayText, textX, textY, textColor);
    }

    private int getThemeWidth() {
        return 180;
    }

    private int getThemeX(int searchWidth) {
        return (this.field_22789 - searchWidth) / 2;
    }

    private int getThemeY() {
        return (this.field_22790 + 280) / 2 + 40;
    }

    private void renderButtomTheme(class_332 ctx, double mouseX, double mouseY) {
        int searchWidth = this.getSearchWidth();
        int searchX = this.getSearchX(searchWidth);
        int searchY = this.getSearchY();
        int buttonX = searchX + 185;
        int buttonY = searchY + 2;
        int buttonWidth = 16;
        int buttonHeight = 16;
        boolean hovered = mouseX >= (double)buttonX && mouseX <= (double)(buttonX + buttonWidth) && mouseY >= (double)buttonY && mouseY <= (double)(buttonY + buttonHeight);
        int color = hovered ? this.GUI_COLOR.brighter().getRGB() : this.GUI_COLOR.getRGB();
        RenderUtil.drawRoundedRect(ctx.method_51448(), (float)buttonX, (float)buttonY, (float)buttonWidth, (float)buttonHeight, 2.0f, color);
        RenderUtil.drawTexture(ctx.method_51448(), "images/gui/colors2.png", buttonX + 3, (float)buttonY + 2.5f, 10.0f, 10.0f, 0.0f, Color.white.getRGB());
    }

    private void renderTheme(class_332 ctx, int mouseX, int mouseY) {
        float targetAlpha = this.themeMenuTarget > 0.01f ? 1.0f : 0.0f;
        this.themeAlphaAnim += (targetAlpha - this.themeAlphaAnim) * 0.15f;
        if (this.themeAlphaAnim < 0.01f) {
            return;
        }
        this.themeMenuAnim += (this.themeMenuTarget - this.themeMenuAnim) * 0.2f;
        if (this.themeMenuAnim < 0.01f) {
            return;
        }
        int themeWidth = this.getThemeWidth();
        int themeX = this.getThemeX(themeWidth);
        int themeY = this.getThemeY();
        float offsetY = (1.0f - this.themeMenuAnim) * 10.0f;
        themeScrollOffset = MathUtil.lerp(themeScrollOffset, themeScrollTarget, 15.0f);
        int panelColor = ColorUtil.applyAlpha(this.GUI_COLOR.getRGB(), this.themeAlphaAnim);
        if (Manager.FUNCTION_MANAGER.clickGUI.blur.get() && Manager.FUNCTION_MANAGER.clickGUI.blurSetting.get("\u0422\u0435\u043c\u044b")) {
            RenderUtil.drawBlur(ctx.method_51448(), (float)themeX, (float)themeY + offsetY, (float)themeWidth, 16.0f, 3.0f, 12.0f, -1);
        }
        RenderUtil.drawRoundedRect(ctx.method_51448(), (float)themeX, (float)themeY + offsetY, (float)themeWidth, 16.0f, 3.0f, panelColor);
        int circleSize = 11;
        int padding = 5;
        int totalThemes = Manager.STYLE_MANAGER.getStyles().size() + 1;
        float maxScroll = Math.max((int)0, (int)((totalThemes - 11) * (circleSize + padding)));
        themeScrollTarget = class_3532.method_15363((float)themeScrollTarget, (float)0.0f, (float)maxScroll);
        themeScrollOffset = class_3532.method_15363((float)themeScrollOffset, (float)0.0f, (float)maxScroll);
        if (totalThemes > 11) {
            int arrowY;
            int arrowColor = ColorUtil.applyAlpha(Color.WHITE.getRGB(), this.themeAlphaAnim * 0.6f);
            if (themeScrollTarget > 0.0f) {
                arrowY = themeY + 8;
                FontUtils.sf_medium[16].drawLeftAligned(ctx.method_51448(), "\u2190", themeX - 10, arrowY - 5, arrowColor);
            }
            if (themeScrollTarget < maxScroll) {
                arrowY = themeY + 8;
                int arrowX = themeX + themeWidth + 4;
                FontUtils.sf_medium[16].drawLeftAligned(ctx.method_51448(), "\u2192", arrowX, arrowY - 5, arrowColor);
            }
        }
        ctx.method_51448().method_22903();
        Scissor.push();
        Scissor.setFromComponentCoordinates((double)(themeX + 1), (double)((float)themeY + offsetY), (double)(themeWidth - 2), (double)16.0);
        float startX = (float)(themeX + padding) - themeScrollOffset;
        int centerY = (int)((float)(themeY + (16 - circleSize) / 2) + 0.9f + offsetY);
        String hoveredTheme = null;
        int x = (int)startX;
        int y = centerY;
        int pickerSize = circleSize;
        if (selectedColor1 != -1 && selectedColor2 != -1) {
            Iterator vec = new Vector4i(ColorUtil.gradient(5, 0, selectedColor1, selectedColor2), ColorUtil.gradient(5, 180, selectedColor1, selectedColor2), ColorUtil.gradient(5, 90, selectedColor1, selectedColor2), ColorUtil.gradient(5, 360, selectedColor1, selectedColor2));
            RenderUtil.rectRGB(ctx.method_51448(), (float)x, (float)y + 0.5f, (float)circleSize, (float)circleSize, 5.0f, ColorUtil.applyAlpha(vec.w, this.themeAlphaAnim), ColorUtil.applyAlpha(vec.x, this.themeAlphaAnim), ColorUtil.applyAlpha(vec.y, this.themeAlphaAnim), ColorUtil.applyAlpha(vec.z, this.themeAlphaAnim));
        } else {
            RenderUtil.drawTexture(ctx.method_51448(), "images/gui/pips.png", x, (float)y + 0.5f, pickerSize, pickerSize, 5.0f, ColorUtil.applyAlpha(Color.WHITE.getRGB(), this.themeAlphaAnim));
        }
        if (RenderUtil.isHovered(mouseX, mouseY, x, y, circleSize, circleSize)) {
            RenderUtil.drawRoundedBorder(ctx.method_51448(), (float)(x - 1), (float)y - 0.5f, (float)(circleSize + 2), (float)(circleSize + 2), 5.0f, 0.1f, ColorUtil.applyAlpha(Color.WHITE.getRGB(), this.themeAlphaAnim));
            hoveredTheme = "\u041b\u041a\u041c - \u0421\u043e\u0437\u0434\u0430\u0442\u044c \u0441\u0432\u043e\u044e \u0442\u0435\u043c\u0443";
        }
        startX += (float)(circleSize + padding);
        for (Style style : Manager.STYLE_MANAGER.getStyles()) {
            int[] colors = style.colors;
            int c1 = colors[0];
            int c2 = colors.length > 1 ? colors[1] : colors[0];
            Vector4i vec = new Vector4i(ColorUtil.gradient(5, 0, c1, c2), ColorUtil.gradient(5, 180, c1, c2), ColorUtil.gradient(5, 90, c1, c2), ColorUtil.gradient(5, 360, c1, c2));
            x = (int)startX;
            y = centerY;
            RenderUtil.rectRGB(ctx.method_51448(), (float)x, (float)y + 0.5f, (float)circleSize, (float)circleSize, 5.0f, ColorUtil.applyAlpha(vec.w, this.themeAlphaAnim), ColorUtil.applyAlpha(vec.x, this.themeAlphaAnim), ColorUtil.applyAlpha(vec.y, this.themeAlphaAnim), ColorUtil.applyAlpha(vec.z, this.themeAlphaAnim));
            if (RenderUtil.isHovered(mouseX, mouseY, x, y, circleSize, circleSize)) {
                hoveredTheme = style.name;
            }
            startX += (float)(circleSize + padding);
        }
        Scissor.pop();
        ctx.method_51448().method_22909();
        float animSpeed = 0.2f;
        float targetAnim = colorPickerOpen ? 1.0f : 0.0f;
        this.colorPickerAnim += (targetAnim - this.colorPickerAnim) * animSpeed;
        if (this.colorPickerAnim > 0.01f) {
            int fixedX = themeX + padding;
            int fixedY = centerY;
            this.renderColorPickers(ctx, fixedX, fixedY, mouseX, mouseY);
        }
        this.themeNameAnim = hoveredTheme != null ? (this.themeNameAnim += (1.0f - this.themeNameAnim) * 0.2f) : (this.themeNameAnim += (0.0f - this.themeNameAnim) * 0.2f);
        if (this.themeNameAnim > 0.01f && hoveredTheme != null) {
            int screenWidth = ctx.method_51421();
            int textWidth = (int)FontUtils.sf_medium[18].getWidth(hoveredTheme);
            int textX = (screenWidth - textWidth) / 2;
            int textColor = ColorUtil.applyAlpha(Color.WHITE.getRGB(), this.themeNameAnim * this.themeAlphaAnim);
            FontUtils.sf_medium[18].drawLeftAligned(ctx.method_51448(), hoveredTheme, textX, centerY + 18, textColor);
            if (hoveredTheme.toLowerCase().contains((CharSequence)"custom")) {
                int tipColor = ColorUtil.applyAlpha(Color.WHITE.getRGB(), this.themeNameAnim * this.themeAlphaAnim * 0.7f);
                String tipText = "\u041f\u041a\u041c \u2014 \u0443\u0434\u0430\u043b\u0438\u0442\u044c";
                int tipWidth = (int)FontUtils.sf_medium[14].getWidth(tipText);
                int tipX = (screenWidth - tipWidth) / 2;
                FontUtils.sf_medium[14].drawLeftAligned(ctx.method_51448(), tipText, tipX, centerY + 32, tipColor);
            }
        }
    }

    private void renderColorPickers(class_332 ctx, int x, int y, int mouseX, int mouseY) {
        int panelWidth = 85;
        int panelHeight = 51;
        float animOffsetX = (1.0f - this.colorPickerAnim) * 30.0f;
        float animScale = 0.95f + 0.05f * this.colorPickerAnim;
        float alphaMult = this.colorPickerAnim;
        int panelX = (int)((float)(x - panelWidth - 20) + animOffsetX);
        int panelY = y - panelHeight / 2 - 12;
        ctx.method_51448().method_22903();
        ctx.method_51448().method_46416((float)panelX + (float)panelWidth / 2.0f, (float)panelY + (float)panelHeight / 2.0f, 0.0f);
        ctx.method_51448().method_22905(animScale, animScale, 1.0f);
        ctx.method_51448().method_46416((float)(-panelWidth) / 2.0f, (float)(-panelHeight) / 2.0f, 0.0f);
        int baseColor = this.GUI_COLOR.getRGB();
        if (Manager.FUNCTION_MANAGER.clickGUI.blur.get() && Manager.FUNCTION_MANAGER.clickGUI.blurSetting.get("\u0421\u043e\u0437\u0434\u0430\u043d\u0438\u0435 \u0442\u0435\u043c\u044b")) {
            RenderUtil.drawBlur(ctx.method_51448(), 0.0f, 0.0f, (float)panelWidth, (float)panelHeight, 4.0f, 12.0f, -1);
        }
        RenderUtil.drawRoundedRect(ctx.method_51448(), 0.0f, 0.0f, (float)panelWidth, (float)panelHeight, 4.0f, ColorUtil.applyAlpha(baseColor, alphaMult));
        int picker1Size = 30;
        int picker1X = 5;
        int picker1Y = 5;
        RenderUtil.drawTexture(ctx.method_51448(), "images/gui/pick.png", picker1X, picker1Y, picker1Size, picker1Size, 14.0f, ColorUtil.applyAlpha(Color.WHITE.getRGB(), alphaMult));
        RenderUtil.drawRoundedBorder(ctx.method_51448(), (float)picker1X, (float)picker1Y, (float)picker1Size, (float)picker1Size, 14.0f, 0.1f, ColorUtil.applyAlpha(Color.WHITE.getRGB(), alphaMult));
        int dotX1 = (int)((float)picker1X + this.picker1CursorX * (float)picker1Size);
        int dotY1 = (int)((float)picker1Y + this.picker1CursorY * (float)picker1Size);
        RenderUtil.drawCircle(ctx.method_51448(), dotX1, dotY1, 4.0f, ColorUtil.applyAlpha(Color.BLACK.getRGB(), alphaMult));
        int picker2Size = 30;
        int picker2X = 50;
        int picker2Y = 5;
        RenderUtil.drawTexture(ctx.method_51448(), "images/gui/pick.png", picker2X, picker2Y, picker2Size, picker2Size, 14.0f, ColorUtil.applyAlpha(Color.WHITE.getRGB(), alphaMult));
        RenderUtil.drawRoundedBorder(ctx.method_51448(), (float)picker2X, (float)picker2Y, (float)picker2Size, (float)picker2Size, 14.0f, 0.1f, ColorUtil.applyAlpha(Color.WHITE.getRGB(), alphaMult));
        int dotX2 = (int)((float)picker2X + this.picker2CursorX * (float)picker2Size);
        int dotY2 = (int)((float)picker2Y + this.picker2CursorY * (float)picker2Size);
        RenderUtil.drawCircle(ctx.method_51448(), dotX2, dotY2, 4.0f, ColorUtil.applyAlpha(Color.BLACK.getRGB(), alphaMult));
        int closeButtonSize = 10;
        int closeButtonX = panelWidth - closeButtonSize;
        boolean closeButtonY = false;
        RenderUtil.drawRoundedRect(ctx.method_51448(), (float)closeButtonX, (float)closeButtonY, (float)closeButtonSize, (float)closeButtonSize, new Vector4f(0.0f, 4.0f, 0.0f, 4.0f), ColorUtil.applyAlpha(Color.WHITE.getRGB(), alphaMult));
        FontUtils.sf_medium[20].drawLeftAligned(ctx.method_51448(), "\u00d7", closeButtonX + 2, (float)closeButtonY - 1.5f, ColorUtil.applyAlpha(Color.RED.getRGB(), alphaMult));
        RenderUtil.drawRoundedRect(ctx.method_51448(), 14.0f, 39.0f, 56.0f, 8.0f, new Vector4f(1.0f, 1.0f, 1.0f, 1.0f), ColorUtil.applyAlpha(Color.WHITE.getRGB(), alphaMult));
        FontUtils.durman[12].drawLeftAligned(ctx.method_51448(), "\u0414\u043e\u0431\u0430\u0432\u0438\u0442\u044c \u0442\u0435\u043c\u0443", 18.0f, 39.0f, ColorUtil.applyAlpha(Color.BLACK.getRGB(), alphaMult));
        ctx.method_51448().method_22909();
    }

    public boolean method_25403(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (button == 0 && colorPickerOpen) {
            int panelWidth = 85;
            int panelHeight = 51;
            int panelX = this.getThemeX(this.getThemeWidth()) - panelWidth - 20;
            int panelY = this.getThemeY() - panelHeight / 2 - 12;
            int picker1Size = 30;
            int picker1X = panelX + 5;
            int picker1Y = panelY + 5;
            int picker2Size = 30;
            int picker2X = panelX + 50;
            int picker2Y = panelY + 5;
            if (this.draggingPicker1) {
                float nx = (float)(mouseX - (double)picker1X) / (float)picker1Size;
                float ny = (float)(mouseY - (double)picker1Y) / (float)picker1Size;
                this.picker1CursorX = class_3532.method_15363((float)nx, (float)0.0f, (float)1.0f);
                this.picker1CursorY = class_3532.method_15363((float)ny, (float)0.0f, (float)1.0f);
                selectedColor1 = ColorUtil.getPixelColor(ResourceProvider.color_image, this.picker1CursorX, this.picker1CursorY);
                return true;
            }
            if (this.draggingPicker2) {
                float nx = (float)(mouseX - (double)picker2X) / (float)picker2Size;
                float ny = (float)(mouseY - (double)picker2Y) / (float)picker2Size;
                this.picker2CursorX = class_3532.method_15363((float)nx, (float)0.0f, (float)1.0f);
                this.picker2CursorY = class_3532.method_15363((float)ny, (float)0.0f, (float)1.0f);
                selectedColor2 = ColorUtil.getPixelColor(ResourceProvider.color_image, this.picker2CursorX, this.picker2CursorY);
                return true;
            }
        }
        if (this.draggingSlider != null && button == 0) {
            this.sliderSettingRenderer.mouseDragged(this.draggingSlider, mouseX, this.draggingSliderX, this.draggingSliderWidth);
            return true;
        }
        return super.method_25403(mouseX, mouseY, button, deltaX, deltaY);
    }

    public boolean method_25406(double mouseX, double mouseY, int button) {
        this.draggingPicker1 = false;
        this.draggingPicker2 = false;
        if (this.draggingSlider != null) {
            this.sliderSettingRenderer.mouseReleased(this.draggingSlider);
            this.draggingSlider = null;
            return true;
        }
        return super.method_25406(mouseX, mouseY, button);
    }

    public boolean method_25402(double mouseX, double mouseY, int button) {
        int totalWidth = this.renderCategories.size() * 133 - 8;
        int startX = (this.field_22789 - totalWidth) / 2;
        int startY = (this.field_22790 - 280) / 2;
        int searchWidth = this.getSearchWidth();
        int searchX = this.getSearchX(searchWidth);
        int searchY = this.getSearchY();
        if (colorPickerOpen) {
            int themeWidth = this.getThemeWidth();
            int themeX = this.getThemeX(themeWidth);
            int themeY = this.getThemeY();
            int circleSize = 11;
            int padding = 5;
            float offsetY = (1.0f - this.themeMenuAnim) * 10.0f;
            int centerY = (int)((float)(themeY + (16 - circleSize) / 2) + 0.9f + offsetY);
            int fixedX = themeX + padding;
            int fixedY = centerY;
            int panelWidth = 85;
            int panelHeight = 51;
            int panelX = fixedX - panelWidth - 20;
            int panelY = fixedY - panelHeight / 2 - 12;
            int picker1Size = 30;
            int picker1X = panelX + 5;
            int picker1Y = panelY + 5;
            int picker2Size = 30;
            int picker2X = panelX + 50;
            int picker2Y = panelY + 5;
            int closeButtonSize = 10;
            int closeButtonX = panelX + panelWidth - closeButtonSize;
            int closeButtonY = panelY;
            if (mouseX >= (double)closeButtonX && mouseX <= (double)(closeButtonX + closeButtonSize) && mouseY >= (double)closeButtonY && mouseY <= (double)(closeButtonY + closeButtonSize)) {
                colorPickerOpen = false;
                return true;
            }
            if (mouseX >= (double)picker1X && mouseX <= (double)(picker1X + picker1Size) && mouseY >= (double)picker1Y && mouseY <= (double)(picker1Y + picker1Size)) {
                float nx = (float)(mouseX - (double)picker1X) / (float)picker1Size;
                float ny = (float)(mouseY - (double)picker1Y) / (float)picker1Size;
                this.draggingPicker1 = true;
                this.picker1CursorX = Math.max((float)0.0f, (float)Math.min((float)1.0f, (float)nx));
                this.picker1CursorY = Math.max((float)0.0f, (float)Math.min((float)1.0f, (float)ny));
                selectedColor1 = ColorUtil.getPixelColor(ResourceProvider.color_image, this.picker1CursorX, this.picker1CursorY);
                return true;
            }
            if (mouseX >= (double)picker2X && mouseX <= (double)(picker2X + picker2Size) && mouseY >= (double)picker2Y && mouseY <= (double)(picker2Y + picker2Size)) {
                float nx = (float)(mouseX - (double)picker2X) / (float)picker2Size;
                float ny = (float)(mouseY - (double)picker2Y) / (float)picker2Size;
                this.draggingPicker2 = true;
                this.picker2CursorX = Math.max((float)0.0f, (float)Math.min((float)1.0f, (float)nx));
                this.picker2CursorY = Math.max((float)0.0f, (float)Math.min((float)1.0f, (float)ny));
                selectedColor2 = ColorUtil.getPixelColor(ResourceProvider.color_image, this.picker2CursorX, this.picker2CursorY);
                return true;
            }
            int addButtonX = panelX + 14;
            int addButtonY = panelY + 39;
            int addButtonWidth = 56;
            int addButtonHeight = 8;
            if (mouseX >= (double)addButtonX && mouseX <= (double)(addButtonX + addButtonWidth) && mouseY >= (double)addButtonY && mouseY <= (double)(addButtonY + addButtonHeight)) {
                String baseName;
                boolean exists;
                String candidate = baseName = "Custom";
                int index = 2;
                block0 : do {
                    exists = false;
                    for (Style s : Manager.STYLE_MANAGER.getStyles()) {
                        if (!s.name.equals((Object)candidate)) continue;
                        exists = true;
                        candidate = baseName + "-" + index++;
                        continue block0;
                    }
                } while (exists);
                int[] colors = new int[]{selectedColor1, selectedColor2};
                Style newStyle = new Style(candidate, colors);
                Manager.STYLE_MANAGER.addCustomTheme(candidate, selectedColor1, selectedColor2);
                Manager.STYLE_MANAGER.setTheme(newStyle);
                colorPickerOpen = false;
                return true;
            }
        }
        if (mouseX >= (double)searchX && mouseX <= (double)(searchX + searchWidth) && mouseY >= (double)searchY && mouseY <= (double)(searchY + 20)) {
            this.searchState.focused = true;
            this.searchState.cursorPosition = this.searchState.text.length();
            return true;
        }
        this.searchState.focused = false;
        int buttonX = searchX + 185;
        int buttonY = searchY + 2;
        int buttonWidth = 16;
        int buttonHeight = 16;
        if (mouseX >= (double)buttonX && mouseX <= (double)(buttonX + buttonWidth) && mouseY >= (double)buttonY && mouseY <= (double)(buttonY + buttonHeight)) {
            themeMenu = !themeMenu;
            float f = this.themeMenuTarget = themeMenu ? 1.0f : 0.0f;
        }
        if (themeMenu) {
            int themeWidth = this.getThemeWidth();
            int themeX = this.getThemeX(themeWidth);
            int themeY = this.getThemeY();
            int circleSize = 11;
            int padding = 5;
            int totalThemes = Manager.STYLE_MANAGER.getStyles().size() + 1;
            float maxScroll = Math.max((int)0, (int)((totalThemes - 11) * (circleSize + padding)));
            if (themeScrollTarget > 0.0f && mouseX >= (double)(themeX - 15) && mouseX <= (double)(themeX - 5) && mouseY >= (double)themeY && mouseY <= (double)(themeY + 16)) {
                themeScrollTarget -= (float)((circleSize + padding) * 3);
                return true;
            }
            if (themeScrollTarget < maxScroll && mouseX >= (double)(themeX + themeWidth + 5) && mouseX <= (double)(themeX + themeWidth + 15) && mouseY >= (double)themeY && mouseY <= (double)(themeY + 16)) {
                themeScrollTarget += (float)((circleSize + padding) * 3);
                return true;
            }
            float currentX = (float)(themeX + padding) - themeScrollTarget;
            int centerY = themeY + (16 - circleSize) / 2;
            int visibleAreaEndX = themeX + themeWidth;
            if (currentX + (float)circleSize >= (float)themeX && currentX <= (float)visibleAreaEndX && mouseX >= (double)currentX && mouseX <= (double)(currentX + (float)circleSize) && mouseY >= (double)centerY && mouseY <= (double)(centerY + circleSize)) {
                colorPickerOpen = !colorPickerOpen;
                return true;
            }
            currentX += (float)(circleSize + padding);
            if (button == 0) {
                for (Style style : Manager.STYLE_MANAGER.getStyles()) {
                    if (currentX + (float)circleSize < (float)themeX || currentX > (float)visibleAreaEndX) {
                        currentX += (float)(circleSize + padding);
                        continue;
                    }
                    if (mouseX >= (double)currentX && mouseX <= (double)(currentX + (float)circleSize) && mouseY >= (double)centerY && mouseY <= (double)(centerY + circleSize)) {
                        Manager.STYLE_MANAGER.setTheme(style);
                        return true;
                    }
                    currentX += (float)(circleSize + padding);
                }
            }
            if (button == 1) {
                currentX = (float)(themeX + padding + circleSize + padding) - themeScrollTarget;
                for (Style style : new ArrayList(Manager.STYLE_MANAGER.getStyles())) {
                    if (currentX + (float)circleSize < (float)themeX || currentX > (float)visibleAreaEndX) {
                        currentX += (float)(circleSize + padding);
                        continue;
                    }
                    if (mouseX >= (double)currentX && mouseX <= (double)(currentX + (float)circleSize) && mouseY >= (double)centerY && mouseY <= (double)(centerY + circleSize)) {
                        if (style.name.startsWith("Custom")) {
                            Manager.STYLE_MANAGER.removeStyle(style);
                            return true;
                        }
                        return true;
                    }
                    currentX += (float)(circleSize + padding);
                }
            }
        }
        if (this.functionBinding && this.functions != null) {
            int code = -(button + 2);
            this.functions.setBindCode(code);
            this.functionBinding = false;
            this.functions = null;
            return true;
        }
        for (Type category : this.renderCategories) {
            for (Function function : Manager.FUNCTION_MANAGER.getFunctions(category)) {
                if (!function.expanded) continue;
                for (Setting setting : function.getSettings()) {
                    BindSetting bindSetting;
                    int code;
                    BindBooleanSetting bindBooleanSetting;
                    if (!setting.isVisible()) continue;
                    if (setting instanceof BindBooleanSetting && (bindBooleanSetting = (BindBooleanSetting)setting).isListeningForBind()) {
                        code = -(button + 2);
                        bindBooleanSetting.setKey(code);
                        bindBooleanSetting.setListeningForBind(false);
                        return true;
                    }
                    if (!(setting instanceof BindSetting) || !(bindSetting = (BindSetting)setting).isBinding()) continue;
                    code = -(button + 2);
                    bindSetting.setKey(code);
                    bindSetting.setBinding(false);
                    return true;
                }
            }
        }
        int idx = 0;
        block7 : for (Type category : this.renderCategories) {
            int panelX = startX + idx++ * 133;
            float offset = ((Float)scrollOffsets.get((Object)category)).floatValue();
            float currentY = (float)(startY + 25) - offset;
            for (Function function : Manager.FUNCTION_MANAGER.getFunctions(category)) {
                float prog;
                if (!this.isFunctionVisible(function)) continue;
                int functionHeight = 20;
                int fullSettingsHeight = this.computeSettingsHeight(function);
                int animatedSettingsHeight = Math.round((float)((float)fullSettingsHeight * (prog = ((Float)this.expandProgress.getOrDefault((Object)function, (Object)Float.valueOf((float)(function.expanded ? 1.0f : 0.0f)))).floatValue())));
                int totalHeight = functionHeight + animatedSettingsHeight;
                if (currentY + (float)totalHeight < (float)(startY + 25)) {
                    currentY += (float)totalHeight;
                    continue;
                }
                if (currentY > (float)(startY + 25 + 250)) continue block7;
                if (mouseX >= (double)panelX && mouseX <= (double)(panelX + 125) && mouseY >= (double)currentY && mouseY <= (double)(currentY + (float)functionHeight) && mouseY >= (double)(startY + 25) && mouseY <= (double)(startY + 25 + 250)) {
                    if (button == 0) {
                        function.toggle();
                        return true;
                    }
                    if (button == 1) {
                        function.expanded = !function.expanded;
                        this.clampScrollForCategory(category);
                        return true;
                    }
                    if (button == 2) {
                        this.functionBinding = true;
                        this.functions = function;
                        return true;
                    }
                }
                if (animatedSettingsHeight > 0) {
                    float settingY = currentY + (float)functionHeight;
                    int remaining = animatedSettingsHeight;
                    for (Setting setting : function.getSettings()) {
                        int settingHeight;
                        if (!setting.isVisible() || (settingHeight = this.getSettingRendererHeight(setting, 105)) <= 0) continue;
                        int visible = Math.max((int)0, (int)Math.min((int)settingHeight, (int)remaining));
                        if (visible <= 0) break;
                        if (mouseX >= (double)panelX && mouseX <= (double)(panelX + 125) && mouseY >= (double)settingY && mouseY <= (double)(settingY + (float)visible) && mouseY >= (double)(startY + 25) && mouseY <= (double)(startY + 25 + 250)) {
                            TextSetting textSetting;
                            int settingX = panelX + 10;
                            int settingWidth = 105;
                            if (setting instanceof BooleanSetting) {
                                BooleanSetting booleanSetting = (BooleanSetting)setting;
                                if (this.booleanSettingRenderer.mouseClicked(booleanSetting, mouseX, mouseY, button, settingX, (int)settingY, settingWidth, visible)) {
                                    return true;
                                }
                            } else if (setting instanceof BindBooleanSetting) {
                                BindBooleanSetting bindBooleanSetting = (BindBooleanSetting)setting;
                                if (this.bindbooleanSettingRenderer.mouseClicked(bindBooleanSetting, mouseX, mouseY, button, settingX, (int)settingY, settingWidth, visible)) {
                                    return true;
                                }
                            } else if (setting instanceof BindSetting) {
                                BindSetting bindSetting = (BindSetting)setting;
                                if (this.bindSettingRenderer.mouseClicked(bindSetting, mouseX, mouseY, button, settingX, (int)settingY - 2, settingWidth, visible)) {
                                    return true;
                                }
                            } else if (setting instanceof ModeSetting) {
                                ModeSetting modeSetting = (ModeSetting)setting;
                                if (this.modeSettingRenderer.mouseClicked(modeSetting, mouseX, mouseY, button, settingX, (int)settingY, settingWidth, visible)) {
                                    return true;
                                }
                            } else if (setting instanceof MultiSetting) {
                                MultiSetting multiSetting = (MultiSetting)setting;
                                if (this.multiSettingRenderer.mouseClicked(multiSetting, mouseX, mouseY, button, settingX, (int)settingY, settingWidth, visible)) {
                                    return true;
                                }
                            } else if (setting instanceof SliderSetting) {
                                SliderSetting sliderSetting = (SliderSetting)setting;
                                if (this.sliderSettingRenderer.mouseClicked(sliderSetting, mouseX, mouseY, button, settingX, (int)settingY - 2, settingWidth, visible)) {
                                    this.draggingSlider = sliderSetting;
                                    this.draggingSliderX = settingX;
                                    this.draggingSliderWidth = settingWidth;
                                    return true;
                                }
                            } else if (setting instanceof TextSetting && this.textSettingRenderer.mouseClicked(textSetting = (TextSetting)setting, mouseX, mouseY, button, settingX, (int)settingY, settingWidth, visible)) {
                                return true;
                            }
                        }
                        settingY += (float)(settingHeight + 1);
                        if ((remaining -= settingHeight + 1) > 0) continue;
                        break;
                    }
                }
                currentY += (float)totalHeight;
            }
        }
        for (Type category : this.renderCategories) {
            for (Function function : Manager.FUNCTION_MANAGER.getFunctions(category)) {
                if (!function.expanded) continue;
                for (Setting setting : function.getSettings()) {
                    if (!(setting instanceof TextSetting)) continue;
                    TextSetting textSetting = (TextSetting)setting;
                    textSetting.setFocused(false);
                }
            }
        }
        return super.method_25402(mouseX, mouseY, button);
    }

    private void renderExpiryText(class_332 context) {
        String text = Manager.USER_PROFILE.getExpiry();
        int margin = 5;
        int textHeight = (int)FontUtils.durman[18].getHeight();
        int screenHeight = mc.method_22683().method_4502();
        FontUtils.durman[18].drawLeftAligned(context.method_51448(), "\u041e\u043a\u043e\u043d\u0447\u0430\u043d\u0438\u0435 - " + text, margin + 4, screenHeight - textHeight - margin, Color.WHITE.getRGB());
    }

    private boolean isFunctionVisible(Function function) {
        String searchTextLower = this.searchState.text.toLowerCase();
        return searchTextLower.isEmpty() || function.name.toLowerCase().contains((CharSequence)searchTextLower) || function.keywords.toLowerCase().contains((CharSequence)searchTextLower);
    }

    public void method_25420(class_332 drawContext, int mouseX, int mouseY, float delta) {
    }

    public boolean method_25421() {
        return false;
    }

    private int computeSettingsHeight(Function f) {
        int settingsHeight = 0;
        for (Setting setting : f.getSettings()) {
            if (!setting.isVisible()) continue;
            if (setting instanceof BooleanSetting) {
                settingsHeight += this.booleanSettingRenderer.getHeight() + 1;
                continue;
            }
            if (setting instanceof BindBooleanSetting) {
                settingsHeight += this.bindbooleanSettingRenderer.getHeight() + 1;
                continue;
            }
            if (setting instanceof BindSetting) {
                settingsHeight += this.bindSettingRenderer.getHeight() + 1;
                continue;
            }
            if (setting instanceof ModeSetting) {
                settingsHeight += this.modeSettingRenderer.getHeight((ModeSetting)setting, 105) + 2;
                continue;
            }
            if (setting instanceof MultiSetting) {
                settingsHeight += this.multiSettingRenderer.getHeight((MultiSetting)setting, 105) + 2;
                continue;
            }
            if (setting instanceof SliderSetting) {
                settingsHeight += this.sliderSettingRenderer.getHeight() + 1;
                continue;
            }
            if (!(setting instanceof TextSetting)) continue;
            settingsHeight += this.textSettingRenderer.getHeight() + 1;
        }
        return Math.max((int)0, (int)settingsHeight);
    }

    private int getSettingRendererHeight(Setting setting, int width) {
        if (!setting.isVisible()) {
            return 0;
        }
        if (setting instanceof BooleanSetting) {
            return this.booleanSettingRenderer.getHeight();
        }
        if (setting instanceof BindBooleanSetting) {
            return this.bindbooleanSettingRenderer.getHeight();
        }
        if (setting instanceof BindSetting) {
            return this.bindSettingRenderer.getHeight();
        }
        if (setting instanceof ModeSetting) {
            ModeSetting modeSetting = (ModeSetting)setting;
            return this.modeSettingRenderer.getHeight(modeSetting, width);
        }
        if (setting instanceof MultiSetting) {
            MultiSetting multiSetting = (MultiSetting)setting;
            return this.multiSettingRenderer.getHeight(multiSetting, width);
        }
        if (setting instanceof SliderSetting) {
            return this.sliderSettingRenderer.getHeight();
        }
        if (setting instanceof TextSetting) {
            return this.textSettingRenderer.getHeight();
        }
        return 0;
    }

    private void clampScrollForCategory(Type category) {
        int maxScroll = this.calculateMaxScroll(category);
        float clampedTarget = class_3532.method_15363((float)((Float)scrollTargets.get((Object)category)).floatValue(), (float)0.0f, (float)maxScroll);
        float clampedOffset = class_3532.method_15363((float)((Float)scrollOffsets.get((Object)category)).floatValue(), (float)0.0f, (float)maxScroll);
        scrollTargets.put((Object)category, (Object)Float.valueOf((float)clampedTarget));
        scrollOffsets.put((Object)category, (Object)Float.valueOf((float)clampedOffset));
    }

    static {
        colorPickerOpen = false;
        selectedColor1 = Color.WHITE.getRGB();
        selectedColor2 = Color.WHITE.getRGB();
    }
}

