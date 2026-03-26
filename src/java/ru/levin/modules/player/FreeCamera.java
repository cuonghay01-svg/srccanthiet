/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Number
 *  java.lang.String
 *  net.minecraft.class_1309
 *  net.minecraft.class_243
 *  net.minecraft.class_2596
 *  net.minecraft.class_2828
 *  net.minecraft.class_304
 *  net.minecraft.class_310
 *  net.minecraft.class_315
 *  net.minecraft.class_4050
 *  net.minecraft.class_638
 *  net.minecraft.class_744
 *  net.minecraft.class_746
 *  net.minecraft.class_9779
 */
package ru.levin.modules.player;

import net.minecraft.class_1309;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2828;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_4050;
import net.minecraft.class_638;
import net.minecraft.class_744;
import net.minecraft.class_746;
import net.minecraft.class_9779;
import ru.levin.events.Event;
import ru.levin.events.impl.EventPacket;
import ru.levin.events.impl.input.EventKeyBoard;
import ru.levin.events.impl.move.EventMotion;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;
import ru.levin.util.math.MathUtil;
import ru.levin.util.move.MoveUtil;

@FunctionAnnotation(name="FreeCamera", desc="\u0421\u0432\u043e\u0431\u043e\u0434\u043d\u0430\u044f \u043a\u0430\u043c\u0435\u0440\u0430", type=Type.Player)
public class FreeCamera
extends Function {
    private final SliderSetting speed = new SliderSetting("X - \u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c", 1.0, 0.10000000149011612, 3.0, 0.10000000149011612);
    private final SliderSetting yspeed = new SliderSetting("Y - \u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c", 0.41999998688697815, 0.10000000149011612, 3.0, 0.10000000149011612);
    private float fakeYaw;
    private float fakePitch;
    private float prevFakeYaw;
    private float prevFakePitch;
    private double fakeX;
    private double fakeY;
    private double fakeZ;
    private double prevFakeX;
    private double prevFakeY;
    private double prevFakeZ;
    public class_1309 trackEntity;
    private class_243 freezePosition = class_243.field_1353;

    public FreeCamera() {
        this.addSettings(this.speed, this.yspeed);
    }

    @Override
    public void onEvent(Event event) {
        EventPacket eventPacket;
        if (FreeCamera.mc.field_1724 == null || FreeCamera.mc.field_1687 == null) {
            this.toggle();
        }
        if (event instanceof EventPacket && (eventPacket = (EventPacket)event).getPacket() instanceof class_2828) {
            eventPacket.setCancel(true);
        }
        if (event instanceof EventKeyBoard) {
            if (FreeCamera.mc.field_1724 == null) {
                return;
            }
            if (this.trackEntity == null) {
                double[] motion = MoveUtil.forward(this.speed.get().floatValue());
                this.prevFakeX = this.fakeX;
                this.prevFakeY = this.fakeY;
                this.prevFakeZ = this.fakeZ;
                this.fakeX += motion[0];
                this.fakeZ += motion[1];
                if (FreeCamera.mc.field_1690.field_1903.method_1434()) {
                    this.fakeY += (double)this.yspeed.get().floatValue();
                }
                if (FreeCamera.mc.field_1690.field_1832.method_1434()) {
                    this.fakeY -= (double)this.yspeed.get().floatValue();
                }
            }
            FreeCamera.mc.field_1724.field_3913.field_3905 = 0.0f;
            FreeCamera.mc.field_1724.field_3913.field_3907 = 0.0f;
        }
        if (event instanceof EventMotion) {
            EventMotion eventMotion = (EventMotion)event;
            if (FreeCamera.mc.field_1724 != null && this.freezePosition != class_243.field_1353) {
                eventMotion.setCancel(true);
                FreeCamera.mc.field_1724.method_33574(this.freezePosition);
                FreeCamera.mc.field_1724.method_18799(class_243.field_1353);
            }
            this.prevFakeYaw = this.fakeYaw;
            this.prevFakePitch = this.fakePitch;
            if (this.trackEntity != null) {
                this.fakeYaw = this.trackEntity.method_36454();
                this.fakePitch = this.trackEntity.method_36455();
                this.prevFakeX = this.fakeX;
                this.prevFakeY = this.fakeY;
                this.prevFakeZ = this.fakeZ;
                this.fakeX = this.trackEntity.method_23317();
                this.fakeY = this.trackEntity.method_23318() + (double)this.trackEntity.method_18381(this.trackEntity.method_18376());
                this.fakeZ = this.trackEntity.method_23321();
            } else {
                this.fakeYaw = FreeCamera.mc.field_1724.method_36454();
                this.fakePitch = FreeCamera.mc.field_1724.method_36455();
            }
        }
        if (event instanceof EventMotion) {
            EventMotion eventMove = (EventMotion)event;
            eventMove.setX(0.0);
            eventMove.setY(0.0);
            eventMove.setZ(0.0);
            eventMove.setCancel(true);
        }
    }

    @Override
    public void onEnable() {
        if (FreeCamera.mc.field_1724 != null) {
            this.freezePosition = FreeCamera.mc.field_1724.method_19538();
        }
        FreeCamera.mc.field_1730 = false;
        this.trackEntity = null;
        this.fakePitch = FreeCamera.mc.field_1724.method_36455();
        this.fakeYaw = FreeCamera.mc.field_1724.method_36454();
        this.prevFakePitch = this.fakePitch;
        this.prevFakeYaw = this.fakeYaw;
        this.fakeX = FreeCamera.mc.field_1724.method_23317();
        this.fakeY = FreeCamera.mc.field_1724.method_23318() + (double)FreeCamera.mc.field_1724.method_18381(FreeCamera.mc.field_1724.method_18376());
        this.fakeZ = FreeCamera.mc.field_1724.method_23321();
        this.prevFakeX = FreeCamera.mc.field_1724.method_23317();
        this.prevFakeY = FreeCamera.mc.field_1724.method_23318();
        this.prevFakeZ = FreeCamera.mc.field_1724.method_23321();
    }

    @Override
    public void onDisable() {
        FreeCamera.mc.field_1730 = true;
    }

    public float getFakeYaw() {
        return (float)FreeCamera.interpolate(this.prevFakeYaw, this.fakeYaw, mc.method_61966().method_60637(true));
    }

    public float getFakePitch() {
        return (float)FreeCamera.interpolate(this.prevFakePitch, this.fakePitch, mc.method_61966().method_60637(true));
    }

    public double getFakeX() {
        return MathUtil.interpolate(this.prevFakeX, this.fakeX, mc.method_61966().method_60637(true));
    }

    public double getFakeY() {
        return MathUtil.interpolate(this.prevFakeY, this.fakeY, mc.method_61966().method_60637(true));
    }

    public double getFakeZ() {
        return MathUtil.interpolate(this.prevFakeZ, this.fakeZ, mc.method_61966().method_60637(true));
    }

    public static double interpolate(double oldValue, double newValue, double interpolationValue) {
        return oldValue + (newValue - oldValue) * interpolationValue;
    }
}

