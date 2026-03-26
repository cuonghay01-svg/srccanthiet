/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Math
 *  java.lang.Object
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.Random
 *  net.minecraft.class_1268
 *  net.minecraft.class_1269
 *  net.minecraft.class_1297
 *  net.minecraft.class_1661
 *  net.minecraft.class_1747
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1922
 *  net.minecraft.class_2246
 *  net.minecraft.class_2248
 *  net.minecraft.class_2338
 *  net.minecraft.class_2350
 *  net.minecraft.class_238
 *  net.minecraft.class_2382
 *  net.minecraft.class_243
 *  net.minecraft.class_2680
 *  net.minecraft.class_310
 *  net.minecraft.class_3965
 *  net.minecraft.class_4050
 *  net.minecraft.class_636
 *  net.minecraft.class_638
 *  net.minecraft.class_746
 *  org.joml.Vector2f
 */
package ru.levin.modules.combat;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1661;
import net.minecraft.class_1747;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1922;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2350;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3965;
import net.minecraft.class_4050;
import net.minecraft.class_636;
import net.minecraft.class_638;
import net.minecraft.class_746;
import org.joml.Vector2f;
import ru.levin.events.Event;
import ru.levin.events.impl.EventUpdate;
import ru.levin.events.impl.move.EventMotion;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;

@FunctionAnnotation(name="SelfTrap", keywords={"Trap"}, type=Type.Combat, desc="\u0417\u0430\u0441\u0442\u0440\u0430\u0438\u0432\u0430\u0435\u0442 \u043d\u043e\u0433\u0438 \u043b\u044e\u0431\u044b\u043c\u0438 \u0431\u043b\u043e\u043a\u0430\u043c\u0438")
public class SelfTrap
extends Function {
    public final Vector2f rotate = new Vector2f(0.0f, 0.0f);
    private final class_2338[] baseOffsets = new class_2338[]{class_2338.field_10980.method_10095(), class_2338.field_10980.method_10072(), class_2338.field_10980.method_10078(), class_2338.field_10980.method_10067()};
    private List<class_2338> targets = new ArrayList();
    private int index = 0;
    private int originalSlot = -1;
    public boolean active = false;
    private int tickDelay = 0;
    private final Random rnd = new Random();

    @Override
    public void onEnable() {
        if (SelfTrap.mc.field_1724 == null || SelfTrap.mc.field_1687 == null) {
            this.toggle();
            return;
        }
        this.targets.clear();
        class_2338 base = SelfTrap.mc.field_1724.method_24515();
        for (class_2338 off : this.baseOffsets) {
            this.targets.add((Object)base.method_10081((class_2382)off));
        }
        this.originalSlot = SelfTrap.mc.field_1724.method_31548().field_7545;
        this.index = 0;
        this.active = true;
        this.tickDelay = 0;
    }

    @Override
    public void onDisable() {
        if (SelfTrap.mc.field_1724 != null && this.originalSlot != -1) {
            SelfTrap.mc.field_1724.method_31548().field_7545 = this.originalSlot;
        }
        this.targets.clear();
        this.index = 0;
        this.active = false;
        this.tickDelay = 0;
    }

    @Override
    public void onEvent(Event event) {
        if (!this.active) {
            return;
        }
        if (!(event instanceof EventUpdate) && !(event instanceof EventMotion)) {
            return;
        }
        if (event instanceof EventUpdate) {
            if (this.tickDelay > 0) {
                --this.tickDelay;
                return;
            }
            if (this.index >= this.targets.size()) {
                this.finish();
                return;
            }
            class_2338 target = (class_2338)this.targets.get(this.index);
            if (!SelfTrap.mc.field_1687.method_8320(target).method_26215() || this.isEntityBlocking(target)) {
                ++this.index;
                return;
            }
            class_2350 placeSide = this.findPlaceableSide(target);
            if (placeSide != null) {
                class_2338 neighbor = target.method_10093(placeSide);
                class_243 hitVec = class_243.method_24953((class_2382)neighbor).method_1019(class_243.method_24954((class_2382)placeSide.method_62675()).method_1021(0.5));
                int blockSlot = this.findAnyBlockInHotbar();
                if (blockSlot == -1) {
                    this.finish();
                    return;
                }
                SelfTrap.mc.field_1724.method_31548().field_7545 = blockSlot;
                class_3965 hit = new class_3965(hitVec, placeSide.method_10153(), neighbor, false);
                this.rotateTo(hit.method_17777());
                SelfTrap.mc.field_1761.method_2896(SelfTrap.mc.field_1724, class_1268.field_5808, hit);
                SelfTrap.mc.field_1724.method_6104(class_1268.field_5808);
                this.tickDelay = 1 + this.rnd.nextInt(3);
                ++this.index;
                return;
            }
            ++this.index;
        }
        if (event instanceof EventMotion) {
            EventMotion motion = (EventMotion)event;
            motion.setYaw(this.rotate.x);
            motion.setPitch(this.rotate.y);
        }
    }

    private void finish() {
        this.active = false;
        if (SelfTrap.mc.field_1724 != null && this.originalSlot != -1) {
            SelfTrap.mc.field_1724.method_31548().field_7545 = this.originalSlot;
        }
    }

    private int findAnyBlockInHotbar() {
        for (int i = 0; i < 9; ++i) {
            class_2248 block;
            class_1799 stack = SelfTrap.mc.field_1724.method_31548().method_5438(i);
            if (!(stack.method_7909() instanceof class_1747) || (block = ((class_1747)stack.method_7909()).method_7711()) == class_2246.field_10124) continue;
            return i;
        }
        return -1;
    }

    private boolean isEntityBlocking(class_2338 pos) {
        class_238 box = new class_238(pos);
        for (class_1297 e : SelfTrap.mc.field_1687.method_8335(null, box)) {
            if (e == SelfTrap.mc.field_1724) continue;
            return true;
        }
        return false;
    }

    private class_2350 findPlaceableSide(class_2338 pos) {
        for (class_2350 dir : class_2350.values()) {
            class_2338 neighbor = pos.method_10093(dir);
            if (SelfTrap.mc.field_1687.method_8320(neighbor).method_26215() || !SelfTrap.mc.field_1687.method_8320(neighbor).method_26212((class_1922)SelfTrap.mc.field_1687, neighbor)) continue;
            return dir;
        }
        return null;
    }

    private void rotateTo(class_2338 pos) {
        if (SelfTrap.mc.field_1724 == null) {
            return;
        }
        double dx = (double)pos.method_10263() + 0.5 - SelfTrap.mc.field_1724.method_23317();
        double dy = (double)pos.method_10264() + 0.5 - (SelfTrap.mc.field_1724.method_23318() + (double)SelfTrap.mc.field_1724.method_18381(SelfTrap.mc.field_1724.method_18376()));
        double dz = (double)pos.method_10260() + 0.5 - SelfTrap.mc.field_1724.method_23321();
        double distXZ = Math.sqrt((double)(dx * dx + dz * dz));
        float yaw = (float)Math.toDegrees((double)Math.atan2((double)dz, (double)dx)) - 90.0f;
        float pitch = (float)(-Math.toDegrees((double)Math.atan2((double)dy, (double)distXZ)));
        this.rotate.x = yaw;
        this.rotate.y = pitch;
    }
}

