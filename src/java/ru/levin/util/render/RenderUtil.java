/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.common.base.Supplier
 *  com.google.common.base.Suppliers
 *  com.mojang.blaze3d.platform.GlStateManager
 *  com.mojang.blaze3d.platform.GlStateManager$class_4534
 *  com.mojang.blaze3d.platform.GlStateManager$class_4535
 *  com.mojang.blaze3d.systems.RenderSystem
 *  java.lang.IllegalArgumentException
 *  java.lang.Object
 *  java.lang.String
 *  net.minecraft.class_10142
 *  net.minecraft.class_10156
 *  net.minecraft.class_1041
 *  net.minecraft.class_1044
 *  net.minecraft.class_1060
 *  net.minecraft.class_243
 *  net.minecraft.class_276
 *  net.minecraft.class_284
 *  net.minecraft.class_287
 *  net.minecraft.class_290
 *  net.minecraft.class_293
 *  net.minecraft.class_293$class_5596
 *  net.minecraft.class_2960
 *  net.minecraft.class_310
 *  net.minecraft.class_3532
 *  net.minecraft.class_4184
 *  net.minecraft.class_4587
 *  net.minecraft.class_4587$class_4665
 *  net.minecraft.class_4588
 *  net.minecraft.class_5944
 *  net.minecraft.class_6367
 *  net.minecraft.class_898
 *  org.joml.Matrix4f
 *  org.joml.Vector4f
 *  ru.levin.util.render.ColorRGBA
 *  ru.levin.util.render.RenderUtil$render3D
 *  ru.levin.util.shader.ShaderManager
 */
package ru.levin.util.render;

import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_10142;
import net.minecraft.class_10156;
import net.minecraft.class_1041;
import net.minecraft.class_1044;
import net.minecraft.class_1060;
import net.minecraft.class_243;
import net.minecraft.class_276;
import net.minecraft.class_284;
import net.minecraft.class_287;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_4588;
import net.minecraft.class_5944;
import net.minecraft.class_6367;
import net.minecraft.class_898;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import ru.levin.manager.IMinecraft;
import ru.levin.util.math.MathUtil;
import ru.levin.util.render.ColorRGBA;
import ru.levin.util.render.RenderUtil;
import ru.levin.util.render.providers.ResourceProvider;
import ru.levin.util.shader.ShaderManager;

/*
 * Exception performing whole class analysis ignored.
 */
public class RenderUtil
implements IMinecraft {
    private static final Supplier<class_6367> TEMP_FBO_SUPPLIER = Suppliers.memoize(() -> new class_6367(mc.method_22683().method_4489(), mc.method_22683().method_4506(), false));

    public RenderUtil() {
    }

    private static class_276 getMainFbo() {
        return mc.method_1522();
    }

    public static boolean isHovered(int mouseX, int mouseY, double x, double y, double width, double height) {
        return (double)mouseX > x && (double)mouseX < x + width && (double)mouseY > y && (double)mouseY < y + height;
    }

    public static boolean isInRegion(double mouseX, double mouseY, double x, double y, double width, double height) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }

    public static boolean isInRegion(int mouseX, int mouseY, int x, int y, int width, int height) {
        return mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height;
    }

    public static int injectAlpha(int color, int alpha) {
        alpha = class_3532.method_15340((int)alpha, (int)0, (int)255);
        return alpha << 24 | color & 16777215;
    }

    public static class_243 interpolatePos(float prevX, float prevY, float prevZ, float x, float y, float z) {
        class_243 camPos = RenderUtil.mc.method_1561().field_4686.method_19326();
        double delta = IMinecraft.tickCounter().method_60637(true);
        return new class_243(MathUtil.interpolate(prevX, x, delta) - camPos.field_1352, MathUtil.interpolate(prevY, y, delta) - camPos.field_1351, MathUtil.interpolate(prevZ, z, delta) - camPos.field_1350);
    }

    public static int applyOpacity(int color, float opacity) {
        opacity = class_3532.method_15363((float)opacity, (float)0.0f, (float)1.0f);
        int alpha = (int)((float)(color >>> 24 & 255) * opacity);
        return alpha << 24 | color & 16777215;
    }

    private static void setShaderUniforms(class_5944 shader, float width, float height, Vector4f radius, float smoothness) {
        shader.method_34582("Size").method_1255(width, height);
        shader.method_34582("Radius").method_35657(radius.x, radius.y, radius.z, radius.w);
        shader.method_34582("Smoothness").method_1251(smoothness);
    }

    private static void setShaderUniforms(class_5944 shader, float width, float height, float radius, float smoothness) {
        RenderUtil.setShaderUniforms(shader, width, height, new Vector4f(radius, radius, radius, radius), smoothness);
    }

    public static void drawRoundedRect(class_4587 matrices, float x, float y, float width, float height, float rounding, int color) {
        RenderUtil.drawRoundedRect(matrices, x, y, width, height, new Vector4f(rounding, rounding, rounding, rounding), color);
    }

    public static void drawRoundedRect(class_4587 matrices, float x, float y, float width, float height, Vector4f rounding, int color) {
        RenderUtil.enableRender();
        class_5944 shader = RenderSystem.setShader((class_10156)ResourceProvider.RECTANGLE_SHADER_KEY);
        RenderUtil.setShaderUniforms(shader, width, height, rounding, 1.0f);
        ShaderManager.vertexShader((class_4587)matrices, (float)x, (float)y, (float)width, (float)height, (int)color);
        RenderUtil.disableRender();
    }

    public static void rectRGB(class_4587 matrices, float x, float y, float width, float height, float rounding, int color1, int color2, int color3, int color4) {
        RenderUtil.rectRGB(matrices, x, y, width, height, new Vector4f(rounding, rounding, rounding, rounding), color1, color2, color3, color4);
    }

    public static void rectRGB(class_4587 matrices, float x, float y, float width, float height, Vector4f rounding, int color1, int color2, int color3, int color4) {
        RenderUtil.enableRender();
        class_5944 shader = RenderSystem.setShader((class_10156)ResourceProvider.RECTANGLE_SHADER_KEY);
        RenderUtil.setShaderUniforms(shader, width, height, rounding, 1.0f);
        ShaderManager.vertexShader((class_4587)matrices, (float)x, (float)y, (float)width, (float)height, (int)color1, (int)color2, (int)color3, (int)color4);
        RenderUtil.disableRender();
    }

    public static void drawRoundedBorder(class_4587 matrices, float x, float y, float width, float height, float rounding, float thickness, int color) {
        RenderUtil.drawRoundedBorder(matrices, x, y, width, height, new Vector4f(rounding, rounding, rounding, rounding), thickness, color);
    }

    public static void drawRoundedBorder(class_4587 matrices, float x, float y, float width, float height, Vector4f rounding, float thickness, int color) {
        RenderUtil.enableRender();
        class_5944 shader = RenderSystem.setShader((class_10156)ResourceProvider.RECTANGLE_BORDER_SHADER_KEY);
        shader.method_34582("Size").method_1255(width, height);
        shader.method_34582("Radius").method_35657(rounding.x, rounding.y, rounding.z, rounding.w);
        shader.method_34582("Thickness").method_1251(thickness);
        shader.method_34582("Smoothness").method_1251(1.0f);
        ShaderManager.vertexShader((class_4587)matrices, (float)x, (float)y, (float)width, (float)height, (int)color);
        RenderUtil.disableRender();
    }

    public static void drawBlur(class_4587 matrices, float x, float y, float width, float height, float rounding, float blurRadius, int color) {
        RenderUtil.drawBlur(matrices, x, y, width, height, new Vector4f(rounding, rounding, rounding, rounding), blurRadius, color);
    }

    public static void drawBlur(class_4587 matrices, float x, float y, float width, float height, Vector4f rounding, float blurRadius, int color) {
        class_6367 fbo = (class_6367)TEMP_FBO_SUPPLIER.get();
        class_276 mainFbo = RenderUtil.getMainFbo();
        if (fbo.field_1482 != mainFbo.field_1482 || fbo.field_1481 != mainFbo.field_1481) {
            fbo.method_1234(mainFbo.field_1482, mainFbo.field_1481);
        }
        RenderUtil.enableRender();
        fbo.method_1235(false);
        mainFbo.method_1237(fbo.field_1482, fbo.field_1481);
        mainFbo.method_1235(false);
        class_5944 shader = RenderSystem.setShader((class_10156)ResourceProvider.BLUR_SHADER_KEY);
        RenderSystem.setShaderTexture((int)0, (int)fbo.method_30277());
        shader.method_34582("Size").method_1255(width, height);
        shader.method_34582("Radius").method_35657(rounding.x, rounding.y, rounding.z, rounding.w);
        shader.method_34582("Smoothness").method_1251(1.0f);
        shader.method_34582("BlurRadius").method_1251(blurRadius);
        ShaderManager.vertexShader((class_4587)matrices, (float)x, (float)y, (float)width, (float)height, (int)color);
        RenderSystem.setShaderTexture((int)0, (int)0);
        RenderUtil.disableRender();
    }

    public static void drawLiquidRect(class_4587 matrices, float x, float y, float width, float height, Vector4f rounding, float cornerSmoothness, float fresnelPower, float fresnelAlpha, float baseAlpha, boolean fresnelInvert, float fresnelMix, float distortStrength, ColorRGBA color) {
        matrices.method_22903();
        Matrix4f matrix4f = matrices.method_23760().method_23761();
        class_276 screenFBO = mc.method_1522();
        int screenTexture = screenFBO.method_30277();
        class_5944 shader = RenderSystem.setShader((class_10156)ResourceProvider.GLASS_SHADER_KEY);
        class_287 builder = RenderSystem.renderThreadTesselator().method_60827(class_293.class_5596.field_27382, class_290.field_1575);
        shader.method_34582("ModelViewMat").method_1250(matrix4f);
        shader.method_34582("ProjMat").method_1250(RenderSystem.getProjectionMatrix());
        shader.method_34582("Size").method_1255(width, height);
        shader.method_34582("Radius").method_35657(rounding.x, rounding.y, rounding.z, rounding.w);
        shader.method_34582("Smoothness").method_1251(1.0f);
        shader.method_34582("CornerSmoothness").method_1251(cornerSmoothness);
        shader.method_34582("GlobalAlpha").method_1251((float)color.getAlpha() / 255.0f);
        shader.method_34582("FresnelPower").method_1251(fresnelPower);
        shader.method_34582("FresnelColor").method_1249(1.0f, 1.0f, 1.0f);
        shader.method_34582("FresnelAlpha").method_1251(fresnelAlpha);
        shader.method_34582("BaseAlpha").method_1251(baseAlpha);
        shader.method_34582("FresnelInvert").method_35649(fresnelInvert ? 1 : 0);
        shader.method_34582("FresnelMix").method_1251(fresnelMix);
        shader.method_34582("DistortStrength").method_1251(distortStrength);
        RenderSystem.setShaderTexture((int)0, (int)screenTexture);
        RenderUtil.enableRender();
        float scaleX = (float)screenFBO.field_1482 / (float)mc.method_22683().method_4486();
        float scaleY = (float)screenFBO.field_1481 / (float)mc.method_22683().method_4502();
        float fx = x * scaleX;
        float fy = y * scaleY;
        float fwidth = width * scaleX;
        float fheight = height * scaleY;
        fy = (float)screenFBO.field_1481 - fy - fheight;
        float u0 = fx / (float)screenFBO.field_1482;
        float v0 = fy / (float)screenFBO.field_1481;
        float u1 = (fx + fwidth) / (float)screenFBO.field_1482;
        float v1 = (fy + fheight) / (float)screenFBO.field_1481;
        int r = color.getRed();
        int g = color.getGreen();
        int b = color.getBlue();
        int a = color.getAlpha();
        builder.method_22918(matrix4f, x, y, 0.0f).method_22913(u0, v1).method_1336(r, g, b, a);
        builder.method_22918(matrix4f, x, y + height, 0.0f).method_22913(u0, v0).method_1336(r, g, b, a);
        builder.method_22918(matrix4f, x + width, y + height, 0.0f).method_22913(u1, v0).method_1336(r, g, b, a);
        builder.method_22918(matrix4f, x + width, y, 0.0f).method_22913(u1, v1).method_1336(r, g, b, a);
        render3D.endBuilding((class_287)builder);
        RenderSystem.setShaderTexture((int)0, (int)0);
        RenderUtil.disableRender();
        RenderSystem.enableDepthTest();
        matrices.method_22909();
    }

    public static void drawTexture(class_4587 matrices, Object texture, float x, float y, float width, float height, float rounding, int color) {
        class_2960 textureId;
        RenderUtil.enableRender();
        if (texture instanceof String) {
            String path = (String)texture;
            textureId = class_2960.method_60655((String)"exosware", (String)path);
        } else if (texture instanceof class_2960) {
            class_2960 id;
            textureId = id = (class_2960)texture;
        } else {
            throw new IllegalArgumentException("Texture must be Identifier or String");
        }
        int glTextureId = mc.method_1531().method_4619(textureId).method_4624();
        class_5944 shader = RenderSystem.setShader((class_10156)ResourceProvider.TEXTURE_SHADER_KEY);
        RenderSystem.setShaderTexture((int)0, (int)glTextureId);
        shader.method_34582("Size").method_1255(width, height);
        shader.method_34582("Radius").method_35657(rounding, rounding, rounding, rounding);
        shader.method_34582("Smoothness").method_1251(1.0f);
        Matrix4f mat = matrices.method_23760().method_23761();
        class_287 buffer = IMinecraft.tessellator().method_60827(class_293.class_5596.field_27382, class_290.field_1575);
        buffer.method_22918(mat, x, y, 0.0f).method_22913(0.0f, 0.0f).method_39415(color);
        buffer.method_22918(mat, x + width, y, 0.0f).method_22913(1.0f, 0.0f).method_39415(color);
        buffer.method_22918(mat, x + width, y + height, 0.0f).method_22913(1.0f, 1.0f).method_39415(color);
        buffer.method_22918(mat, x, y + height, 0.0f).method_22913(0.0f, 1.0f).method_39415(color);
        render3D.endBuilding((class_287)buffer);
        RenderUtil.disableRender();
    }

    public static void drawCircleBorder(class_4587 matrices, float centerX, float centerY, float diameter, float thickness, int color) {
        RenderUtil.enableRender();
        class_5944 shader = RenderSystem.setShader((class_10156)ResourceProvider.RECTANGLE_BORDER_SHADER_KEY);
        float radius = diameter / 2.0f;
        shader.method_34582("Size").method_1255(diameter, diameter);
        shader.method_34582("Radius").method_35657(radius, radius, radius, radius);
        shader.method_34582("Thickness").method_1251(thickness);
        shader.method_34582("Smoothness").method_1251(1.0f);
        ShaderManager.vertexShader((class_4587)matrices, (float)(centerX - radius), (float)(centerY - radius), (float)diameter, (float)diameter, (int)color);
        RenderUtil.disableRender();
    }

    public static void drawLine(float x1, float y1, float x2, float y2, int color) {
        RenderSystem.setShader((class_10156)class_10142.field_53876);
        class_287 buffer = IMinecraft.tessellator().method_60827(class_293.class_5596.field_29345, class_290.field_1576);
        buffer.method_22912(x1, y1, 0.0f).method_39415(color);
        buffer.method_22912(x2, y2, 0.0f).method_39415(color);
        render3D.endBuilding((class_287)buffer);
    }

    public static void drawCircle(class_4587 matrix, float x, float y, float radius, int color) {
        RenderUtil.drawRoundedRect(matrix, x - radius / 2.0f, y - radius / 2.0f, radius, radius, radius / 2.0f - 1.0f, color);
    }

    public static void enableRender(GlStateManager.class_4535 srcFactor, GlStateManager.class_4534 dstFactor) {
        RenderSystem.enableBlend();
        RenderSystem.blendFunc((GlStateManager.class_4535)srcFactor, (GlStateManager.class_4534)dstFactor);
    }

    public static void enableRender() {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();
    }

    public static void disableRender() {
        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }

    static {
    }
}

