/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Double
 *  java.lang.Math
 *  java.lang.Object
 *  java.util.ArrayList
 *  java.util.Comparator
 *  java.util.List
 *  java.util.Optional
 *  java.util.function.Predicate
 *  java.util.stream.Stream
 *  net.minecraft.class_1268
 *  net.minecraft.class_1269
 *  net.minecraft.class_1297
 *  net.minecraft.class_1309
 *  net.minecraft.class_1657
 *  net.minecraft.class_1661
 *  net.minecraft.class_1713
 *  net.minecraft.class_1723
 *  net.minecraft.class_1743
 *  net.minecraft.class_1776
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_2246
 *  net.minecraft.class_2248
 *  net.minecraft.class_2338
 *  net.minecraft.class_2371
 *  net.minecraft.class_2382
 *  net.minecraft.class_2596
 *  net.minecraft.class_2680
 *  net.minecraft.class_2828
 *  net.minecraft.class_2828$class_2831
 *  net.minecraft.class_2848
 *  net.minecraft.class_2848$class_2849
 *  net.minecraft.class_2868
 *  net.minecraft.class_2886
 *  net.minecraft.class_310
 *  net.minecraft.class_3532
 *  net.minecraft.class_634
 *  net.minecraft.class_636
 *  net.minecraft.class_638
 *  net.minecraft.class_746
 */
package ru.levin.util.player;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1713;
import net.minecraft.class_1723;
import net.minecraft.class_1743;
import net.minecraft.class_1776;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2371;
import net.minecraft.class_2382;
import net.minecraft.class_2596;
import net.minecraft.class_2680;
import net.minecraft.class_2828;
import net.minecraft.class_2848;
import net.minecraft.class_2868;
import net.minecraft.class_2886;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_634;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_746;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.Manager;
import ru.levin.manager.SyncManager;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.combat.AttackAura;
import ru.levin.util.player.SearchInvResult;

public class InventoryUtil
implements IMinecraft {
    public static void moveItemTest(int from, int to, boolean air) {
        if (from == to) {
            return;
        }
        InventoryUtil.testPick(from, 0);
        InventoryUtil.testPick(to, 0);
        if (air) {
            InventoryUtil.testPick(from, 0);
        }
    }

    public static void testPick(int slot, int button) {
        InventoryUtil.mc.field_1761.method_2906(0, slot, button, class_1713.field_7790, (class_1657)InventoryUtil.mc.field_1724);
    }

    public static void moveToOffhand(class_1792 item) {
        int i;
        if (InventoryUtil.mc.field_1724 == null || InventoryUtil.mc.field_1761 == null) {
            return;
        }
        class_1661 inventory = InventoryUtil.mc.field_1724.method_31548();
        if (((class_1799)inventory.field_7544.get(0)).method_7909() == item) {
            return;
        }
        for (i = 0; i < 9; ++i) {
            if (inventory.method_5438(i).method_7909() != item) continue;
            InventoryUtil.mc.field_1761.method_2906(InventoryUtil.mc.field_1724.field_7498.field_7763, i + 36, 40, class_1713.field_7791, (class_1657)InventoryUtil.mc.field_1724);
            return;
        }
        for (i = 9; i < 36; ++i) {
            if (inventory.method_5438(i).method_7909() != item) continue;
            InventoryUtil.mc.field_1761.method_2906(InventoryUtil.mc.field_1724.field_7498.field_7763, i, 40, class_1713.field_7791, (class_1657)InventoryUtil.mc.field_1724);
            return;
        }
    }

    public static int getItem(Class<?> itemClass, boolean hotBarOnly) {
        class_1661 inventory = InventoryUtil.mc.field_1724.method_31548();
        int startSlot = hotBarOnly ? 0 : 9;
        int endSlot = hotBarOnly ? 9 : inventory.method_5439();
        for (int i = startSlot; i < endSlot; ++i) {
            class_1799 itemStack;
            if (i >= inventory.method_5439() || (itemStack = inventory.method_5438(i)).method_7960() || !itemClass.isInstance((Object)itemStack.method_7909())) continue;
            return i;
        }
        return -1;
    }

    public static int getPearls() {
        for (int i = 0; i < 9; ++i) {
            if (!(InventoryUtil.mc.field_1724.method_31548().method_5438(i).method_7909().method_8389() instanceof class_1776)) continue;
            return i;
        }
        return -1;
    }

    public static void swapSlotsUniversal(int slot1, int slot2, boolean cursor, boolean conversion) {
        if (cursor) {
            InventoryUtil.mc.field_1761.method_2906(InventoryUtil.mc.field_1724.field_7498.field_7763, slot1, 0, class_1713.field_7790, (class_1657)InventoryUtil.mc.field_1724);
            InventoryUtil.mc.field_1761.method_2906(InventoryUtil.mc.field_1724.field_7498.field_7763, slot2, 0, class_1713.field_7790, (class_1657)InventoryUtil.mc.field_1724);
            InventoryUtil.mc.field_1761.method_2906(InventoryUtil.mc.field_1724.field_7498.field_7763, slot1, 0, class_1713.field_7790, (class_1657)InventoryUtil.mc.field_1724);
        } else if (slot1 < 9 && conversion) {
            InventoryUtil.mc.field_1761.method_2906(InventoryUtil.mc.field_1724.field_7498.field_7763, slot1 + 36, slot2, class_1713.field_7791, (class_1657)InventoryUtil.mc.field_1724);
        } else {
            InventoryUtil.mc.field_1761.method_2906(InventoryUtil.mc.field_1724.field_7498.field_7763, slot1, slot2, class_1713.field_7791, (class_1657)InventoryUtil.mc.field_1724);
        }
    }

    public static void swapSlots(int slot1, int slot2) {
        if (slot1 < 9 && slot2 < 9) {
            InventoryUtil.mc.field_1761.method_2906(0, slot1 + 36, slot2, class_1713.field_7791, (class_1657)InventoryUtil.mc.field_1724);
        } else if (slot1 < 9) {
            InventoryUtil.mc.field_1761.method_2906(0, slot2, slot1, class_1713.field_7791, (class_1657)InventoryUtil.mc.field_1724);
        } else if (slot2 < 9) {
            InventoryUtil.mc.field_1761.method_2906(0, slot1, slot2, class_1713.field_7791, (class_1657)InventoryUtil.mc.field_1724);
        }
    }

    public static SearchInvResult getAxe() {
        if (InventoryUtil.mc.field_1724 == null) {
            return SearchInvResult.notFound();
        }
        int slot = -1;
        float f = 1.0f;
        for (int b1 = 9; b1 < 45; ++b1) {
            class_1792 class_17922;
            class_1799 itemStack = InventoryUtil.mc.field_1724.method_31548().method_5438(b1 >= 36 ? b1 - 36 : b1);
            if (itemStack == null || !((class_17922 = itemStack.method_7909()) instanceof class_1743)) continue;
            class_1743 axe = (class_1743)class_17922;
            slot = b1;
        }
        if (slot >= 36) {
            slot -= 36;
        }
        if (slot == -1) {
            return SearchInvResult.notFound();
        }
        return new SearchInvResult(slot, true, InventoryUtil.mc.field_1724.method_31548().method_5438(slot));
    }

    public static void moveItem(int from, int to, boolean air) {
        if (from != to) {
            InventoryUtil.pickupItem(from, 0);
            InventoryUtil.pickupItem(to, 0);
            if (air) {
                InventoryUtil.pickupItem(from, 0);
            }
        }
    }

    public static void pickupItem(int slot, int button) {
        InventoryUtil.mc.field_1761.method_2906(0, slot, button, class_1713.field_7790, (class_1657)InventoryUtil.mc.field_1724);
    }

    public static int getItemSlot(class_1792 input) {
        for (class_1799 stack : Manager.SYNC_MANAGER.getItems()) {
            if (stack.method_7909() != input) continue;
            return -2;
        }
        int slot = -1;
        for (int i = 0; i < 36; ++i) {
            class_1799 s = InventoryUtil.mc.field_1724.method_31548().method_5438(i);
            if (s.method_7909() != input) continue;
            slot = i;
            break;
        }
        if (slot < 9 && slot != -1) {
            slot += 36;
        }
        return slot;
    }

    public static int getHotBarSlot(class_1792 input) {
        for (int i = 0; i < 9; ++i) {
            if (InventoryUtil.mc.field_1724.method_31548().method_5438(i).method_7909() != input) continue;
            return i;
        }
        return -1;
    }

    public static boolean doesHotbarHaveItem(class_1792 item) {
        for (int i = 0; i < 9; ++i) {
            InventoryUtil.mc.field_1724.method_31548().method_5438(i);
            if (InventoryUtil.mc.field_1724.method_31548().method_5438(i).method_7909() != item) continue;
            return true;
        }
        return false;
    }

    public static int getItemIndex(class_1792 item) {
        for (int i = 0; i < 45; ++i) {
            if (InventoryUtil.mc.field_1724.method_31548().method_5438(i).method_7909() != item) continue;
            return i;
        }
        return -1;
    }

    public static void inventorySwapClick2(class_1792 item, boolean useFromInventory, boolean rotation) {
        int i;
        int currentSlot = InventoryUtil.mc.field_1724.method_31548().field_7545;
        if (InventoryUtil.mc.field_1724.method_6115() && !InventoryUtil.mc.field_1724.method_6030().method_31574(class_1802.field_8255) && InventoryUtil.mc.field_1724.method_6058() == class_1268.field_5808) {
            for (int i2 = 0; i2 < 9; ++i2) {
                if (InventoryUtil.mc.field_1724.method_31548().method_5438(i2).method_7909() != item) continue;
                InventoryUtil.swapSlotsUniversal(i2, 40, false, true);
                if (rotation && Manager.FUNCTION_MANAGER.attackAura.target != null) {
                    InventoryUtil.mc.field_1724.field_3944.method_52787((class_2596)new class_2828.class_2831(InventoryUtil.mc.field_1724.method_36454(), InventoryUtil.mc.field_1724.method_36455(), InventoryUtil.mc.field_1724.method_24828(), false));
                }
                InventoryUtil.mc.field_1724.field_3944.method_52787((class_2596)new class_2886(class_1268.field_5810, 0, InventoryUtil.mc.field_1724.method_36454(), InventoryUtil.mc.field_1724.method_36455()));
                InventoryUtil.swapSlotsUniversal(i2, 40, false, true);
                return;
            }
            return;
        }
        for (i = 0; i < 9; ++i) {
            if (InventoryUtil.mc.field_1724.method_31548().method_5438(i).method_7909() != item) continue;
            if (i != currentSlot) {
                InventoryUtil.mc.field_1724.field_3944.method_52787((class_2596)new class_2868(i));
            }
            if (rotation && Manager.FUNCTION_MANAGER.attackAura.target != null) {
                InventoryUtil.mc.field_1724.field_3944.method_52787((class_2596)new class_2828.class_2831(InventoryUtil.mc.field_1724.method_36454(), InventoryUtil.mc.field_1724.method_36455(), InventoryUtil.mc.field_1724.method_24828(), false));
            }
            InventoryUtil.mc.field_1724.field_3944.method_52787((class_2596)new class_2886(class_1268.field_5808, 0, InventoryUtil.mc.field_1724.method_36454(), InventoryUtil.mc.field_1724.method_36455()));
            if (i != currentSlot) {
                InventoryUtil.mc.field_1724.field_3944.method_52787((class_2596)new class_2868(currentSlot));
            }
            return;
        }
        if (useFromInventory) {
            for (i = 9; i < 36; ++i) {
                if (InventoryUtil.mc.field_1724.method_31548().method_5438(i).method_7909() != item) continue;
                int nextSlot = (currentSlot + 1) % 9;
                InventoryUtil.swapSlotsUniversal(i, nextSlot, false, true);
                InventoryUtil.mc.field_1724.field_3944.method_52787((class_2596)new class_2868(nextSlot));
                if (rotation && Manager.FUNCTION_MANAGER.attackAura.target != null) {
                    InventoryUtil.mc.field_1724.field_3944.method_52787((class_2596)new class_2828.class_2831(InventoryUtil.mc.field_1724.method_36454(), InventoryUtil.mc.field_1724.method_36455(), InventoryUtil.mc.field_1724.method_24828(), false));
                }
                InventoryUtil.mc.field_1724.field_3944.method_52787((class_2596)new class_2886(class_1268.field_5808, 0, InventoryUtil.mc.field_1724.method_36454(), InventoryUtil.mc.field_1724.method_36455()));
                InventoryUtil.mc.field_1724.field_3944.method_52787((class_2596)new class_2868(currentSlot));
                InventoryUtil.swapSlotsUniversal(i, nextSlot, false, true);
                return;
            }
        }
    }

    public static void windowClick(int conteinerId, int slot, int mouse, class_1713 type, class_1657 player) {
        InventoryUtil.mc.field_1761.method_2906(conteinerId, slot, mouse, type, player);
    }

    public static void startFly() {
        InventoryUtil.mc.field_1724.method_23669();
        InventoryUtil.mc.field_1724.field_3944.method_52787((class_2596)new class_2848((class_1297)InventoryUtil.mc.field_1724, class_2848.class_2849.field_12982));
    }

    public static void use(int hotbarSlot, int inventorySlot, boolean useFromInventory) {
        int currentItem = InventoryUtil.mc.field_1724.method_31548().field_7545;
        if (hotbarSlot != -1) {
            InventoryUtil.mc.field_1724.method_31548().field_7545 = hotbarSlot;
            InventoryUtil.mc.field_1761.method_2919((class_1657)InventoryUtil.mc.field_1724, class_1268.field_5808);
            InventoryUtil.mc.field_1724.method_31548().field_7545 = currentItem;
        } else if (useFromInventory && inventorySlot != -1) {
            InventoryUtil.windowClick(0, inventorySlot, InventoryUtil.mc.field_1724.method_31548().field_7545, class_1713.field_7791, (class_1657)InventoryUtil.mc.field_1724);
            InventoryUtil.mc.field_1761.method_2919((class_1657)InventoryUtil.mc.field_1724, class_1268.field_5808);
            InventoryUtil.windowClick(0, inventorySlot, InventoryUtil.mc.field_1724.method_31548().field_7545, class_1713.field_7791, (class_1657)InventoryUtil.mc.field_1724);
            InventoryUtil.mc.field_1724.method_31548().method_7381();
        }
    }

    public static class TotemUtil {
        public static class_2338 getBlock(float distance, class_2248 block) {
            return (class_2338)TotemUtil.getSphere(TotemUtil.getPlayerPosLocal(), distance, 6, false, true, 0).stream().filter(position -> IMinecraft.mc.field_1687.method_8320(position).method_26204() == block).min(Comparator.comparing(blockPos -> TotemUtil.getDistanceOfEntityToBlock((class_1297)IMinecraft.mc.field_1724, blockPos))).orElse(null);
        }

        public static class_2338 getBlock(float distance) {
            return (class_2338)TotemUtil.getSphere(TotemUtil.getPlayerPosLocal(), distance, 6, false, true, 0).stream().filter(position -> IMinecraft.mc.field_1687.method_8320(position).method_26204() != class_2246.field_10124).min(Comparator.comparing(blockPos -> TotemUtil.getDistanceOfEntityToBlock((class_1297)IMinecraft.mc.field_1724, blockPos))).orElse(null);
        }

        public static List<class_2338> getSphere(class_2338 blockPos, float n, int n2, boolean b, boolean b2, int n3) {
            ArrayList list = new ArrayList();
            int x = blockPos.method_10263();
            int y = blockPos.method_10264();
            int z = blockPos.method_10260();
            int n4 = x - (int)n;
            while ((float)n4 <= (float)x + n) {
                int n5 = z - (int)n;
                while ((float)n5 <= (float)z + n) {
                    int n6 = b2 ? y - (int)n : y;
                    do {
                        float f = b2 ? (float)y + n : (float)(y + n2);
                        if (!((float)n6 < f)) break;
                        double n7 = (x - n4) * (x - n4) + (z - n5) * (z - n5) + (b2 ? (y - n6) * (y - n6) : 0);
                        if (n7 < (double)(n * n) && (!b || n7 >= (double)((n - 1.0f) * (n - 1.0f)))) {
                            list.add((Object)new class_2338(n4, n6 + n3, n5));
                        }
                        ++n6;
                    } while (true);
                    ++n5;
                }
                ++n4;
            }
            return list;
        }

        public static class_2338 getPlayerPosLocal() {
            if (IMinecraft.mc.field_1724 == null) {
                return (class_2338)class_2338.field_11176;
            }
            return new class_2338((int)Math.floor((double)IMinecraft.mc.field_1724.method_23317()), (int)Math.floor((double)IMinecraft.mc.field_1724.method_23318()), (int)Math.floor((double)IMinecraft.mc.field_1724.method_23321()));
        }

        public static double getDistanceOfEntityToBlock(class_1297 entity, class_2338 blockPos) {
            return TotemUtil.getDistance(entity.method_23317(), entity.method_23318(), entity.method_23321(), blockPos.method_10263(), blockPos.method_10264(), blockPos.method_10260());
        }

        public static double getDistance(double n, double n2, double n3, double n4, double n5, double n6) {
            double n7 = n - n4;
            double n8 = n2 - n5;
            double n9 = n3 - n6;
            return class_3532.method_15355((float)((float)(n7 * n7 + n8 * n8 + n9 * n9)));
        }
    }

}

