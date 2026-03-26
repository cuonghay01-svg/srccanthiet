/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.String
 *  net.minecraft.class_1041
 *  net.minecraft.class_1657
 *  net.minecraft.class_1661
 *  net.minecraft.class_1713
 *  net.minecraft.class_1743
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_1829
 *  net.minecraft.class_304
 *  net.minecraft.class_310
 *  net.minecraft.class_315
 *  net.minecraft.class_3675
 *  net.minecraft.class_3675$class_306
 *  net.minecraft.class_636
 *  net.minecraft.class_746
 */
package ru.levin.modules.combat;

import net.minecraft.class_1041;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1713;
import net.minecraft.class_1743;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1829;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_3675;
import net.minecraft.class_636;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.input.EventKey;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.BindSetting;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.util.player.InventoryUtil;
import ru.levin.util.player.TimerUtil;

@FunctionAnnotation(name="AutoSwap", type=Type.Combat, desc="\u041f\u043e\u0437\u0432\u043e\u043b\u044f\u0435\u0442 \u043c\u0435\u043d\u044f\u0442\u044c \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u044b \u043f\u043e \u0431\u0438\u043d\u0434\u0443")
public class AutoSwap
extends Function {
    private final BindSetting itemSwapKey = new BindSetting("\u041a\u043d\u043e\u043f\u043a\u0430 \u0441\u043c\u0435\u043d\u044b \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u0430", 0);
    private final ModeSetting firstItem = new ModeSetting("\u041f\u0435\u0440\u0432\u044b\u0439 \u043f\u0440\u0435\u0434\u043c\u0435\u0442", "\u0429\u0438\u0442", "\u0429\u0438\u0442", "\u042f\u0431\u043b\u043e\u043a\u043e", "\u0422\u043e\u0442\u0435\u043c", "\u0428\u0430\u0440", "\u0424\u0435\u0439\u0435\u0440\u0432\u0435\u0440\u043a");
    private final ModeSetting secondItem = new ModeSetting("\u0412\u0442\u043e\u0440\u043e\u0439 \u043f\u0440\u0435\u0434\u043c\u0435\u0442", "\u0429\u0438\u0442", "\u0429\u0438\u0442", "\u042f\u0431\u043b\u043e\u043a\u043e", "\u0422\u043e\u0442\u0435\u043c", "\u0428\u0430\u0440", "\u0424\u0435\u0439\u0435\u0440\u0432\u0435\u0440\u043a");
    private final BooleanSetting swapSwordWithAxe = new BooleanSetting("\u041c\u0435\u043d\u044f\u0442\u044c \u0442\u043e\u043f\u043e\u0440 \u0438 \u043c\u0435\u0447", false);
    private final BooleanSetting funTimeAndHolyWorldBypass = new BooleanSetting("\u041e\u0431\u0445\u043e\u0434 FT/HW", false);
    private final TimerUtil timer = new TimerUtil();
    private boolean bypassActive = false;
    private boolean awaitingSwap = false;
    private int pendingSlot = -1;

    public AutoSwap() {
        this.addSettings(this.itemSwapKey, this.firstItem, this.secondItem, this.swapSwordWithAxe, this.funTimeAndHolyWorldBypass);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventKey) {
            EventKey eventKey = (EventKey)event;
            if (eventKey.key == this.itemSwapKey.getKey()) {
                class_1792 itemA = this.getItem(this.firstItem.getIndex());
                class_1792 itemB = this.getItem(this.secondItem.getIndex());
                if (itemA == null || itemB == null) {
                    return;
                }
                int inventorySlot = this.findItemInInventory(AutoSwap.mc.field_1724.method_6079().method_7909() == itemA ? itemB : itemA);
                if (inventorySlot == -1) {
                    return;
                }
                if (this.funTimeAndHolyWorldBypass.get()) {
                    this.timer.reset();
                    this.bypassActive = true;
                    this.awaitingSwap = true;
                    this.pendingSlot = inventorySlot;
                } else {
                    AutoSwap.mc.field_1761.method_2906(0, inventorySlot < 9 ? inventorySlot + 36 : inventorySlot, 40, class_1713.field_7791, (class_1657)AutoSwap.mc.field_1724);
                    if (this.swapSwordWithAxe.get()) {
                        this.handleWeaponSwap();
                    }
                }
            }
        }
        if (this.bypassActive) {
            AutoSwap.mc.field_1690.field_1894.method_23481(false);
            AutoSwap.mc.field_1690.field_1881.method_23481(false);
            AutoSwap.mc.field_1690.field_1913.method_23481(false);
            AutoSwap.mc.field_1690.field_1849.method_23481(false);
            AutoSwap.mc.field_1690.field_1867.method_23481(false);
            if (this.awaitingSwap && this.timer.hasTimeElapsed(90L)) {
                this.awaitingSwap = false;
                if (this.pendingSlot != -1) {
                    AutoSwap.mc.field_1761.method_2906(0, this.pendingSlot < 9 ? this.pendingSlot + 36 : this.pendingSlot, 40, class_1713.field_7791, (class_1657)AutoSwap.mc.field_1724);
                    if (this.swapSwordWithAxe.get()) {
                        this.handleWeaponSwap();
                    }
                    this.pendingSlot = -1;
                }
            }
            if (this.timer.hasTimeElapsed(150L)) {
                this.bypassActive = false;
                this.awaitingSwap = false;
                this.pendingSlot = -1;
                this.updateKeyBinding(AutoSwap.mc.field_1690.field_1894);
                this.updateKeyBinding(AutoSwap.mc.field_1690.field_1881);
                this.updateKeyBinding(AutoSwap.mc.field_1690.field_1913);
                this.updateKeyBinding(AutoSwap.mc.field_1690.field_1849);
                this.updateKeyBinding(AutoSwap.mc.field_1690.field_1867);
            }
        }
    }

    private int findItemInInventory(class_1792 item) {
        for (int i = 0; i < AutoSwap.mc.field_1724.method_31548().method_5439(); ++i) {
            class_1799 itemStack = AutoSwap.mc.field_1724.method_31548().method_5438(i);
            if (itemStack.method_7960() || itemStack.method_7909() != item) continue;
            return i;
        }
        return -1;
    }

    private class_1792 getItem(int index) {
        if (index == 0) {
            return class_1802.field_8255;
        }
        if (index == 1) {
            return class_1802.field_8463;
        }
        if (index == 2) {
            return class_1802.field_8288;
        }
        if (index == 3) {
            return class_1802.field_8575;
        }
        if (index == 4) {
            return class_1802.field_8639;
        }
        return null;
    }

    private void handleWeaponSwap() {
        int axeSlot;
        int swordSlot = InventoryUtil.getItem(class_1829.class, true);
        if (swordSlot == -1) {
            swordSlot = InventoryUtil.getItem(class_1829.class, false);
        }
        if ((axeSlot = InventoryUtil.getItem(class_1743.class, true)) == -1) {
            axeSlot = InventoryUtil.getItem(class_1743.class, false);
        }
        if (swordSlot != -1 && axeSlot != -1) {
            InventoryUtil.swapSlots(swordSlot, axeSlot);
        }
    }

    private void updateKeyBinding(class_304 keyMapping) {
        keyMapping.method_23481(class_3675.method_15987((long)mc.method_22683().method_4490(), (int)keyMapping.method_1429().method_1444()));
    }
}

