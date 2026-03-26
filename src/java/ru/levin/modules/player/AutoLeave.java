/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 *  java.util.function.Predicate
 *  java.util.function.Supplier
 *  java.util.stream.Stream
 *  net.minecraft.class_1297
 *  net.minecraft.class_2535
 *  net.minecraft.class_2561
 *  net.minecraft.class_310
 *  net.minecraft.class_634
 *  net.minecraft.class_638
 *  net.minecraft.class_742
 *  net.minecraft.class_746
 */
package ru.levin.modules.player;

import java.util.List;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;
import net.minecraft.class_1297;
import net.minecraft.class_2535;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventUpdate;
import ru.levin.manager.ClientManager;
import ru.levin.manager.Manager;
import ru.levin.manager.SyncManager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;
import ru.levin.modules.setting.TextSetting;

@FunctionAnnotation(name="AutoLeave", desc="\u0410\u0432\u0442\u043e\u043c\u0430\u0442\u0438\u0447\u0435\u0441\u043a\u0438 \u043b\u0438\u0432\u0430\u0435\u0442 \u0441 \u0441\u0435\u0440\u0432\u0435\u0440\u0430", type=Type.Player)
public class AutoLeave
extends Function {
    private final ModeSetting mode = new ModeSetting("\u0420\u0435\u0436\u0438\u043c", "\u0420\u044f\u0434\u043e\u043c \u0438\u0433\u0440\u043e\u043a", "\u0420\u044f\u0434\u043e\u043c \u0438\u0433\u0440\u043e\u043a", "\u041c\u0430\u043b\u043e \u0425\u043f");
    private final SliderSetting heal = new SliderSetting("\u0417\u0434\u043e\u0440\u043e\u0432\u044c\u0435", 3.0, 1.0, 20.0, 1.0, (Supplier<Boolean>)((Supplier)() -> this.mode.is("\u041c\u0430\u043b\u043e \u0425\u043f")));
    private final SliderSetting radius = new SliderSetting("\u0420\u0430\u0434\u0438\u0443\u0441 \u0434\u043e \u0438\u0433\u0440\u043e\u043a\u0430", 60.0, 20.0, 150.0, 1.0, (Supplier<Boolean>)((Supplier)() -> this.mode.is("\u0420\u044f\u0434\u043e\u043c \u0438\u0433\u0440\u043e\u043a")));
    private final ModeSetting run = new ModeSetting("\u0427\u0442\u043e \u0434\u0435\u043b\u0430\u0442\u044c", "\u0412\u044b\u0445\u043e\u0434\u0438\u0442\u044c \u0441 \u0441\u0435\u0440\u0432\u0435\u0440\u0430", "\u0412\u044b\u0445\u043e\u0434\u0438\u0442\u044c \u0441 \u0441\u0435\u0440\u0432\u0435\u0440\u0430", "/hub", "\u0442\u0435\u043b\u0435\u043f\u043e\u0440\u0442\u0430\u0446\u0438\u044f \u0434\u043e\u043c\u043e\u0439");
    private final TextSetting homeName = new TextSetting("\u041d\u0430\u0437\u0432\u0430\u043d\u0438\u0435 \u0442\u043e\u0447\u043a\u0438 \u0434\u043e\u043c\u0430", "home", (Supplier<Boolean>)((Supplier)() -> this.run.is("\u0442\u0435\u043b\u0435\u043f\u043e\u0440\u0442\u0430\u0446\u0438\u044f \u0434\u043e\u043c\u043e\u0439")));
    private final BooleanSetting pvpNoLeave = new BooleanSetting("\u041d\u0435 \u0432\u044b\u0445\u043e\u0434\u0438\u0442\u044c \u0435\u0441\u043b\u0438 \u0440\u0435\u0436\u0438\u043c PVP", true, (Supplier<Boolean>)((Supplier)() -> this.run.is("\u0412\u044b\u0445\u043e\u0434\u0438\u0442\u044c \u0441 \u0441\u0435\u0440\u0432\u0435\u0440\u0430") || this.run.is("/hub")));
    private boolean triggered = false;

    public AutoLeave() {
        this.addSettings(this.mode, this.heal, this.radius, this.run, this.homeName, this.pvpNoLeave);
    }

    @Override
    public void onEvent(Event event) {
        if (!(event instanceof EventUpdate)) {
            return;
        }
        if (AutoLeave.mc.field_1724 == null || AutoLeave.mc.field_1687 == null) {
            return;
        }
        if (this.pvpNoLeave.get() && ClientManager.playerIsPVP()) {
            return;
        }
        boolean shouldTrigger = false;
        if (this.mode.is("\u041c\u0430\u043b\u043e \u0425\u043f") && AutoLeave.mc.field_1724.method_6032() <= this.heal.get().floatValue()) {
            shouldTrigger = true;
        } else if (this.mode.is("\u0420\u044f\u0434\u043e\u043c \u0438\u0433\u0440\u043e\u043a")) {
            shouldTrigger = Manager.SYNC_MANAGER.getPlayers().stream().anyMatch(other -> other != AutoLeave.mc.field_1724 && AutoLeave.mc.field_1724.method_5739((class_1297)other) <= this.radius.get().floatValue());
        }
        if (shouldTrigger && !this.triggered) {
            this.executeAction();
            this.triggered = true;
        } else if (!shouldTrigger) {
            this.triggered = false;
        }
    }

    private void executeAction() {
        if (AutoLeave.mc.field_1724 == null) {
            return;
        }
        if (this.run.is("\u0412\u044b\u0445\u043e\u0434\u0438\u0442\u044c \u0441 \u0441\u0435\u0440\u0432\u0435\u0440\u0430")) {
            AutoLeave.mc.field_1724.field_3944.method_48296().method_10747((class_2561)class_2561.method_43470((String)"AutoLeave"));
        } else if (this.run.is("/hub")) {
            AutoLeave.mc.field_1724.field_3944.method_45730("hub");
        } else if (this.run.is("\u0442\u0435\u043b\u0435\u043f\u043e\u0440\u0442\u0430\u0446\u0438\u044f \u0434\u043e\u043c\u043e\u0439")) {
            AutoLeave.mc.field_1724.field_3944.method_45730("home " + this.homeName.getValue());
        }
        this.toggle();
    }
}

