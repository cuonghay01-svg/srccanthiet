/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.awt.Color
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.function.Supplier
 *  ru.levin.modules.FunctionAnnotation
 *  ru.levin.modules.Type
 *  ru.levin.modules.setting.BooleanSetting
 *  ru.levin.modules.setting.ModeSetting
 *  ru.levin.modules.setting.SliderSetting
 */
package ru.levin.modules.render;

import java.awt.Color;
import java.util.Arrays;
import java.util.Collection;
import java.util.function.Supplier;
import ru.levin.events.Event;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.MultiSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;

@FunctionAnnotation(name="ClickGUI", desc="\u0423\u043f\u0440\u0430\u0432\u043b\u0435\u043d\u0438\u0435/\u041a\u0430\u0441\u0442\u043e\u043c\u0438\u0437\u0430\u0446\u0438\u044f GUI", type=Type.Render, key=344)
public class ClickGUI
extends Function {
    public final ModeSetting colorGUI = new ModeSetting("\u0422\u0435\u043c\u0430", "\u0421\u0432\u0435\u0442\u043b\u043e-\u0447\u0451\u0440\u043d\u0430\u044f", new String[]{"\u0421\u0432\u0435\u0442\u043b\u043e-\u0447\u0451\u0440\u043d\u0430\u044f", "\u0422\u0451\u043c\u043d\u0430\u044f"});
    public final SliderSetting alpha = new SliderSetting("\u041f\u0440\u043e\u0437\u0440\u0430\u0447\u043d\u043e\u0441\u0442\u044c", 200.0, 120.0, 255.0, 1.0);
    public final BooleanSetting blur = new BooleanSetting("\u0420\u0430\u0437\u043c\u044b\u0442\u0438\u0435", true);
    public final MultiSetting blurSetting = new MultiSetting((Supplier<Boolean>)((Supplier)() -> this.blur.get()), "\u042d\u043b\u0435\u043c\u0435\u043d\u0442\u044b", (Collection<String>)Arrays.asList((Object[])new String[]{"\u041f\u043e\u0438\u0441\u043a", "\u041f\u0430\u043d\u0435\u043b\u0438"}), new String[]{"\u041f\u043e\u0438\u0441\u043a", "\u0422\u0435\u043c\u044b", "\u041f\u0430\u043d\u0435\u043b\u0438", "\u041e\u043f\u0438\u0441\u0430\u043d\u0438\u0435", "\u0421\u043e\u0437\u0434\u0430\u043d\u0438\u0435 \u0442\u0435\u043c\u044b"});
    public final BooleanSetting strike = new BooleanSetting("\u041e\u0431\u0432\u043e\u0434\u043a\u0430 \u0434\u043b\u044f \u043c\u043e\u0434\u0443\u043b\u0435\u0439", true);
    public final BooleanSetting filling = new BooleanSetting("\u0417\u0430\u043b\u0438\u0432\u043a\u0430 \u0434\u043b\u044f \u043c\u043e\u0434\u0443\u043b\u0435\u0439", true);
    public final SliderSetting rounding = new SliderSetting("\u0417\u0430\u043a\u0440\u0443\u0433\u043b\u0435\u043d\u0438\u0435", 4.0, 0.0, 6.0, 1.0, () -> this.strike.get() || this.filling.get());
    public final SliderSetting alphaModules = new SliderSetting("\u041f\u0440\u043e\u0437\u0440\u0430\u0447\u043d\u043e\u0441\u0442\u044c \u043c\u043e\u0434\u0443\u043b\u0435\u0439", 20.0, 10.0, 40.0, 1.0, () -> this.strike.get() || this.filling.get());

    public ClickGUI() {
        this.addSettings(new Setting[]{this.colorGUI, this.alpha, this.blur, this.blurSetting, this.strike, this.filling, this.rounding, this.alphaModules});
    }

    /*
     * Exception decompiling
     */
    public Color getGuiColor() {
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

    @Override
    public void onEvent(Event event) {
    }

    @Override
    public void onEnable() {
        this.setState(false);
        super.onEnable();
    }
}

