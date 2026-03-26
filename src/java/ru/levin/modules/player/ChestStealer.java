/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.CharSequence
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 *  net.minecraft.class_1657
 *  net.minecraft.class_1703
 *  net.minecraft.class_1707
 *  net.minecraft.class_1713
 *  net.minecraft.class_1735
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_2561
 *  net.minecraft.class_310
 *  net.minecraft.class_437
 *  net.minecraft.class_476
 *  net.minecraft.class_636
 *  net.minecraft.class_746
 */
package ru.levin.modules.player;

import java.util.List;
import net.minecraft.class_1657;
import net.minecraft.class_1703;
import net.minecraft.class_1707;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_437;
import net.minecraft.class_476;
import net.minecraft.class_636;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventUpdate;
import ru.levin.manager.Manager;
import ru.levin.manager.modulesManager.ChestStealerManager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;
import ru.levin.util.player.TimerUtil;

@FunctionAnnotation(name="ChestStealer", desc="", type=Type.Player)
public class ChestStealer
extends Function {
    private final ModeSetting mode = new ModeSetting("\u0422\u0438\u043f", "\u041e\u0431\u044b\u0447\u043d\u044b\u0439", "\u041e\u0431\u044b\u0447\u043d\u044b\u0439", "\u0423\u043c\u043d\u044b\u0439");
    private final SliderSetting stealDelay = new SliderSetting("\u0417\u0430\u0434\u0435\u0440\u0436\u043a\u0430", 120.0, 0.0, 1000.0, 1.0);
    private final TimerUtil timer = new TimerUtil();
    private static final List<String> BLOCKED_TITLES = List.of((Object)"\u0410\u0443\u043a\u0446\u0438\u043e\u043d", (Object)"Warp", (Object)"\u0412\u0430\u0440\u043f\u044b", (Object)"\u041c\u0435\u043d\u044e", (Object)"\u0412\u044b\u0431\u043e\u0440 \u043d\u0430\u0431\u043e\u0440\u0430", (Object)"\u041a\u0435\u0439\u0441\u044b", (Object)"\u041c\u0430\u0433\u0430\u0437\u0438\u043d");

    public ChestStealer() {
        this.addSettings(this.mode, this.stealDelay);
    }

    @Override
    public void onEvent(Event event) {
        class_437 class_4372;
        if (!(event instanceof EventUpdate) || !((class_4372 = ChestStealer.mc.field_1755) instanceof class_476)) {
            return;
        }
        class_476 container = (class_476)class_4372;
        String title = container.method_25440().getString().toLowerCase();
        for (String blocked : BLOCKED_TITLES) {
            if (!title.contains((CharSequence)blocked.toLowerCase())) continue;
            return;
        }
        class_1707 handler = (class_1707)container.method_17577();
        int chestSize = handler.method_17388() * 9;
        boolean instant = this.stealDelay.get().floatValue() == 0.0f;
        for (int i = 0; i < chestSize; ++i) {
            class_1799 stack = handler.method_7611(i).method_7677();
            if (stack.method_7960() || stack.method_7909() == class_1802.field_8162 || this.mode.is("\u0423\u043c\u043d\u044b\u0439") && !Manager.CHESTSTEALER_MANAGER.isAllowed(stack.method_7909()) || !instant && !this.timer.hasTimeElapsed(this.stealDelay.get().longValue())) continue;
            this.click(handler.field_7763, i);
            if (!instant) {
                this.timer.reset();
            }
            if (!instant) break;
        }
    }

    private void click(int id, int slot) {
        ChestStealer.mc.field_1761.method_2906(id, slot, 0, class_1713.field_7794, (class_1657)ChestStealer.mc.field_1724);
    }
}

