/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Number
 *  java.lang.NumberFormatException
 *  java.lang.String
 *  net.minecraft.class_2561
 *  net.minecraft.class_2596
 *  net.minecraft.class_310
 *  net.minecraft.class_634
 *  net.minecraft.class_7439
 *  net.minecraft.class_746
 */
package ru.levin.modules.misc;

import net.minecraft.class_2561;
import net.minecraft.class_2596;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_7439;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventPacket;
import ru.levin.events.impl.EventUpdate;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;
import ru.levin.util.player.TimerUtil;

@FunctionAnnotation(name="AutoDuelBot", type=Type.Misc, desc="\u0422\u0435\u0441\u0442")
public class AutoDuelBot
extends Function {
    private final ModeSetting chat = new ModeSetting("\u0427\u0430\u0442", "\u041b\u043e\u043a\u0430\u043b\u044c\u043d\u044b\u0439", "\u041b\u043e\u043a\u0430\u043b\u044c\u043d\u044b\u0439", "\u0413\u043b\u043e\u0431\u0430\u043b\u044c\u043d\u044b\u0439");
    private final SliderSetting fromMoney = new SliderSetting("\u041e\u0442 \u0441\u043a\u043e\u043b\u044c\u043a\u043e \u043c\u043e\u043d\u0435\u0442", 1000.0, 1000.0, 1000000.0, 1000.0);
    private final SliderSetting beforeMoney = new SliderSetting("\u0414\u043e \u0441\u043a\u043e\u043b\u044c\u043a\u043e \u043c\u043e\u043d\u0435\u0442", 1000000.0, 1000.0, 1000000.0, 1000.0);
    private final SliderSetting messageDelay = new SliderSetting("\u0417\u0430\u0434\u0435\u0440\u0436\u043a\u0430 \u0441\u043e\u043e\u0431\u0449\u0435\u043d\u0438\u044f", 5000.0, 3000.0, 30000.0, 1000.0);
    private final TimerUtil timerUtil = new TimerUtil();
    private String lastNick = null;
    private int lastBet = -1;

    public AutoDuelBot() {
        this.addSettings(this.chat, this.fromMoney, this.beforeMoney, this.messageDelay);
    }

    @Override
    public void onEvent(Event event) {
        EventPacket eventPacket;
        if (event instanceof EventUpdate) {
            if (this.timerUtil.hasTimeElapsed(this.messageDelay.get().longValue())) {
                String msg = "all \u041a\u0438\u0434\u0430\u0439\u0442\u0435 \u0434\u0443\u0435\u043b\u044c \u043e\u0442 " + this.fromMoney.get().intValue() + " \u0434\u043e " + this.beforeMoney.get().intValue() + " \u043c\u043e\u043d\u0435\u0442";
                if (this.chat.is("\u0413\u043b\u043e\u0431\u0430\u043b\u044c\u043d\u044b\u0439")) {
                    msg = "! " + msg;
                }
                AutoDuelBot.mc.field_1724.field_3944.method_45729(msg);
                this.timerUtil.reset();
            }
            if (this.lastNick != null && this.lastBet >= 0) {
                if (this.lastBet >= this.fromMoney.get().intValue() && this.lastBet <= this.beforeMoney.get().intValue()) {
                    AutoDuelBot.mc.field_1724.field_3944.method_45729("/duel accept " + this.lastNick);
                }
                this.lastNick = null;
                this.lastBet = -1;
            }
        } else if (event instanceof EventPacket && (eventPacket = (EventPacket)event).getPacket() instanceof class_7439) {
            class_2561 message = ((class_7439)eventPacket.getPacket()).comp_763();
            String text = message.getString();
            if (text.startsWith("\u279d \u041d\u0438\u043a: ")) {
                this.lastNick = text.replace((CharSequence)"\u279d \u041d\u0438\u043a: ", (CharSequence)"").trim();
            } else if (text.startsWith("\u279d \u0421\u0442\u0430\u0432\u043a\u0430: ")) {
                try {
                    this.lastBet = Integer.parseInt((String)text.replace((CharSequence)"\u279d \u0421\u0442\u0430\u0432\u043a\u0430: ", (CharSequence)"").trim());
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
        }
    }
}

