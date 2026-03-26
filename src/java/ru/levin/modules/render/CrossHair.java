/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.awt.Color
 *  java.lang.Number
 *  java.lang.String
 *  net.minecraft.class_1041
 *  net.minecraft.class_239
 *  net.minecraft.class_310
 *  net.minecraft.class_332
 *  net.minecraft.class_3966
 *  net.minecraft.class_4587
 *  net.minecraft.class_746
 *  net.minecraft.class_9779
 */
package ru.levin.modules.render;

import java.awt.Color;
import net.minecraft.class_1041;
import net.minecraft.class_239;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_3966;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import net.minecraft.class_9779;
import ru.levin.events.Event;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;
import ru.levin.util.color.ColorUtil;
import ru.levin.util.math.MathUtil;
import ru.levin.util.render.RenderUtil;

@FunctionAnnotation(name="CrossHair", type=Type.Render)
public class CrossHair
extends Function {
    private final SliderSetting attackSetting = new SliderSetting("\u0420\u0430\u0437\u043c\u0435\u0440 \u043f\u0440\u0438 \u0443\u0434\u0430\u0440\u0435", 6.0, 0.0, 20.0, 1.0);
    private final SliderSetting indentSetting = new SliderSetting("\u0421\u0431\u043b\u0438\u0436\u0435\u043d\u043d\u043e\u0441\u0442\u044c", 2.0, 0.0, 5.0, 1.0);
    private final SliderSetting size1Setting = new SliderSetting("\u0412\u044b\u0441\u043e\u0442\u0430 \u043b\u0438\u043d\u0438\u0439", 6.0, 2.0, 10.0, 1.0);
    private final SliderSetting size2Setting = new SliderSetting("\u0422\u043e\u043b\u0449\u0438\u043d\u0430 \u043b\u0438\u043d\u0438\u0439", 2.0, 2.0, 4.0, 1.0);
    private float red = 0.0f;

    public CrossHair() {
        this.addSettings(this.attackSetting, this.indentSetting, this.size1Setting, this.size2Setting);
    }

    @Override
    public void onEvent(Event event) {
    }

    public void render(class_332 drawContext) {
        this.red = MathUtil.interpolateSmooth(2.0, this.red, CrossHair.mc.field_1765 instanceof class_3966 ? 5.0f : 1.0f);
        int firstColor = ColorUtil.multRed(Color.WHITE.getRGB(), this.red);
        int secondColor = Color.BLACK.getRGB();
        float x = (float)mc.method_22683().method_4486() / 2.0f;
        float y = (float)mc.method_22683().method_4502() / 2.0f;
        float cooldown = (float)this.attackSetting.get().intValue() - (float)this.attackSetting.get().intValue() * CrossHair.mc.field_1724.method_7261(mc.method_61966().method_60637(true));
        float size = this.size1Setting.get().floatValue();
        float size2 = this.size2Setting.get().floatValue();
        float offset = size2 / 2.0f;
        float indent = (float)this.indentSetting.get().intValue() + cooldown;
        this.renderMain(drawContext, x, y, size, size2, 1.0f, indent, offset, secondColor);
        this.renderMain(drawContext, x, y, size, size2, 0.0f, indent, offset, firstColor);
    }

    private void renderMain(class_332 drawContext, float x, float y, float size, float size2, float padding, float indent, float offset, int color) {
        RenderUtil.drawRoundedRect(drawContext.method_51448(), x - offset - padding / 2.0f, y - size - indent - padding / 2.0f, size2 + padding, size + padding, 0.0f, color);
        RenderUtil.drawRoundedRect(drawContext.method_51448(), x - offset - padding / 2.0f, y + indent - padding / 2.0f, size2 + padding, size + padding, 0.0f, color);
        RenderUtil.drawRoundedRect(drawContext.method_51448(), x - size - indent - padding / 2.0f, y - offset - padding / 2.0f, size + padding, size2 + padding, 0.0f, color);
        RenderUtil.drawRoundedRect(drawContext.method_51448(), x + indent - padding / 2.0f, y - offset - padding / 2.0f, size + padding, size2 + padding, 0.0f, color);
    }
}

