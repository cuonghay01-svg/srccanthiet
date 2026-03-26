/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.List
 *  java.util.function.Function
 *  java.util.function.Predicate
 *  java.util.function.Supplier
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 *  java.util.stream.Collector
 *  java.util.stream.Collectors
 *  java.util.stream.Stream
 *  net.minecraft.class_1297
 *  net.minecraft.class_1309
 *  net.minecraft.class_2561
 *  net.minecraft.class_310
 *  net.minecraft.class_634
 *  net.minecraft.class_638
 *  net.minecraft.class_640
 *  net.minecraft.class_746
 */
package ru.levin.modules.player;

import com.mojang.authlib.GameProfile;
import java.util.Collection;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventUpdate;
import ru.levin.events.impl.player.EventAttack;
import ru.levin.manager.Manager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.Type;
import ru.levin.modules.combat.AttackAura;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;
import ru.levin.modules.setting.TextSetting;
import ru.levin.util.player.TimerUtil;

@FunctionAnnotation(name="AutoMessage", type=Type.Player, desc="\u0410\u0432\u0442\u043e\u043c\u0430\u0442\u0438\u0447\u0435\u0441\u043a\u043e\u0435 \u0441\u043e\u043e\u0431\u0449\u0435\u043d\u0438\u0435 \u0432 \u0447\u0430\u0442 \u0438\u043b\u0438 \u041b\u0421")
public class AutoMessage
extends Function {
    private final ModeSetting mode = new ModeSetting("\u041e\u0442\u043f\u0440\u0430\u0432\u043b\u044f\u0442\u044c", "\u041f\u043e\u0441\u043b\u0435 \u0443\u0431\u0438\u0439\u0441\u0442\u0432\u0430", "\u041f\u043e\u0441\u043b\u0435 \u0443\u0431\u0438\u0439\u0441\u0442\u0432\u0430", "\u0412\u043e \u0432\u0440\u0435\u043c\u044f \u0442\u0430\u0440\u0433\u0435\u0442\u0430", "\u041f\u043e \u0437\u0430\u0434\u0435\u0440\u0436\u043a\u0435");
    private final SliderSetting timer = new SliderSetting("\u0417\u0430\u0434\u0435\u0440\u0436\u043a\u0430", 5000.0, 0.0, 35000.0, 1000.0, (Supplier<Boolean>)((Supplier)() -> this.mode.is("\u041f\u043e \u0437\u0430\u0434\u0435\u0440\u0436\u043a\u0435") || this.mode.is("\u0412\u043e \u0432\u0440\u0435\u043c\u044f \u0442\u0430\u0440\u0433\u0435\u0442\u0430") || this.mode.is("msg(Test)")));
    private final TextSetting text = new TextSetting("\u0421\u043e\u043e\u0431\u0449\u0435\u043d\u0438\u0435", "\u041f\u0440\u0438\u0432\u0435\u0442 %target%!");
    private final TimerUtil delayTimer = new TimerUtil();
    private class_1309 lastTarget;
    private boolean waitingForDeath = false;
    private final Pattern pattern = Pattern.compile((String)".*");

    public AutoMessage() {
        this.addSettings(this.mode, this.timer, this.text);
    }

    @Override
    public void onEvent(Event event) {
        class_1297 class_12972;
        EventAttack attackEvent;
        if (AutoMessage.mc.field_1724 == null || AutoMessage.mc.field_1687 == null) {
            return;
        }
        AttackAura aura = Manager.FUNCTION_MANAGER.attackAura;
        if (event instanceof EventAttack && (class_12972 = (attackEvent = (EventAttack)event).getTarget()) instanceof class_1309) {
            class_1309 entity = (class_1309)class_12972;
            if (this.mode.is("\u041f\u043e\u0441\u043b\u0435 \u0443\u0431\u0438\u0439\u0441\u0442\u0432\u0430")) {
                this.lastTarget = entity;
                this.waitingForDeath = true;
            }
        }
        if (event instanceof EventUpdate) {
            if (this.mode.is("\u041f\u043e \u0437\u0430\u0434\u0435\u0440\u0436\u043a\u0435")) {
                if (this.delayTimer.hasTimeElapsed(this.timer.get().longValue())) {
                    this.sendMessage(this.replaceTarget(this.text.getValue(), null));
                    this.delayTimer.reset();
                }
                return;
            }
            if (this.mode.is("\u0412\u043e \u0432\u0440\u0435\u043c\u044f \u0442\u0430\u0440\u0433\u0435\u0442\u0430")) {
                if (aura.target != null && this.delayTimer.hasTimeElapsed(this.timer.get().longValue())) {
                    this.sendMessage(this.replaceTarget(this.text.getValue(), aura.target));
                    this.delayTimer.reset();
                }
                return;
            }
            if (this.mode.is("\u041f\u043e\u0441\u043b\u0435 \u0443\u0431\u0438\u0439\u0441\u0442\u0432\u0430") && this.waitingForDeath && this.lastTarget != null) {
                boolean unloaded;
                boolean dead = this.lastTarget.method_29504() || this.lastTarget.method_6032() <= 0.0f;
                boolean bl = unloaded = AutoMessage.mc.field_1687.method_8469(this.lastTarget.method_5628()) == null;
                if (dead || unloaded) {
                    this.sendMessage(this.replaceTarget(this.text.getValue(), this.lastTarget));
                    this.waitingForDeath = false;
                    this.lastTarget = null;
                    this.delayTimer.reset();
                }
            }
        }
    }

    private void sendMessage(String msg) {
        if (msg == null || msg.trim().isEmpty()) {
            return;
        }
        AutoMessage.mc.field_1724.field_3944.method_45729(msg);
    }

    private String replaceTarget(String msg, class_1309 target) {
        return msg.replace((CharSequence)"%target%", (CharSequence)(target != null ? target.method_5477().getString() : "\u0445\u0440\u044f\u043a"));
    }

    private List<String> getOnlinePlayers() {
        return (List)AutoMessage.mc.field_1724.field_3944.method_2880().stream().map(class_640::method_2966).map(GameProfile::getName).filter(profileName -> this.pattern.matcher((CharSequence)profileName).matches()).collect(Collectors.toList());
    }
}

