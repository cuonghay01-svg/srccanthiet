/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Long
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.Iterator
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.function.Supplier
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_310
 *  net.minecraft.class_746
 */
package ru.levin.modules.player;

import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_310;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventUpdate;
import ru.levin.manager.ClientManager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.MultiSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;

@FunctionAnnotation(name="CustomCoolDown", type=Type.Player, desc="\u0410\u0432\u0442\u043e\u043c\u0430\u0442\u0438\u0447\u0435\u0441\u043a\u0438 \u0432\u044b\u0441\u0442\u0430\u0432\u043b\u044f\u0435\u0442 \u043a\u0443\u043b\u0434\u0430\u0432\u043d \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u0430\u043c")
public class CustomCoolDown
extends Function {
    private final MultiSetting items = new MultiSetting("\u0417\u0430\u0434\u0435\u0440\u0436\u043a\u0430", (Collection<String>)Arrays.asList((Object[])new String[]{"\u0417\u043e\u043b\u043e\u0442\u043e\u0435 \u044f\u0431\u043b\u043e\u043a\u043e", "\u041f\u043b\u043e\u0434 \u0445\u043e\u0440\u0443\u0441\u0430", "\u042d\u043d\u0434\u0435\u0440-\u0436\u0435\u043c\u0447\u044e\u0433"}), new String[]{"\u0417\u043e\u043b\u043e\u0442\u043e\u0435 \u044f\u0431\u043b\u043e\u043a\u043e", "\u041f\u043b\u043e\u0434 \u0445\u043e\u0440\u0443\u0441\u0430", "\u042d\u043d\u0434\u0435\u0440-\u0436\u0435\u043c\u0447\u044e\u0433"});
    private final SliderSetting appleTime = new SliderSetting("\u041a\u0434 \u0437\u043e\u043b\u043e\u0442\u043e\u0433\u043e \u044f\u0431\u043b\u043e\u043a\u0430", 4.599999904632568, 1.0, 16.0, 0.10000000149011612, (Supplier<Boolean>)((Supplier)() -> this.items.get("\u0417\u043e\u043b\u043e\u0442\u043e\u0435 \u044f\u0431\u043b\u043e\u043a\u043e")));
    private final SliderSetting pearlTime = new SliderSetting("\u041a\u0434 \u044d\u043d\u0434\u0435\u0440-\u0436\u0435\u043c\u0447\u044e\u0433\u043e\u0432", 13.5, 1.0, 16.0, 0.10000000149011612, (Supplier<Boolean>)((Supplier)() -> this.items.get("\u042d\u043d\u0434\u0435\u0440-\u0436\u0435\u043c\u0447\u044e\u0433")));
    private final SliderSetting horusTime = new SliderSetting("\u041a\u0434 \u0445\u043e\u0440\u0443\u0441\u0430", 3.5, 1.0, 16.0, 0.10000000149011612, (Supplier<Boolean>)((Supplier)() -> this.items.get("\u041f\u043b\u043e\u0434 \u0445\u043e\u0440\u0443\u0441\u0430")));
    public BooleanSetting PVPonly = new BooleanSetting("\u0422\u043e\u043b\u044c\u043a\u043e \u0432 PVP \u0440\u0435\u0436\u0438\u043c\u0435", false);
    public final Map<class_1792, Long> lastUseMap = new HashMap();

    public CustomCoolDown() {
        this.addSettings(this.items, this.appleTime, this.pearlTime, this.horusTime, this.PVPonly);
    }

    @Override
    public void onEvent(Event event) {
        class_1799 activeStack;
        class_1792 item;
        if (!(event instanceof EventUpdate) || CustomCoolDown.mc.field_1724 == null) {
            return;
        }
        if (this.PVPonly.get() && !ClientManager.playerIsPVP()) {
            return;
        }
        Iterator iterator = this.lastUseMap.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = (Map.Entry)iterator.next();
            float delay = this.getCooldownForItem((class_1792)entry.getKey()) * 1000.0f;
            if (!((float)(System.currentTimeMillis() - (Long)entry.getValue()) >= delay)) continue;
            iterator.remove();
        }
        if (CustomCoolDown.mc.field_1724.method_6115() && this.isItemEnabled(item = (activeStack = CustomCoolDown.mc.field_1724.method_6030()).method_7909()) && this.lastUseMap.containsKey((Object)item)) {
            CustomCoolDown.mc.field_1724.method_6021();
        }
    }

    public float getCooldownForItem(class_1792 item) {
        if (item == class_1802.field_8463) {
            return this.appleTime.get().floatValue();
        }
        if (item == class_1802.field_8634) {
            return this.pearlTime.get().floatValue();
        }
        if (item == class_1802.field_8233) {
            return this.horusTime.get().floatValue();
        }
        return 0.0f;
    }

    public boolean isItemEnabled(class_1792 item) {
        if (item == class_1802.field_8463) {
            return this.items.get("\u0417\u043e\u043b\u043e\u0442\u043e\u0435 \u044f\u0431\u043b\u043e\u043a\u043e");
        }
        if (item == class_1802.field_8634) {
            return this.items.get("\u042d\u043d\u0434\u0435\u0440-\u0436\u0435\u043c\u0447\u044e\u0433");
        }
        if (item == class_1802.field_8233) {
            return this.items.get("\u041f\u043b\u043e\u0434 \u0445\u043e\u0440\u0443\u0441\u0430");
        }
        return false;
    }

    public void setCooldown(class_1792 item) {
        this.lastUseMap.put((Object)item, (Object)System.currentTimeMillis());
    }
}

