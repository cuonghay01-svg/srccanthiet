/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.awt.Color
 *  java.lang.Number
 *  java.lang.String
 *  net.minecraft.class_2246
 *  net.minecraft.class_2248
 *  net.minecraft.class_2338
 *  net.minecraft.class_238
 *  net.minecraft.class_2680
 *  net.minecraft.class_310
 *  net.minecraft.class_4587
 *  net.minecraft.class_638
 *  net.minecraft.class_746
 */
package ru.levin.modules.misc;

import java.awt.Color;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_638;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.render.EventRender3D;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;
import ru.levin.util.render.RenderUtil;

@FunctionAnnotation(name="Xray", desc="\u0418\u043a\u0441\u0440\u0435\u0439", type=Type.Misc)
public class Xray
extends Function {
    public static SliderSetting radius = new SliderSetting("\u0420\u0430\u0434\u0438\u0443\u0441", 20.0, 1.0, 30.0, 1.0);
    public static BooleanSetting ancient = new BooleanSetting("\u041d\u0435\u0437\u0435\u0440\u0438\u0442", true);
    public static BooleanSetting diamond = new BooleanSetting("\u0410\u043b\u043c\u0430\u0437\u044b", true);
    public static BooleanSetting emerald = new BooleanSetting("\u0418\u0437\u0443\u043c\u0440\u0443\u0434\u044b", true);
    public static BooleanSetting gold = new BooleanSetting("\u0417\u043e\u043b\u043e\u0442\u043e", true);
    public static BooleanSetting iron = new BooleanSetting("\u0416\u0435\u043b\u0435\u0437\u043e", true);
    public static BooleanSetting coal = new BooleanSetting("\u0423\u0433\u043e\u043b\u044c", true);
    public static BooleanSetting redstone = new BooleanSetting("\u0420\u0435\u0434\u0441\u0442\u043e\u0443\u043d", true);
    public static BooleanSetting lapise = new BooleanSetting("\u041b\u0430\u0437\u0443\u0440\u0438\u0442", true);

    public Xray() {
        this.addSettings(radius, ancient, diamond, emerald, gold, iron, coal, redstone, lapise);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventRender3D) {
            EventRender3D e = (EventRender3D)event;
            int x = (int)(Xray.mc.field_1724.method_23317() - 30.0);
            while ((double)x <= Xray.mc.field_1724.method_23317() + (double)radius.get().floatValue()) {
                int y = (int)(Xray.mc.field_1724.method_23318() - 30.0);
                while ((double)y <= Xray.mc.field_1724.method_23318() + (double)radius.get().floatValue()) {
                    int z = (int)(Xray.mc.field_1724.method_23321() - 30.0);
                    while ((double)z <= Xray.mc.field_1724.method_23321() + (double)radius.get().floatValue()) {
                        class_2338 pos = new class_2338(x, y, z);
                        class_2680 state = Xray.mc.field_1687.method_8320(pos);
                        class_238 box = new class_238(pos).method_1011(0.01);
                        class_4587 poseStack = new class_4587();
                        if (ancient.get() && state.method_26204() == class_2246.field_22109) {
                            RenderUtil.render3D.drawHoleOutline(box, Color.green.getRGB(), 2.0f);
                        }
                        if (diamond.get() && state.method_26204() == class_2246.field_10442) {
                            RenderUtil.render3D.drawHoleOutline(box, new Color(0, 255, 255, 80).getRGB(), 2.0f);
                        }
                        if (emerald.get() && state.method_26204() == class_2246.field_10013) {
                            RenderUtil.render3D.drawHoleOutline(box, new Color(0, 128, 0, 80).getRGB(), 2.0f);
                        }
                        if (gold.get() && state.method_26204() == class_2246.field_10571) {
                            RenderUtil.render3D.drawHoleOutline(box, new Color(255, 255, 0, 80).getRGB(), 2.0f);
                        }
                        if (iron.get() && state.method_26204() == class_2246.field_10212) {
                            RenderUtil.render3D.drawHoleOutline(box, new Color(192, 192, 192, 80).getRGB(), 2.0f);
                        }
                        if (coal.get() && state.method_26204() == class_2246.field_10418) {
                            RenderUtil.render3D.drawHoleOutline(box, new Color(0, 0, 0, 80).getRGB(), 2.0f);
                        }
                        if (redstone.get() && state.method_26204() == class_2246.field_10080) {
                            RenderUtil.render3D.drawHoleOutline(box, new Color(255, 0, 0, 80).getRGB(), 2.0f);
                        }
                        if (lapise.get() && state.method_26204() == class_2246.field_10090) {
                            RenderUtil.render3D.drawHoleOutline(box, new Color(0, 0, 255, 80).getRGB(), 2.0f);
                        }
                        ++z;
                    }
                    ++y;
                }
                ++x;
            }
        }
    }
}

