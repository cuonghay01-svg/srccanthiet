/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.util.UUID
 *  net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
 *  net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents$EndTick
 *  net.fabricmc.fabric.api.event.Event
 *  net.minecraft.class_1297
 *  net.minecraft.class_1297$class_5529
 *  net.minecraft.class_1299
 *  net.minecraft.class_1308
 *  net.minecraft.class_1309
 *  net.minecraft.class_1313
 *  net.minecraft.class_1321
 *  net.minecraft.class_1493
 *  net.minecraft.class_1922
 *  net.minecraft.class_1937
 *  net.minecraft.class_2338
 *  net.minecraft.class_2338$class_2339
 *  net.minecraft.class_243
 *  net.minecraft.class_265
 *  net.minecraft.class_2680
 *  net.minecraft.class_310
 *  net.minecraft.class_638
 *  net.minecraft.class_746
 */
package ru.levin.modules.render;

import java.util.UUID;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1313;
import net.minecraft.class_1321;
import net.minecraft.class_1493;
import net.minecraft.class_1922;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_265;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.player.EventAttack;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.render.littlePet.GhostWolfEntity;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.Setting;

@FunctionAnnotation(name="LittlePet", desc="\u041f\u0451\u0441 \u0437\u0430 \u0432\u0430\u043c\u0438 (\u0441\u043a\u043e\u0440\u043e \u043f\u043e\u0434\u043a\u043b\u044e\u0447\u0443 AI)", type=Type.Render)
public class LittleSnickers
extends Function {
    private class_1309 fakeEntity = null;
    private boolean active = false;
    private class_1937 lastWorld = null;
    private final BooleanSetting bumbum = new BooleanSetting("\u0411\u0435\u0433\u0430\u0442\u044c \u0437\u0430 \u0442\u0430\u0440\u0433\u0435\u0442\u043e\u043c", false);
    private int ticksAway = 0;
    private int stuckTicks = 0;
    private class_1309 currentTarget = null;
    private final ClientTickEvents.EndTick tickListener = client -> {
        class_243 entityPos;
        class_243 playerPos;
        double distToPlayer;
        if (!this.active || LittleSnickers.mc.field_1724 == null || LittleSnickers.mc.field_1687 == null) {
            return;
        }
        if (this.fakeEntity == null) {
            this.fakeEntity = this.createEntity();
            if (this.fakeEntity != null) {
                LittleSnickers.mc.field_1687.method_53875((class_1297)this.fakeEntity);
                this.lastWorld = LittleSnickers.mc.field_1687;
            }
            return;
        }
        if (LittleSnickers.mc.field_1687 != this.lastWorld) {
            if (this.fakeEntity != null) {
                LittleSnickers.mc.field_1687.method_2945(this.fakeEntity.method_5628(), class_1297.class_5529.field_26999);
            }
            this.fakeEntity = this.createEntity();
            if (this.fakeEntity == null) {
                return;
            }
            LittleSnickers.mc.field_1687.method_53875((class_1297)this.fakeEntity);
            this.lastWorld = LittleSnickers.mc.field_1687;
        }
        if ((distToPlayer = (playerPos = LittleSnickers.mc.field_1724.method_19538()).method_1022(entityPos = this.fakeEntity.method_19538())) > 10.0 || this.stuckTicks > 40) {
            ++this.ticksAway;
            if (this.ticksAway >= 60 || this.stuckTicks > 40) {
                double targetX = playerPos.field_1352;
                double targetY = playerPos.field_1351;
                double targetZ = playerPos.field_1350;
                if (LittleSnickers.mc.field_1724.method_6128() || !LittleSnickers.mc.field_1724.method_24828()) {
                    class_2338.class_2339 posBelow = new class_2338.class_2339((int)Math.floor((double)playerPos.field_1352), (int)Math.floor((double)playerPos.field_1351), (int)Math.floor((double)playerPos.field_1350));
                    for (int yOffset = 0; yOffset < 64; ++yOffset) {
                        if (this.isSolid((class_2338)posBelow)) {
                            targetY = (double)posBelow.method_10264() + 1.0;
                            break;
                        }
                        posBelow.method_10100(0, -1, 0);
                    }
                }
                this.fakeEntity.method_5808(targetX, targetY, targetZ, this.fakeEntity.method_36454(), this.fakeEntity.method_36455());
                this.fakeEntity.method_18799(class_243.field_1353);
                this.ticksAway = 0;
                this.stuckTicks = 0;
            }
        } else {
            this.ticksAway = 0;
        }
        if (this.currentTarget != null && (this.currentTarget.method_31481() || this.currentTarget.method_29504())) {
            this.currentTarget = null;
        }
        class_243 moveTo = playerPos;
        class_746 lookTarget = LittleSnickers.mc.field_1724;
        if (this.bumbum.get() && this.currentTarget != null) {
            double distToTarget = this.currentTarget.method_19538().method_1022(entityPos);
            if (distToTarget <= 12.0) {
                moveTo = this.currentTarget.method_19538();
                lookTarget = this.currentTarget;
            } else {
                this.currentTarget = null;
                moveTo = playerPos;
                lookTarget = LittleSnickers.mc.field_1724;
            }
        }
        this.moveEntityTowardsTarget(moveTo);
        this.fakeEntity.method_6007();
        this.updateEntityRotation((class_1297)lookTarget);
    };

    public LittleSnickers() {
        this.addSettings(this.bumbum);
    }

    private class_1309 createEntity() {
        GhostWolfEntity entity = new GhostWolfEntity((class_1299<? extends class_1493>)class_1299.field_6055, (class_1937)LittleSnickers.mc.field_1687);
        if (entity == null) {
            return null;
        }
        entity.method_5808(LittleSnickers.mc.field_1724.method_23317(), LittleSnickers.mc.field_1724.method_23318(), LittleSnickers.mc.field_1724.method_23321(), LittleSnickers.mc.field_1724.method_36454(), LittleSnickers.mc.field_1724.method_36455());
        entity.method_5648(false);
        entity.method_5880(false);
        entity.method_6033(20.0f);
        if (entity instanceof class_1321) {
            GhostWolfEntity tameable = entity;
            tameable.method_6173(true, false);
            tameable.method_6174(LittleSnickers.mc.field_1724.method_5667());
        }
        return entity;
    }

    private boolean isSolid(class_2338 pos) {
        class_2680 blockState = LittleSnickers.mc.field_1687.method_8320(pos);
        return !blockState.method_26215() && !blockState.method_26220((class_1922)LittleSnickers.mc.field_1687, pos).method_1110();
    }

    private void moveEntityTowardsTarget(class_243 targetPos) {
        class_1309 class_13092;
        class_243 entityPos = this.fakeEntity.method_19538();
        double dx = targetPos.field_1352 - entityPos.field_1352;
        double dz = targetPos.field_1350 - entityPos.field_1350;
        double distanceXZ = Math.sqrt((double)(dx * dx + dz * dz));
        double dy = targetPos.field_1351 - entityPos.field_1351;
        boolean isMoving = false;
        boolean isJumping = false;
        class_2338 entityBlockPos = new class_2338((int)Math.floor((double)entityPos.field_1352), (int)Math.floor((double)(entityPos.field_1351 - 0.1)), (int)Math.floor((double)entityPos.field_1350));
        boolean onGround = this.isSolid(entityBlockPos);
        if (Math.abs((double)dy) >= 12.0 || distanceXZ > 20.0) {
            this.fakeEntity.method_5808(targetPos.field_1352, targetPos.field_1351, targetPos.field_1350, this.fakeEntity.method_36454(), this.fakeEntity.method_36455());
            this.fakeEntity.method_18799(class_243.field_1353);
            this.stuckTicks = 0;
            return;
        }
        if (distanceXZ > 1.2) {
            class_2338 check;
            double speed = 0.21;
            double normX = dx / distanceXZ;
            double normZ = dz / distanceXZ;
            class_2338 frontPos = new class_2338((int)Math.floor((double)(entityPos.field_1352 + normX * 0.6)), (int)Math.floor((double)entityPos.field_1351), (int)Math.floor((double)(entityPos.field_1350 + normZ * 0.6)));
            class_2338 aboveFrontPos = frontPos.method_10084();
            class_2338 blockBelowFront = frontPos.method_10074();
            class_2338 blockBelow = entityBlockPos.method_10074();
            boolean frontSolid = this.isSolid(frontPos);
            boolean aboveClear = !this.isSolid(aboveFrontPos);
            boolean belowSolid = this.isSolid(blockBelow);
            boolean belowFrontSolid = this.isSolid(blockBelowFront);
            if (frontSolid && aboveClear && onGround) {
                int blockHeight = frontPos.method_10264() - entityBlockPos.method_10264();
                if (blockHeight <= 1) {
                    class_243 vel = this.fakeEntity.method_18798();
                    this.fakeEntity.method_18800(vel.field_1352, 0.5, vel.field_1350);
                    isJumping = true;
                    onGround = false;
                } else {
                    ++this.stuckTicks;
                    return;
                }
            }
            if (!frontSolid && !belowFrontSolid) {
                boolean foundGround = false;
                for (int drop = 1; drop <= 3; ++drop) {
                    check = frontPos.method_10087(drop);
                    if (!this.isSolid(check)) continue;
                    class_243 vel = this.fakeEntity.method_18798();
                    this.fakeEntity.method_18800(vel.field_1352, -0.1, vel.field_1350);
                    foundGround = true;
                    break;
                }
                if (!foundGround) {
                    ++this.stuckTicks;
                    return;
                }
            }
            if (!isJumping && (belowSolid || onGround)) {
                this.fakeEntity.method_5784(class_1313.field_6308, new class_243(normX * speed, 0.0, normZ * speed));
                isMoving = true;
                this.stuckTicks = 0;
            } else if (!isJumping) {
                ++this.stuckTicks;
            }
            if (isMoving) {
                float yaw = (float)Math.toDegrees((double)Math.atan2((double)(-dx), (double)dz));
                this.fakeEntity.method_36456(yaw);
                this.fakeEntity.method_5636(yaw);
                check = this.fakeEntity;
                if (check instanceof class_1308) {
                    class_1308 mob = (class_1308)check;
                    mob.method_5847(yaw);
                }
            }
        }
        if (!onGround) {
            class_243 velocity = this.fakeEntity.method_18798();
            this.fakeEntity.method_18800(velocity.field_1352 * 0.91, Math.max((double)(velocity.field_1351 - 0.08), (double)-0.5), velocity.field_1350 * 0.91);
            this.fakeEntity.method_5784(class_1313.field_6308, this.fakeEntity.method_18798());
        }
        if (!isMoving && onGround) {
            this.fakeEntity.method_18799(class_243.field_1353);
        }
        if ((class_13092 = this.fakeEntity) instanceof class_1493) {
            class_1493 wolf = (class_1493)class_13092;
            wolf.method_5728(isMoving && !isJumping);
            wolf.method_24346(!isMoving && onGround);
        }
    }

    private void updateEntityRotation(class_1297 target) {
        if (target == null) {
            return;
        }
        class_243 entityEyes = this.fakeEntity.method_19538().method_1031(0.0, (double)this.fakeEntity.method_5751(), 0.0);
        class_243 targetEyes = target.method_19538().method_1031(0.0, (double)target.method_5751(), 0.0);
        class_243 diff = targetEyes.method_1020(entityEyes);
        double flatDist = Math.sqrt((double)(diff.field_1352 * diff.field_1352 + diff.field_1350 * diff.field_1350));
        float yaw = (float)Math.toDegrees((double)Math.atan2((double)(-diff.field_1352), (double)diff.field_1350));
        float pitch = (float)Math.toDegrees((double)(-Math.atan2((double)diff.field_1351, (double)flatDist)));
        this.fakeEntity.method_36456(yaw);
        this.fakeEntity.method_36457(pitch);
        this.fakeEntity.method_5636(yaw);
        class_1309 class_13092 = this.fakeEntity;
        if (class_13092 instanceof class_1308) {
            class_1308 mob = (class_1308)class_13092;
            mob.method_5847(yaw);
        }
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventAttack) {
            class_1297 attacked;
            class_1309 living;
            EventAttack attack = (EventAttack)event;
            if (this.bumbum.get() && (attacked = attack.getTarget()) instanceof class_1309 && (living = (class_1309)attacked) != LittleSnickers.mc.field_1724) {
                this.currentTarget = living;
            }
        }
    }

    @Override
    public void onEnable() {
        ClientTickEvents.END_CLIENT_TICK.register((Object)this.tickListener);
        this.active = true;
        this.lastWorld = LittleSnickers.mc.field_1687;
        if (LittleSnickers.mc.field_1724 != null && LittleSnickers.mc.field_1687 != null) {
            this.fakeEntity = this.createEntity();
            if (this.fakeEntity != null) {
                LittleSnickers.mc.field_1687.method_53875((class_1297)this.fakeEntity);
            }
        }
    }

    @Override
    public void onDisable() {
        if (!this.active) {
            return;
        }
        if (LittleSnickers.mc.field_1687 != null && this.fakeEntity != null) {
            LittleSnickers.mc.field_1687.method_2945(this.fakeEntity.method_5628(), class_1297.class_5529.field_26999);
            this.fakeEntity = null;
        }
        this.active = false;
        this.ticksAway = 0;
        this.stuckTicks = 0;
        this.currentTarget = null;
    }
}

