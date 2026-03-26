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
 *  net.minecraft.class_1661
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_310
 *  net.minecraft.class_746
 */
package ru.levin.modules.misc;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_1661;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_310;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.input.EventKey;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.BindSetting;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.util.player.InventoryUtil;

@FunctionAnnotation(name="FTHelper", desc="\u0411\u044b\u0441\u0442\u0440\u043e\u0435 \u0432\u0437\u0430\u0438\u043c\u043e\u0434\u0435\u0439\u0441\u0442\u0432\u0438\u0435 \u0441 \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u0430\u043c\u0438 \u043d\u0430 FunTime", type=Type.Misc)
public class FTHelper
extends Function {
    private final BindSetting trapka = new BindSetting("\u041a\u043d\u043e\u043f\u043a\u0430 \u0442\u0440\u0430\u043f\u043a\u0438", 0);
    private final BindSetting disorientation = new BindSetting("\u041a\u043d\u043e\u043f\u043a\u0430 \u0434\u0435\u0437\u043e\u0440\u0438\u0435\u043d\u0442\u0430\u0446\u0438\u0438", 0);
    private final BindSetting plast = new BindSetting("\u041a\u043d\u043e\u043f\u043a\u0430 \u043f\u043b\u0430\u0441\u0442\u0430", 0);
    private final BindSetting godaura = new BindSetting("\u041a\u043d\u043e\u043f\u043a\u0430 \u0431\u043e\u0436\u044c\u0435\u0439 \u0430\u0443\u0440\u044b", 0);
    private final BooleanSetting inventoryUse = new BooleanSetting("\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u043e\u0432\u0430\u0442\u044c \u0438\u0437 \u0438\u043d\u0432\u0435\u043d\u0442\u0430\u0440\u044f", true);
    private final Map<BindSetting, class_1792> binds = new LinkedHashMap();

    public FTHelper() {
        this.addSettings(this.trapka, this.disorientation, this.plast, this.godaura, this.inventoryUse);
        this.binds.put((Object)this.trapka, (Object)class_1802.field_22021);
        this.binds.put((Object)this.disorientation, (Object)class_1802.field_8449);
        this.binds.put((Object)this.plast, (Object)class_1802.field_8551);
        this.binds.put((Object)this.godaura, (Object)class_1802.field_8614);
    }

    @Override
    public void onEvent(Event event) {
        EventKey eventKey;
        block4 : {
            block3 : {
                if (!(event instanceof EventKey)) break block3;
                eventKey = (EventKey)event;
                if (FTHelper.mc.field_1724 != null) break block4;
            }
            return;
        }
        int pressedKey = eventKey.key;
        for (Map.Entry entry : this.binds.entrySet()) {
            if (pressedKey != ((BindSetting)entry.getKey()).getKey()) continue;
            this.useItem((class_1792)entry.getValue());
            return;
        }
    }

    private void useItem(class_1792 item) {
        int[] slots = this.findSlots(item);
        InventoryUtil.use(slots[0], slots[1], this.inventoryUse.get());
    }

    private int[] findSlots(class_1792 item) {
        if (FTHelper.mc.field_1724 == null) {
            return new int[]{-1, -1};
        }
        class_1661 inv = FTHelper.mc.field_1724.method_31548();
        int size = inv.method_5439();
        int hotbarSlot = -1;
        int inventorySlot = -1;
        for (int i = 0; i < size; ++i) {
            class_1799 stack = inv.method_5438(i);
            if (stack.method_7960() || stack.method_7909() != item) continue;
            if (i < 9) {
                if (hotbarSlot == -1) {
                    hotbarSlot = i;
                }
                if (inventorySlot == -1) {
                    inventorySlot = i + 36;
                }
            } else if (inventorySlot == -1) {
                inventorySlot = i;
            }
            if (hotbarSlot != -1 && inventorySlot != -1) break;
        }
        return new int[]{hotbarSlot, inventorySlot};
    }
}

