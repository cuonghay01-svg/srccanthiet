/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Math
 *  java.lang.NoSuchFieldError
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.String
 *  java.util.function.Supplier
 *  net.minecraft.class_1268
 *  net.minecraft.class_1306
 *  net.minecraft.class_1309
 *  net.minecraft.class_1764
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_1839
 *  net.minecraft.class_1937
 *  net.minecraft.class_310
 *  net.minecraft.class_3532
 *  net.minecraft.class_4587
 *  net.minecraft.class_4597
 *  net.minecraft.class_4608
 *  net.minecraft.class_742
 *  net.minecraft.class_746
 *  net.minecraft.class_7833
 *  net.minecraft.class_811
 *  net.minecraft.class_918
 *  org.joml.Quaternionf
 */
package ru.levin.modules.render;

import java.util.function.Supplier;
import net.minecraft.class_1268;
import net.minecraft.class_1306;
import net.minecraft.class_1309;
import net.minecraft.class_1764;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1839;
import net.minecraft.class_1937;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_4608;
import net.minecraft.class_742;
import net.minecraft.class_746;
import net.minecraft.class_7833;
import net.minecraft.class_811;
import net.minecraft.class_918;
import org.joml.Quaternionf;
import ru.levin.events.Event;
import ru.levin.events.impl.render.EventHeldItemRenderer;
import ru.levin.manager.Manager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.Type;
import ru.levin.modules.render.ViewModel;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;

@FunctionAnnotation(name="SwingAnimations", desc="\u041a\u0440\u0430\u0441\u0438\u0432\u044b\u0435 \u0430\u043d\u0438\u043c\u0430\u0446\u0438\u0438 \u0434\u043b\u044f \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u0430 \u0432 \u0440\u0443\u043a\u0435", type=Type.Render)
public class SwingAnimations
extends Function {
    private final ModeSetting mode = new ModeSetting("\u0422\u0438\u043f", "Smooth", "Smooth", "Block", "ToBack", "SelfBack", "360", "Down", "Glide", "DropDown", "DeadCode");
    public final BooleanSetting slowAnimation = new BooleanSetting("\u041f\u043b\u0430\u0432\u043d\u043e\u0441\u0442\u044c", false);
    public final SliderSetting slowAnimationSpeed = new SliderSetting("\u0421\u0438\u043b\u0430 \u043f\u043b\u0430\u0432\u043d\u043e\u0441\u0442\u0438", 12.0, 1.0, 50.0, 1.0, (Supplier<Boolean>)((Supplier)() -> this.slowAnimation.get()));
    private final SliderSetting corner = new SliderSetting("\u0423\u0433\u043e\u043b", 12.0, 1.0, 360.0, 1.0);
    private final SliderSetting slant = new SliderSetting("\u041d\u0430\u043a\u043b\u043e\u043d", 12.0, 1.0, 360.0, 1.0);

    public SwingAnimations() {
        this.addSettings(this.mode, this.slowAnimation, this.slowAnimationSpeed, this.corner, this.slant);
    }

    /*
     * Exception decompiling
     */
    private void renderSwordAnimation(class_4587 matrices, float swingProgress, float equipProgress, class_1306 arm) {
        // This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
        // org.benf.cfr.reader.b.a.a.c.y$c
        // org.benf.cfr.reader.b.a.a.c.y.c(SwitchStringRewriter.java:253)
        // org.benf.cfr.reader.b.a.a.c.y.a(SwitchStringRewriter.java:30)
        // org.benf.cfr.reader.b.a.a.c.y$b.a(SwitchStringRewriter.java:217)
        // org.benf.cfr.reader.b.a.a.c.b.m.a(ResetAfterTest.java:24)
        // org.benf.cfr.reader.b.a.a.c.b.e.a(KleeneN.java:24)
        // org.benf.cfr.reader.b.a.a.c.b.k.a(MatchSequence.java:26)
        // org.benf.cfr.reader.b.a.a.c.b.m.a(ResetAfterTest.java:23)
        // org.benf.cfr.reader.b.a.a.c.y.a(SwitchStringRewriter.java:102)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:722)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:182)
        // org.benf.cfr.reader.b.f.a(CodeAnalyser.java:127)
        // org.benf.cfr.reader.entities.attributes.f.c(AttributeCode.java:96)
        // org.benf.cfr.reader.entities.g.p(Method.java:396)
        // org.benf.cfr.reader.entities.d.e(ClassFile.java:890)
        // org.benf.cfr.reader.entities.d.b(ClassFile.java:792)
        // org.benf.cfr.reader.b.a(Driver.java:128)
        // org.benf.cfr.reader.a.a(CfrDriverImpl.java:63)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.decompileWithCFR(JavaExtractionWorker.kt:61)
        // com.njlabs.showjava.decompilers.JavaExtractionWorker.doWork(JavaExtractionWorker.kt:130)
        // com.njlabs.showjava.decompilers.BaseDecompiler.withAttempt(BaseDecompiler.kt:108)
        // com.njlabs.showjava.workers.DecompilerWorker$b.run(DecompilerWorker.kt:118)
        // java.util.concurrent.ThreadPoolExecutor.runWorker(ThreadPoolExecutor.java:1154)
        // java.util.concurrent.ThreadPoolExecutor$Worker.run(ThreadPoolExecutor.java:652)
        // java.lang.Thread.run(Thread.java:1563)
        throw new IllegalStateException("Decompilation failed");
    }

    public void renderFirstPersonItem(class_742 player, float tickDelta, float pitch, class_1268 hand, float swingProgress, class_1799 item, float equipProgress, class_4587 matrices, class_4597 vertexConsumers, int light) {
        if (!player.method_31550()) {
            boolean bl = hand == class_1268.field_5808;
            class_1306 arm = bl ? player.method_6068() : player.method_6068().method_5928();
            matrices.method_22903();
            if (item.method_31574(class_1802.field_8399)) {
                int i;
                boolean bl2 = class_1764.method_7781((class_1799)item);
                boolean bl3 = arm == class_1306.field_6183;
                int n = i = bl3 ? 1 : -1;
                if (player.method_6115() && player.method_6014() > 0 && player.method_6058() == hand) {
                    this.applyEquipOffset(matrices, arm, equipProgress);
                    matrices.method_46416((float)i * -0.4785682f, -0.094387f, 0.05731531f);
                    matrices.method_22907(class_7833.field_40714.rotationDegrees(-11.935f));
                    matrices.method_22907(class_7833.field_40716.rotationDegrees((float)i * 65.3f));
                    matrices.method_22907(class_7833.field_40718.rotationDegrees((float)i * -9.785f));
                    float f = (float)item.method_7935((class_1309)SwingAnimations.mc.field_1724) - ((float)SwingAnimations.mc.field_1724.method_6014() - tickDelta + 1.0f);
                    float g = f / (float)class_1764.method_7775((class_1799)item, (class_1309)SwingAnimations.mc.field_1724);
                    if (g > 1.0f) {
                        g = 1.0f;
                    }
                    if (g > 0.1f) {
                        float h = class_3532.method_15374((float)((f - 0.1f) * 1.3f));
                        float j = g - 0.1f;
                        float k = h * j;
                        matrices.method_46416(k * 0.0f, k * 0.004f, k * 0.0f);
                    }
                    matrices.method_46416(g * 0.0f, g * 0.0f, g * 0.04f);
                    matrices.method_22905(1.0f, 1.0f, 1.0f + g * 0.2f);
                    matrices.method_22907(class_7833.field_40715.rotationDegrees((float)i * 45.0f));
                } else {
                    float fx = -0.4f * class_3532.method_15374((float)(class_3532.method_15355((float)swingProgress) * 3.1415927f));
                    float gx = 0.2f * class_3532.method_15374((float)(class_3532.method_15355((float)swingProgress) * 6.2831855f));
                    float h = -0.2f * class_3532.method_15374((float)(swingProgress * 3.1415927f));
                    matrices.method_46416((float)i * fx, gx, h);
                    this.applyEquipOffset(matrices, arm, equipProgress);
                    this.applySwingOffset(matrices, arm, swingProgress);
                    if (bl2 && swingProgress < 0.001f && bl) {
                        matrices.method_46416((float)i * -0.641864f, 0.0f, 0.0f);
                        matrices.method_22907(class_7833.field_40716.rotationDegrees((float)i * 10.0f));
                    }
                }
                EventHeldItemRenderer event = new EventHeldItemRenderer(hand, item, equipProgress, matrices);
                Event.call(event);
                this.renderItem((class_1309)player, item, bl3 ? class_811.field_4322 : class_811.field_4321, !bl3, matrices, vertexConsumers, light);
            } else {
                boolean bl2 = arm == class_1306.field_6183;
                ViewModel viewModel = Manager.FUNCTION_MANAGER.viewModel;
                if (viewModel.state) {
                    if (bl2) {
                        matrices.method_46416(viewModel.right_x.get().floatValue(), viewModel.right_y.get().floatValue(), viewModel.right_z.get().floatValue());
                    } else {
                        matrices.method_46416(-viewModel.left_x.get().floatValue(), viewModel.left_y.get().floatValue(), viewModel.left_z.get().floatValue());
                    }
                }
                if (player.method_6115() && player.method_6014() > 0 && player.method_6058() == hand) {
                    int l = bl2 ? 1 : -1;
                    switch (item.method_7976()) {
                        case field_8952: 
                        case field_8949: {
                            this.applyEquipOffset(matrices, arm, equipProgress);
                            break;
                        }
                        case field_8950: 
                        case field_8946: {
                            this.applyEatOrDrinkTransformation(matrices, tickDelta, arm, item);
                            this.applyEquipOffset(matrices, arm, equipProgress);
                            break;
                        }
                        case field_8953: {
                            this.applyEquipOffset(matrices, arm, equipProgress);
                            matrices.method_46416((float)l * -0.2785682f, 0.18344387f, 0.15731531f);
                            matrices.method_22907(class_7833.field_40714.rotationDegrees(-13.935f));
                            matrices.method_22907(class_7833.field_40716.rotationDegrees((float)l * 35.3f));
                            matrices.method_22907(class_7833.field_40718.rotationDegrees((float)l * -9.785f));
                            float mx = (float)item.method_7935((class_1309)SwingAnimations.mc.field_1724) - ((float)SwingAnimations.mc.field_1724.method_6014() - tickDelta + 1.0f);
                            float fxx = mx / 20.0f;
                            fxx = (fxx * fxx + fxx * 2.0f) / 3.0f;
                            if (fxx > 1.0f) {
                                fxx = 1.0f;
                            }
                            if (fxx > 0.1f) {
                                float gx = class_3532.method_15374((float)((mx - 0.1f) * 1.3f));
                                float h = fxx - 0.1f;
                                float j = gx * h;
                                matrices.method_46416(j * 0.0f, j * 0.004f, j * 0.0f);
                            }
                            matrices.method_46416(fxx * 0.0f, fxx * 0.0f, fxx * 0.04f);
                            matrices.method_22905(1.0f, 1.0f, 1.0f + fxx * 0.2f);
                            matrices.method_22907(class_7833.field_40715.rotationDegrees((float)l * 45.0f));
                            break;
                        }
                        case field_8951: {
                            this.applyEquipOffset(matrices, arm, equipProgress);
                            matrices.method_46416((float)l * -0.5f, 0.7f, 0.1f);
                            matrices.method_22907(class_7833.field_40714.rotationDegrees(-55.0f));
                            matrices.method_22907(class_7833.field_40716.rotationDegrees((float)l * 35.3f));
                            matrices.method_22907(class_7833.field_40718.rotationDegrees((float)l * -9.785f));
                            float m = (float)item.method_7935((class_1309)SwingAnimations.mc.field_1724) - ((float)SwingAnimations.mc.field_1724.method_6014() - tickDelta + 1.0f);
                            float fx = m / 10.0f;
                            if (fx > 1.0f) {
                                fx = 1.0f;
                            }
                            if (fx > 0.1f) {
                                float gx = class_3532.method_15374((float)((m - 0.1f) * 1.3f));
                                float h = fx - 0.1f;
                                float j = gx * h;
                                matrices.method_46416(j * 0.0f, j * 0.004f, j * 0.0f);
                            }
                            matrices.method_46416(0.0f, 0.0f, fx * 0.2f);
                            matrices.method_22905(1.0f, 1.0f, 1.0f + fx * 0.2f);
                            matrices.method_22907(class_7833.field_40715.rotationDegrees((float)l * 45.0f));
                            break;
                        }
                        case field_42717: {
                            this.applyBrushTransformation(matrices, tickDelta, arm, item, equipProgress);
                        }
                    }
                } else if (player.method_6123()) {
                    this.applyEquipOffset(matrices, arm, equipProgress);
                    int l = bl2 ? 1 : -1;
                    matrices.method_46416((float)l * -0.4f, 0.8f, 0.3f);
                    matrices.method_22907(class_7833.field_40716.rotationDegrees((float)l * 65.0f));
                    matrices.method_22907(class_7833.field_40718.rotationDegrees((float)l * -85.0f));
                } else if (arm == SwingAnimations.mc.field_1724.method_6068() && this.state) {
                    this.renderSwordAnimation(matrices, swingProgress, equipProgress, arm);
                } else {
                    float n = -0.4f * class_3532.method_15374((float)(class_3532.method_15355((float)swingProgress) * 3.1415927f));
                    float mxx = 0.2f * class_3532.method_15374((float)(class_3532.method_15355((float)swingProgress) * 6.2831855f));
                    float fxxx = -0.2f * class_3532.method_15374((float)(swingProgress * 3.1415927f));
                    int o = bl2 ? 1 : -1;
                    matrices.method_46416((float)o * n, mxx, fxxx);
                    this.applyEquipOffset(matrices, arm, equipProgress);
                    this.applySwingOffset(matrices, arm, swingProgress);
                }
                EventHeldItemRenderer event = new EventHeldItemRenderer(hand, item, equipProgress, matrices);
                Event.call(event);
                this.renderItem((class_1309)player, item, bl2 ? class_811.field_4322 : class_811.field_4321, !bl2, matrices, vertexConsumers, light);
            }
            matrices.method_22909();
        }
    }

    private void applyBrushTransformation(class_4587 matrices, float tickDelta, class_1306 arm, class_1799 stack, float equipProgress) {
        this.applyEquipOffset(matrices, arm, equipProgress);
        float f = SwingAnimations.mc.field_1724.method_6014() % 10;
        float g = f - tickDelta + 1.0f;
        float h = 1.0f - g / 10.0f;
        float n = -15.0f + 75.0f * class_3532.method_15362((float)(h * 2.0f * 3.1415927f));
        if (arm != class_1306.field_6183) {
            matrices.method_22904(0.1, 0.83, 0.35);
            matrices.method_22907(class_7833.field_40714.rotationDegrees(-80.0f));
            matrices.method_22907(class_7833.field_40716.rotationDegrees(-90.0f));
            matrices.method_22907(class_7833.field_40714.rotationDegrees(n));
            matrices.method_22904(-0.3, 0.22, 0.35);
        } else {
            matrices.method_22904(-0.25, 0.22, 0.35);
            matrices.method_22907(class_7833.field_40714.rotationDegrees(-80.0f));
            matrices.method_22907(class_7833.field_40716.rotationDegrees(90.0f));
            matrices.method_22907(class_7833.field_40718.rotationDegrees(0.0f));
            matrices.method_22907(class_7833.field_40714.rotationDegrees(n));
        }
    }

    private void applyEatOrDrinkTransformation(class_4587 matrices, float tickDelta, class_1306 arm, class_1799 stack) {
        float h;
        float f = (float)SwingAnimations.mc.field_1724.method_6014() - tickDelta + 1.0f;
        float g = f / (float)stack.method_7935((class_1309)SwingAnimations.mc.field_1724);
        if (g < 0.8f) {
            h = class_3532.method_15379((float)(class_3532.method_15362((float)(f / 4.0f * 3.1415927f)) * 0.1f));
            matrices.method_46416(0.0f, h, 0.0f);
        }
        h = 1.0f - (float)Math.pow((double)g, (double)27.0);
        int i = arm == class_1306.field_6183 ? 1 : -1;
        matrices.method_46416(h * 0.6f * (float)i, h * -0.5f, h * 0.0f);
        matrices.method_22907(class_7833.field_40716.rotationDegrees((float)i * h * 90.0f));
        matrices.method_22907(class_7833.field_40714.rotationDegrees(h * 10.0f));
        matrices.method_22907(class_7833.field_40718.rotationDegrees((float)i * h * 30.0f));
    }

    private void applyEquipOffset(class_4587 matrices, class_1306 arm, float equipProgress) {
        int i = arm == class_1306.field_6183 ? 1 : -1;
        matrices.method_46416((float)i * 0.56f, -0.52f + equipProgress * -0.6f, -0.72f);
    }

    private void applySwingOffset(class_4587 matrices, class_1306 arm, float swingProgress) {
        int i = arm == class_1306.field_6183 ? 1 : -1;
        float f = class_3532.method_15374((float)(swingProgress * swingProgress * 3.1415927f));
        matrices.method_22907(class_7833.field_40716.rotationDegrees((float)i * (45.0f + f * -20.0f)));
        float g = class_3532.method_15374((float)(class_3532.method_15355((float)swingProgress) * 3.1415927f));
        matrices.method_22907(class_7833.field_40718.rotationDegrees((float)i * g * -20.0f));
        matrices.method_22907(class_7833.field_40714.rotationDegrees(g * -80.0f));
        matrices.method_22907(class_7833.field_40716.rotationDegrees((float)i * -45.0f));
    }

    public void renderItem(class_1309 entity, class_1799 stack, class_811 renderMode, boolean leftHanded, class_4587 matrices, class_4597 vertexConsumers, int light) {
        if (!stack.method_7960()) {
            mc.method_1480().method_23177(entity, stack, renderMode, leftHanded, matrices, vertexConsumers, entity.method_37908(), light, class_4608.field_21444, entity.method_5628() + renderMode.ordinal());
        }
    }

    @Override
    public void onEvent(Event event) {
    }

}

