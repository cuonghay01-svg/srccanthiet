/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.Record
 *  java.lang.String
 *  java.lang.invoke.MethodHandle
 *  java.lang.runtime.ObjectMethods
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.function.Predicate
 *  net.minecraft.class_1657
 *  net.minecraft.class_2350
 *  net.minecraft.class_2350$class_2352
 *  net.minecraft.class_243
 *  net.minecraft.class_2561
 *  net.minecraft.class_2960
 *  net.minecraft.class_310
 *  net.minecraft.class_742
 *  net.minecraft.class_746
 */
package ru.levin.modules.render;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.class_1657;
import net.minecraft.class_2350;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_742;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventUpdate;
import ru.levin.events.impl.render.EventRender3D;
import ru.levin.manager.Manager;
import ru.levin.manager.SyncManager;
import ru.levin.manager.friendManager.FriendManager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.MultiSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;
import ru.levin.util.animations.Animation;
import ru.levin.util.animations.impl.EaseBackIn;
import ru.levin.util.player.TimerUtil;

@FunctionAnnotation(name="JumpCircles", type=Type.Render, desc="\u041a\u0440\u0430\u0441\u0438\u0432\u044b\u0435 \u043a\u0440\u0443\u0433\u0438 \u043f\u0440\u0438 \u043f\u0440\u044b\u0436\u043a\u0435")
public class JumpCircles
extends Function {
    private final ModeSetting circleType = new ModeSetting("\u0422\u0438\u043f \u043a\u0440\u0443\u0433\u0430", "Type-2", "Type-1", "Type-2", "Type-3");
    private final SliderSetting rotateSpeed = new SliderSetting("\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c", 0.10000000149011612, 0.10000000149011612, 5.0, 0.10000000149011612);
    private final SliderSetting circleScale = new SliderSetting("\u0420\u0430\u0437\u043c\u0435\u0440", 0.699999988079071, 0.6000000238418579, 5.0, 0.10000000149011612);
    private final MultiSetting targets = new MultiSetting("\u041e\u0442\u043e\u0431\u0440\u0430\u0436\u0430\u0442\u044c \u0443", (Collection<String>)Arrays.asList((Object[])new String[]{"\u0414\u0440\u0443\u0437\u0435\u0439", "\u041c\u0435\u043d\u044f"}), new String[]{"\u0418\u0433\u0440\u043e\u043a\u043e\u0432", "\u0414\u0440\u0443\u0437\u0435\u0439", "\u041c\u0435\u043d\u044f"});
    private final class_2960 CIRCLE_TEXTURE = class_2960.method_60655((String)"exosware", (String)"images/circles/circle.png");
    private final class_2960 CIRCLE2_TEXTURE = class_2960.method_60655((String)"exosware", (String)"images/circles/circle2.png");
    private final class_2960 CIRCLE3_TEXTURE = class_2960.method_60655((String)"exosware", (String)"images/circles/circle3.png");
    private final List<Circle> circles = new ArrayList();
    private final Map<class_1657, Boolean> wasOnGround = new HashMap();
    private class_2960 texture = null;

    public JumpCircles() {
        this.addSettings(this.circleType, this.targets, this.rotateSpeed, this.circleScale);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventUpdate) {
            this.circles.removeIf(c -> c.timer.getTime() > 8000L);
            for (class_1657 player : Manager.SYNC_MANAGER.getPlayers()) {
                boolean shouldTrack;
                if (player == null || player.method_31481()) continue;
                boolean isFriend = Manager.FRIEND_MANAGER != null && player.method_5477() != null && Manager.FRIEND_MANAGER.isFriend(player.method_5477().getString());
                boolean isMe = player == JumpCircles.mc.field_1724;
                boolean showPlayers = this.targets.get("\u0418\u0433\u0440\u043e\u043a\u043e\u0432");
                boolean showFriends = this.targets.get("\u0414\u0440\u0443\u0437\u0435\u0439");
                boolean showMe = this.targets.get("\u041c\u0435\u043d\u044f");
                boolean bl = shouldTrack = isMe && showMe || !isMe && isFriend && showFriends || !isMe && !isFriend && showPlayers;
                if (!shouldTrack) {
                    this.wasOnGround.remove((Object)player);
                    continue;
                }
                boolean previouslyOnGround = (Boolean)this.wasOnGround.getOrDefault((Object)player, (Object)true);
                boolean currentlyOnGround = player.method_24828();
                if (previouslyOnGround && !currentlyOnGround) {
                    Circle circle = new Circle(new class_243(player.method_23317(), Math.floor((double)player.method_23318()) + 0.0010000000474974513, player.method_23321()), new TimerUtil(), new EaseBackIn(400, 1.0, 1.3f));
                    circle.animation.setDirection(class_2350.class_2352.field_11056);
                    this.circles.add((Object)circle);
                }
                this.wasOnGround.put((Object)player, (Object)currentlyOnGround);
            }
        }
        if (event instanceof EventRender3D) {
            EventRender3D render3D2 = (EventRender3D)event;
            this.renderCircles(render3D2);
        }
    }

    /*
     * Exception decompiling
     */
    private void renderCircles(EventRender3D eventRender3D) {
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

    static final class Circle
    extends Record {
        private final class_243 pos;
        private final TimerUtil timer;
        private final Animation animation;

        Circle(class_243 pos, TimerUtil timer, Animation animation) {
            this.pos = pos;
            this.timer = timer;
            this.animation = animation;
        }

        public final String toString() {
            return ObjectMethods.bootstrap(new MethodHandle[]{Circle.class, "pos;timer;animation", }
        java.lang.ClassCastException: org.benf.cfr.reader.entities.d.e cannot be cast to org.benf.cfr.reader.entities.d.l
        
        