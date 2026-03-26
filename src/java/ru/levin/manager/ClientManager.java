/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.awt.Color
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.nio.charset.Charset
 *  java.nio.charset.StandardCharsets
 *  java.util.Collection
 *  java.util.Locale
 *  java.util.Map
 *  java.util.Objects
 *  java.util.Optional
 *  java.util.UUID
 *  net.minecraft.class_124
 *  net.minecraft.class_1297
 *  net.minecraft.class_1309
 *  net.minecraft.class_1657
 *  net.minecraft.class_2561
 *  net.minecraft.class_2583
 *  net.minecraft.class_266
 *  net.minecraft.class_269
 *  net.minecraft.class_310
 *  net.minecraft.class_320
 *  net.minecraft.class_320$class_321
 *  net.minecraft.class_329
 *  net.minecraft.class_337
 *  net.minecraft.class_338
 *  net.minecraft.class_345
 *  net.minecraft.class_5250
 *  net.minecraft.class_5251
 *  net.minecraft.class_634
 *  net.minecraft.class_638
 *  net.minecraft.class_640
 *  net.minecraft.class_746
 *  net.minecraft.class_9014
 *  net.minecraft.class_9015
 */
package ru.levin.manager;

import java.awt.Color;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import net.minecraft.class_124;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_2561;
import net.minecraft.class_2583;
import net.minecraft.class_266;
import net.minecraft.class_269;
import net.minecraft.class_310;
import net.minecraft.class_320;
import net.minecraft.class_329;
import net.minecraft.class_337;
import net.minecraft.class_338;
import net.minecraft.class_345;
import net.minecraft.class_5250;
import net.minecraft.class_5251;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_746;
import net.minecraft.class_9014;
import net.minecraft.class_9015;
import ru.levin.ExosWare;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.Manager;
import ru.levin.manager.SyncManager;
import ru.levin.manager.themeManager.StyleManager;
import ru.levin.mixin.iface.BossBarHudAccessor;
import ru.levin.mixin.iface.MinecraftClientAccessor;
import ru.levin.util.KeyMappings;
import ru.levin.util.color.ColorUtil;
import ru.levin.util.math.MathUtil;

public class ClientManager
implements IMinecraft {
    public static boolean legitMode = false;
    private static float fps = 0.0f;
    public static float TICK_TIMER = 1.0f;

    public static float getTPS() {
        return (float)Math.round((float)(Manager.SYNC_MANAGER.tps * 10.0f)) / 10.0f;
    }

    public static int getFps() {
        class_310 client = mc;
        int currentFps = client != null ? client.method_47599() : 0;
        fps = MathUtil.fast(fps, currentFps, 6.0f);
        return Math.round((float)fps);
    }

    public static String getBps(class_1297 entity) {
        if (mc == null || ClientManager.mc.field_1724 == null) {
            return "0.00";
        }
        double dx = entity.method_23317() - entity.field_6014;
        double dz = entity.method_23321() - entity.field_5969;
        return String.format((Locale)Locale.ROOT, (String)"%.2f", (Object[])new Object[]{Math.hypot((double)dx, (double)dz) * 20.0});
    }

    public static String getPing() {
        class_310 client = mc;
        if (client == null || client.field_1724 == null || client.method_1562() == null) {
            return "N/A";
        }
        class_640 entry = client.method_1562().method_2871(client.field_1724.method_5667());
        if (entry == null) {
            return "N/A";
        }
        return Integer.toString((int)entry.method_2959());
    }

    public static float[] getHealthFromScoreboard(class_1309 target) {
        float currentHealth = target.method_6032();
        float maxHealth = target.method_6063();
        if (target instanceof class_1657) {
            class_1657 player = (class_1657)target;
            class_269 scoreboard = player.method_7327();
            class_266 found = null;
            for (class_266 objective : scoreboard.method_1151()) {
                if (!objective.method_1114().getString().contains((CharSequence)"\u0417\u0434\u043e\u0440\u043e\u0432\u044c\u044f")) continue;
                found = objective;
                break;
            }
            if (found != null) {
                currentHealth = scoreboard.method_1180((class_9015)player, found).method_55409();
                maxHealth = 20.0f;
            }
        }
        return new float[]{currentHealth, maxHealth};
    }

    public static String getKey(int keyCode) {
        return KeyMappings.keyMappings(keyCode);
    }

    public static boolean playerIsPVP() {
        if (mc == null || ClientManager.mc.field_1705 == null) {
            return false;
        }
        class_337 bossOverlayGui = ClientManager.mc.field_1705.method_1740();
        Map<UUID, class_345> bossBars = ((BossBarHudAccessor)bossOverlayGui).getBossBars();
        for (class_345 bossInfo : bossBars.values()) {
            String nameStrLower = bossInfo.method_5414().getString().toLowerCase(Locale.ROOT);
            if (!nameStrLower.contains((CharSequence)"pvp") && !nameStrLower.contains((CharSequence)"\u043f\u0432\u043f")) continue;
            return true;
        }
        return false;
    }

    public static void loginAccount(String name) {
        UUID uuid = UUID.nameUUIDFromBytes((byte[])("OfflinePlayer:" + name).getBytes(StandardCharsets.UTF_8));
        class_320 session = new class_320(name, uuid, "invalid_token", Optional.empty(), Optional.empty(), class_320.class_321.field_1988);
        class_310 client = class_310.method_1551();
        ((MinecraftClientAccessor)client).setSession(session);
    }

    public static void message(String string) {
        if (mc == null || ClientManager.mc.field_1724 == null || ClientManager.mc.field_1687 == null || ClientManager.mc.field_1705 == null) {
            return;
        }
        StyleManager theme = Manager.STYLE_MANAGER;
        int start = theme.getFirstColor();
        int end = theme.getSecondColor();
        ClientManager.mc.field_1705.method_1743().method_1812(ClientManager.applyGradient(string, start, end));
    }

    public static String gradient(String message, int first, int end) {
        if (message == null || message.isEmpty()) {
            return "";
        }
        int length = message.length();
        StringBuilder result = new StringBuilder(length * 9);
        float inv = length <= 1 ? 0.0f : 1.0f / (float)(length - 1);
        for (int i = 0; i < length; ++i) {
            float progress = length == 1 ? 0.5f : (float)i * inv;
            int color = ColorUtil.interpolateColor(first, end, progress) & 16777215;
            String hex = Integer.toHexString((int)color);
            if (hex.length() < 6) {
                hex = "000000".substring(hex.length()) + hex;
            }
            result.append('\u00a7').append('#').append(hex).append(message.charAt(i));
        }
        return result.toString();
    }

    private static class_2561 applyGradient(String string, int startColor, int endColor) {
        class_5250 component = class_2561.method_43473();
        Objects.requireNonNull((Object)ExosWare.getInstance());
        String name = "ExosWare client";
        int length = name.length();
        float inv = length <= 1 ? 0.0f : 1.0f / (float)(length - 1);
        for (int i = 0; i < length; ++i) {
            int rgb = ColorUtil.blendColors(startColor, endColor, length == 1 ? 0.5f : (float)i * inv) & 16777215;
            component.method_10852((class_2561)class_2561.method_43470((String)String.valueOf((char)name.charAt(i))).method_10862(class_2583.field_24360.method_27703(class_5251.method_27717((int)rgb)).method_10982(Boolean.valueOf((boolean)true))));
        }
        int gray = Color.GRAY.getRGB() & 16777215;
        component.method_10852((class_2561)class_2561.method_43470((String)" \u27ad ").method_10862(class_2583.field_24360.method_27703(class_5251.method_27717((int)gray)).method_10982(Boolean.valueOf((boolean)true))));
        component.method_10852((class_2561)class_2561.method_43470((String)string).method_10862(class_2583.field_24360.method_27706(class_124.field_1070)));
        return component;
    }
}

