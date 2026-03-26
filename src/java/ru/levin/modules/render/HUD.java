/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.authlib.GameProfile
 *  java.awt.Color
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Enum
 *  java.lang.Float
 *  java.lang.Math
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.Runnable
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.lang.System
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.Comparator
 *  java.util.HashMap
 *  java.util.HashSet
 *  java.util.List
 *  java.util.Locale
 *  java.util.Map
 *  java.util.Set
 *  java.util.UUID
 *  java.util.function.Consumer
 *  java.util.function.Function
 *  java.util.function.Predicate
 *  java.util.function.Supplier
 *  java.util.regex.Matcher
 *  java.util.regex.Pattern
 *  net.minecraft.class_1041
 *  net.minecraft.class_1058
 *  net.minecraft.class_1074
 *  net.minecraft.class_1291
 *  net.minecraft.class_1292
 *  net.minecraft.class_1293
 *  net.minecraft.class_1297
 *  net.minecraft.class_1309
 *  net.minecraft.class_1657
 *  net.minecraft.class_1661
 *  net.minecraft.class_1739
 *  net.minecraft.class_1792
 *  net.minecraft.class_1796
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_1921
 *  net.minecraft.class_1934
 *  net.minecraft.class_1935
 *  net.minecraft.class_2350
 *  net.minecraft.class_2350$class_2352
 *  net.minecraft.class_2371
 *  net.minecraft.class_239
 *  net.minecraft.class_2561
 *  net.minecraft.class_268
 *  net.minecraft.class_269
 *  net.minecraft.class_2960
 *  net.minecraft.class_310
 *  net.minecraft.class_327
 *  net.minecraft.class_332
 *  net.minecraft.class_3532
 *  net.minecraft.class_3966
 *  net.minecraft.class_4074
 *  net.minecraft.class_408
 *  net.minecraft.class_437
 *  net.minecraft.class_4587
 *  net.minecraft.class_634
 *  net.minecraft.class_638
 *  net.minecraft.class_640
 *  net.minecraft.class_6880
 *  net.minecraft.class_746
 *  net.minecraft.class_8685
 *  net.minecraft.class_9779
 *  org.jetbrains.annotations.Nullable
 *  org.joml.Vector4f
 *  org.joml.Vector4i
 */
package ru.levin.modules.render;

import com.google.common.collect.Lists;
import com.mojang.authlib.GameProfile;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.class_1041;
import net.minecraft.class_1058;
import net.minecraft.class_1074;
import net.minecraft.class_1291;
import net.minecraft.class_1292;
import net.minecraft.class_1293;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1739;
import net.minecraft.class_1792;
import net.minecraft.class_1796;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1921;
import net.minecraft.class_1934;
import net.minecraft.class_1935;
import net.minecraft.class_2350;
import net.minecraft.class_2371;
import net.minecraft.class_239;
import net.minecraft.class_2561;
import net.minecraft.class_268;
import net.minecraft.class_269;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_3532;
import net.minecraft.class_3966;
import net.minecraft.class_4074;
import net.minecraft.class_408;
import net.minecraft.class_437;
import net.minecraft.class_4587;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_6880;
import net.minecraft.class_746;
import net.minecraft.class_8685;
import net.minecraft.class_9779;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector4f;
import org.joml.Vector4i;
import ru.levin.ExosWare;
import ru.levin.events.Event;
import ru.levin.events.impl.EventUpdate;
import ru.levin.events.impl.render.EventRender2D;
import ru.levin.manager.ClientManager;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.Manager;
import ru.levin.manager.dragManager.Dragging;
import ru.levin.manager.fontManager.FontUtils;
import ru.levin.manager.fontManager.RenderFonts;
import ru.levin.manager.staffManager.StaffManager;
import ru.levin.manager.themeManager.StyleManager;
import ru.levin.mixin.iface.ItemCooldownEntryAccessor;
import ru.levin.mixin.iface.ItemCooldownManagerAccessor;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.Type;
import ru.levin.modules.combat.AttackAura;
import ru.levin.modules.misc.NameProtect;
import ru.levin.modules.setting.BindBooleanSetting;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.MultiSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;
import ru.levin.protect.UserProfile;
import ru.levin.util.animations.Animation;
import ru.levin.util.animations.impl.EaseBackIn;
import ru.levin.util.color.ColorUtil;
import ru.levin.util.math.MathUtil;
import ru.levin.util.player.ServerUtil;
import ru.levin.util.render.RenderAddon;
import ru.levin.util.render.RenderUtil;
import ru.levin.util.render.Scissor;

@FunctionAnnotation(name="HUD", desc="\u0418\u043d\u0442\u0435\u0440\u0444\u0435\u0439\u0441 \u043a\u043b\u0438\u0435\u043d\u0442\u0430", type=Type.Render)
public class HUD
extends Function {
    public final MultiSetting setting = new MultiSetting("\u042d\u043b\u0435\u043c\u0435\u043d\u0442\u044b", (Collection<String>)Arrays.asList((Object[])new String[]{"WaterMark", "TargetHUD", "KeyBinds", "StaffList", "PotionHUD", "ItemCoolDownHUD", "Coordinates / TPS", "ArmorHUD", "Notifications"}), new String[]{"WaterMark", "TargetHUD", "KeyBinds", "StaffList", "PotionHUD", "ItemCoolDownHUD", "Coordinates / TPS", "ArmorHUD", "Notifications"});
    private final ModeSetting hudColor = new ModeSetting("\u0426\u0432\u0435\u0442 \u0445\u0443\u0434\u0430", "\u041e\u0431\u044b\u0447\u043d\u044b\u0439", "\u041e\u0431\u044b\u0447\u043d\u044b\u0439", "\u0417\u0430\u0432\u0438\u0441\u0438\u0442 \u043e\u0442 \u0442\u0435\u043c\u044b");
    private final ModeSetting gradientType = new ModeSetting((Supplier<Boolean>)((Supplier)() -> this.hudColor.is("\u0417\u0430\u0432\u0438\u0441\u0438\u0442 \u043e\u0442 \u0442\u0435\u043c\u044b")), "\u0422\u0438\u043f \u0433\u0440\u0430\u0434\u0438\u0435\u043d\u0442\u0430", "\u0421\u043b\u0435\u0432\u0430 \u043d\u0430\u043f\u0440\u0430\u0432\u043e", "\u0421\u043b\u0435\u0432\u0430 \u043d\u0430\u043f\u0440\u0430\u0432\u043e", "\u0421\u043f\u0440\u0430\u0432\u0430 \u043d\u0430\u043b\u0435\u0432\u043e");
    private final SliderSetting customAlpha = new SliderSetting("\u041f\u0440\u043e\u0437\u0440\u0430\u0447\u043d\u043e\u0441\u0442\u044c", 120.0, 120.0, 255.0, 5.0);
    private final BooleanSetting visibleCrosshair = new BooleanSetting("\u041f\u043e\u043a\u0430\u0437\u044b\u0432\u0430\u0442\u044c TargetHUD \u043f\u0440\u0438 \u043d\u0430\u0432\u0438\u0434\u0435\u043d\u0438\u0438", false, "\u043f\u043e\u043a\u0430\u0437\u044b\u0432\u0430\u0435\u0442 \u0442\u0430\u0440\u0433\u0435\u0442\u0445\u0443\u0434 \u043f\u0440\u0438 \u043d\u0430\u0432\u0438\u0434\u0435\u043d\u0438\u0438 \u043d\u0430 \u0438\u0433\u0440\u043e\u043a\u0430", (Supplier<Boolean>)((Supplier)() -> this.setting.get("TargetHUD")));
    private final BooleanSetting blur = new BooleanSetting("\u0420\u0430\u0437\u043c\u044b\u0442\u0438\u0435", false, "\u0420\u0435\u043d\u0434\u0435\u0440\u0438\u0442 \u0440\u0430\u0437\u043c\u044b\u0442\u0438\u0435 \u043d\u0430 \u0432\u0441\u0435 \u044d\u043b\u0435\u043c\u0435\u043d\u0442\u044b \u0445\u0443\u0434\u0430");
    private final SliderSetting roundingSilaSanya = new SliderSetting("\u0417\u0430\u043a\u0440\u0443\u0433\u043b\u0435\u043d\u0438\u0435 \u0433\u043e\u043b\u043e\u0432\u044b", 2.0, 0.0, 12.0, 1.0);
    private static final Pattern NAME_PATTERN = Pattern.compile((String)"^\\w{3,16}$");
    private static final Pattern PREFIX_MATCHES = Pattern.compile((String)".*(mod|\u043c\u043e\u0434|adm|\u0430\u0434\u043c|help|\u0445\u0435\u043b\u043f|curat|\u043a\u0443\u0440\u0430\u0442|own|\u043e\u0432\u043d|dev|supp|\u0441\u0430\u043f\u043f|yt|\u044e\u0442|\u0441\u043e\u0442\u0440\u0443\u0434).*", (int)2);
    private static final class_1792[] TRACKED_ITEMS = new class_1792[]{class_1802.field_8634, class_1802.field_8233, class_1802.field_8639, class_1802.field_8255, class_1802.field_8463, class_1802.field_8367, class_1802.field_8288, class_1802.field_8543, class_1802.field_8551, class_1802.field_8449, class_1802.field_22021, class_1802.field_8287, class_1802.field_8614};
    private static final Map<class_1792, String> ITEM_NAMES;
    public final Dragging watermarkDrag = ExosWare.getInstance().createDrag(this, "WaterMark", 10.0f, 10.0f);
    public final Dragging targethudDrag = ExosWare.getInstance().createDrag(this, "TargetHUD", 10.0f, 45.0f);
    public final Dragging keybindsDrag = ExosWare.getInstance().createDrag(this, "KeyBindsHUD", 10.0f, 95.0f);
    public final Dragging stafflistDrag = ExosWare.getInstance().createDrag(this, "StaffListHUD", 10.0f, 128.0f);
    public final Dragging itemcooldownDrag = ExosWare.getInstance().createDrag(this, "CoolDownHUD", 10.0f, 165.0f);
    public final Dragging potionhudDrag = ExosWare.getInstance().createDrag(this, "PotionHUD", 10.0f, 198.0f);
    public final Dragging coordinateshudDrag = ExosWare.getInstance().createDrag(this, "CoordinatesHUD", 10.0f, 198.0f);
    public final Dragging armorDrag = ExosWare.getInstance().createDrag(this, "ArmorHUD", 478.0f, 468.0f);
    Animation tHudAnimation = new EaseBackIn(300, 1.0, 1.5f);
    private final Vector4f corner = new Vector4f(3.0f, 0.0f, 0.0f, 3.0f);
    class_1309 target = null;
    float health = 0.0f;
    float health2 = 0.0f;
    int activeModules = 0;
    private float heightDynamic = 0.0f;
    private double scale = 0.0;
    private final List<StaffPlayer> staffPlayers = new ArrayList(32);
    private final Set<String> addedPlayers = new HashSet(64);
    private String serverAddressCache = "";
    private boolean isLocalServerCache = false;
    private float potionListHeightDynamic = 0.0f;
    private float cooldownListHeightDynamic = 0.0f;
    private int activeStaff = 0;
    private float hDynam = 0.0f;
    private float widthDynamic = 0.0f;
    private float nameWidth = 0.0f;
    private float lastHealth = 0.0f;
    private float lastAbsorption = 0.0f;
    private float keybindsHeightDynamic = 0.0f;

    public HUD() {
        this.addSettings(this.setting, this.hudColor, this.gradientType, this.customAlpha, this.visibleCrosshair, this.blur, this.roundingSilaSanya);
    }

    @Override
    public void onEvent(Event event) {
        if (mc == null || HUD.mc.field_1724 == null || HUD.mc.field_1687 == null) {
            return;
        }
        if (event instanceof EventUpdate && this.setting.get("StaffList")) {
            this.updateStaffPlayers(mc);
        }
        if (event instanceof EventRender2D) {
            EventRender2D eventRender2D = (EventRender2D)event;
            boolean sWaterMark = this.setting.get("WaterMark");
            boolean sTargetHUD = this.setting.get("TargetHUD");
            boolean sStaffList = this.setting.get("StaffList");
            boolean sKeyBinds = this.setting.get("KeyBinds");
            boolean sItemCooldown = this.setting.get("ItemCoolDownHUD");
            boolean sPotion = this.setting.get("PotionHUD");
            boolean sCoordinates = this.setting.get("Coordinates / TPS");
            boolean sArmorHUD = this.setting.get("ArmorHUD");
            boolean sMediaPlayer = this.setting.get("MediaPlayer");
            if (sWaterMark) {
                this.waterMark(eventRender2D);
            }
            if (sTargetHUD) {
                this.targethud(eventRender2D);
            }
            if (sStaffList) {
                this.staffList(eventRender2D);
            }
            if (sKeyBinds) {
                this.keybindHud(eventRender2D);
            }
            if (sItemCooldown) {
                this.cooldown(eventRender2D);
            }
            if (sPotion) {
                this.potion(eventRender2D);
            }
            if (sCoordinates) {
                this.\u0441oordinates(eventRender2D);
            }
            if (sArmorHUD) {
                this.armor(eventRender2D);
            }
        }
    }

    private void armor(EventRender2D eventRender2D) {
        float x = this.armorDrag.getX();
        float y = this.armorDrag.getY();
        int armorCount = 0;
        for (int i = 0; i < 4; ++i) {
            if (((class_1799)HUD.mc.field_1724.method_31548().field_7548.get(i)).method_7960()) continue;
            ++armorCount;
        }
        int width = armorCount > 0 ? 20 * armorCount : 35;
        this.armorDrag.setWidth(width);
        this.armorDrag.setHeight(18.0f);
        float startX = x + (float)width - 20.0f;
        for (int i = 0; i < 4; ++i) {
            class_1799 itemStack = (class_1799)HUD.mc.field_1724.method_31548().field_7548.get(i);
            if (itemStack.method_7960()) continue;
            eventRender2D.getDrawContext().method_51448().method_22903();
            eventRender2D.getDrawContext().method_51448().method_46416(startX, y + 0.2f, 0.0f);
            eventRender2D.getDrawContext().method_51448().method_22905(1.0f, 1.0f, 1.0f);
            eventRender2D.getDrawContext().method_51428(itemStack, 0, 0, 0);
            eventRender2D.getDrawContext().method_51431(HUD.mc.field_1772, itemStack, 0, 0);
            eventRender2D.getDrawContext().method_51448().method_22909();
            startX -= 20.0f;
        }
    }

    private void updateStaffPlayers(class_310 mc) {
        this.staffPlayers.clear();
        this.addedPlayers.clear();
        HashMap nameToEntry = new HashMap(mc.field_1724.field_3944.method_2880().size() + 4);
        for (class_640 e : mc.field_1724.field_3944.method_2880()) {
            if (e.method_2966() == null || e.method_2966().getName() == null) continue;
            nameToEntry.put((Object)e.method_2966().getName().toLowerCase(Locale.ROOT), (Object)e);
        }
        String ourName = mc.field_1724.method_5477().getString();
        class_269 scoreboard = mc.field_1687.method_8428();
        for (class_268 team : scoreboard.method_1159()) {
            class_2561 prefixComponent = team.method_1144();
            String prefix = prefixComponent.getString();
            String cleanPrefixLower = this.repairString(prefix).toLowerCase(Locale.ROOT);
            for (String member : team.method_1204()) {
                boolean isVanished;
                if (member == null || member.equals((Object)ourName) || this.addedPlayers.contains((Object)member) || !NAME_PATTERN.matcher((CharSequence)member).matches()) continue;
                class_640 entry = (class_640)nameToEntry.get((Object)member.toLowerCase(Locale.ROOT));
                boolean bl = isVanished = entry == null;
                if (!isVanished) {
                    if (!PREFIX_MATCHES.matcher((CharSequence)cleanPrefixLower).matches() && !Manager.STAFF_MANAGER.isStaff(member)) continue;
                    UUID uuid = entry.method_2966().getId();
                    this.staffPlayers.add((Object)new StaffPlayer(this, member, prefixComponent, uuid));
                    this.addedPlayers.add((Object)member);
                    continue;
                }
                if (prefix.isEmpty()) continue;
                this.staffPlayers.add((Object)new StaffPlayer(this, member, prefixComponent, null));
                this.addedPlayers.add((Object)member);
            }
        }
        if (!this.staffPlayers.isEmpty()) {
            this.staffPlayers.sort(Comparator.comparing(StaffPlayer::getName));
        }
    }

    private void potion(EventRender2D eventRender2D) {
        float posX = this.potionhudDrag.getX();
        float posY = this.potionhudDrag.getY();
        float time = (float)(System.currentTimeMillis() % 2000L) / 2000.0f;
        float pulse = (float)(Math.sin((double)((double)time * 3.141592653589793 * 2.0)) * 0.10000000149011612 + 0.8999999761581421);
        int headerHeight = 18;
        int padding = 5;
        int lineHeight = 10;
        ArrayList activeEffects = new ArrayList(HUD.mc.field_1724.method_6026());
        float maxWidth = 100.0f;
        ArrayList list = Lists.newArrayListWithCapacity((int)activeEffects.size());
        float maxDurationWidth = 0.0f;
        for (class_1293 eff : activeEffects) {
            String name = class_1074.method_4662((String)((class_1291)eff.method_5579().comp_349()).method_5567(), (Object[])new Object[0]);
            int level = eff.method_5578() + 1;
            String levelStr = level > 1 ? " " + level : "";
            String displayName = name + levelStr;
            float nameWidth = FontUtils.durman[13].getWidth(displayName);
            String duration = this.formatDuration(eff);
            float durationWidth = FontUtils.durman[13].getWidth(duration);
            maxDurationWidth = Math.max((float)maxDurationWidth, (float)durationWidth);
            float totalWidth = (float)(padding * 2 + 25) + nameWidth + (float)padding + durationWidth;
            if (!(totalWidth > maxWidth)) continue;
            maxWidth = totalWidth;
        }
        float listHeightTarget = activeEffects.size() * lineHeight;
        this.potionListHeightDynamic = MathUtil.fast(this.potionListHeightDynamic, listHeightTarget, 15.0f);
        float totalHeight = (float)headerHeight + this.potionListHeightDynamic;
        int alpha = this.customAlpha.get().intValue();
        if (alpha <= 240 && this.blur.get()) {
            RenderUtil.drawBlur(eventRender2D.getDrawContext().method_51448(), posX, posY + (float)headerHeight - 1.0f, maxWidth, this.potionListHeightDynamic + 6.0f, new Vector4f(0.0f, 3.0f, 3.0f, 0.0f), 12.0f, Color.white.getRGB());
        }
        StyleManager theme = Manager.STYLE_MANAGER;
        Color upColor = new Color(theme.getFirstColor());
        Color downColor = new Color(theme.getSecondColor());
        if (this.hudColor.is("\u041e\u0431\u044b\u0447\u043d\u044b\u0439")) {
            RenderUtil.drawRoundedRect(eventRender2D.getDrawContext().method_51448(), posX, posY, maxWidth, (float)(headerHeight + 1), new Vector4f(3.0f, 0.0f, 0.0f, 3.0f), ColorUtil.hud_color);
        } else {
            int left = ColorUtil.gradient(10, 90, upColor.getRGB(), downColor.getRGB());
            int right = ColorUtil.gradient(10, 0, upColor.getRGB(), downColor.getRGB());
            int top = ColorUtil.gradient(10, 180, upColor.getRGB(), downColor.getRGB());
            int bottom = ColorUtil.gradient(10, 270, upColor.getRGB(), downColor.getRGB());
            boolean leftToRight = this.gradientType.is("\u0421\u043b\u0435\u0432\u0430 \u043d\u0430\u043f\u0440\u0430\u0432\u043e");
            int c1 = leftToRight ? ColorUtil.hud_color : left;
            int c2 = leftToRight ? ColorUtil.hud_color : right;
            int c3 = leftToRight ? right : ColorUtil.hud_color;
            int c4 = leftToRight ? left : ColorUtil.hud_color;
            RenderUtil.rectRGB(eventRender2D.getDrawContext().method_51448(), posX, posY, maxWidth, (float)(headerHeight + 1), this.corner, c1, c2, c3, c4);
        }
        RenderUtil.drawTexture(eventRender2D.getDrawContext().method_51448(), "images/hud/potion.png", posX + maxWidth - 16.0f, posY + 4.5f, 11.0f, 11.0f, 0.0f, Color.white.getRGB());
        FontUtils.durman[15].drawLeftAligned(eventRender2D.getDrawContext().method_51448(), "Effects", posX + 10.0f, posY + 5.0f, -1);
        RenderUtil.drawRoundedRect(eventRender2D.getDrawContext().method_51448(), posX, posY + (float)headerHeight - 1.0f, maxWidth, this.potionListHeightDynamic + 6.0f, new Vector4f(0.0f, 3.0f, 3.0f, 0.0f), new Color(22, 22, 22, alpha).getRGB());
        Scissor.push();
        Scissor.setFromComponentCoordinates(posX, posY, maxWidth, (float)headerHeight + this.potionListHeightDynamic + (float)padding / 2.0f + 5.0f);
        float yOffset = posY + (float)headerHeight + (float)padding - 1.0f;
        class_4074 spriteManager = mc.method_18505();
        for (class_1293 eff : activeEffects) {
            class_1291 effect = (class_1291)eff.method_5579().comp_349();
            class_6880 holder = eff.method_5579();
            String name = class_1074.method_4662((String)effect.method_5567(), (Object[])new Object[0]);
            int level = eff.method_5578() + 1;
            String levelStr = level > 1 ? " " + level : "";
            String displayName = name + levelStr;
            String duration = this.formatDuration(eff);
            int ticksLeft = eff.method_5584();
            int colorAlpha = ticksLeft <= 60 && ticksLeft > 0 ? (int)(Math.sin((double)((double)System.currentTimeMillis() / 200.0)) * 80.0 + 128.0) : 255;
            int color = ColorUtil.rgba(255, 255, 255, colorAlpha);
            class_1058 texture = spriteManager.method_18663(holder);
            float finalYOffset = yOffset;
            list.add((Object)((Runnable)() -> eventRender2D.getDrawContext().method_52710(class_1921::method_62277, texture, (int)(posX + (float)padding - 1.5f), (int)finalYOffset - 1, 9, 9, -1)));
            RenderUtil.drawRoundedRect(eventRender2D.getDrawContext().method_51448(), posX + (float)padding + 9.0f, finalYOffset - 1.0f, 1.2f, 9.0f, 0.0f, new Color(255, 255, 255, 120).getRGB());
            FontUtils.durman[13].drawLeftAligned(eventRender2D.getDrawContext().method_51448(), displayName, posX + (float)padding + 14.0f, yOffset - 1.0f, color);
            RenderUtil.drawRoundedRect(eventRender2D.getDrawContext().method_51448(), posX + maxWidth - maxDurationWidth - (float)padding - 7.0f, yOffset - 1.0f, 8.0f + maxDurationWidth, 10.0f, 1.0f, ColorUtil.hud_color);
            FontUtils.durman[13].drawLeftAligned(eventRender2D.getDrawContext().method_51448(), duration, posX + maxWidth - maxDurationWidth - (float)padding - 3.0f, yOffset - 0.3f, color);
            yOffset += (float)lineHeight;
        }
        Scissor.unset();
        Scissor.pop();
        list.forEach(Runnable::run);
        this.potionhudDrag.setWidth(maxWidth);
        this.potionhudDrag.setHeight(totalHeight + 5.0f);
    }

    private String formatDuration(class_1293 eff) {
        if (eff.method_48559() || eff.method_5584() > 18000) {
            return "**:**";
        }
        String raw = class_1292.method_5577((class_1293)eff, (float)1.0f, (float)20.0f).getString();
        return raw.replace((CharSequence)"{", (CharSequence)"").replace((CharSequence)"}", (CharSequence)"");
    }

    private void cooldown(EventRender2D eventRender2D) {
        float posX = this.itemcooldownDrag.getX();
        float posY = this.itemcooldownDrag.getY();
        int headerHeight = 18;
        int padding = 5;
        int lineHeight = 10;
        ArrayList activeItems = new ArrayList();
        float maxWidth = 100.0f;
        class_1796 manager = HUD.mc.field_1724.method_7357();
        ItemCooldownManagerAccessor accessor = (ItemCooldownManagerAccessor)manager;
        for (class_1792 item : TRACKED_ITEMS) {
            float timeWidth;
            class_1799 stack = new class_1799((class_1935)item);
            if (!manager.method_7904(stack)) continue;
            activeItems.add((Object)item);
            String itemName = (String)ITEM_NAMES.getOrDefault((Object)item, (Object)stack.method_7964().getString());
            class_2960 id = manager.method_62836(stack);
            Object rawEntry = accessor.getEntries().get((Object)id);
            float remainingSeconds = 0.0f;
            if (rawEntry instanceof ItemCooldownEntryAccessor) {
                ItemCooldownEntryAccessor entry = (ItemCooldownEntryAccessor)rawEntry;
                int end = entry.getEndTick();
                int current = accessor.getTick();
                float remainingTicks = (float)end - ((float)current + mc.method_61966().method_60637(true));
                remainingSeconds = Math.max((float)0.0f, (float)(remainingTicks / 20.0f));
            }
            String timeLeft = this.formatCooldownTime(remainingSeconds);
            float nameWidth = FontUtils.durman[13].getWidth(itemName);
            float totalWidth = (float)(padding * 2 + 25) + nameWidth + (float)padding + (timeWidth = FontUtils.durman[13].getWidth(timeLeft));
            if (!(totalWidth > maxWidth)) continue;
            maxWidth = totalWidth;
        }
        float listHeightTarget = activeItems.size() * lineHeight;
        this.cooldownListHeightDynamic = MathUtil.fast(this.cooldownListHeightDynamic, listHeightTarget, 15.0f);
        float totalHeight = (float)headerHeight + this.cooldownListHeightDynamic;
        int alpha = this.customAlpha.get().intValue();
        if (alpha <= 240 && this.blur.get()) {
            RenderUtil.drawBlur(eventRender2D.getDrawContext().method_51448(), posX, posY + (float)headerHeight - 1.0f, maxWidth, this.cooldownListHeightDynamic + 6.0f, new Vector4f(0.0f, 3.0f, 3.0f, 0.0f), 12.0f, Color.white.getRGB());
        }
        StyleManager theme = Manager.STYLE_MANAGER;
        Color upColor = new Color(theme.getFirstColor());
        Color downColor = new Color(theme.getSecondColor());
        if (this.hudColor.is("\u041e\u0431\u044b\u0447\u043d\u044b\u0439")) {
            RenderUtil.drawRoundedRect(eventRender2D.getDrawContext().method_51448(), posX, posY, maxWidth, (float)(headerHeight + 1), new Vector4f(3.0f, 0.0f, 0.0f, 3.0f), ColorUtil.hud_color);
        } else {
            int left = ColorUtil.gradient(10, 90, upColor.getRGB(), downColor.getRGB());
            int right = ColorUtil.gradient(10, 0, upColor.getRGB(), downColor.getRGB());
            int top = ColorUtil.gradient(10, 180, upColor.getRGB(), downColor.getRGB());
            int bottom = ColorUtil.gradient(10, 270, upColor.getRGB(), downColor.getRGB());
            boolean leftToRight = this.gradientType.is("\u0421\u043b\u0435\u0432\u0430 \u043d\u0430\u043f\u0440\u0430\u0432\u043e");
            int c1 = leftToRight ? ColorUtil.hud_color : left;
            int c2 = leftToRight ? ColorUtil.hud_color : right;
            int c3 = leftToRight ? right : ColorUtil.hud_color;
            int c4 = leftToRight ? left : ColorUtil.hud_color;
            RenderUtil.rectRGB(eventRender2D.getDrawContext().method_51448(), posX, posY, maxWidth, (float)(headerHeight + 1), this.corner, c1, c2, c3, c4);
        }
        RenderUtil.drawTexture(eventRender2D.getDrawContext().method_51448(), "images/hud/cooldown.png", posX + maxWidth - 17.0f, posY + 4.5f, 11.0f, 11.0f, 0.0f, Color.white.getRGB());
        FontUtils.durman[15].drawLeftAligned(eventRender2D.getDrawContext().method_51448(), "Cooldowns", posX + 10.0f, posY + 5.0f, -1);
        RenderUtil.drawRoundedRect(eventRender2D.getDrawContext().method_51448(), posX, posY + (float)headerHeight - 1.0f, maxWidth, this.cooldownListHeightDynamic + 6.0f, new Vector4f(0.0f, 3.0f, 3.0f, 0.0f), new Color(22, 22, 22, alpha).getRGB());
        Scissor.push();
        Scissor.setFromComponentCoordinates(posX, posY, maxWidth, (float)headerHeight + this.cooldownListHeightDynamic + (float)padding / 2.0f + 5.0f);
        float yOffset = posY + (float)headerHeight + (float)padding - 1.0f;
        for (class_1792 item : activeItems) {
            class_1799 stack = item.method_7854();
            String itemName = (String)ITEM_NAMES.getOrDefault((Object)item, (Object)stack.method_7964().getString());
            class_2960 id = manager.method_62836(stack);
            Object rawEntry = accessor.getEntries().get((Object)id);
            float remainingSeconds = 0.0f;
            if (rawEntry instanceof ItemCooldownEntryAccessor) {
                ItemCooldownEntryAccessor entry = (ItemCooldownEntryAccessor)rawEntry;
                int end = entry.getEndTick();
                int current = accessor.getTick();
                float remainingTicks = (float)end - ((float)current + mc.method_61966().method_60637(true));
                remainingSeconds = Math.max((float)0.0f, (float)(remainingTicks / 20.0f));
            }
            String timeLeft = this.formatCooldownTime(remainingSeconds);
            RenderAddon.renderItem(eventRender2D.getDrawContext(), stack, posX + (float)padding - 1.5f, yOffset - 1.0f, 0.6f, false);
            RenderUtil.drawRoundedRect(eventRender2D.getDrawContext().method_51448(), posX + (float)padding + 10.0f, yOffset - 0.5f, 1.2f, 9.0f, 0.0f, new Color(255, 255, 255, 120).getRGB());
            FontUtils.durman[13].drawLeftAligned(eventRender2D.getDrawContext().method_51448(), itemName, posX + (float)padding + 14.0f, yOffset - 0.3f, -1);
            float timeWidth = FontUtils.durman[13].getWidth(timeLeft);
            RenderUtil.drawRoundedRect(eventRender2D.getDrawContext().method_51448(), posX + maxWidth - timeWidth - (float)padding - 5.0f, yOffset - 1.0f, 6.0f + timeWidth, 10.0f, 1.0f, ColorUtil.hud_color);
            FontUtils.durman[13].drawLeftAligned(eventRender2D.getDrawContext().method_51448(), timeLeft, posX + maxWidth - timeWidth - (float)padding - 2.0f, yOffset - 0.3f, -1);
            yOffset += (float)lineHeight;
        }
        Scissor.unset();
        Scissor.pop();
        this.itemcooldownDrag.setWidth(maxWidth);
        this.itemcooldownDrag.setHeight(totalHeight + 5.0f);
    }

    private void staffList(EventRender2D render2D) {
        float posX = this.stafflistDrag.getX();
        float posY = this.stafflistDrag.getY();
        RenderFonts fontBig = FontUtils.durman[15];
        RenderFonts fontSmall = FontUtils.durman[13];
        int headerHeight = 18;
        int padding = 4;
        int offset = 10;
        float width = Math.max((float)(this.nameWidth + 60.0f), (float)100.0f);
        int index = 0;
        this.nameWidth = 0.0f;
        this.hDynam = MathUtil.fast(this.hDynam, this.activeStaff * offset, 15.0f);
        this.widthDynamic = MathUtil.fast(this.widthDynamic, width, 8.0f);
        int alpha = this.customAlpha.get().intValue();
        if (alpha <= 240 && this.blur.get()) {
            RenderUtil.drawBlur(render2D.getDrawContext().method_51448(), posX, posY + (float)headerHeight - 1.0f, this.widthDynamic, this.hDynam + 6.0f, new Vector4f(0.0f, 3.0f, 3.0f, 0.0f), 12.0f, Color.white.getRGB());
        }
        StyleManager theme = Manager.STYLE_MANAGER;
        Color upColor = new Color(theme.getFirstColor());
        Color downColor = new Color(theme.getSecondColor());
        if (this.hudColor.is("\u041e\u0431\u044b\u0447\u043d\u044b\u0439")) {
            RenderUtil.drawRoundedRect(render2D.getDrawContext().method_51448(), posX, posY, this.widthDynamic, (float)(headerHeight + 1), this.corner, ColorUtil.hud_color);
        } else {
            int left = ColorUtil.gradient(10, 90, upColor.getRGB(), downColor.getRGB());
            int right = ColorUtil.gradient(10, 0, upColor.getRGB(), downColor.getRGB());
            int top = ColorUtil.gradient(10, 180, upColor.getRGB(), downColor.getRGB());
            int bottom = ColorUtil.gradient(10, 270, upColor.getRGB(), downColor.getRGB());
            boolean leftToRight = this.gradientType.is("\u0421\u043b\u0435\u0432\u0430 \u043d\u0430\u043f\u0440\u0430\u0432\u043e");
            int c1 = leftToRight ? ColorUtil.hud_color : left;
            int c2 = leftToRight ? ColorUtil.hud_color : right;
            int c3 = leftToRight ? right : ColorUtil.hud_color;
            int c4 = leftToRight ? left : ColorUtil.hud_color;
            RenderUtil.rectRGB(render2D.getDrawContext().method_51448(), posX, posY, this.widthDynamic, (float)(headerHeight + 1), this.corner, c1, c2, c3, c4);
        }
        RenderUtil.drawTexture(render2D.getDrawContext().method_51448(), "images/hud/staff.png", posX + this.widthDynamic - (float)headerHeight, posY + 4.0f, 12.0f, 12.0f, 0.0f, Color.white.getRGB());
        fontBig.drawLeftAligned(render2D.getDrawContext().method_51448(), "StaffList", posX + 10.0f, posY + 5.0f, -1);
        RenderUtil.drawRoundedRect(render2D.getDrawContext().method_51448(), posX, posY + (float)headerHeight - 1.0f, this.widthDynamic, this.hDynam + 6.0f, new Vector4f(0.0f, 3.0f, 3.0f, 0.0f), new Color(22, 22, 22, alpha).getRGB());
        if (!this.staffPlayers.isEmpty()) {
            Scissor.push();
            Scissor.setFromComponentCoordinates(posX, posY, this.widthDynamic, (float)headerHeight + this.hDynam + (float)padding / 2.0f + 5.0f);
            HashMap playerInfoMap = new HashMap();
            for (class_640 info : mc.method_1562().method_2880()) {
                playerInfoMap.put((Object)info.method_2966().getName(), (Object)info);
            }
            for (StaffPlayer staff : this.staffPlayers) {
                String staffname = staff.getName();
                String status = staff.getStatus().getString();
                float statusWidth = fontSmall.getWidth(status);
                float currentWidth = fontSmall.getWidth(staffname);
                if (currentWidth > this.nameWidth) {
                    this.nameWidth = currentWidth;
                }
                float baseY = posY + (float)headerHeight + (float)padding + (float)(index * offset);
                class_640 playerInfo = (class_640)playerInfoMap.get((Object)staffname);
                if (playerInfo != null) {
                    if (staff.getStatus() != StaffPlayer.Status.VANISHED && staff.getStatus() != StaffPlayer.Status.SPEC) {
                        RenderAddon.drawStaffHead(render2D.getDrawContext().method_51448(), playerInfo.method_52810().comp_1626(), posX + (float)padding, baseY - 1.0f, 9.0f, 3.0f);
                    }
                } else {
                    RenderUtil.drawTexture(render2D.getDrawContext().method_51448(), "images/hud/staffvanish.png", posX + (float)padding, baseY - 1.0f, 9.0f, 9.0f, 3.0f, Color.white.getRGB());
                }
                RenderUtil.drawRoundedRect(render2D.getDrawContext().method_51448(), posX + (float)padding + 11.0f, baseY - 0.8f, 1.2f, 9.0f, 0.0f, new Color(255, 255, 255, 120).getRGB());
                fontSmall.drawLeftAligned(render2D.getDrawContext().method_51448(), staffname, posX + (float)padding + 16.0f, baseY - 0.5f, Color.WHITE.getRGB());
                fontSmall.drawLeftAligned(render2D.getDrawContext().method_51448(), status, posX + this.widthDynamic - statusWidth - 4.0f, baseY - 1.0f, this.getStatusColor(staff.getStatus()));
                ++index;
            }
            Scissor.unset();
            Scissor.pop();
        }
        this.activeStaff = index;
        this.stafflistDrag.setWidth(this.widthDynamic);
        this.stafflistDrag.setHeight(this.hDynam + (float)headerHeight + (float)padding + 1.0f);
    }

    private void targethud(EventRender2D render2D) {
        float x = this.targethudDrag.getX();
        float y = this.targethudDrag.getY();
        this.target = this.getTarget(this.target);
        this.scale = this.tHudAnimation.getOutput();
        if (this.scale == 0.0 || this.target == null) {
            return;
        }
        float rawHealth = class_3532.method_15363((float)ServerUtil.getHealth(this.target), (float)0.0f, (float)1.0f);
        float rawAbsorption = class_3532.method_15363((float)this.target.method_6067(), (float)0.0f, (float)7.1f);
        this.lastHealth = MathUtil.fast(this.lastHealth, rawHealth, 8.0f);
        this.lastAbsorption = MathUtil.fast(this.lastAbsorption, rawAbsorption, 8.0f);
        String healthDisplay = String.format((Locale)Locale.ENGLISH, (String)"%.0f", (Object[])new Object[]{Float.valueOf((float)(this.lastHealth * 20.0f))});
        render2D.getMatrixStack().method_22903();
        RenderAddon.sizeAnimation(render2D.getMatrixStack(), x + 60.0f, y + 17.5f, this.scale);
        RenderUtil.drawRoundedRect(render2D.getDrawContext().method_51448(), x, y, 120.0f, 35.0f, 3.0f, ColorUtil.hud_color);
        String displayName = Manager.FUNCTION_MANAGER.nameProtect.getProtectedName(this.target.method_5477().getString());
        if (displayName.length() > 12) {
            displayName = displayName.substring(0, 12) + "...";
        }
        FontUtils.durman[15].drawLeftAligned(render2D.getDrawContext().method_51448(), displayName, x + 35.0f, y + 5.0f, -1);
        RenderAddon.drawHead(render2D.getDrawContext().method_51448(), (class_1297)this.target, x + 4.0f, y + 3.5f, 28.0f, this.roundingSilaSanya.get().floatValue());
        RenderUtil.drawRoundedRect(render2D.getDrawContext().method_51448(), x + 34.2f, y + 26.0f, 82.0f, 5.0f, 0.0f, new Color(44, 41, 42, 255).getRGB());
        StyleManager theme = Manager.STYLE_MANAGER;
        Color upColor = new Color(theme.getFirstColor());
        Color downColor = new Color(theme.getSecondColor());
        Vector4i vec = new Vector4i(ColorUtil.gradient(5, 90, upColor.getRGB(), downColor.getRGB()), ColorUtil.gradient(5, 0, upColor.getRGB(), downColor.getRGB()), ColorUtil.gradient(5, 180, upColor.getRGB(), downColor.getRGB()), ColorUtil.gradient(5, 270, upColor.getRGB(), downColor.getRGB()));
        RenderUtil.rectRGB(render2D.getDrawContext().method_51448(), x + 34.2f, y + 26.0f, 82.0f * this.lastHealth, 5.0f, 0.0f, vec.w, vec.x, vec.y, vec.z);
        RenderUtil.drawRoundedRect(render2D.getDrawContext().method_51448(), x + 34.2f, y + 26.0f, 4.0f * this.lastAbsorption, 5.0f, 0.0f, Color.YELLOW.getRGB());
        FontUtils.sf_bold[13].centeredDraw(render2D.getDrawContext().method_51448(), healthDisplay + " HP", x + 105.0f, y + 16.0f, -1);
        ArrayList stacks = new ArrayList();
        stacks.add((Object)this.target.method_6047());
        stacks.add((Object)this.target.method_6079());
        stacks.removeIf(i -> i.method_7909() instanceof class_1739 || i.method_7960());
        float renderOffset = 0.0f;
        for (class_1799 stack : stacks) {
            render2D.getDrawContext().method_51448().method_22903();
            render2D.getDrawContext().method_51448().method_46416(x + renderOffset + 35.0f, y + 16.0f, 0.0f);
            render2D.getDrawContext().method_51448().method_22905(0.5f, 0.5f, 1.0f);
            render2D.getDrawContext().method_51429(stack, 0, 0, 7, 0);
            render2D.getDrawContext().method_51431(HUD.mc.field_1772, stack, 0, 0);
            render2D.getDrawContext().method_51448().method_22909();
            renderOffset += 15.0f;
        }
        render2D.getMatrixStack().method_22909();
        this.targethudDrag.setWidth(120.0f);
        this.targethudDrag.setHeight(35.0f);
    }

    private void waterMark(EventRender2D render2D) {
        float x = this.watermarkDrag.getX();
        float y = this.watermarkDrag.getY();
        String textLogo = "ExosWare Free ";
        String textInfo = Manager.USER_PROFILE.getName() + " | " + ClientManager.getFps() + " FPS | " + ClientManager.getPing() + " MS | " + ClientManager.getBps((class_1297)HUD.mc.field_1724) + " BPS";
        class_4587 matrices = render2D.getDrawContext().method_51448();
        RenderFonts fontBig = FontUtils.durman[16];
        RenderFonts fontSmall = FontUtils.durman[15];
        float logoWidth = fontBig.getWidth(textLogo);
        float infoWidth = fontSmall.getWidth(textInfo);
        int alpha = this.customAlpha.get().intValue();
        int infoBoxColor = new Color(22, 22, 22, alpha).getRGB();
        if (alpha <= 240 && this.blur.get()) {
            RenderUtil.drawBlur(matrices, x + 81.0f, y, 10.0f + infoWidth, 18.0f, new Vector4f(0.0f, 0.0f, 3.0f, 3.0f), 12.0f, Color.white.getRGB());
        }
        RenderUtil.drawRoundedRect(matrices, x, y, 17.0f + logoWidth, 18.0f, new Vector4f(5.0f, 5.0f, 0.0f, 0.0f), ColorUtil.hud_color);
        RenderUtil.drawRoundedRect(matrices, x + 81.0f, y, 10.0f + infoWidth, 18.0f, new Vector4f(0.0f, 0.0f, 3.0f, 3.0f), infoBoxColor);
        fontBig.renderGradientText(matrices, textLogo, x + 8.0f, y + 4.0f, ColorUtil.getColorStyle(180.0f), ColorUtil.getColorStyle(30.0f));
        fontSmall.drawLeftAligned(matrices, textInfo, x + 85.5f, y + 4.5f, -1);
        this.watermarkDrag.setHeight(18.0f);
        this.watermarkDrag.setWidth(26.0f + logoWidth + infoWidth);
    }

    private void \u0441oordinates(EventRender2D render2D) {
        boolean isLeftSide;
        int screenWidth = mc.method_22683().method_4486();
        RenderFonts font = FontUtils.sf_bold[17];
        float x = this.coordinateshudDrag.getX();
        float y = this.coordinateshudDrag.getY();
        String coords = String.format((String)"X: %d, Y: %d, Z: %d", (Object[])new Object[]{(int)HUD.mc.field_1724.method_23317(), (int)HUD.mc.field_1724.method_23318(), (int)HUD.mc.field_1724.method_23321()});
        String tps = "TPS: " + ClientManager.getTPS();
        int textWidth = (int)font.getWidth(coords);
        boolean bl = isLeftSide = x < (float)(screenWidth / 2);
        if (isLeftSide) {
            font.drawLeftAligned(render2D.getDrawContext().method_51448(), coords, x, y + 12.0f, Color.white.getRGB());
            font.drawLeftAligned(render2D.getDrawContext().method_51448(), tps, x, y, Color.white.getRGB());
            this.coordinateshudDrag.setWidth(textWidth);
        } else {
            font.drawRightAligned(render2D.getDrawContext().method_51448(), coords, x + (float)textWidth, y + 12.0f, Color.white.getRGB());
            font.drawRightAligned(render2D.getDrawContext().method_51448(), tps, x + (float)textWidth, y, Color.white.getRGB());
            this.coordinateshudDrag.setWidth(textWidth);
        }
        this.coordinateshudDrag.setHeight(24.0f);
    }

    private void keybindHud(EventRender2D render2D) {
        float posX = this.keybindsDrag.getX();
        float posY = this.keybindsDrag.getY();
        int headerHeight = 18;
        int padding = 5;
        int lineHeight = 12;
        int index = 0;
        class_4587 matrices = render2D.getDrawContext().method_51448();
        RenderFonts font = FontUtils.durman[13];
        int alpha = this.customAlpha.get().intValue();
        float maxWidth = 100.0f;
        for (Function f : Manager.FUNCTION_MANAGER.getFunctions()) {
            if (f.bind != 0 && f.state) {
                float bindWidth;
                Object bindKey = this.getShortKey(ClientManager.getKey(f.bind));
                float nameWidth = font.getWidth(f.name);
                float totalWidth = (float)(padding * 2) + nameWidth + 14.0f + (bindWidth = font.getWidth((String)bindKey));
                if (totalWidth > maxWidth) {
                    maxWidth = totalWidth;
                }
            }
            for (Setting setting : f.getSettings()) {
                BindBooleanSetting bindSetting;
                float bindWidth;
                if (!(setting instanceof BindBooleanSetting) || !(bindSetting = (BindBooleanSetting)setting).isVisible() || bindSetting.getBindKey() == 0 || !bindSetting.get()) continue;
                String bindKey = this.getShortKey(ClientManager.getKey(bindSetting.getBindKey()));
                float nameWidth = font.getWidth(bindSetting.getName());
                float totalWidth = (float)(padding * 2) + nameWidth + 14.0f + (bindWidth = font.getWidth(bindKey));
                if (!(totalWidth > maxWidth)) continue;
                maxWidth = totalWidth;
            }
        }
        float listHeightTarget = this.activeModules * lineHeight;
        this.keybindsHeightDynamic = MathUtil.fast(this.keybindsHeightDynamic, listHeightTarget, 15.0f);
        float totalHeight = (float)headerHeight + this.keybindsHeightDynamic;
        float animatedWidth = MathUtil.fast(this.keybindsDrag.getWidth(), maxWidth, 15.0f);
        if (alpha <= 240 && this.blur.get()) {
            RenderUtil.drawBlur(matrices, posX, posY + (float)headerHeight - 1.0f, animatedWidth, this.keybindsHeightDynamic + 6.0f, new Vector4f(0.0f, 3.0f, 3.0f, 0.0f), 12.0f, Color.white.getRGB());
        }
        StyleManager theme = Manager.STYLE_MANAGER;
        Color upColor = new Color(theme.getFirstColor());
        Color downColor = new Color(theme.getSecondColor());
        if (this.hudColor.is("\u041e\u0431\u044b\u0447\u043d\u044b\u0439")) {
            RenderUtil.drawRoundedRect(matrices, posX, posY, animatedWidth, (float)(headerHeight + 1), new Vector4f(3.0f, 0.0f, 0.0f, 3.0f), ColorUtil.hud_color);
        } else {
            int left = ColorUtil.gradient(10, 90, upColor.getRGB(), downColor.getRGB());
            int right = ColorUtil.gradient(10, 0, upColor.getRGB(), downColor.getRGB());
            int top = ColorUtil.gradient(10, 180, upColor.getRGB(), downColor.getRGB());
            int bottom = ColorUtil.gradient(10, 270, upColor.getRGB(), downColor.getRGB());
            boolean leftToRight = this.gradientType.is("\u0421\u043b\u0435\u0432\u0430 \u043d\u0430\u043f\u0440\u0430\u0432\u043e");
            int c1 = leftToRight ? ColorUtil.hud_color : left;
            int c2 = leftToRight ? ColorUtil.hud_color : right;
            int c3 = leftToRight ? right : ColorUtil.hud_color;
            int c4 = leftToRight ? left : ColorUtil.hud_color;
            RenderUtil.rectRGB(matrices, posX, posY, animatedWidth, (float)(headerHeight + 1), this.corner, c1, c2, c3, c4);
        }
        RenderUtil.drawTexture(matrices, "images/hud/keybinds.png", posX + animatedWidth - 17.0f, posY + 4.5f, 11.0f, 11.0f, 0.0f, Color.white.getRGB());
        FontUtils.durman[15].drawLeftAligned(matrices, "KeyBinds", posX + 10.0f, posY + 5.0f, -1);
        RenderUtil.drawRoundedRect(matrices, posX, posY + (float)headerHeight - 1.0f, animatedWidth, this.keybindsHeightDynamic + 6.0f, new Vector4f(0.0f, 3.0f, 3.0f, 0.0f), new Color(22, 22, 22, alpha).getRGB());
        Scissor.push();
        Scissor.setFromComponentCoordinates(posX, posY, animatedWidth, (float)headerHeight + this.keybindsHeightDynamic + (float)padding / 2.0f + 5.0f);
        float yOffset = posY + (float)headerHeight + (float)padding - 1.0f;
        for (Function f : Manager.FUNCTION_MANAGER.getFunctions()) {
            if (f.bind != 0 && f.state) {
                String bindKey = this.getShortKey(ClientManager.getKey(f.bind));
                float bindWidth = font.getWidth(bindKey);
                font.drawLeftAligned(matrices, f.name, posX + (float)padding + 2.0f, yOffset, -1);
                RenderUtil.drawRoundedRect(matrices, posX + animatedWidth - bindWidth - (float)padding - 6.0f, yOffset - 1.0f, bindWidth + 8.0f, 10.0f, 2.0f, ColorUtil.hud_color);
                font.drawLeftAligned(matrices, bindKey, posX + animatedWidth - bindWidth - (float)padding - 2.0f, yOffset - 0.3f, -1);
                yOffset += (float)lineHeight;
                ++index;
            }
            for (Setting setting : f.getSettings()) {
                BindBooleanSetting bindSetting;
                if (!(setting instanceof BindBooleanSetting) || !(bindSetting = (BindBooleanSetting)setting).isVisible() || bindSetting.getBindKey() == 0 || !bindSetting.get()) continue;
                String bindKey = this.getShortKey(ClientManager.getKey(bindSetting.getBindKey()));
                float bindWidth = font.getWidth(bindKey);
                font.drawLeftAligned(matrices, bindSetting.getName(), posX + (float)padding + 2.0f, yOffset, -1);
                RenderUtil.drawRoundedRect(matrices, posX + animatedWidth - bindWidth - (float)padding - 6.0f, yOffset - 1.0f, bindWidth + 8.0f, 10.0f, 2.0f, ColorUtil.hud_color);
                font.drawLeftAligned(matrices, bindKey, posX + animatedWidth - bindWidth - (float)padding - 2.0f, yOffset - 0.3f, -1);
                yOffset += (float)lineHeight;
                ++index;
            }
        }
        Scissor.unset();
        Scissor.pop();
        this.activeModules = index;
        this.keybindsDrag.setWidth(animatedWidth);
        this.keybindsDrag.setHeight(totalHeight + 5.0f);
    }

    private String getShortKey(String key) {
        if (key == null) {
            return "";
        }
        String bindText = key.toUpperCase();
        return bindText.length() > 6 ? bindText.substring(0, 6) + "\u2026" : bindText;
    }

    public class_1309 getTarget(class_1309 nullTarget) {
        class_1309 target = nullTarget;
        if (Manager.FUNCTION_MANAGER.attackAura.target instanceof class_1309) {
            target = Manager.FUNCTION_MANAGER.attackAura.target;
            this.tHudAnimation.setDirection(class_2350.class_2352.field_11056);
        } else if (this.visibleCrosshair.get() && HUD.mc.field_1765 instanceof class_3966) {
            class_1297 aimed = ((class_3966)HUD.mc.field_1765).method_17782();
            if (aimed instanceof class_1309) {
                target = (class_1309)aimed;
                this.tHudAnimation.setDirection(class_2350.class_2352.field_11056);
            } else {
                this.tHudAnimation.setDirection(class_2350.class_2352.field_11060);
            }
        } else if (HUD.mc.field_1755 instanceof class_408) {
            target = HUD.mc.field_1724;
            this.tHudAnimation.setDirection(class_2350.class_2352.field_11056);
        } else {
            this.tHudAnimation.setDirection(class_2350.class_2352.field_11060);
        }
        return target;
    }

    private String repairString(String input) {
        StringBuilder sb = new StringBuilder(input.length());
        for (char c : input.toCharArray()) {
            if (c >= '\uff01' && c <= '\uff5e') {
                sb.append((char)(c - 65248));
                continue;
            }
            sb.append(c);
        }
        return sb.toString();
    }

    @Override
    public void onDisable() {
        this.staffPlayers.clear();
        this.addedPlayers.clear();
    }

    private String processName(String original) {
        if (original.length() > 12 || original.matches(".*\\d.*")) {
            return original.substring(0, Math.min((int)9, (int)original.length())) + "...";
        }
        return original;
    }

    private int getStatusColor(StaffPlayer.Status status) {
        switch (status.ordinal()) {
            case 1: {
                return Color.ORANGE.getRGB();
            }
            case 2: {
                return Color.YELLOW.getRGB();
            }
            case 3: {
                return Color.RED.getRGB();
            }
        }
        return Color.GREEN.getRGB();
    }

    private String formatCooldownTime(float seconds) {
        int totalSeconds = (int)Math.floor((double)seconds);
        int minutes = totalSeconds / 60;
        int secs = totalSeconds % 60;
        if (minutes > 0) {
            if (secs > 0) {
                return String.format((String)"%d\u043c %02d\u0441", (Object[])new Object[]{minutes, secs});
            }
            return String.format((String)"%d\u043c", (Object[])new Object[]{minutes});
        }
        return String.format((String)"%d\u0441", (Object[])new Object[]{secs});
    }

    static {
        HashMap tmp = new HashMap(16);
        tmp.put((Object)class_1802.field_8634, (Object)"\u042d\u043d\u0434\u0435\u0440-\u0436\u0435\u043c\u0447\u044e\u0433");
        tmp.put((Object)class_1802.field_8233, (Object)"\u0425\u043e\u0440\u0443\u0441");
        tmp.put((Object)class_1802.field_8639, (Object)"\u0424\u0435\u0439\u0440\u0432\u0435\u0440\u043a");
        tmp.put((Object)class_1802.field_8255, (Object)"\u0429\u0438\u0442");
        tmp.put((Object)class_1802.field_8463, (Object)"\u0417\u043e\u043b\u043e\u0442\u043e\u0435 \u044f\u0431\u043b\u043e\u043a\u043e");
        tmp.put((Object)class_1802.field_8367, (Object)"\u0427\u0430\u0440\u043a\u0430");
        tmp.put((Object)class_1802.field_8288, (Object)"\u0422\u043e\u0442\u0435\u043c");
        tmp.put((Object)class_1802.field_8543, (Object)"\u0421\u043d\u0435\u0436\u043e\u043a");
        tmp.put((Object)class_1802.field_8551, (Object)"\u041f\u043b\u0430\u0441\u0442");
        tmp.put((Object)class_1802.field_8449, (Object)"\u0414\u0435\u0437\u043e\u0440\u0438\u0435\u043d\u0442\u0430\u0446\u0438\u044f");
        tmp.put((Object)class_1802.field_22021, (Object)"\u0422\u0440\u0430\u043f\u043a\u0430");
        tmp.put((Object)class_1802.field_8287, (Object)"\u041f\u0443\u0437\u044b\u0440\u0451\u043a \u043e\u043f\u044b\u0442\u0430");
        tmp.put((Object)class_1802.field_8614, (Object)"\u0410\u0443\u0440\u0430");
        ITEM_NAMES = Collections.unmodifiableMap((Map)tmp);
    }

    public class StaffPlayer {
        private final String name;
        private final class_2561 prefix;
        private Status status;
        private final long joinTime;
        private class_1934 gameMode;
        private boolean isOnPlayerList;
        private final UUID uuid;

        public StaffPlayer(HUD this$0, String name, @Nullable class_2561 prefix, UUID uuid) {
            this.name = name;
            this.prefix = prefix;
            this.uuid = uuid;
            this.joinTime = System.currentTimeMillis();
            this.updateStatus();
        }

        public void updateStatus() {
            class_640 entry;
            if (IMinecraft.mc == null || IMinecraft.mc.field_1687 == null || IMinecraft.mc.method_1562() == null) {
                this.status = Status.VANISHED;
                this.isOnPlayerList = false;
                this.gameMode = null;
                return;
            }
            entry = null;
            if (this.uuid != null) {
                for (class_640 e : IMinecraft.mc.method_1562().method_2880()) {
                    if (!this.uuid.equals((Object)e.method_2966().getId())) continue;
                    entry = e;
                    break;
                }
            } else {
                for (class_640 e : IMinecraft.mc.method_1562().method_2880()) {
                    if (e.method_2966() == null || e.method_2966().getName() == null || !e.method_2966().getName().equalsIgnoreCase(this.name)) continue;
                    entry = e;
                    break;
                }
            }
            this.isOnPlayerList = entry != null;
            this.gameMode = entry != null ? entry.method_2958() : null;
            boolean entityLoaded = false;
            if (entry != null) {
                class_1657 loaded = IMinecraft.mc.field_1687.method_18470(entry.method_2966().getId());
                boolean bl = entityLoaded = loaded != null;
            }
            this.status = !this.isOnPlayerList ? Status.VANISHED : (this.gameMode == class_1934.field_9219 ? Status.SPEC : (entityLoaded ? Status.NEAR : Status.NONE));
        }

        public String getName() {
            return this.name;
        }

        public class_2561 getPrefix() {
            return this.prefix;
        }

        public Status getStatus() {
            return this.status;
        }

        public long getJoinTime() {
            return this.joinTime;
        }

        public class_1934 getGameMode() {
            return this.gameMode;
        }

        public boolean isOnPlayerList() {
            return this.isOnPlayerList;
        }

        public UUID getUuid() {
            return this.uuid;
        }

        public static final class Status
        extends Enum<Status> {
            public static final /* enum */ Status NONE = new Status("\u00a72[ON]");
            public static final /* enum */ Status NEAR = new Status("\u00a76[N]");
            public static final /* enum */ Status SPEC = new Status("\u00a7e[GM3]");
            public static final /* enum */ Status VANISHED = new Status("\u00a7c[V]");
            final String string;
            private static final /* synthetic */ Status[] $VALUES;

            public static Status[] values() {
                return (Status[])$VALUES.clone();
            }

            public static Status valueOf(String name) {
                return (Status)Enum.valueOf(Status.class, (String)name);
            }

            private Status(String string2) {
                this.string = string2;
            }

            public String getString() {
                return this.string;
            }

            private static /* synthetic */ Status[] $values() {
                return new Status[]{NONE, NEAR, SPEC, VANISHED};
            }

            static {
                $VALUES = Status.$values();
            }
        }

    }

}

