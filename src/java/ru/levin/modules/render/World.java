/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.String
 *  java.util.function.Supplier
 */
package ru.levin.modules.render;

import java.util.function.Supplier;
import ru.levin.events.Event;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;

@FunctionAnnotation(name="World", desc="\u041f\u043e\u0437\u0432\u043e\u043b\u044f\u0435\u0442 \u043c\u0435\u043d\u044f\u0442\u044c \u0432\u0440\u0435\u043c\u044f \u0441\u0443\u0442\u043e\u043a, \u043f\u043e\u0433\u043e\u0434\u0443 \u0438 \u0442\u0443\u043c\u0430\u043d", type=Type.Render)
public class World
extends Function {
    private final BooleanSetting timeBox = new BooleanSetting("\u0418\u0437\u043c\u0435\u043d\u044f\u0442\u044c \u0432\u0440\u0435\u043c\u044f", true);
    private final ModeSetting timeMode = new ModeSetting((Supplier<Boolean>)((Supplier)this.timeBox::get), "\u0412\u0440\u0435\u043c\u044f \u0441\u0443\u0442\u043e\u043a", "\u0414\u0435\u043d\u044c", "\u0414\u0435\u043d\u044c", "\u041d\u043e\u0447\u044c", "\u0423\u0442\u0440\u043e", "\u0412\u043e\u0441\u0445\u043e\u0434", "\u041a\u0430\u0441\u0442\u043e\u043c\u043d\u043e\u0435");
    private final SliderSetting customTime = new SliderSetting("\u041a\u0430\u0441\u0442\u043e\u043c\u043d\u043e\u0435 \u0432\u0440\u0435\u043c\u044f", 6000.0, 0.0, 24000.0, 100.0, (Supplier<Boolean>)((Supplier)() -> this.timeBox.get() && this.timeMode.is("\u041a\u0430\u0441\u0442\u043e\u043c\u043d\u043e\u0435")));
    private final BooleanSetting weatherBox = new BooleanSetting("\u0418\u0437\u043c\u0435\u043d\u044f\u0442\u044c \u043f\u043e\u0433\u043e\u0434\u0443", true);
    private final ModeSetting weatherMode = new ModeSetting((Supplier<Boolean>)((Supplier)this.weatherBox::get), "\u041f\u043e\u0433\u043e\u0434\u0430", "\u042f\u0441\u043d\u043e", "\u042f\u0441\u043d\u043e", "\u0414\u043e\u0436\u0434\u044c", "\u0413\u0440\u043e\u0437\u0430");
    public final BooleanSetting fog = new BooleanSetting("\u0422\u0443\u043c\u0430\u043d", false);
    public final SliderSetting fogEnd = new SliderSetting("\u0414\u0430\u043b\u044c\u043d\u043e\u0441\u0442\u044c \u0442\u0443\u043c\u0430\u043d\u0430", 200.0, 0.0, 500.0, 1.0, (Supplier<Boolean>)((Supplier)this.fog::get));

    public World() {
        this.addSettings(this.timeBox, this.timeMode, this.customTime, this.weatherBox, this.weatherMode, this.fog, this.fogEnd);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void onEvent(Event event) {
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

    /*
     * Exception decompiling
     */
    private long resolveTime() {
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
}

