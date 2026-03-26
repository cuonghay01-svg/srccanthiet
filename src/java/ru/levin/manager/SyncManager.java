/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.ImmutableList
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.System
 *  java.lang.invoke.CallSite
 *  java.lang.runtime.SwitchBootstraps
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.List
 *  java.util.Objects
 *  net.minecraft.class_1297
 *  net.minecraft.class_1799
 *  net.minecraft.class_2596
 *  net.minecraft.class_2761
 *  net.minecraft.class_310
 *  net.minecraft.class_3532
 *  net.minecraft.class_638
 *  net.minecraft.class_742
 *  net.minecraft.class_746
 */
package ru.levin.manager;

import com.google.common.collect.ImmutableList;
import java.lang.invoke.CallSite;
import java.lang.runtime.SwitchBootstraps;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import net.minecraft.class_1297;
import net.minecraft.class_1799;
import net.minecraft.class_2596;
import net.minecraft.class_2761;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_638;
import net.minecraft.class_742;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventPacket;
import ru.levin.events.impl.EventUpdate;
import ru.levin.events.impl.move.EventMotion;
import ru.levin.events.impl.render.EventPlayerRender;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.Manager;
import ru.levin.mixin.iface.ClientPlayerEntityAccessor;
import ru.levin.modules.combat.rotation.RotationController;

public class SyncManager
implements IMinecraft {
    private volatile List<class_1297> cachedEntities = Collections.emptyList();
    private volatile List<class_742> cachedPlayers = Collections.emptyList();
    private volatile List<class_1799> cachedItems = Collections.emptyList();
    private float visualBodyYaw;
    private float visualHeadYaw;
    private float visualHeadPitch;
    private float visualPrevBodyYaw;
    private float visualPrevHeadYaw;
    private float visualPrevHeadPitch;
    public float tps = 20.0f;
    private long lastTime = System.nanoTime();
    private final float NANOS_IN_SECOND = 1.0E9f;

    public List<class_1297> getEntities() {
        return this.cachedEntities;
    }

    public List<class_1799> getItems() {
        return this.cachedItems;
    }

    public List<class_742> getPlayers() {
        return this.cachedPlayers;
    }

    public float getBodyYaw() {
        float deltaBodyYaw;
        class_746 player = SyncManager.mc.field_1724;
        if (player == null) {
            return this.visualBodyYaw;
        }
        double dx = player.method_23317() - player.field_6014;
        double dz = player.method_23321() - player.field_5969;
        float offset = this.visualBodyYaw;
        if (dx * dx + dz * dz > 0.0024999999441206455) {
            offset = (float)(class_3532.method_15349((double)dz, (double)dx) * 57.29577951308232 - 90.0);
        }
        ClientPlayerEntityAccessor accessor = (ClientPlayerEntityAccessor)player;
        float lastYaw = accessor.getLastYaw();
        if (player.field_6251 > 0.0f) {
            offset = lastYaw;
        }
        return ((deltaBodyYaw = class_3532.method_15363((float)class_3532.method_15393((float)(lastYaw - (this.visualBodyYaw + class_3532.method_15393((float)(offset - this.visualBodyYaw)) * 0.3f))), (float)-45.0f, (float)75.0f)) > 50.0f ? deltaBodyYaw * 0.2f : 0.0f) + lastYaw - deltaBodyYaw;
    }

    public void onEvent(Event event) {
        if (SyncManager.mc.field_1687 == null || SyncManager.mc.field_1724 == null) {
            return;
        }
        Event event2 = event;
        Objects.requireNonNull((Object)event2);
        Event event3 = event2;
        int n = 0;
        switch (SwitchBootstraps.typeSwitch(new Object[]{EventUpdate.class, EventMotion.class, EventPlayerRender.class, EventPacket.class}, (Object)event3, (int)n)) {
            case 0: {
                EventUpdate ignored = (EventUpdate)event3;
                Manager.ROTATION.onUpdate();
                this.cachedEntities = ImmutableList.copyOf((Iterable)SyncManager.mc.field_1687.method_18112());
                this.cachedPlayers = ImmutableList.copyOf((Collection)SyncManager.mc.field_1687.method_18456());
                this.cachedItems = ImmutableList.copyOf((Iterable)SyncManager.mc.field_1724.method_56674());
                break;
            }
            case 1: {
                EventMotion em = (EventMotion)event3;
                Manager.ROTATION.onUpdate();
                RotationController rc = Manager.ROTATION;
                rc.updateIfFree(em.getYaw(), em.getPitch());
                if (rc.isControlling()) {
                    em.setYaw(rc.getYaw());
                    em.setPitch(rc.getPitch());
                }
                this.visualPrevHeadYaw = this.visualHeadYaw;
                this.visualPrevHeadPitch = this.visualHeadPitch;
                this.visualHeadYaw = em.getYaw();
                this.visualHeadPitch = em.getPitch();
                this.visualPrevBodyYaw = this.visualBodyYaw;
                this.visualBodyYaw = this.getBodyYaw();
                break;
            }
            case 2: {
                EventPlayerRender epr = (EventPlayerRender)event3;
                epr.setPrevYaw(this.visualPrevHeadYaw);
                epr.setPrevPitch(this.visualPrevHeadPitch);
                epr.setPrevBodyYaw(this.visualPrevBodyYaw);
                epr.setYaw(this.visualHeadYaw);
                epr.setPitch(this.visualHeadPitch);
                epr.setBodyYaw(this.visualBodyYaw);
                break;
            }
            case 3: {
                EventPacket ep = (EventPacket)event3;
                if (!(ep.getPacket() instanceof class_2761)) break;
                long now = System.nanoTime();
                long delay = now - this.lastTime;
                this.lastTime = now;
                if (delay <= 0L) {
                    return;
                }
                float currentTPS = 20.0f * (1.0E9f / (float)delay);
                currentTPS = class_3532.method_15363((float)currentTPS, (float)0.0f, (float)20.0f);
                this.tps += (currentTPS - this.tps) * 0.05f;
                break;
            }
        }
    }
}

