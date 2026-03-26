/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  it.unimi.dsi.fastutil.objects.Object2IntMap
 *  it.unimi.dsi.fastutil.objects.Object2IntMap$Entry
 *  java.awt.Color
 *  java.lang.Boolean
 *  java.lang.Iterable
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.invoke.StringConcatFactory
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.List
 *  java.util.Map
 *  java.util.Set
 *  java.util.UUID
 *  java.util.function.Consumer
 *  java.util.function.Predicate
 *  java.util.function.Supplier
 *  java.util.stream.Stream
 *  net.minecraft.class_1041
 *  net.minecraft.class_1074
 *  net.minecraft.class_124
 *  net.minecraft.class_1291
 *  net.minecraft.class_1293
 *  net.minecraft.class_1297
 *  net.minecraft.class_1542
 *  net.minecraft.class_1657
 *  net.minecraft.class_1739
 *  net.minecraft.class_1747
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_1802
 *  net.minecraft.class_1809
 *  net.minecraft.class_1887
 *  net.minecraft.class_2248
 *  net.minecraft.class_2480
 *  net.minecraft.class_2561
 *  net.minecraft.class_268
 *  net.minecraft.class_2960
 *  net.minecraft.class_310
 *  net.minecraft.class_315
 *  net.minecraft.class_327
 *  net.minecraft.class_327$class_6415
 *  net.minecraft.class_332
 *  net.minecraft.class_4587
 *  net.minecraft.class_4587$class_4665
 *  net.minecraft.class_4597
 *  net.minecraft.class_4597$class_4598
 *  net.minecraft.class_4599
 *  net.minecraft.class_5250
 *  net.minecraft.class_5348
 *  net.minecraft.class_5498
 *  net.minecraft.class_6880
 *  net.minecraft.class_742
 *  net.minecraft.class_746
 *  net.minecraft.class_9288
 *  net.minecraft.class_9304
 *  net.minecraft.class_9331
 *  net.minecraft.class_9334
 *  net.minecraft.class_9779
 *  org.joml.Matrix4f
 *  org.joml.Vector3d
 */
package ru.levin.modules.render;

import com.mojang.authlib.GameProfile;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import java.awt.Color;
import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;
import net.minecraft.class_1041;
import net.minecraft.class_1074;
import net.minecraft.class_124;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1297;
import net.minecraft.class_1542;
import net.minecraft.class_1657;
import net.minecraft.class_1739;
import net.minecraft.class_1747;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1809;
import net.minecraft.class_1887;
import net.minecraft.class_2248;
import net.minecraft.class_2480;
import net.minecraft.class_2561;
import net.minecraft.class_268;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_4599;
import net.minecraft.class_5250;
import net.minecraft.class_5348;
import net.minecraft.class_5498;
import net.minecraft.class_6880;
import net.minecraft.class_742;
import net.minecraft.class_746;
import net.minecraft.class_9288;
import net.minecraft.class_9304;
import net.minecraft.class_9331;
import net.minecraft.class_9334;
import net.minecraft.class_9779;
import org.joml.Matrix4f;
import org.joml.Vector3d;
import ru.levin.events.Event;
import ru.levin.events.impl.render.EventRender2D;
import ru.levin.manager.Manager;
import ru.levin.manager.SyncManager;
import ru.levin.manager.fontManager.FontUtils;
import ru.levin.manager.fontManager.RenderFonts;
import ru.levin.manager.friendManager.FriendManager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.Type;
import ru.levin.modules.misc.Globals;
import ru.levin.modules.misc.NameProtect;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.MultiSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.util.render.RenderAddon;
import ru.levin.util.render.RenderUtil;
import ru.levin.util.render.providers.ResourceProvider;
import ru.levin.util.vector.EntityPosition;
import ru.levin.util.vector.VectorUtil;

@FunctionAnnotation(name="NameTags", desc="\u041d\u0435\u0439\u043c \u0442\u0430\u0433\u0438", type=Type.Render)
public class NameTags
extends Function {
    public final MultiSetting tags = new MultiSetting("\u042d\u043d\u0442\u0438\u0442\u0438", (Collection<String>)Arrays.asList((Object[])new String[]{"\u0418\u0433\u0440\u043e\u043a\u0438"}), new String[]{"\u0418\u0433\u0440\u043e\u043a\u0438", "\u041f\u0440\u0435\u0434\u043c\u0435\u0442\u044b \u043d\u0430 \u0437\u0435\u043c\u043b\u0435"});
    private final BooleanSetting armorRender = new BooleanSetting("\u041f\u043e\u043a\u0430\u0437\u044b\u0432\u0430\u0442\u044c \u043f\u0440\u0435\u0434\u043c\u0435\u0442\u044b", true, (Supplier<Boolean>)((Supplier)() -> this.tags.get("\u0418\u0433\u0440\u043e\u043a\u0438")));
    private final BooleanSetting effectRender = new BooleanSetting("\u041f\u043e\u043a\u0430\u0437\u044b\u0432\u0430\u0442\u044c \u044d\u0444\u0444\u0435\u043a\u0442\u044b", true, (Supplier<Boolean>)((Supplier)() -> this.tags.get("\u0418\u0433\u0440\u043e\u043a\u0438")));
    private final BooleanSetting enchantRender = new BooleanSetting("\u041f\u043e\u043a\u0430\u0437\u044b\u0432\u0430\u0442\u044c \u0447\u0430\u0440\u044b", true, (Supplier<Boolean>)((Supplier)() -> this.tags.get("\u0418\u0433\u0440\u043e\u043a\u0438")));
    private final BooleanSetting sphereRender = new BooleanSetting("\u041f\u043e\u043a\u0430\u0437\u044b\u0432\u0430\u0442\u044c \u0428\u0430\u0440\u044b/\u0422\u0430\u043b\u0438\u0441\u043c\u0430\u043d\u044b", true, (Supplier<Boolean>)((Supplier)() -> this.tags.get("\u0418\u0433\u0440\u043e\u043a\u0438")));
    private final BooleanSetting shulkerCheck = new BooleanSetting("\u041f\u043e\u043a\u0430\u0437\u044b\u0432\u0430\u0442\u044c \u0441\u043e\u0434\u0435\u0440\u0436\u0438\u043c\u043e\u0435 \u0448\u0430\u043b\u043a\u0435\u0440\u043e\u0432", true, (Supplier<Boolean>)((Supplier)() -> this.tags.get("\u041f\u0440\u0435\u0434\u043c\u0435\u0442\u044b \u043d\u0430 \u0437\u0435\u043c\u043b\u0435")));
    private static final int BG_COLOR = new Color(30, 30, 30, 150).getRGB();
    private static final Set<String> IMPORTANT_ENCHANTS = Set.of((Object[])new String[]{"Protection", "\u0417\u0430\u0449\u0438\u0442\u0430", "Unbreaking", "\u041f\u0440\u043e\u0447\u043d\u043e\u0441\u0442\u044c", "Looting", "\u0414\u043e\u0431\u044b\u0447\u0430", "Fortune", "\u0423\u0434\u0430\u0447\u0430", "Efficiency", "\u042d\u0444\u0444\u0435\u043a\u0442\u0438\u0432\u043d\u043e\u0441\u0442\u044c", "Power", "\u0421\u0438\u043b\u0430", "Feather Falling", "\u041d\u0435\u0432\u0435\u0441\u043e\u043c\u043e\u0441\u0442\u044c", "Thorns", "\u0428\u0438\u043f\u044b", "Silk Touch", "\u0428\u0451\u043b\u043a\u043e\u0432\u043e\u0435 \u043a\u0430\u0441\u0430\u043d\u0438\u0435", "Respiration", "\u041f\u043e\u0434\u0432\u043e\u0434\u043d\u043e\u0435 \u0434\u044b\u0445\u0430\u043d\u0438\u0435", "Mending", "\u041f\u043e\u0447\u0438\u043d\u043a\u0430", "Knockback", "\u041e\u0442\u0434\u0430\u0447\u0430", "Curse of Vanishing", "\u041f\u0440\u043e\u043a\u043b\u044f\u0442\u0438\u0435 \u0443\u0442\u0440\u0430\u0442\u044b"});

    public NameTags() {
        this.addSettings(this.tags, this.armorRender, this.effectRender, this.enchantRender, this.sphereRender, this.shulkerCheck);
    }

    @Override
    public void onEvent(Event event) {
        if (event instanceof EventRender2D) {
            EventRender2D e = (EventRender2D)event;
            if (this.tags.get("\u0418\u0433\u0440\u043e\u043a\u0438")) {
                this.renderPlayers(e);
            }
            if (this.tags.get("\u041f\u0440\u0435\u0434\u043c\u0435\u0442\u044b \u043d\u0430 \u0437\u0435\u043c\u043b\u0435")) {
                this.renderItems(e);
            }
        }
    }

    private void renderPlayers(EventRender2D e) {
        int screenW = mc.method_22683().method_4486();
        int screenH = mc.method_22683().method_4502();
        float tickDelta = e.getDeltatick().method_60637(true);
        class_4587 matrixStack = e.getMatrixStack();
        for (class_1657 player : Manager.SYNC_MANAGER.getPlayers()) {
            class_2561 customName;
            class_1799 offHand;
            if (player == null || player instanceof class_746 && NameTags.mc.field_1690.method_31044().method_31034()) continue;
            Vector3d vec = VectorUtil.toScreen(EntityPosition.get((class_1297)player, 2.0f, tickDelta));
            if (vec.z < 0.0 || vec.x < 0.0 || vec.x > (double)screenW || vec.y < 0.0 || vec.y > (double)screenH) continue;
            boolean isClientUser = Manager.FUNCTION_MANAGER.globals.isClientUserCache.containsKey((Object)player.method_5667());
            String friendPrefix = Manager.FRIEND_MANAGER.isFriend(player.method_5477().getString()) ? String.valueOf((Object)class_124.field_1080) + "[" + String.valueOf((Object)class_124.field_1060) + "F" + String.valueOf((Object)class_124.field_1080) + "] " : "";
            float health = player.method_6032() + player.method_6067();
            String hpText = String.valueOf((Object)class_124.field_1080) + " [" + (String)(health < 300.0f ? StringConcatFactory.makeConcatWithConstants(new Object[]{"\u0001\u0001"}, (String)class_124.field_1061.toString(), (int)((int)health)) : StringConcatFactory.makeConcatWithConstants(new Object[]{"\u0001Unknown"}, (String)String.valueOf((Object)class_124.field_1061))) + String.valueOf((Object)class_124.field_1080) + "]" + String.valueOf((Object)class_124.field_1070);
            String name = Manager.FUNCTION_MANAGER.nameProtect.getProtectedName(player.method_7334().getName());
            class_5250 prefix = player.method_5781() != null ? player.method_5781().method_1144() : class_2561.method_43470((String)"");
            class_2561 itemText = null;
            if (this.sphereRender.get() && !(offHand = player.method_6079()).method_7960() && (offHand.method_7909() == class_1802.field_8288 || offHand.method_7909() instanceof class_1809) && (customName = offHand.method_65130()) != null) {
                itemText = customName;
            }
            float iconWidth = isClientUser ? 12.0f : 0.0f;
            float friendWidth = (float)NameTags.mc.field_1772.method_27525((class_5348)class_2561.method_43470((String)friendPrefix)) * 0.7f;
            float prefixWidth = (float)NameTags.mc.field_1772.method_27525((class_5348)prefix) * 0.7f;
            float nameHpWidth = FontUtils.durman[13].getWidth(name + hpText);
            float itemWidth = itemText != null ? (float)NameTags.mc.field_1772.method_27525((class_5348)itemText) * 0.7f + 3.0f : 0.0f;
            float totalWidth = iconWidth + friendWidth + prefixWidth + nameHpWidth + itemWidth;
            float x = (float)vec.x - (totalWidth + 8.0f) / 2.0f;
            float y = (float)vec.y - 14.0f - 1.0f;
            RenderUtil.drawRoundedRect(matrixStack, x, y, totalWidth + 8.0f, 12.0f, 1.5f, BG_COLOR);
            class_4587 matrices = e.getDrawContext().method_51448();
            matrices.method_22903();
            matrices.method_46416(x + 4.0f, y + 3.2f, 0.0f);
            matrices.method_22905(0.7f, 0.7f, 1.0f);
            int dx = 0;
            if (isClientUser) {
                RenderUtil.drawTexture(matrices, "images/hud/tags.png", dx, -2.0f, 12.0f, 12.0f, 0.0f, Color.white.getRGB());
                dx = (int)((float)dx + (iconWidth / 0.7f + 2.0f));
            }
            if (!friendPrefix.isEmpty()) {
                NameTags.mc.field_1772.method_27522((class_2561)class_2561.method_43470((String)friendPrefix), (float)dx, 0.0f, -1, false, matrices.method_23760().method_23761(), (class_4597)mc.method_22940().method_23000(), class_327.class_6415.field_33993, 0, 15728880);
                dx = (int)((float)dx + friendWidth / 0.7f);
            }
            NameTags.mc.field_1772.method_27522((class_2561)prefix, (float)dx, 0.0f, -1, false, matrices.method_23760().method_23761(), (class_4597)mc.method_22940().method_23000(), class_327.class_6415.field_33993, 0, 15728880);
            dx = (int)((float)dx + prefixWidth / 0.7f);
            matrices.method_22909();
            FontUtils.durman[13].drawLeftAligned(matrixStack, name + hpText, x + 4.0f + iconWidth + friendWidth + prefixWidth, y + 1.8f, -1);
            if (itemText != null) {
                matrices.method_22903();
                matrices.method_46416(x + 4.0f + iconWidth + friendWidth + prefixWidth + nameHpWidth + 3.0f, y + 3.5f, 0.0f);
                matrices.method_22905(0.7f, 0.7f, 1.0f);
                NameTags.mc.field_1772.method_27522(itemText, 0.0f, 0.0f, -1, false, matrices.method_23760().method_23761(), (class_4597)mc.method_22940().method_23000(), class_327.class_6415.field_33993, 0, 15728880);
                matrices.method_22909();
            }
            if (this.effectRender.get()) {
                this.renderEffect(e, player);
            }
            if (!this.armorRender.get()) continue;
            this.renderPlayerItems(e, x + 5.0f, y, player);
        }
    }

    private void renderEffect(EventRender2D e, class_1657 player) {
        Vector3d footPos = VectorUtil.toScreen(EntityPosition.get((class_1297)player, 0.0f, e.getDeltatick().method_60637(true)));
        if (footPos.z < 0.0) {
            return;
        }
        int offsetY = 5;
        for (class_1293 effect : player.method_6026()) {
            String name = class_1074.method_4662((String)((class_1291)effect.method_5579().comp_349()).method_5560().getString(), (Object[])new Object[0]);
            int lvl = effect.method_5578() + 1;
            int sec = effect.method_5584() / 20;
            String text = String.valueOf((Object)class_124.field_1068) + name + (String)(lvl > 1 ? StringConcatFactory.makeConcatWithConstants(new Object[]{" \u0001"}, (int)lvl) : "") + String.valueOf((Object)class_124.field_1068) + " | " + sec / 60 + ":" + String.format((String)"%02d", (Object[])new Object[]{sec % 60});
            FontUtils.durman[14].centeredDraw(e.getDrawContext().method_51448(), text, (float)footPos.x, (float)footPos.y + (float)offsetY, Color.white.getRGB());
            offsetY += 9;
        }
    }

    private void renderPlayerItems(EventRender2D e, float x, float y, class_1657 player) {
        ArrayList stacks = new ArrayList(6);
        stacks.add((Object)player.method_6047());
        player.method_5661().forEach(((List)stacks)::add);
        stacks.add((Object)player.method_6079());
        stacks.removeIf(i -> i.method_7960() || i.method_7909() instanceof class_1739);
        float offset = 0.0f;
        for (class_1799 stack : stacks) {
            RenderAddon.renderItem(e.getDrawContext(), stack, x + offset - 3.0f, y - 18.0f, 0.8f, true);
            if (this.enchantRender.get() && !stack.method_58657().method_57543()) {
                ArrayList enchantments = new ArrayList((Collection)stack.method_58657().method_57539());
                enchantments.removeIf(entry -> {
                    class_2561 name = class_1887.method_8179((class_6880)((class_6880)entry.getKey()), (int)entry.getIntValue());
                    String full = name.getString();
                    return IMPORTANT_ENCHANTS.stream().noneMatch(((String)full)::contains);
                });
                if (!enchantments.isEmpty()) {
                    int totalHeight = enchantments.size() * 8;
                    int startY = (int)(y - 18.0f - (float)totalHeight);
                    class_4587 matrices = e.getMatrixStack();
                    for (Object2IntMap.Entry entry2 : enchantments) {
                        class_6880 regEntry = (class_6880)entry2.getKey();
                        int level = entry2.getIntValue();
                        class_2561 enchantText = class_1887.method_8179((class_6880)regEntry, (int)level);
                        String display = this.getShortName(enchantText, level);
                        matrices.method_22903();
                        matrices.method_46416(x + offset, (float)startY, 0.0f);
                        matrices.method_22905(0.7f, 0.7f, 1.0f);
                        FontUtils.durman[14].drawLeftAligned(e.getDrawContext().method_51448(), display, 0.0f, 0.0f, Color.white.getRGB());
                        matrices.method_22909();
                        startY += 8;
                    }
                }
            }
            offset += 15.0f;
        }
    }

    private String getShortName(class_2561 description, int level) {
        String shortName;
        String full = description.getString();
        String[] words = full.split(" ");
        if (words.length == 1) {
            shortName = words[0].substring(0, Math.min((int)2, (int)words[0].length())).toUpperCase();
        } else {
            shortName = "";
            for (String w : words) {
                if (w.isEmpty()) continue;
                shortName = shortName + w.charAt(0);
            }
            shortName = shortName.toUpperCase();
        }
        return shortName + " " + level;
    }

    private void renderItems(EventRender2D e) {
        float tickDelta = e.getDeltatick().method_60637(true);
        int screenW = mc.method_22683().method_4486();
        int screenH = mc.method_22683().method_4502();
        for (class_1297 entity : Manager.SYNC_MANAGER.getEntities()) {
            class_1747 bi;
            if (!(entity instanceof class_1542)) continue;
            class_1542 itemEntity = (class_1542)entity;
            class_1799 stack = itemEntity.method_6983();
            class_1792 item = stack.method_7909();
            if (item instanceof class_1747 && (bi = (class_1747)item).method_7711() instanceof class_2480) {
                Vector3d vec = VectorUtil.toScreen(EntityPosition.get(entity, 0.6f, tickDelta));
                if (vec.z < 0.0 || vec.x < 0.0 || vec.x > (double)screenW || vec.y < 0.0 || vec.y > (double)screenH) continue;
                int offsetX = (int)vec.x;
                int offsetY = (int)vec.y;
                this.renderShulkerToolTip(e.getDrawContext(), offsetX, offsetY, stack);
            }
            Vector3d vec = VectorUtil.toScreen(EntityPosition.get(entity, 0.6f, tickDelta));
            if (vec.z < 0.0 || vec.x < 0.0 || vec.x > (double)screenW || vec.y < 0.0 || vec.y > (double)screenH) continue;
            String name = itemEntity.method_5477().getString();
            int count = stack.method_7947();
            if (count > 1) {
                name = name + " [x" + String.valueOf((Object)class_124.field_1061) + count + String.valueOf((Object)class_124.field_1068) + "]";
            }
            float width = FontUtils.sf_bold[15].getWidth(name);
            float height = FontUtils.sf_bold[15].getHeight();
            float x = (float)vec.x - width / 2.0f - 3.0f;
            float y = (float)vec.y;
            RenderUtil.drawRoundedRect(e.getMatrixStack(), x, y, width + 6.0f, height + 2.0f, 1.5f, BG_COLOR);
            FontUtils.sf_bold[15].centeredDraw(e.getDrawContext().method_51448(), name, (float)vec.x, y + 0.3f, Color.WHITE.getRGB());
        }
    }

    public boolean renderShulkerToolTip(class_332 context, int offsetX, int offsetY, class_1799 stack) {
        class_9288 compoundTag = (class_9288)stack.method_57824(class_9334.field_49622);
        if (compoundTag == null || compoundTag.method_58114().method_7960()) {
            return false;
        }
        this.draw(context, (List<class_1799>)compoundTag.method_57489().toList(), offsetX, offsetY);
        return true;
    }

    private void draw(class_332 context, List<class_1799> itemStacks, int offsetX, int offsetY) {
        int columns = 9;
        int rows = 3;
        float itemSize = 16.0f;
        float spacing = 0.1f;
        int paddingX = 8;
        int paddingY = 7;
        int bgWidth = 160;
        int bgHeight = 62;
        RenderUtil.drawTexture(context.method_51448(), (Object)ResourceProvider.container, (offsetX += 8) - 8, (offsetY -= 75) - 7, bgWidth, bgHeight, 0.0f, -1);
        for (int index = 0; index < itemStacks.size(); ++index) {
            int row = index / 9;
            int col = index % 9;
            float x = (float)offsetX + (float)col * 16.1f;
            float y = (float)offsetY + (float)row * 16.1f;
            RenderAddon.renderItem(context, (class_1799)itemStacks.get(index), x, y, 0.85f, true);
        }
    }
}

