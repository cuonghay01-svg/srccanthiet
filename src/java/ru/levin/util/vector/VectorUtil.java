/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Math
 *  java.lang.Object
 *  net.minecraft.class_1041
 *  net.minecraft.class_1297
 *  net.minecraft.class_1657
 *  net.minecraft.class_243
 *  net.minecraft.class_310
 *  net.minecraft.class_315
 *  net.minecraft.class_3532
 *  net.minecraft.class_4184
 *  net.minecraft.class_4587
 *  net.minecraft.class_4587$class_4665
 *  net.minecraft.class_5611
 *  net.minecraft.class_7172
 *  net.minecraft.class_757
 *  net.minecraft.class_898
 *  net.minecraft.class_9779
 *  org.joml.Matrix4f
 *  org.joml.Matrix4fc
 *  org.joml.Quaternionf
 *  org.joml.Quaternionfc
 *  org.joml.Vector3d
 *  org.joml.Vector3f
 *  org.joml.Vector4f
 *  org.lwjgl.opengl.GL11
 */
package ru.levin.util.vector;

import net.minecraft.class_1041;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_315;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_5611;
import net.minecraft.class_7172;
import net.minecraft.class_757;
import net.minecraft.class_898;
import net.minecraft.class_9779;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.joml.Quaternionf;
import org.joml.Quaternionfc;
import org.joml.Vector3d;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11;
import ru.levin.manager.IMinecraft;
import ru.levin.mixin.iface.GameRendererAccessor;

public class VectorUtil
implements IMinecraft {
    private static final float MIN_DISTANCE_SQ = 1.0f;
    public static Matrix4f previousProjectionMatrix = new Matrix4f();
    public static class_4587.class_4665 lastWorldSpaceMatrix = new class_4587().method_23760();

    public static Vector3d toScreen(Vector3d vec) {
        return VectorUtil.toScreen(vec.x, vec.y, vec.z);
    }

    public static Vector3d toScreen(double x, double y, double z) {
        if (lastWorldSpaceMatrix == null || previousProjectionMatrix == null) {
            return new Vector3d(-1.0, -1.0, -1.0);
        }
        Vector3f vector3f = new Vector3f((float)x, (float)y, (float)z);
        int[] viewport = new int[4];
        GL11.glGetIntegerv((int)2978, (int[])viewport);
        Vector4f vector4f = new Vector4f(vector3f.x, vector3f.y, vector3f.z, 1.0f).mul((Matrix4fc)lastWorldSpaceMatrix.method_23761());
        if (vector4f.z > 0.0f) {
            return new Vector3d(-1.0, -1.0, -1.0);
        }
        Vector3f target = new Vector3f();
        new Matrix4f((Matrix4fc)previousProjectionMatrix).project(vector4f.x, vector4f.y, vector4f.z, viewport, target);
        double scale = mc.method_22683().method_4495();
        return new Vector3d((double)target.x / scale, (double)((float)mc.method_22683().method_4507() - target.y) / scale, (double)target.z);
    }

    public static class_5611 project(double x, double y, double z) {
        class_1297 class_12972;
        class_4184 camera = VectorUtil.mc.method_1561().field_4686;
        if (camera == null) {
            return new class_5611(Float.MAX_VALUE, Float.MAX_VALUE);
        }
        class_243 camPos = camera.method_19326();
        Vector3f pos = new Vector3f((float)(x - camPos.field_1352), (float)(y - camPos.field_1351), (float)(z - camPos.field_1350));
        Quaternionf rotation = new Quaternionf((Quaternionfc)mc.method_1561().method_24197()).conjugate();
        pos.rotate((Quaternionfc)rotation);
        if (((Boolean)VectorUtil.mc.field_1690.method_42448().method_41753()).booleanValue() && (class_12972 = mc.method_1560()) instanceof class_1657) {
            class_1657 player = (class_1657)class_12972;
            VectorUtil.applyViewBobbing(player, pos);
        }
        double fov = ((GameRendererAccessor)VectorUtil.mc.field_1773).invokeGetFov(camera, mc.method_61966().method_60637(true), true);
        return VectorUtil.calculateScreenPosition(pos, fov);
    }

    private static void applyViewBobbing(class_1657 player, Vector3f pos) {
        float delta = mc.method_61966().method_60637(true);
        float speed = class_3532.method_16439((float)delta, (float)player.field_7505, (float)player.field_7483);
        float bob = player.field_6227 - player.field_6212;
        if (bob != 0.0f) {
            float roll = class_3532.method_15374((float)((float)((double)bob * 3.141592653589793))) * speed * 3.0f;
            pos.rotateZ(roll * 0.017453292f);
            float pitch = Math.abs((float)(class_3532.method_15362((float)((float)((double)bob * 3.141592653589793 - 0.20000000298023224))) * speed)) * 5.0f;
            pos.rotateX(pitch * 0.017453292f);
        }
        pos.add(class_3532.method_15374((float)((float)((double)bob * 3.141592653589793))) * speed * 0.5f, -Math.abs((float)(class_3532.method_15362((float)((float)((double)bob * 3.141592653589793))) * speed)), 0.0f);
    }

    private static class_5611 calculateScreenPosition(Vector3f pos, double fov) {
        if (pos.z >= 0.0f) {
            return new class_5611(Float.MAX_VALUE, Float.MAX_VALUE);
        }
        class_1041 w = mc.method_22683();
        float halfW = (float)w.method_4486() * 0.5f;
        float halfH = (float)w.method_4502() * 0.5f;
        float factor = (float)((double)halfH / Math.tan((double)(Math.toRadians((double)fov) * 0.5))) / -pos.z;
        return new class_5611(halfW + pos.x * factor, halfH - pos.y * factor);
    }

    public static class_243 getInterpolatedPos(class_1297 entity, float tickDelta) {
        return new class_243(class_3532.method_16436((double)tickDelta, (double)entity.field_6014, (double)entity.method_23317()), class_3532.method_16436((double)tickDelta, (double)entity.field_6036, (double)entity.method_23318()), class_3532.method_16436((double)tickDelta, (double)entity.field_5969, (double)entity.method_23321()));
    }

    public static class_243 getInterpolatedPos(class_243 prev, class_243 pos, float tickDelta) {
        return new class_243(class_3532.method_16436((double)tickDelta, (double)prev.field_1352, (double)pos.method_10216()), class_3532.method_16436((double)tickDelta, (double)prev.field_1351, (double)pos.method_10214()), class_3532.method_16436((double)tickDelta, (double)prev.field_1350, (double)pos.method_10215()));
    }
}

