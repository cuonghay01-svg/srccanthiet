/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 *  java.util.Map
 *  java.util.Set
 *  java.util.UUID
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.concurrent.ConcurrentHashMap$KeySetView
 *  java.util.function.Consumer
 *  java.util.function.Predicate
 *  net.minecraft.class_1657
 *  net.minecraft.class_310
 *  net.minecraft.class_742
 *  net.minecraft.class_746
 *  ru.levin.modules.FunctionAnnotation
 *  ru.levin.modules.Type
 */
package ru.levin.modules.misc;

import com.mojang.authlib.GameProfile;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import java.util.function.Predicate;
import net.minecraft.class_1657;
import net.minecraft.class_310;
import net.minecraft.class_742;
import net.minecraft.class_746;
import ru.levin.events.Event;
import ru.levin.events.impl.EventUpdate;
import ru.levin.manager.ClientManager;
import ru.levin.manager.Manager;
import ru.levin.manager.SyncManager;
import ru.levin.manager.apiManager.ClientAPI;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.Type;
import ru.levin.modules.setting.Setting;

@FunctionAnnotation(name="Globals", type=Type.Misc)
public class Globals
extends Function {
    private ClientAPI clientAPI;
    private final int port = 13599;
    private String playerName;
    public final Map<UUID, Boolean> isClientUserCache = new ConcurrentHashMap();

    public Globals() {
        this.addSettings(new Setting[0]);
    }

    @Override
    public void onEnable() {
        super.onEnable();
        this.clientAPI = new ClientAPI("1.4.3", 13599);
        this.isClientUserCache.clear();
        if (Globals.mc.field_1724 != null) {
            this.playerName = Globals.mc.field_1724.method_7334().getName();
            this.clientAPI.addPlayer(this.playerName);
            ClientManager.message("[Globals] ClientAPI \u0432\u043a\u043b\u044e\u0447\u0451\u043d");
        }
    }

    @Override
    public void onDisable() {
        super.onDisable();
        this.clear();
        ClientManager.message("[Globals] ClientAPI \u0432\u044b\u043a\u043b\u044e\u0447\u0435\u043d");
    }

    @Override
    public void onEvent(Event event) {
        if (!(event instanceof EventUpdate)) {
            return;
        }
        if (Globals.mc.field_1724 == null || this.clientAPI == null) {
            return;
        }
        if (Globals.mc.field_1724.field_6012 % 30 == 0) {
            ConcurrentHashMap.KeySetView active = ConcurrentHashMap.newKeySet();
            for (class_1657 player : Manager.SYNC_MANAGER.getPlayers()) {
                if (player == null) continue;
                UUID uuid = player.method_5667();
                active.add((Object)uuid);
                String name = player.method_7334().getName();
                this.clientAPI.isClientUserAsync(name, (Consumer<Boolean>)((Consumer)result -> {
                    if (result.booleanValue()) {
                        this.isClientUserCache.put((Object)uuid, (Object)true);
                    } else {
                        this.isClientUserCache.remove((Object)uuid);
                    }
                }));
            }
            this.isClientUserCache.keySet().removeIf(arg_0 -> Globals.lambda$onEvent$1((Set)active, arg_0));
        }
    }

    public void clear() {
        this.removePlayer();
        if (this.clientAPI != null) {
            this.clientAPI.shutdown();
        }
        this.clientAPI = null;
        this.isClientUserCache.clear();
    }

    private void removePlayer() {
        if (this.clientAPI != null && this.playerName != null) {
            this.clientAPI.removePlayer(this.playerName);
            this.playerName = null;
        }
    }

    private static /* synthetic */ boolean lambda$onEvent$1(Set active, UUID uuid) {
        return !active.contains((Object)uuid);
    }
}

