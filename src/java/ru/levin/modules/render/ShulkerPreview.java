/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.systems.RenderSystem
 *  java.lang.Object
 *  java.lang.String
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_2371
 *  net.minecraft.class_2487
 *  net.minecraft.class_2499
 *  net.minecraft.class_2520
 *  net.minecraft.class_310
 *  net.minecraft.class_332
 *  net.minecraft.class_5455
 *  net.minecraft.class_5455$class_6890
 *  net.minecraft.class_634
 *  net.minecraft.class_7225
 *  net.minecraft.class_7225$class_7874
 *  net.minecraft.class_918
 */
package ru.levin.modules.render;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2371;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2520;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_5455;
import net.minecraft.class_634;
import net.minecraft.class_7225;
import net.minecraft.class_918;
import ru.levin.events.Event;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;

@FunctionAnnotation(name="ShulkerPreview", desc="\u041f\u0440\u043e\u0441\u043c\u043e\u0442\u0440 \u0441\u043e\u0434\u0435\u0440\u0436\u0438\u043c\u043e\u0433\u043e \u0448\u0430\u043b\u043a\u0435\u0440\u043e\u0432", type=Type.Render)
public class ShulkerPreview
extends Function {
    private final class_310 mc = class_310.method_1551();

    @Override
    public void onEvent(Event event) {
    }

    private boolean isShulkerBox(class_1799 stack) {
        return stack.method_31574(class_1802.field_8545) || stack.method_31574(class_1802.field_8722) || stack.method_31574(class_1802.field_8380) || stack.method_31574(class_1802.field_8050) || stack.method_31574(class_1802.field_8829) || stack.method_31574(class_1802.field_8271) || stack.method_31574(class_1802.field_8548) || stack.method_31574(class_1802.field_8520) || stack.method_31574(class_1802.field_8627) || stack.method_31574(class_1802.field_8451) || stack.method_31574(class_1802.field_8213) || stack.method_31574(class_1802.field_8816) || stack.method_31574(class_1802.field_8350) || stack.method_31574(class_1802.field_8584) || stack.method_31574(class_1802.field_8461) || stack.method_31574(class_1802.field_8676) || stack.method_31574(class_1802.field_8268);
    }

    private class_2371<class_1799> getItems(class_1799 stack) {
        class_2371 list = class_2371.method_10213((int)27, (Object)class_1799.field_8037);
        class_5455.class_6890 registries = class_310.method_1551().method_1562().method_29091();
        class_2520 nbtElement = stack.method_57375((class_7225.class_7874)registries);
        if (!(nbtElement instanceof class_2487)) {
            return list;
        }
        class_2487 compound = (class_2487)nbtElement;
        if (!compound.method_10573("BlockEntityTag", 10)) {
            return list;
        }
        class_2487 blockEntityTag = compound.method_10562("BlockEntityTag");
        if (!blockEntityTag.method_10573("Items", 9)) {
            return list;
        }
        class_2499 nbtList = blockEntityTag.method_10554("Items", 10);
        for (int i = 0; i < nbtList.size(); ++i) {
            class_2487 nbt = nbtList.method_10602(i);
            int slot = nbt.method_10571("Slot") & 255;
            if (slot >= list.size()) continue;
            list.set(slot, (Object)class_1799.method_57359((class_7225.class_7874)registries, (class_2487)nbt));
        }
        return list;
    }

    private void drawPreview(class_332 context, class_2371<class_1799> items, int x, int y) {
        class_918 itemRenderer = this.mc.method_1480();
        RenderSystem.enableBlend();
        for (int i = 0; i < items.size(); ++i) {
            class_1799 s = (class_1799)items.get(i);
            if (s.method_7960()) continue;
            int row = i / 9;
            int col = i % 9;
            int px = x + col * 18;
            int py = y + row * 18;
            context.method_51427(s, px, py);
        }
        RenderSystem.disableBlend();
    }
}

