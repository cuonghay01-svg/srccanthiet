/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  com.mojang.blaze3d.systems.RenderSystem
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.Optional
 *  java.util.UUID
 *  java.util.function.Consumer
 *  java.util.function.Function
 *  java.util.function.Predicate
 *  net.minecraft.class_10017
 *  net.minecraft.class_10042
 *  net.minecraft.class_10156
 *  net.minecraft.class_1297
 *  net.minecraft.class_1309
 *  net.minecraft.class_1657
 *  net.minecraft.class_1739
 *  net.minecraft.class_1792
 *  net.minecraft.class_1799
 *  net.minecraft.class_243
 *  net.minecraft.class_284
 *  net.minecraft.class_287
 *  net.minecraft.class_290
 *  net.minecraft.class_293
 *  net.minecraft.class_293$class_5596
 *  net.minecraft.class_2960
 *  net.minecraft.class_310
 *  net.minecraft.class_327
 *  net.minecraft.class_332
 *  net.minecraft.class_4184
 *  net.minecraft.class_4587
 *  net.minecraft.class_4587$class_4665
 *  net.minecraft.class_4588
 *  net.minecraft.class_4597
 *  net.minecraft.class_4597$class_4598
 *  net.minecraft.class_4599
 *  net.minecraft.class_5944
 *  net.minecraft.class_634
 *  net.minecraft.class_638
 *  net.minecraft.class_640
 *  net.minecraft.class_742
 *  net.minecraft.class_746
 *  net.minecraft.class_8685
 *  net.minecraft.class_897
 *  net.minecraft.class_898
 *  net.minecraft.class_922
 *  net.minecraft.class_9779
 *  org.joml.Matrix4f
 */
package ru.levin.util.render;

import com.mojang.authlib.GameProfile;
import com.mojang.blaze3d.systems.RenderSystem;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.class_10017;
import net.minecraft.class_10042;
import net.minecraft.class_10156;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1739;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_243;
import net.minecraft.class_284;
import net.minecraft.class_287;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_4599;
import net.minecraft.class_5944;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_742;
import net.minecraft.class_746;
import net.minecraft.class_8685;
import net.minecraft.class_897;
import net.minecraft.class_898;
import net.minecraft.class_922;
import net.minecraft.class_9779;
import org.joml.Matrix4f;
import ru.levin.events.impl.render.EventRender3D;
import ru.levin.manager.IMinecraft;
import ru.levin.util.render.RenderUtil;
import ru.levin.util.render.providers.ResourceProvider;

public class RenderAddon
implements IMinecraft {
    private static class_742 fakePlayer;

    public static void renderFakePlayer(class_243 defensivePos, boolean fakelags, boolean isAccumulatingPackets, EventRender3D render) {
        class_897 rawRenderer;
        if (defensivePos == null || !fakelags || !isAccumulatingPackets) {
            return;
        }
        if (fakePlayer == null) {
            RenderAddon.createFakePlayer();
        }
        double x = defensivePos.field_1352;
        double y = defensivePos.field_1351;
        double z = defensivePos.field_1350;
        fakePlayer.method_30634(x, y, z);
        RenderAddon.fakePlayer.field_6014 = x;
        RenderAddon.fakePlayer.field_6036 = y;
        RenderAddon.fakePlayer.field_5969 = z;
        RenderAddon.fakePlayer.field_6038 = x;
        RenderAddon.fakePlayer.field_5971 = y;
        RenderAddon.fakePlayer.field_5989 = z;
        fakePlayer.method_36456(RenderAddon.mc.field_1724.method_36454());
        fakePlayer.method_36457(RenderAddon.mc.field_1724.method_36455());
        RenderAddon.fakePlayer.field_6241 = RenderAddon.mc.field_1724.field_6241;
        RenderAddon.fakePlayer.field_6283 = RenderAddon.mc.field_1724.field_6283;
        class_898 dispatcher = mc.method_1561();
        class_897 renderer = rawRenderer = dispatcher.method_3953((class_1297)fakePlayer);
        class_10017 state = renderer.method_55269();
        renderer.method_62354((class_1297)fakePlayer, state, render.getDeltatick().method_60637(true));
        class_4587 matrices = render.getMatrixStack();
        class_4597.class_4598 vertexConsumers = mc.method_22940().method_23000();
        matrices.method_22903();
        matrices.method_22904(state.field_53325 - dispatcher.field_4686.method_19326().field_1352, state.field_53326 - dispatcher.field_4686.method_19326().field_1351, state.field_53327 - dispatcher.field_4686.method_19326().field_1350);
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.setShaderColor((float)1.0f, (float)1.0f, (float)1.0f, (float)0.35f);
        renderer.method_3936(state, matrices, (class_4597)vertexConsumers, 15728880);
        RenderSystem.setShaderColor((float)1.0f, (float)1.0f, (float)1.0f, (float)1.0f);
        RenderSystem.disableBlend();
        vertexConsumers.method_22993();
        matrices.method_22909();
    }

    public static void sizeAnimation(class_4587 matrix, double width, double height, double scale) {
        matrix.method_22904(width, height, 0.0);
        matrix.method_22905((float)scale, (float)scale, (float)scale);
        matrix.method_22904(-width, -height, 0.0);
    }

    public static void renderItem(class_332 drawContext, class_1799 item, float x, float y, float size, boolean stackOverlay) {
        drawContext.method_51448().method_22903();
        drawContext.method_51448().method_46416(x, y, 0.0f);
        drawContext.method_51448().method_22905(size, size, 1.0f);
        drawContext.method_51427(item, 0, 0);
        if (stackOverlay) {
            drawContext.method_51431(RenderAddon.mc.field_1772, item, 0, 0);
        }
        drawContext.method_51448().method_22909();
    }

    public static void renderPlayerItems(class_332 e, float x, float y, class_1309 player, float scale, float offset) {
        ArrayList stacks = new ArrayList();
        stacks.add((Object)player.method_6047());
        player.method_5661().forEach(((List)stacks)::add);
        stacks.add((Object)player.method_6079());
        stacks.removeIf(i -> i.method_7909() instanceof class_1739 || i.method_7960());
        float offset2 = 0.0f;
        for (class_1799 stack : stacks) {
            e.method_51448().method_22903();
            e.method_51448().method_46416(x + offset2, y, 0.0f);
            e.method_51448().method_22905(scale, scale, 1.0f);
            e.method_51429(stack, 0, 0, 7, 0);
            e.method_51431(RenderAddon.mc.field_1772, stack, 0, 0);
            e.method_51448().method_22909();
            offset2 += offset;
        }
    }

    public static void drawHead(class_4587 matrix, class_1297 entity, float x, float y, float size, float round) {
        class_897 baseRenderer;
        if (!(entity instanceof class_1309)) {
            return;
        }
        class_1309 living = (class_1309)entity;
        int color = -1;
        if (living.field_6235 > 0) {
            float hurtPercent = (float)living.field_6235 / (float)living.field_6254;
            int red = 255;
            int green = (int)(255.0f * (1.0f - hurtPercent));
            int blue = (int)(255.0f * (1.0f - hurtPercent));
            color = -16777216 | red << 16 | green << 8 | blue;
        }
        class_2960 texture = null;
        if (entity instanceof class_1657) {
            class_1657 player = (class_1657)entity;
            class_640 entry = (class_640)Optional.ofNullable((Object)mc.method_1562()).map(handler -> handler.method_2871(player.method_5667())).orElse(null);
            if (entry != null) {
                texture = entry.method_52810().comp_1626();
            }
        }
        if (texture == null && (baseRenderer = mc.method_1561().method_3953((class_1297)living)) instanceof class_922) {
            class_922 renderer = (class_922)baseRenderer;
            class_10042 state = (class_10042)renderer.method_62425((class_1297)living, IMinecraft.tickCounter().method_60637(true));
            texture = renderer.method_3885(state);
        }
        if (texture != null) {
            RenderAddon.drawHeadInternal(matrix, texture, x, y, size, round, color);
        }
    }

    private static void drawHeadInternal(class_4587 matrix, class_2960 texture, float x, float y, float size, float rounding, int color) {
        RenderUtil.enableRender();
        class_5944 shader = RenderSystem.setShader((class_10156)ResourceProvider.TEXTURE_SHADER_KEY);
        RenderSystem.setShaderTexture((int)0, (class_2960)texture);
        shader.method_34582("Size").method_1255(size, size);
        shader.method_34582("Radius").method_35657(rounding, rounding, rounding, rounding);
        shader.method_34582("Smoothness").method_1251(1.0f);
        float u1 = 0.125f;
        float v1 = 0.125f;
        float u2 = 0.25f;
        float v2 = 0.25f;
        Matrix4f matrix4f = matrix.method_23760().method_23761();
        class_287 buffer = IMinecraft.tessellator().method_60827(class_293.class_5596.field_27382, class_290.field_1575);
        buffer.method_22918(matrix4f, x, y, 0.0f).method_22913(u1, v1).method_39415(color);
        buffer.method_22918(matrix4f, x + size, y, 0.0f).method_22913(u2, v1).method_39415(color);
        buffer.method_22918(matrix4f, x + size, y + size, 0.0f).method_22913(u2, v2).method_39415(color);
        buffer.method_22918(matrix4f, x, y + size, 0.0f).method_22913(u1, v2).method_39415(color);
        RenderUtil.render3D.endBuilding(buffer);
        RenderUtil.disableRender();
    }

    public static void drawStaffHead(class_4587 matrix, class_2960 texture, float x, float y, float size, float round) {
        if (texture != null) {
            RenderAddon.drawHeadInternal(matrix, texture, x, y, size, round, -1);
        }
    }

    private static void createFakePlayer() {
        if (RenderAddon.mc.field_1724 == null || RenderAddon.mc.field_1687 == null) {
            return;
        }
        fakePlayer = new class_742(RenderAddon.mc.field_1687, RenderAddon.mc.field_1724.method_7334()){

            public boolean method_7325() {
                return false;
            }

            public boolean method_7337() {
                return false;
            }
        };
        fakePlayer.method_5878((class_1297)RenderAddon.mc.field_1724);
        fakePlayer.method_23327(RenderAddon.mc.field_1724.method_23317(), RenderAddon.mc.field_1724.method_23318(), RenderAddon.mc.field_1724.method_23321());
        RenderAddon.fakePlayer.field_6241 = RenderAddon.mc.field_1724.field_6241;
        RenderAddon.fakePlayer.field_6283 = RenderAddon.mc.field_1724.field_6283;
    }

}

