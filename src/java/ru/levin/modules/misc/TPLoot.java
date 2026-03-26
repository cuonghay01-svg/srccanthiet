/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.String
 *  java.util.function.Supplier
 *  net.minecraft.class_1661
 *  net.minecraft.class_1738
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_1809
 *  net.minecraft.class_1829
 *  net.minecraft.class_310
 *  net.minecraft.class_746
 */
package ru.levin.modules.misc;

import java.util.function.Supplier;
import net.minecraft.class_1661;
import net.minecraft.class_1738;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1809;
import net.minecraft.class_1829;
import net.minecraft.class_310;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.TextSetting;
import ru.levin.util.player.TimerUtil;

@FunctionAnnotation(name="TPLoot", desc="\u0422\u0435\u043b\u0435\u043f\u043e\u0440\u0442\u0438\u0440\u0443\u0435\u0442 \u043d\u0430 \u043c\u0435\u0441\u0442\u043e, \u0433\u0434\u0435 \u043b\u0435\u0436\u0430\u0442 \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u044b", type=Type.Misc)
public class TPLoot
extends Function {
    private final ModeSetting lootEnd = new ModeSetting("\u041f\u043e\u0441\u043b\u0435 \u043b\u0443\u0442\u0430", "\u041d\u0438\u0447\u0435\u0433\u043e", "\u041d\u0438\u0447\u0435\u0433\u043e", "/hub", "/spawn", "home", "\u0421\u0432\u043e\u044f");
    private final TextSetting text = new TextSetting("\u041a\u043e\u043c\u0430\u043d\u0434\u0430", "/home home", (Supplier<Boolean>)((Supplier)() -> this.lootEnd.is("home")));
    private final TextSetting custom = new TextSetting("\u041a\u043e\u043c\u0430\u043d\u0434\u0430", "/test", (Supplier<Boolean>)((Supplier)() -> this.lootEnd.is("\u0421\u0432\u043e\u044f")));
    private final TimerUtil timerUtil = new TimerUtil();
    private boolean check;

    public TPLoot() {
        this.addSettings(this.lootEnd, this.text, this.custom);
    }

    private boolean isValuable(class_1799 stack) {
        if (stack == null || stack.method_7960()) {
            return false;
        }
        class_1792 item = stack.method_7909();
        return item instanceof class_1829 || item instanceof class_1809 || item instanceof class_1738 || item == class_1802.field_8288 || item == class_1802.field_8634 || item == class_1802.field_8301 || item == class_1802.field_8639 || item == class_1802.field_8833 || item == class_1802.field_8463 || item == class_1802.field_8367 || item == class_1802.field_8696 || item == class_1802.field_8135 || item == class_1802.field_22421;
    }

    private boolean isHotbar() {
        for (int i = 0; i < 9; ++i) {
            class_1799 stack = TPLoot.mc.field_1724.method_31548().method_5438(i);
            if (!this.isValuable(stack)) continue;
            return true;
        }
        return false;
    }

    private boolean isInv() {
        for (int i = 9; i < 36; ++i) {
            class_1799 stack = TPLoot.mc.field_1724.method_31548().method_5438(i);
            if (!this.isValuable(stack)) continue;
            return true;
        }
        return false;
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
}

