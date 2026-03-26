/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Optional
 *  net.minecraft.class_1268
 *  net.minecraft.class_1291
 *  net.minecraft.class_1293
 *  net.minecraft.class_1294
 *  net.minecraft.class_1661
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_1844
 *  net.minecraft.class_2246
 *  net.minecraft.class_2248
 *  net.minecraft.class_2338
 *  net.minecraft.class_2596
 *  net.minecraft.class_2680
 *  net.minecraft.class_2868
 *  net.minecraft.class_2886
 *  net.minecraft.class_310
 *  net.minecraft.class_634
 *  net.minecraft.class_638
 *  net.minecraft.class_6880
 *  net.minecraft.class_7202
 *  net.minecraft.class_7204
 *  net.minecraft.class_746
 *  net.minecraft.class_9323
 *  net.minecraft.class_9331
 *  net.minecraft.class_9334
 */
package ru.levin.modules.combat;

import java.util.Arrays;
import java.util.Collection;
import java.util.Optional;
import net.minecraft.class_1268;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_1661;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1844;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2596;
import net.minecraft.class_2680;
import net.minecraft.class_2868;
import net.minecraft.class_2886;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_6880;
import net.minecraft.class_7202;
import net.minecraft.class_7204;
import net.minecraft.class_746;
import net.minecraft.class_9323;
import net.minecraft.class_9331;
import net.minecraft.class_9334;
import ru.levin.events.Event;
import ru.levin.events.impl.EventUpdate;
import ru.levin.events.impl.move.EventMotion;
import ru.levin.mixin.iface.ClientWorldAccessor;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.MultiSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.util.player.TimerUtil;

@FunctionAnnotation(name="AutoPotion", keywords={"AutoBuff"}, type=Type.Combat, desc="\u0410\u0432\u0442\u043e\u043c\u0430\u0442\u0438\u0447\u0435\u0441\u043a\u0438 \u043a\u0438\u0434\u0430\u0435\u0442 \u0431\u0430\u0444\u044b \u043f\u043e\u0434 \u0441\u0435\u0431\u044f")
public class AutoPotion
extends Function {
    private final BooleanSetting autoOff = new BooleanSetting("\u0410\u0432\u0442\u043e \u043e\u0442\u043a\u043b\u044e\u0447\u0435\u043d\u0438\u0435", false);
    public MultiSetting potions = new MultiSetting("\u0411\u0440\u043e\u0441\u0430\u0442\u044c", (Collection<String>)Arrays.asList((Object[])new String[]{"\u0421\u0438\u043b\u0443", "\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c", "\u041e\u0433\u043d\u0435\u0441\u0442\u043e\u0439\u043a\u043e\u0441\u0442\u044c"}), new String[]{"\u0421\u0438\u043b\u0443", "\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c", "\u041e\u0433\u043d\u0435\u0441\u0442\u043e\u0439\u043a\u043e\u0441\u0442\u044c"});
    public final TimerUtil timer = new TimerUtil();
    private boolean spoofed = false;
    public boolean isActivePotion;
    private float rotprev;
    private int selectedSlot = -1;
    private final float pose = 90.0f;

    public AutoPotion() {
        this.addSettings(this.potions, this.autoOff);
    }

    private boolean isEatingFood() {
        return AutoPotion.mc.field_1724.method_6115() && !AutoPotion.mc.field_1724.method_6030().method_31574(class_1802.field_8255) && !AutoPotion.mc.field_1724.method_6030().method_31574(class_1802.field_8102) && !AutoPotion.mc.field_1724.method_6030().method_31574(class_1802.field_8547);
    }

    private int findPotionSlot(PotionType type) {
        for (int i = 0; i < 9; ++i) {
            Optional potionComponent;
            class_1799 stack = AutoPotion.mc.field_1724.method_31548().method_5438(i);
            if (stack.method_7909() != class_1802.field_8436 || !(potionComponent = Optional.ofNullable((Object)((class_1844)stack.method_57353().method_57829(class_9334.field_49651)))).isPresent()) continue;
            Iterable effects = ((class_1844)potionComponent.get()).method_57397();
            for (class_1293 effect : effects) {
                if (effect.method_5579() != type.effect) continue;
                return i;
            }
        }
        return -1;
    }

    private boolean hasEffect(class_6880<class_1291> effect) {
        return AutoPotion.mc.field_1724.method_6059(effect);
    }

    private boolean canBuff(PotionType type) {
        if (this.hasEffect(type.effect)) {
            return false;
        }
        return type.isEnabled(this) && this.findPotionSlot(type) != -1;
    }

    private boolean canBuff() {
        return !this.isEatingFood() && (this.canBuff(PotionType.STRENGTH) || this.canBuff(PotionType.SPEED) || this.canBuff(PotionType.FIRE_RESISTANCE)) && AutoPotion.mc.field_1724.method_24828() && this.timer.hasTimeElapsed(500L);
    }

    private boolean shouldUsePotion() {
        return true;
    }

    private boolean isActive() {
        return this.isActivePotion || this.canBuff(PotionType.STRENGTH) || this.canBuff(PotionType.SPEED) || this.canBuff(PotionType.FIRE_RESISTANCE);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventMotion) {
            EventMotion eventAfterRotate = (EventMotion)event;
            if (this.shouldThrow()) {
                this.rotprev = AutoPotion.mc.field_1724.method_36455();
                eventAfterRotate.setPitch(90.0f);
                this.spoofed = true;
                this.isActivePotion = true;
            }
        }
        if (event instanceof EventUpdate) {
            if (this.isActivePotion && !this.shouldThrow()) {
                this.isActivePotion = false;
                if (this.autoOff.get()) {
                    this.toggle();
                }
            }
            if (this.shouldThrow() && this.spoofed) {
                this.throwPotion(PotionType.STRENGTH);
                this.throwPotion(PotionType.SPEED);
                this.throwPotion(PotionType.FIRE_RESISTANCE);
                AutoPotion.mc.field_1724.field_3944.method_52787((class_2596)new class_2868(AutoPotion.mc.field_1724.method_31548().field_7545));
                AutoPotion.mc.field_1724.method_36457(this.rotprev);
                this.timer.reset();
                this.spoofed = false;
                this.isActivePotion = false;
                if (this.autoOff.get()) {
                    this.toggle();
                }
            }
        }
    }

    private boolean shouldThrow() {
        return this.isActive() && this.canBuff() && AutoPotion.mc.field_1687.method_8320(AutoPotion.mc.field_1724.method_24515().method_10074()).method_26204() != class_2246.field_10124;
    }

    private void throwPotion(PotionType type) {
        if (!type.isEnabled(this) || this.hasEffect(type.effect)) {
            return;
        }
        int slot = this.findPotionSlot(type);
        if (slot == -1) {
            return;
        }
        this.selectedSlot = AutoPotion.mc.field_1724.method_31548().field_7545;
        AutoPotion.mc.field_1724.field_3944.method_52787((class_2596)new class_2868(slot));
        float yaw = AutoPotion.mc.field_1724.method_36454();
        float pitch = AutoPotion.mc.field_1724.method_36455();
        this.sendSequencedPacket(id -> new class_2886(class_1268.field_5808, id, yaw, pitch));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void sendSequencedPacket(class_7204 packetCreator) {
        if (AutoPotion.mc.field_1724.field_3944 == null || AutoPotion.mc.field_1687 == null) {
            return;
        }
        class_7202 pendingUpdateManager = ((ClientWorldAccessor)AutoPotion.mc.field_1687).getPendingUpdateManager().method_41937();
        try {
            int sequence = pendingUpdateManager.method_41942();
            AutoPotion.mc.field_1724.field_3944.method_52787(packetCreator.predict(sequence));
            if (pendingUpdateManager == null) return;
        }
        catch (Throwable sequence) {
            if (pendingUpdateManager == null) throw sequence;
            try {
                pendingUpdateManager.close();
                throw sequence;
            }
            catch (Throwable throwable) {
                sequence.addSuppressed(throwable);
            }
            throw sequence;
        }
        pendingUpdateManager.close();
    }

    private static final class PotionType
    extends Enum<PotionType> {
        public static final /* enum */ PotionType STRENGTH = new PotionType(5, (class_6880<class_1291>)class_1294.field_5910, "\u0421\u0438\u043b\u0443");
        public static final /* enum */ PotionType SPEED = new PotionType(1, (class_6880<class_1291>)class_1294.field_5904, "\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c");
        public static final /* enum */ PotionType FIRE_RESISTANCE = new PotionType(12, (class_6880<class_1291>)class_1294.field_5918, "\u041e\u0433\u043d\u0435\u0441\u0442\u043e\u0439\u043a\u043e\u0441\u0442\u044c");
        final int id;
        final class_6880<class_1291> effect;
        final String settingName;
        private static final /* synthetic */ PotionType[] $VALUES;

        public static PotionType[] values() {
            return (PotionType[])$VALUES.clone();
        }

        public static PotionType valueOf(String name) {
            return (PotionType)Enum.valueOf(PotionType.class, (String)name);
        }

        private PotionType(int id, class_6880<class_1291> effect, String settingName) {
            this.id = id;
            this.effect = effect;
            this.settingName = settingName;
        }

        public boolean isEnabled(AutoPotion module) {
            return module.potions.get(this.settingName);
        }

        private static /* synthetic */ PotionType[] $values() {
            return new PotionType[]{STRENGTH, SPEED, FIRE_RESISTANCE};
        }

        static {
            $VALUES = PotionType.$values();
        }
    }

}

