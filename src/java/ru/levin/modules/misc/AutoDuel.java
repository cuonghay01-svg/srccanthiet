/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.authlib.GameProfile
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Math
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
 *  net.minecraft.class_1657
 *  net.minecraft.class_1703
 *  net.minecraft.class_1713
 *  net.minecraft.class_2561
 *  net.minecraft.class_2596
 *  net.minecraft.class_310
 *  net.minecraft.class_437
 *  net.minecraft.class_634
 *  net.minecraft.class_636
 *  net.minecraft.class_640
 *  net.minecraft.class_7439
 *  net.minecraft.class_746
 */
package ru.levin.modules.misc;

import com.google.common.collect.Lists;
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
import net.minecraft.class_1657;
import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_310;
import net.minecraft.class_437;
import net.minecraft.class_634;
import net.minecraft.class_636;
import net.minecraft.class_640;
import net.minecraft.class_7439;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventPacket;
import ru.levin.events.impl.EventUpdate;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.misc.autoduel.Counter;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;
import ru.levin.modules.setting.TextSetting;

@FunctionAnnotation(name="AutoDuel", type=Type.Misc, desc="\u0410\u0432\u0442\u043e\u043c\u0430\u0442\u0438\u0447\u0435\u0441\u043a\u0438 \u043a\u0438\u0434\u0430\u0435\u0442 \u0437\u0430\u043f\u0440\u043e\u0441 \u043d\u0430 \u0434\u0443\u0435\u043b\u044c")
public class AutoDuel
extends Function {
    private final Pattern pattern = Pattern.compile((String)"^\\w{3,16}$");
    private final ModeSetting mode = new ModeSetting("\u0420\u0435\u0436\u0438\u043c", "\u0428\u0430\u0440\u044b", "\u0428\u0430\u0440\u044b", "\u0429\u0438\u0442", "\u0428\u0438\u043f\u044b 3", "\u041d\u0435\u0437\u0435\u0440\u0438\u0442\u043a\u0430", "\u0427\u0438\u0442\u0435\u0440\u0441\u043a\u0438\u0439 \u0440\u0430\u0439", "\u041b\u0443\u043a", "\u041a\u043b\u0430\u0441\u0441\u0438\u043a", "\u0422\u043e\u0442\u0435\u043c\u044b", "\u041d\u043e\u0434\u0435\u0431\u0430\u0444\u0444");
    private SliderSetting slowTime = new SliderSetting("\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c \u043e\u0442\u043f\u0440\u0430\u0432\u043a\u0438", 500.0, 300.0, 1000.0, 100.0);
    private final BooleanSetting babki = new BooleanSetting("\u0418\u0433\u0440\u0430\u0442\u044c \u043d\u0430 \u0434\u0435\u043d\u044c\u0433\u0438", false);
    private TextSetting money = new TextSetting("\u041c\u043e\u043d\u0435\u0442", "10000", (Supplier<Boolean>)((Supplier)() -> this.babki.get()));
    private double lastPosX;
    private double lastPosY;
    private double lastPosZ;
    private final List<String> sent = Lists.newArrayList();
    private final Counter counter = Counter.create();
    private final Counter counter2 = Counter.create();
    private final Counter counterChoice = Counter.create();
    private final Counter counterTo = Counter.create();

    public AutoDuel() {
        this.addSettings(this.mode, this.slowTime, this.babki, this.money);
    }

    @Override
    public void onEnable() {
        this.counter.reset();
        this.counter2.reset();
        this.counterChoice.reset();
        this.counterTo.reset();
        this.sent.clear();
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventUpdate) {
            this.xuesos();
        }
        if (event instanceof EventPacket) {
            EventPacket eventPacket = (EventPacket)event;
            this.pidor(eventPacket);
        }
    }

    private void xuesos() {
        String player2;
        List<String> players = this.getOnlinePlayers();
        double distance = Math.sqrt((double)(Math.pow((double)(this.lastPosX - AutoDuel.mc.field_1724.method_23317()), (double)2.0) + Math.pow((double)(this.lastPosY - AutoDuel.mc.field_1724.method_23318()), (double)2.0) + Math.pow((double)(this.lastPosZ - AutoDuel.mc.field_1724.method_23321()), (double)2.0)));
        if (distance > 500.0) {
            this.toggle();
        }
        this.lastPosX = AutoDuel.mc.field_1724.method_23317();
        this.lastPosY = AutoDuel.mc.field_1724.method_23318();
        this.lastPosZ = AutoDuel.mc.field_1724.method_23321();
        if (this.counter2.hasReached(800L * (long)players.size())) {
            this.sent.clear();
            this.counter2.reset();
        }
        for (String player2 : players) {
            if (this.sent.contains((Object)player2) || player2.equals((Object)AutoDuel.mc.field_1724.method_7334().getName()) || !this.counter.hasReached(this.slowTime.get().longValue())) continue;
            if (this.babki.get()) {
                AutoDuel.mc.field_1724.field_3944.method_45731("duel " + player2 + " " + this.money.getValue());
            } else {
                AutoDuel.mc.field_1724.field_3944.method_45731("duel " + player2);
            }
            this.sent.add((Object)player2);
            this.counter.reset();
        }
        if (AutoDuel.mc.field_1755 != null && (player2 = AutoDuel.mc.field_1724.field_7512) instanceof class_1703) {
            String chest = player2;
            String title = AutoDuel.mc.field_1755.method_25440().getString();
            if (title.contains((CharSequence)"\u0412\u044b\u0431\u043e\u0440 \u043d\u0430\u0431\u043e\u0440\u0430 (1/1)")) {
                int slotID = -1;
                if (this.counterChoice.hasReached(150L)) {
                    if (this.mode.is("\u0429\u0438\u0442")) {
                        slotID = 0;
                    }
                    if (this.mode.is("\u0428\u0438\u043f\u044b 3")) {
                        slotID = 1;
                    }
                    if (this.mode.is("\u041b\u0443\u043a")) {
                        slotID = 2;
                    }
                    if (this.mode.is("\u0422\u043e\u0442\u0435\u043c\u044b")) {
                        slotID = 3;
                    }
                    if (this.mode.is("\u041d\u043e\u0434\u0435\u0431\u0430\u0444\u0444")) {
                        slotID = 4;
                    }
                    if (this.mode.is("\u0428\u0430\u0440\u044b")) {
                        slotID = 5;
                    }
                    if (this.mode.is("\u041a\u043b\u0430\u0441\u0441\u0438\u043a")) {
                        slotID = 6;
                    }
                    if (this.mode.is("\u0427\u0438\u0442\u0435\u0440\u0441\u043a\u0438\u0439 \u0440\u0430\u0439")) {
                        slotID = 7;
                    }
                    if (this.mode.is("\u041d\u0435\u0437\u0435\u0440\u0438\u0442\u043a\u0430")) {
                        slotID = 8;
                    }
                    if (slotID >= 0) {
                        AutoDuel.mc.field_1761.method_2906(AutoDuel.mc.field_1724.field_7512.field_7763, slotID, 0, class_1713.field_7794, (class_1657)AutoDuel.mc.field_1724);
                    }
                    this.counterChoice.reset();
                }
            } else if (title.contains((CharSequence)"\u041d\u0430\u0441\u0442\u0440\u043e\u0439\u043a\u0430 \u043f\u043e\u0435\u0434\u0438\u043d\u043a\u0430") && this.counterTo.hasReached(150L)) {
                AutoDuel.mc.field_1761.method_2906(((class_1703)chest).field_7763, 0, 0, class_1713.field_7794, (class_1657)AutoDuel.mc.field_1724);
                this.counterTo.reset();
            }
        }
    }

    private void pidor(EventPacket event) {
        class_7439 chat;
        class_2596 packet;
        String text;
        if (event.isReceivePacket() && (packet = event.getPacket()) instanceof class_7439 && ((text = (chat = (class_7439)packet).comp_763().toString()).contains((CharSequence)"\u043d\u0430\u0447\u0430\u043b\u043e") && text.contains((CharSequence)"\u0447\u0435\u0440\u0435\u0437") && text.contains((CharSequence)"\u0441\u0435\u043a\u0443\u043d\u0434!") || text.equals((Object)"\u0434\u0443\u044d\u043b\u0438 \u00bb \u0432\u043e \u0432\u0440\u0435\u043c\u044f \u043f\u043e\u0435\u0434\u0438\u043d\u043a\u0430 \u0437\u0430\u043f\u0440\u0435\u0449\u0435\u043d\u043e \u0438\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u044c \u043a\u043e\u043c\u0430\u043d\u0434\u044b"))) {
            this.toggle();
        }
    }

    private List<String> getOnlinePlayers() {
        List result = (List)AutoDuel.mc.field_1724.field_3944.method_2880().stream().map(class_640::method_2966).map(GameProfile::getName).filter(profileName -> this.pattern.matcher((CharSequence)profileName).matches()).collect(Collectors.toList());
        return result;
    }
}

