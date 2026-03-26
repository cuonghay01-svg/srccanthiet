/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.CharSequence
 *  java.lang.NumberFormatException
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Locale
 *  net.minecraft.class_1308
 *  net.minecraft.class_1309
 *  net.minecraft.class_1661
 *  net.minecraft.class_1792
 *  net.minecraft.class_1802
 *  net.minecraft.class_1937
 *  net.minecraft.class_2596
 *  net.minecraft.class_266
 *  net.minecraft.class_269
 *  net.minecraft.class_2868
 *  net.minecraft.class_310
 *  net.minecraft.class_634
 *  net.minecraft.class_642
 *  net.minecraft.class_746
 *  net.minecraft.class_8646
 *  net.minecraft.class_9014
 *  net.minecraft.class_9015
 */
package ru.levin.util.player;

import java.util.Locale;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1661;
import net.minecraft.class_1792;
import net.minecraft.class_1802;
import net.minecraft.class_1937;
import net.minecraft.class_2596;
import net.minecraft.class_266;
import net.minecraft.class_269;
import net.minecraft.class_2868;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_642;
import net.minecraft.class_746;
import net.minecraft.class_8646;
import net.minecraft.class_9014;
import net.minecraft.class_9015;
import ru.levin.manager.IMinecraft;
import ru.levin.util.player.InventoryUtil;

public class ServerUtil
implements IMinecraft {
    public static void selectCompass() {
        int slot = InventoryUtil.getHotBarSlot(class_1802.field_8251);
        if (slot == -1) {
            return;
        }
        ServerUtil.mc.field_1724.method_31548().field_7545 = slot;
        ServerUtil.mc.field_1724.field_3944.method_52787((class_2596)new class_2868(slot));
    }

    public static float getHealth(class_1309 target) {
        class_269 scoreboard;
        class_266 scoreObjective;
        if (mc.method_1558() == null) {
            return target.method_6032() / target.method_6063();
        }
        String serverAddress = ServerUtil.mc.method_1558().field_3761.toLowerCase(Locale.ROOT);
        boolean isLocal = mc.method_47392();
        if (isLocal || serverAddress.isEmpty()) {
            return target.method_6032() / target.method_6063();
        }
        if (target instanceof class_1308) {
            return target.method_6032() / target.method_6063();
        }
        if ((serverAddress.contains((CharSequence)"reallyworld") || serverAddress.contains((CharSequence)"playrw") || serverAddress.contains((CharSequence)"saturn-x") || serverAddress.contains((CharSequence)"skytime") || serverAddress.contains((CharSequence)"space-times")) && (scoreObjective = (scoreboard = target.method_37908().method_8428()).method_1189(class_8646.field_45158)) != null) {
            try {
                int hp = scoreboard.method_1180(class_9015.method_55422((String)target.method_5820()), scoreObjective).method_55409();
                if (hp >= 0 && (float)hp <= target.method_6063()) {
                    return (float)hp / target.method_6063();
                }
            }
            catch (NumberFormatException hp) {
                // empty catch block
            }
        }
        return target.method_6032() / target.method_6063();
    }

    public static boolean isConnected(String ip) {
        if (mc.method_1558() == null) {
            return false;
        }
        String serverAddress = ServerUtil.mc.method_1558().field_3761;
        return serverAddress != null && serverAddress.contains((CharSequence)ip);
    }
}

