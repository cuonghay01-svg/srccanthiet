/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 *  net.minecraft.class_1297
 *  net.minecraft.class_1297$class_5529
 *  net.minecraft.class_1309
 *  net.minecraft.class_1657
 *  net.minecraft.class_1661
 *  net.minecraft.class_1702
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_2371
 *  net.minecraft.class_310
 *  net.minecraft.class_638
 *  net.minecraft.class_742
 *  net.minecraft.class_746
 */
package ru.levin.modules.combat;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1702;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2371;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventUpdate;
import ru.levin.manager.Manager;
import ru.levin.manager.SyncManager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.Setting;

@FunctionAnnotation(name="AntiBot", desc="\u0423\u0431\u0438\u0440\u0430\u0435\u0442 \u0431\u043e\u0442\u0430 \u043e\u0442 \u0430\u043d\u0442\u0438\u0447\u0438\u0442\u0430", type=Type.Combat)
public class AntiBot
extends Function {
    private final BooleanSetting removeWorld = new BooleanSetting("\u0423\u0434\u0430\u043b\u0438\u0442\u044c \u0438\u0437 \u043c\u0438\u0440\u0430", false);
    private final List<class_1297> bots = new ArrayList();

    public AntiBot() {
        this.addSettings(this.removeWorld);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventUpdate) {
            this.detectBots();
        }
    }

    private void detectBots() {
        for (class_1657 entity : Manager.SYNC_MANAGER.getPlayers()) {
            if (entity == AntiBot.mc.field_1724) continue;
            if (this.isBotCandidate(entity)) {
                if (this.bots.contains((Object)entity)) continue;
                this.bots.add((Object)entity);
                if (!this.removeWorld.get()) continue;
                AntiBot.mc.field_1687.method_2945(entity.method_5628(), class_1297.class_5529.field_26998);
                continue;
            }
            this.bots.remove((Object)entity);
        }
    }

    private boolean isBotCandidate(class_1657 entity) {
        class_1799 boots = (class_1799)entity.method_31548().field_7548.get(0);
        class_1799 leggings = (class_1799)entity.method_31548().field_7548.get(1);
        class_1799 chestplate = (class_1799)entity.method_31548().field_7548.get(2);
        class_1799 helmet = (class_1799)entity.method_31548().field_7548.get(3);
        boolean fullArmor = !boots.method_7960() && !leggings.method_7960() && !chestplate.method_7960() && !helmet.method_7960();
        boolean enchantable = boots.method_7923() && leggings.method_7923() && chestplate.method_7923() && helmet.method_7923();
        boolean validArmorTypes = boots.method_7909() == class_1802.field_8370 || leggings.method_7909() == class_1802.field_8570 || chestplate.method_7909() == class_1802.field_8577 || helmet.method_7909() == class_1802.field_8267 || boots.method_7909() == class_1802.field_8660 || leggings.method_7909() == class_1802.field_8396 || chestplate.method_7909() == class_1802.field_8523 || helmet.method_7909() == class_1802.field_8743;
        boolean offhandEmpty = entity.method_6079().method_7960();
        boolean mainHandNotEmpty = !entity.method_6047().method_7960();
        boolean armorNotDamaged = !boots.method_7986() && !leggings.method_7986() && !chestplate.method_7986() && !helmet.method_7986();
        boolean foodFull = entity.method_7344().method_7586() == 20;
        return fullArmor && enchantable && validArmorTypes && offhandEmpty && mainHandNotEmpty && armorNotDamaged && foodFull;
    }

    public boolean check(class_1309 entity) {
        return entity instanceof class_1657 && this.bots.contains((Object)entity);
    }

    @Override
    protected void onEnable() {
        super.onEnable();
        this.bots.clear();
    }

    @Override
    protected void onDisable() {
        super.onDisable();
        this.bots.clear();
    }
}

