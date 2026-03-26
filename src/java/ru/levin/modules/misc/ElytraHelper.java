/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  net.minecraft.class_124
 *  net.minecraft.class_1304
 *  net.minecraft.class_1657
 *  net.minecraft.class_1661
 *  net.minecraft.class_1713
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_243
 *  net.minecraft.class_310
 *  net.minecraft.class_636
 *  net.minecraft.class_746
 */
package ru.levin.modules.misc;

import net.minecraft.class_124;
import net.minecraft.class_1304;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1713;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_636;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventUpdate;
import ru.levin.events.impl.input.EventKey;
import ru.levin.manager.ClientManager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.BindSetting;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.util.player.InventoryUtil;

@FunctionAnnotation(name="ElytraHelper", desc="\u0411\u044b\u0441\u0442\u0440\u043e\u0435 \u0432\u0437\u0430\u0438\u043c\u043e\u0434\u0435\u0439\u0441\u0442\u0432\u0438\u0435 \u0441 \u044d\u043b\u0438\u0442\u0440\u043e\u0439", type=Type.Misc)
public class ElytraHelper
extends Function {
    private final BindSetting elytraKey = new BindSetting("\u041a\u043d\u043e\u043f\u043a\u0430 \u044d\u043b\u0438\u0442\u0440\u044b", 0);
    private final BindSetting fireworkKey = new BindSetting("\u041a\u043d\u043e\u043f\u043a\u0430 \u0444\u0435\u0439\u0435\u0440\u0432\u0435\u0440\u043a\u0430", 0);
    private final BooleanSetting autoTakeoff = new BooleanSetting("\u0410\u0432\u0442\u043e-\u0432\u0437\u043b\u0451\u0442", true);
    private int takeoffTicks = 0;
    private boolean waitingToGlide = false;

    public ElytraHelper() {
        this.addSettings(this.elytraKey, this.fireworkKey, this.autoTakeoff);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventUpdate && ElytraHelper.mc.field_1724 != null && this.autoTakeoff.get()) {
            this.handleAutoTakeoff();
        }
        if (event instanceof EventKey) {
            EventKey e = (EventKey)event;
            if (ElytraHelper.mc.field_1724 != null) {
                class_1799 equipped = ElytraHelper.mc.field_1724.method_6118(class_1304.field_6174);
                if (e.key == this.elytraKey.getKey()) {
                    int chestPlateSlot = this.findChestplate();
                    int elytraSlot = this.findItemSlot(class_1802.field_8833);
                    if (equipped.method_7909() == class_1802.field_8833) {
                        if (chestPlateSlot != -1) {
                            this.swapSlots(chestPlateSlot, 6);
                            ClientManager.message("\u0421\u0432\u0430\u043f\u043d\u0443\u043b \u043d\u0430 " + String.valueOf((Object)class_124.field_1075) + "\u043d\u0430\u0433\u0440\u0443\u0434\u043d\u0438\u043a");
                        } else {
                            this.swapSlots(elytraSlot == -1 ? 6 : elytraSlot, 6);
                            ClientManager.message(String.valueOf((Object)class_124.field_1054) + "\u042d\u043b\u0438\u0442\u0440\u0430 \u0441\u043d\u044f\u0442\u0430 (\u043d\u0430\u0433\u0440\u0443\u0434\u043d\u0438\u043a\u043e\u0432 \u043d\u0435\u0442)");
                        }
                    } else if (elytraSlot != -1) {
                        this.swapSlots(elytraSlot, 6);
                        ClientManager.message("\u0421\u0432\u0430\u043f\u043d\u0443\u043b \u043d\u0430 " + String.valueOf((Object)class_124.field_1061) + "\u044d\u043b\u0438\u0442\u0440\u0443");
                    } else {
                        ClientManager.message(String.valueOf((Object)class_124.field_1061) + "\u042d\u043b\u0438\u0442\u0440\u0430 \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d\u0430!");
                    }
                }
                if (e.key == this.fireworkKey.getKey() && equipped.method_7909() == class_1802.field_8833) {
                    InventoryUtil.inventorySwapClick2(class_1802.field_8639, true, false);
                }
            }
        }
    }

    private void handleAutoTakeoff() {
        class_1799 chest = ElytraHelper.mc.field_1724.method_6118(class_1304.field_6174);
        if (chest.method_7909() != class_1802.field_8833) {
            this.waitingToGlide = false;
            this.takeoffTicks = 0;
            return;
        }
        if (ElytraHelper.mc.field_1724.method_6128()) {
            this.waitingToGlide = false;
            this.takeoffTicks = 0;
            return;
        }
        if (ElytraHelper.mc.field_1724.method_24828() && !this.waitingToGlide) {
            ElytraHelper.mc.field_1724.method_6043();
            this.waitingToGlide = true;
            this.takeoffTicks = 0;
            return;
        }
        if (this.waitingToGlide) {
            ++this.takeoffTicks;
            if (this.takeoffTicks >= 2 && ElytraHelper.mc.field_1724.method_18798().field_1351 < -0.08 && !ElytraHelper.mc.field_1724.method_6128()) {
                InventoryUtil.startFly();
                this.waitingToGlide = false;
                this.takeoffTicks = 0;
            }
            if (this.takeoffTicks > 10) {
                this.waitingToGlide = false;
                this.takeoffTicks = 0;
            }
        }
    }

    private int findItemSlot(class_1792 item) {
        for (int i = 0; i < ElytraHelper.mc.field_1724.method_31548().method_5439(); ++i) {
            class_1799 stack = ElytraHelper.mc.field_1724.method_31548().method_5438(i);
            if (stack.method_7909() != item) continue;
            return i;
        }
        return -1;
    }

    private int findChestplate() {
        class_1792[] chestplates;
        for (class_1792 item : chestplates = new class_1792[]{class_1802.field_22028, class_1802.field_8058, class_1802.field_8523, class_1802.field_8678, class_1802.field_8873, class_1802.field_8577}) {
            int slot = this.findItemSlot(item);
            if (slot == -1) continue;
            return slot;
        }
        return -1;
    }

    private void swapSlots(int from, int armorSlot) {
        int slot = from < 9 ? from + 36 : from;
        ElytraHelper.mc.field_1761.method_2906(0, slot, 0, class_1713.field_7791, (class_1657)ElytraHelper.mc.field_1724);
        ElytraHelper.mc.field_1761.method_2906(0, armorSlot, 0, class_1713.field_7791, (class_1657)ElytraHelper.mc.field_1724);
        ElytraHelper.mc.field_1761.method_2906(0, slot, 0, class_1713.field_7791, (class_1657)ElytraHelper.mc.field_1724);
    }

    @Override
    protected void onEnable() {
        ClientManager.message("\u041f\u043e\u0436\u0430\u043b\u0443\u0439\u0441\u0442\u0430 \u043f\u043e\u0441\u0442\u0430\u0432\u044c\u0442\u0435 \u0432\u0435\u0440\u0441\u0438\u044e 1.17 \u0432 ViaFabricPlus, \u0447\u0442\u043e\u0431\u044b \u0441\u0432\u0430\u043f\u044b \u0440\u0430\u0431\u043e\u0442\u0430\u043b\u0438 \u043a\u043e\u0440\u0440\u0435\u043a\u0442\u043d\u043e");
        super.onEnable();
    }
}

