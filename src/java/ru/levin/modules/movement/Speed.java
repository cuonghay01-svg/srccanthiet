/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Number
 *  java.lang.String
 *  net.minecraft.class_310
 *  net.minecraft.class_746
 */
package ru.levin.modules.movement;

import net.minecraft.class_310;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.manager.ClientManager;
import ru.levin.manager.Manager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.Type;
import ru.levin.modules.combat.TargetStrafe;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;
import ru.levin.util.move.MoveUtil;
import ru.levin.util.player.TimerUtil;

@FunctionAnnotation(name="Speed", desc="\u041f\u043e\u043c\u043e\u0436\u0435\u0442 \u0443\u043c\u0435\u0440\u0435\u0442\u044c \u0431\u044b\u0441\u0442\u0440\u0435\u0435", type=Type.Move)
public class Speed
extends Function {
    private final ModeSetting mode = new ModeSetting("\u0420\u0435\u0436\u0438\u043c", "Vanilla", "Vanilla");
    private final SliderSetting speed = new SliderSetting("\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c", 1.0, 0.10000000149011612, 3.0, 0.10000000149011612);
    private final TimerUtil timerUtil = new TimerUtil();

    public Speed() {
        this.addSettings(this.mode, this.speed);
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

    private void vanilla() {
        if (MoveUtil.isMoving() && !Speed.mc.field_1724.method_6128()) {
            MoveUtil.setSpeed(this.speed.get().floatValue());
        }
    }

    @Override
    protected void onEnable() {
        TargetStrafe targetStrafe = Manager.FUNCTION_MANAGER.targetStrafe;
        if (targetStrafe.state) {
            targetStrafe.setState(false);
        }
        this.timerUtil.reset();
        super.onEnable();
    }

    @Override
    public void onDisable() {
        ClientManager.TICK_TIMER = 1.0f;
        super.onDisable();
    }
}

