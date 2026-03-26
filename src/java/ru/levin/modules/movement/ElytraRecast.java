/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Number
 *  java.lang.String
 *  java.util.function.Supplier
 *  net.minecraft.class_1294
 *  net.minecraft.class_1297
 *  net.minecraft.class_1304
 *  net.minecraft.class_1656
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_304
 *  net.minecraft.class_310
 *  net.minecraft.class_315
 *  net.minecraft.class_638
 *  net.minecraft.class_6880
 *  net.minecraft.class_746
 */
package ru.levin.modules.movement;

import java.util.function.Supplier;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1304;
import net.minecraft.class_1656;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventUpdate;
import ru.levin.events.impl.move.EventMotion;
import ru.levin.mixin.iface.MixinLivingEntityAccessor;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;
import ru.levin.util.player.InventoryUtil;

@FunctionAnnotation(name="ElytraRecast", desc="\u0410\u0432\u0442\u043e\u043c\u0430\u0442\u0438\u0447\u0435\u0441\u043a\u0438\u0439 \u0440\u0435\u0440\u0435\u043a \u043a\u0438\u0434\u0430\u043d\u0438\u0435 \u044d\u043b\u0438\u0442\u0440\u044b", type=Type.Move)
public class ElytraRecast
extends Function {
    public BooleanSetting changePitch = new BooleanSetting("ChangePitch", true);
    public SliderSetting pitchValue = new SliderSetting("PitchValue", 55.0, -90.0, 90.0, 1.0, (Supplier<Boolean>)((Supplier)() -> this.changePitch.get()));
    public BooleanSetting autoJump = new BooleanSetting("AutoJump", true);

    public ElytraRecast() {
        this.addSettings(this.changePitch, this.pitchValue, this.autoJump);
    }

    @Override
    public void onEvent(Event event) {
        if (ElytraRecast.mc.field_1724 == null || ElytraRecast.mc.field_1687 == null) {
            return;
        }
        if (event instanceof EventMotion) {
            EventMotion em = (EventMotion)event;
            if (this.changePitch.get() && !ElytraRecast.mc.field_1724.method_6128() && this.checkElytra()) {
                em.setPitch(this.pitchValue.get().floatValue());
            }
        }
        if (event instanceof EventUpdate) {
            this.onUpdate();
        }
    }

    @Override
    protected void onDisable() {
        if (!ElytraRecast.mc.field_1690.field_1894.method_1434()) {
            ElytraRecast.mc.field_1690.field_1894.method_23481(false);
        }
        if (!ElytraRecast.mc.field_1690.field_1903.method_1434()) {
            ElytraRecast.mc.field_1690.field_1903.method_23481(false);
        }
    }

    private void onUpdate() {
        if (!ElytraRecast.mc.field_1724.method_6128() && this.checkElytra() && this.autoJump.get() && ElytraRecast.mc.field_1724.method_24828()) {
            ElytraRecast.mc.field_1724.method_6043();
        }
        if (!ElytraRecast.mc.field_1724.method_6128() && ElytraRecast.mc.field_1724.field_6017 > 0.0f && this.checkElytra()) {
            this.castElytra();
        }
        ((MixinLivingEntityAccessor)ElytraRecast.mc.field_1724).setLastJumpCooldown(0);
    }

    public boolean castElytra() {
        if (this.checkElytra() && this.check()) {
            InventoryUtil.startFly();
            return true;
        }
        return false;
    }

    private boolean checkElytra() {
        class_1799 chestStack = ElytraRecast.mc.field_1724.method_6118(class_1304.field_6174);
        return chestStack.method_7909() == class_1802.field_8833 && ElytraRecast.isUsable(chestStack) && !ElytraRecast.mc.field_1724.method_31549().field_7479 && ElytraRecast.mc.field_1724.method_5854() == null && !ElytraRecast.mc.field_1724.method_6101();
    }

    public static boolean isUsable(class_1799 stack) {
        if (stack == null) {
            return false;
        }
        if (stack.method_7960()) {
            return false;
        }
        if (stack.method_7909() != class_1802.field_8833) {
            return false;
        }
        int maxDamage = stack.method_7936();
        int damage = stack.method_7919();
        return damage < maxDamage - 1;
    }

    private boolean check() {
        return !ElytraRecast.mc.field_1724.method_7337() && !ElytraRecast.mc.field_1724.method_7325() && !ElytraRecast.mc.field_1724.method_6059(class_1294.field_5902);
    }
}

