/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.List
 *  java.util.function.Supplier
 *  net.minecraft.class_1294
 *  net.minecraft.class_1297
 *  net.minecraft.class_1511
 *  net.minecraft.class_1548
 *  net.minecraft.class_1657
 *  net.minecraft.class_1661
 *  net.minecraft.class_1701
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_1809
 *  net.minecraft.class_2246
 *  net.minecraft.class_2248
 *  net.minecraft.class_2371
 *  net.minecraft.class_243
 *  net.minecraft.class_310
 *  net.minecraft.class_6880
 *  net.minecraft.class_742
 *  net.minecraft.class_746
 */
package ru.levin.modules.combat;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1511;
import net.minecraft.class_1548;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1701;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1809;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2371;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_6880;
import net.minecraft.class_742;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventUpdate;
import ru.levin.events.impl.move.EventEntitySpawn;
import ru.levin.manager.Manager;
import ru.levin.manager.SyncManager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.MultiSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;
import ru.levin.util.player.InventoryUtil;

@FunctionAnnotation(name="AutoTotem", desc="\u0411\u0435\u0440\u0451\u0442 \u0432 \u0440\u0443\u043a\u0438 \u0442\u043e\u0442\u0435\u043c \u043f\u0440\u0438 \u043e\u043f\u0440\u0435\u0434\u0435\u043b\u0451\u043d\u043d\u043e\u043c \u0437\u0434\u043e\u0440\u043e\u0432\u044c\u0435", type=Type.Combat)
public class AutoTotem
extends Function {
    private final MultiSetting mode = new MultiSetting("\u0411\u0440\u0430\u0442\u044c \u0435\u0441\u043b\u0438", (Collection<String>)Arrays.asList((Object[])new String[]{"\u041a\u0440\u0438\u0441\u0442\u0430\u043b\u043b", "\u0418\u0433\u0440\u043e\u043a \u0441 \u0431\u0443\u043b\u0430\u0432\u043e\u0439"}), new String[]{"\u041a\u0440\u0438\u0441\u0442\u0430\u043b\u043b", "\u0418\u0433\u0440\u043e\u043a \u0441 \u0431\u0443\u043b\u0430\u0432\u043e\u0439", "\u0420\u044f\u0434\u043e\u043c \u043a\u0440\u0438\u043f\u0435\u0440", "\u041e\u0431\u0441\u0438\u0434\u0438\u0430\u043d", "\u042f\u043a\u043e\u0440\u044c", "\u041f\u0430\u0434\u0435\u043d\u0438\u0435", "\u0412\u0430\u0433\u043e\u043d\u0435\u0442\u043a\u0430"});
    private final SliderSetting HPElytra = new SliderSetting("\u0411\u0440\u0430\u0442\u044c \u0440\u0430\u043d\u044c\u0448\u0435 \u043d\u0430 \u044d\u043b\u0438\u0442\u0440\u0430\u0445", 5.0, 2.0, 6.0, 1.0);
    private final BooleanSetting back = new BooleanSetting("\u0412\u043e\u0437\u0432\u0440\u0430\u0449\u0430\u0442\u044c \u043f\u0440\u0435\u0434\u043c\u0435\u0442", true);
    private final BooleanSetting noBallSwitch = new BooleanSetting("\u041d\u0435 \u0431\u0440\u0430\u0442\u044c \u0435\u0441\u043b\u0438 \u0448\u0430\u0440", false);
    private final BooleanSetting saveEnchantedtotem = new BooleanSetting("\u0421\u043e\u0445\u0440\u0430\u043d\u044f\u0442\u044c \u0447\u0430\u0440\u0435\u043d\u043d\u044b\u0435 \u0442\u043e\u0442\u0435\u043c\u044b", true);
    private final BooleanSetting absorptionCheck = new BooleanSetting("+ \u0417\u043e\u043b\u043e\u0442\u044b\u0435 \u0441\u0435\u0440\u0434\u0446\u0430", false);
    public final SliderSetting hp = new SliderSetting("\u0417\u0434\u043e\u0440\u043e\u0432\u044c\u0435", 4.5, 2.0, 20.0, 0.10000000149011612);
    private final SliderSetting crystalDistance = new SliderSetting("\u0414\u043e \u043a\u0440\u0438\u0441\u0442\u0430\u043b\u043b\u0430", 4.0, 2.0, 6.0, 1.0, (Supplier<Boolean>)((Supplier)() -> this.mode.get("\u041a\u0440\u0438\u0441\u0442\u0430\u043b\u043b")));
    private final SliderSetting anchorDistance = new SliderSetting("\u0414\u043e \u044f\u043a\u043e\u0440\u044f", 4.0, 2.0, 6.0, 1.0, (Supplier<Boolean>)((Supplier)() -> this.mode.get("\u042f\u043a\u043e\u0440\u044c")));
    private final SliderSetting minecartDistance = new SliderSetting("\u0414\u043e \u0412\u0430\u0433\u043e\u043d\u0435\u0442\u043a\u0438", 4.0, 2.0, 8.0, 1.0, (Supplier<Boolean>)((Supplier)() -> this.mode.get("\u0412\u0430\u0433\u043e\u043d\u0435\u0442\u043a\u0430")));
    private final SliderSetting obsidianDistance = new SliderSetting("\u0414\u043e \u041e\u0431\u0441\u0438\u0434\u0438\u0430\u043d\u0430", 4.0, 2.0, 8.0, 1.0, (Supplier<Boolean>)((Supplier)() -> this.mode.get("\u041e\u0431\u0441\u0438\u0434\u0438\u0430\u043d")));
    private int item = -1;

    public AutoTotem() {
        this.addSettings(this.mode, this.hp, this.HPElytra, this.back, this.noBallSwitch, this.saveEnchantedtotem, this.absorptionCheck, this.crystalDistance, this.anchorDistance, this.minecartDistance, this.obsidianDistance);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventEntitySpawn) {
            EventEntitySpawn spawnEvent = (EventEntitySpawn)event;
            class_1297 e = spawnEvent.getEntity();
            if (this.mode.get("\u041a\u0440\u0438\u0441\u0442\u0430\u043b\u043b") && e instanceof class_1511 && AutoTotem.mc.field_1724 != null && e.method_5739((class_1297)AutoTotem.mc.field_1724) <= this.crystalDistance.get().floatValue()) {
                this.forceTotem();
            }
            if (this.mode.get("\u0412\u0430\u0433\u043e\u043d\u0435\u0442\u043a\u0430") && e instanceof class_1701 && AutoTotem.mc.field_1724 != null && e.method_5739((class_1297)AutoTotem.mc.field_1724) <= this.minecartDistance.get().floatValue()) {
                this.forceTotem();
            }
        }
        if (event instanceof EventUpdate) {
            boolean hasTotemInHand;
            int slot = this.getTotemSlot();
            class_1799 offhand = AutoTotem.mc.field_1724.method_6079();
            boolean bl = hasTotemInHand = offhand.method_7909() == class_1802.field_8288;
            if (this.condition()) {
                class_1799 candidate;
                if (slot == -1) {
                    return;
                }
                if (this.saveEnchantedtotem.get() && offhand.method_7909() == class_1802.field_8288 && offhand.method_7942() && (candidate = AutoTotem.mc.field_1724.method_31548().method_5438(slot)).method_7909() == class_1802.field_8288 && !candidate.method_7942()) {
                    InventoryUtil.swapSlotsUniversal(slot, 40, false, true);
                    this.item = slot;
                    return;
                }
                if (!hasTotemInHand) {
                    InventoryUtil.swapSlotsUniversal(slot, 40, false, true);
                    if (this.item == -1) {
                        this.item = slot;
                    }
                }
            } else if (this.item != -1 && this.back.get()) {
                InventoryUtil.swapSlotsUniversal(this.item, 40, false, true);
                this.item = -1;
            }
        }
    }

    private void forceTotem() {
        int slot = this.getTotemSlot();
        if (slot == -1) {
            return;
        }
        class_1799 offhand = AutoTotem.mc.field_1724.method_6079();
        if (offhand.method_7909() != class_1802.field_8288) {
            InventoryUtil.swapSlotsUniversal(slot, 40, false, true);
            this.item = slot;
        }
    }

    private int getTotemSlot() {
        class_1799 offhand = AutoTotem.mc.field_1724.method_6079();
        if (this.saveEnchantedtotem.get()) {
            if (offhand.method_7909() == class_1802.field_8288 && offhand.method_7942()) {
                int normalTotem = this.findTotem(false);
                if (normalTotem != -1) {
                    return normalTotem;
                }
                return -1;
            }
            int normalTotem = this.findTotem(false);
            if (normalTotem != -1) {
                return normalTotem;
            }
            int enchantedTotem = this.findTotem(true);
            if (enchantedTotem != -1) {
                return enchantedTotem;
            }
            return -1;
        }
        return InventoryUtil.getItemSlot(class_1802.field_8288);
    }

    private int findTotem(boolean enchanted) {
        for (int i = 0; i < AutoTotem.mc.field_1724.method_31548().method_5439(); ++i) {
            boolean hasEnchant;
            class_1799 stack = AutoTotem.mc.field_1724.method_31548().method_5438(i);
            if (stack.method_7909() != class_1802.field_8288 || enchanted != (hasEnchant = stack.method_7942())) continue;
            return i;
        }
        return -1;
    }

    private boolean condition() {
        float absorption;
        float f = absorption = this.absorptionCheck.get() && AutoTotem.mc.field_1724.method_6059(class_1294.field_5898) ? AutoTotem.mc.field_1724.method_6067() : 0.0f;
        if (AutoTotem.mc.field_1724.method_6032() + absorption <= this.hp.get().floatValue()) {
            return true;
        }
        if (!this.isBall()) {
            if (this.crystal()) {
                return true;
            }
            if (this.anchor()) {
                return true;
            }
            if (this.macePlayer()) {
                return true;
            }
            if (this.creeper()) {
                return true;
            }
            if (this.obsidian()) {
                return true;
            }
        }
        return this.checkHPElytra() || this.checkFall();
    }

    private boolean checkFall() {
        if (!this.mode.get("\u041f\u0430\u0434\u0435\u043d\u0438\u0435")) {
            return false;
        }
        if (AutoTotem.mc.field_1724.method_6128()) {
            return false;
        }
        return AutoTotem.mc.field_1724.field_6017 > 10.0f;
    }

    private boolean checkHPElytra() {
        return ((class_1799)AutoTotem.mc.field_1724.method_31548().field_7548.get(2)).method_7909() == class_1802.field_8833 && AutoTotem.mc.field_1724.method_6032() <= this.hp.get().floatValue() + this.HPElytra.get().floatValue();
    }

    private boolean isBall() {
        if (this.mode.get("\u042f\u043a\u043e\u0440\u044c") && AutoTotem.mc.field_1724.field_6017 > 5.0f) {
            return false;
        }
        return this.noBallSwitch.get() && AutoTotem.mc.field_1724.method_6079().method_7909() instanceof class_1809;
    }

    private boolean anchor() {
        if (!this.mode.get("\u042f\u043a\u043e\u0440\u044c")) {
            return false;
        }
        return InventoryUtil.TotemUtil.getBlock(this.anchorDistance.get().floatValue(), class_2246.field_23152) != null;
    }

    private boolean obsidian() {
        if (!this.mode.get("\u041e\u0431\u0441\u0438\u0434\u0438\u0430\u043d")) {
            return false;
        }
        return InventoryUtil.TotemUtil.getBlock(this.obsidianDistance.get().floatValue(), class_2246.field_10540) != null;
    }

    private boolean creeper() {
        if (!this.mode.get("\u0420\u044f\u0434\u043e\u043c \u043a\u0440\u0438\u043f\u0435\u0440")) {
            return false;
        }
        for (class_1297 entity : Manager.SYNC_MANAGER.getEntities()) {
            class_1548 creeper;
            if (!(entity instanceof class_1548) || !(AutoTotem.mc.field_1724.method_5739((class_1297)(creeper = (class_1548)entity)) < 5.0f) || !(creeper.method_7003(0.0f) > 0.0f)) continue;
            return true;
        }
        return false;
    }

    private boolean macePlayer() {
        if (!this.mode.get("\u0418\u0433\u0440\u043e\u043a \u0441 \u0431\u0443\u043b\u0430\u0432\u043e\u0439")) {
            return false;
        }
        for (class_1657 player : Manager.SYNC_MANAGER.getPlayers()) {
            boolean fallingOrInAir;
            if (player == AutoTotem.mc.field_1724) continue;
            boolean hasMace = player.method_6047().method_7909() == class_1802.field_49814;
            double dy = player.method_23318() - AutoTotem.mc.field_1724.method_23318();
            double yVel = player.method_18798().field_1351;
            double distance = player.method_5739((class_1297)AutoTotem.mc.field_1724);
            boolean isAbove = dy > 1.5;
            boolean isInAir = !player.method_24828() && !player.method_5799() && !player.method_6101();
            boolean bl = fallingOrInAir = (yVel < -0.1 || yVel > 0.1) && isInAir;
            if (!hasMace || !isAbove || !fallingOrInAir || !(distance < 24.0)) continue;
            return true;
        }
        return false;
    }

    private boolean crystal() {
        boolean checkCrystal = this.mode.get("\u041a\u0440\u0438\u0441\u0442\u0430\u043b\u043b");
        boolean checkMinecart = this.mode.get("\u0412\u0430\u0433\u043e\u043d\u0435\u0442\u043a\u0430");
        if (!checkCrystal && !checkMinecart) {
            return false;
        }
        for (class_1297 entity : Manager.SYNC_MANAGER.getEntities()) {
            if (checkCrystal && entity instanceof class_1511 && AutoTotem.mc.field_1724.method_5739(entity) < this.crystalDistance.get().floatValue()) {
                return true;
            }
            if (!checkMinecart || !(entity instanceof class_1701) || !(AutoTotem.mc.field_1724.method_5739(entity) < this.minecartDistance.get().floatValue())) continue;
            return true;
        }
        return false;
    }

    private void reload() {
        this.item = -1;
    }

    @Override
    protected void onEnable() {
        this.reload();
        super.onEnable();
    }

    @Override
    protected void onDisable() {
        this.reload();
        super.onDisable();
    }
}

