/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.String
 *  java.util.function.Supplier
 *  net.minecraft.class_1309
 *  net.minecraft.class_1792
 *  net.minecraft.class_1796
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_2596
 *  net.minecraft.class_2828
 *  net.minecraft.class_2828$class_2831
 *  net.minecraft.class_310
 *  net.minecraft.class_634
 *  net.minecraft.class_746
 */
package ru.levin.modules.player;

import java.util.function.Supplier;
import net.minecraft.class_1309;
import net.minecraft.class_1792;
import net.minecraft.class_1796;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2596;
import net.minecraft.class_2828;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.input.EventKey;
import ru.levin.events.impl.input.EventMouse;
import ru.levin.manager.Manager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.Type;
import ru.levin.modules.combat.AttackAura;
import ru.levin.modules.setting.BindSetting;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.util.player.InventoryUtil;

@FunctionAnnotation(name="MiddleClickPearl", keywords={"MCP"}, desc="\u041e\u0442\u043a\u0438\u0434\u044b\u0432\u0430\u043d\u0438\u0435 \u043f\u0451\u0440\u043b\u0430 \u043f\u043e \u043a\u043e\u043b\u0451\u0441\u0438\u043a\u0443 \u043c\u044b\u0448\u0438", type=Type.Player)
public class MiddleClickPearl
extends Function {
    private final ModeSetting mode = new ModeSetting("\u0422\u0438\u043f", "\u041e\u0431\u044b\u0447\u043d\u044b\u0439", "\u041e\u0431\u044b\u0447\u043d\u044b\u0439", "\u041f\u043e \u0431\u0438\u043d\u0434\u0443");
    private final BindSetting bind = new BindSetting("\u041a\u043d\u043e\u043f\u043a\u0430 \u043a\u0438\u0434\u0430\u043d\u0438\u044f", 0, (Supplier<Boolean>)((Supplier)() -> this.mode.is("\u041f\u043e \u0431\u0438\u043d\u0434\u0443")));
    private final BooleanSetting inventoryUse = new BooleanSetting("\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u044c \u0438\u0437 \u0438\u043d\u0432\u0435\u043d\u0442\u0430\u0440\u044f", true, "\u041d\u0435 \u0438\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0439\u0442\u0435 \u043d\u0430 HollyWorld (\u0431\u0430\u043d\u0438\u0442\u044c\u0441\u044f)");

    public MiddleClickPearl() {
        this.addSettings(this.mode, this.bind, this.inventoryUse);
    }

    @Override
    public void onEvent(Event event) {
        EventMouse mouseTick;
        if (this.mode.is("\u041e\u0431\u044b\u0447\u043d\u044b\u0439") && event instanceof EventMouse && (mouseTick = (EventMouse)event).getButton() == 2) {
            this.handleMouseTickEvent();
        }
        if (this.mode.is("\u041f\u043e \u0431\u0438\u043d\u0434\u0443") && event instanceof EventKey) {
            EventKey e = (EventKey)event;
            if (e.key == this.bind.getKey()) {
                this.handleMouseTickEvent();
            }
        }
    }

    private void handleMouseTickEvent() {
        if (!MiddleClickPearl.mc.field_1724.method_7357().method_7904(class_1802.field_8634.method_7854())) {
            if (Manager.FUNCTION_MANAGER.attackAura.target != null) {
                MiddleClickPearl.mc.field_1724.field_3944.method_52787((class_2596)new class_2828.class_2831(MiddleClickPearl.mc.field_1724.method_36454(), MiddleClickPearl.mc.field_1724.method_36455(), MiddleClickPearl.mc.field_1724.method_24828(), false));
            }
            InventoryUtil.inventorySwapClick2(class_1802.field_8634, this.inventoryUse.get(), true);
        }
    }
}

