/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.String
 *  net.minecraft.class_1747
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_310
 *  net.minecraft.class_746
 */
package ru.levin.modules.player;

import net.minecraft.class_1747;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_310;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventUpdate;
import ru.levin.mixin.iface.MinecraftClientAccessor;
import ru.levin.mixin.iface.MixinLivingEntityAccessor;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.Setting;

@FunctionAnnotation(name="NoDelay", desc="\u0423\u0431\u0438\u0440\u0430\u0435\u0442 \u0437\u0430\u0434\u0435\u0440\u0436\u043a\u0443 \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u0430\u043c", type=Type.Player)
public class NoDelay
extends Function {
    private final BooleanSetting jump = new BooleanSetting("\u041f\u0440\u044b\u0436\u043e\u043a", true);
    private final BooleanSetting xp = new BooleanSetting("\u041f\u0443\u0437\u044b\u0440\u0451\u043a \u043e\u043f\u044b\u0442\u0430", true);
    private final BooleanSetting crystal = new BooleanSetting("\u041a\u0440\u0438\u0441\u0442\u0430\u043b\u043b\u044b", true);
    private final BooleanSetting place = new BooleanSetting("\u041f\u041a\u041c", false);

    public NoDelay() {
        this.addSettings(this.jump, this.xp, this.crystal, this.place);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventUpdate) {
            if (this.jump.get()) {
                ((MixinLivingEntityAccessor)NoDelay.mc.field_1724).setLastJumpCooldown(0);
            }
            if (this.check(NoDelay.mc.field_1724.method_6047().method_7909())) {
                ((MinecraftClientAccessor)mc).setUseCooldown(0);
            }
        }
    }

    private boolean check(class_1792 item) {
        return item instanceof class_1747 && this.place.get() || item == class_1802.field_8301 && this.crystal.get() || item == class_1802.field_8287 && this.xp.get();
    }
}

