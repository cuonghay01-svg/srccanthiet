/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.LinkedHashMap
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  net.minecraft.class_1041
 *  net.minecraft.class_1661
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_304
 *  net.minecraft.class_310
 *  net.minecraft.class_315
 *  net.minecraft.class_3675
 *  net.minecraft.class_3675$class_306
 *  net.minecraft.class_746
 */
package ru.levin.modules.misc;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_1041;
import net.minecraft.class_1661;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_3675;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventUpdate;
import ru.levin.events.impl.input.EventKey;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.BindSetting;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.util.player.InventoryUtil;
import ru.levin.util.player.TimerUtil;

@FunctionAnnotation(name="HWHelper", desc="\u0411\u044b\u0441\u0442\u0440\u043e\u0435 \u0432\u0437\u0430\u0438\u043c\u043e\u0434\u0435\u0439\u0441\u0442\u0432\u0438\u0435 \u0441 \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u0430\u043c\u0438 \u043d\u0430 HollyWorld", type=Type.Misc)
public class HWHelper
extends Function {
    private final BindSetting trapka = new BindSetting("\u041a\u043d\u043e\u043f\u043a\u0430 \u0442\u0440\u0430\u043f\u043a\u0438", 0);
    private final BindSetting trapkaBax = new BindSetting("\u041a\u043d\u043e\u043f\u043a\u0430 \u0432\u0437\u0440\u044b\u0432\u043d\u043e\u0439 \u0442\u0440\u0430\u043f\u043a\u0438", 0);
    private final BindSetting stan = new BindSetting("\u041a\u043d\u043e\u043f\u043a\u0430 \u0441\u0442\u0430\u043d\u0430", 0);
    private final BindSetting snow = new BindSetting("\u041a\u043d\u043e\u043f\u043a\u0430 \u043a\u043e\u043c\u0430 \u0441\u043d\u0435\u0433\u0430", 0);
    private final BindSetting babax = new BindSetting("\u041a\u043d\u043e\u043f\u043a\u0430 \u0432\u0437\u0440\u044b\u0432\u043d\u043e\u0439 \u0448\u0442\u0443\u0447\u043a\u0438", 0);
    private final BooleanSetting bypass = new BooleanSetting("\u041e\u0431\u0445\u043e\u0434", true, "\u0417\u0430\u043c\u0435\u0434\u043b\u044f\u0435\u0442 \u0432\u0430\u0441 \u043f\u0440\u0438 \u0441\u0432\u0430\u043f\u0435");
    private final BooleanSetting inventoryUse = new BooleanSetting("\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u044c \u0438\u0437 \u0438\u043d\u0432\u0435\u043d\u0442\u0430\u0440\u044f", true);
    private final TimerUtil timer = new TimerUtil();
    private boolean bypassActive = false;
    private boolean awaitingSwap = false;
    private int hotbarSlot = -1;
    private int invSlot = -1;
    private final Map<BindSetting, class_1792> binds = new LinkedHashMap();

    public HWHelper() {
        this.addSettings(this.trapka, this.trapkaBax, this.stan, this.snow, this.babax, this.bypass, this.inventoryUse);
        this.binds.put((Object)this.trapka, (Object)class_1802.field_8882);
        this.binds.put((Object)this.trapkaBax, (Object)class_1802.field_8662);
        this.binds.put((Object)this.stan, (Object)class_1802.field_8137);
        this.binds.put((Object)this.snow, (Object)class_1802.field_8543);
        this.binds.put((Object)this.babax, (Object)class_1802.field_8814);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventKey) {
            EventKey eventKey = (EventKey)event;
            this.handleKey(eventKey.key);
        }
        if (event instanceof EventUpdate) {
            this.handleBypass();
        }
    }

    private void handleKey(int pressedKey) {
        for (Map.Entry entry : this.binds.entrySet()) {
            if (pressedKey != ((BindSetting)entry.getKey()).getKey()) continue;
            int[] slots = this.findSlots((class_1792)entry.getValue());
            if (this.bypass.get()) {
                this.timer.reset();
                this.bypassActive = true;
                this.awaitingSwap = true;
                this.hotbarSlot = slots[0];
                this.invSlot = slots[1];
            } else {
                InventoryUtil.use(slots[0], slots[1], this.inventoryUse.get());
            }
            return;
        }
    }

    private void handleBypass() {
        if (!this.bypassActive) {
            return;
        }
        this.setMovementKeys(false);
        if (this.awaitingSwap && this.timer.hasTimeElapsed(90L)) {
            this.awaitingSwap = false;
            if (this.hotbarSlot != -1 || this.invSlot != -1) {
                InventoryUtil.use(this.hotbarSlot, this.invSlot, this.inventoryUse.get());
            }
        }
        if (this.timer.hasTimeElapsed(150L)) {
            this.bypassActive = false;
            this.awaitingSwap = false;
            this.setMovementKeys(true);
        }
    }

    private int[] findSlots(class_1792 item) {
        if (HWHelper.mc.field_1724 == null) {
            return new int[]{-1, -1};
        }
        int hotbarSlot = -1;
        int inventorySlot = -1;
        for (int i = 0; i < HWHelper.mc.field_1724.method_31548().method_5439(); ++i) {
            class_1799 stack = HWHelper.mc.field_1724.method_31548().method_5438(i);
            if (stack.method_7960() || stack.method_7909() != item) continue;
            if (i < 9) {
                hotbarSlot = i;
            } else {
                inventorySlot = i;
            }
            if (hotbarSlot != -1 && inventorySlot != -1) break;
        }
        return new int[]{hotbarSlot, inventorySlot};
    }

    private void setMovementKeys(boolean restore) {
        class_304[] keys;
        for (class_304 key : keys = new class_304[]{HWHelper.mc.field_1690.field_1894, HWHelper.mc.field_1690.field_1881, HWHelper.mc.field_1690.field_1913, HWHelper.mc.field_1690.field_1849, HWHelper.mc.field_1690.field_1867}) {
            if (restore) {
                this.updateKeyBinding(key);
                continue;
            }
            key.method_23481(false);
        }
    }

    private void updateKeyBinding(class_304 keyMapping) {
        keyMapping.method_23481(class_3675.method_15987((long)mc.method_22683().method_4490(), (int)keyMapping.method_1429().method_1444()));
    }
}

