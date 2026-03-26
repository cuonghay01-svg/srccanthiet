/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Class
 *  java.lang.Long
 *  java.lang.Math
 *  java.lang.Object
 *  java.lang.System
 *  java.util.HashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.Optional
 *  java.util.UUID
 *  java.util.function.Predicate
 *  net.minecraft.class_1297
 *  net.minecraft.class_1675
 *  net.minecraft.class_1937
 *  net.minecraft.class_238
 *  net.minecraft.class_243
 *  net.minecraft.class_310
 *  net.minecraft.class_3959
 *  net.minecraft.class_3959$class_242
 *  net.minecraft.class_3959$class_3960
 *  net.minecraft.class_3965
 *  net.minecraft.class_3966
 *  net.minecraft.class_638
 */
package ru.levin.util.math;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.function.Predicate;
import net.minecraft.class_1297;
import net.minecraft.class_1675;
import net.minecraft.class_1937;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_638;
import ru.levin.manager.IMinecraft;

public class RayTraceUtil
implements IMinecraft {
    private static final Map<UUID, Long> lastHitTimes = new HashMap();
    private static final long EFFECT_DURATION = 200L;

    public static void markHit(class_1297 entity) {
        lastHitTimes.put((Object)entity.method_5667(), (Object)System.currentTimeMillis());
    }

    public static float getHitProgress(class_1297 entity) {
        Long hitTime = (Long)lastHitTimes.get((Object)entity.method_5667());
        if (hitTime == null) {
            return 0.0f;
        }
        long elapsed = System.currentTimeMillis() - hitTime;
        if (elapsed > 200L) {
            lastHitTimes.remove((Object)entity.method_5667());
            return 0.0f;
        }
        return 1.0f - (float)elapsed / 200.0f;
    }

    private static class_243 getVector(float pitch, float yaw) {
        float yawRad = (float)Math.toRadians((double)yaw);
        float pitchRad = (float)Math.toRadians((double)pitch);
        float cosPitch = (float)Math.cos((double)(-pitchRad));
        return new class_243(-Math.sin((double)yawRad) * (double)cosPitch, -Math.sin((double)pitchRad), Math.cos((double)yawRad) * (double)cosPitch);
    }

    public static class_1297 getMouseOver(class_1297 target, float yaw, float pitch, double distance) {
        class_3966 hitResult;
        class_1297 entity = mc.method_1560();
        if (entity == null || RayTraceUtil.mc.field_1687 == null || target == null) {
            return null;
        }
        class_238 playerBox = entity.method_5829();
        class_238 targetBox = target.method_5829();
        class_243 startVec = entity.method_33571();
        class_243 directionVec = RayTraceUtil.getVector(pitch, yaw);
        class_243 endVec = startVec.method_1031(directionVec.field_1352 * distance, directionVec.field_1351 * distance, directionVec.field_1350 * distance);
        if (playerBox.method_994(targetBox) && (hitResult = RayTraceUtil.rayCastEntity(distance, yaw, pitch, (Predicate<class_1297>)((Predicate)e -> e == target && !e.method_7325() && e.method_49108()))) != null && hitResult.method_17782() == target) {
            return target;
        }
        class_3966 entityHitResult = RayTraceUtil.rayCastEntities(entity, startVec, endVec, targetBox, (Predicate<class_1297>)((Predicate)e -> e == target && !e.method_7325() && e.method_49108()), distance);
        if (entityHitResult != null && startVec.method_1022(entityHitResult.method_17784()) <= distance) {
            return entityHitResult.method_17782();
        }
        return null;
    }

    public static class_3966 rayCastEntity(double range, float yaw, float pitch, Predicate<class_1297> filter) {
        class_1297 entity = mc.method_1560();
        if (entity == null || RayTraceUtil.mc.field_1687 == null) {
            return null;
        }
        class_243 cameraVec = entity.method_5836(1.0f);
        float pitchRad = pitch * 0.017453292f;
        float yawRad = -yaw * 0.017453292f;
        float cosPitch = (float)Math.cos((double)pitchRad);
        float sinPitch = (float)Math.sin((double)pitchRad);
        float cosYaw = (float)Math.cos((double)yawRad);
        float sinYaw = (float)Math.sin((double)yawRad);
        class_243 rotationVec = new class_243((double)(sinYaw * cosPitch), (double)(-sinPitch), (double)(cosYaw * cosPitch));
        class_243 end = cameraVec.method_1031(rotationVec.field_1352 * range, rotationVec.field_1351 * range, rotationVec.field_1350 * range);
        class_238 box = entity.method_5829().method_18804(rotationVec.method_1021(range)).method_1009(1.0, 1.0, 1.0);
        return class_1675.method_18075((class_1297)entity, (class_243)cameraVec, (class_243)end, (class_238)box, filter, (double)(range * range));
    }

    private static class_3966 rayCastEntities(class_1297 source, class_243 start, class_243 end, class_238 boundingBox, Predicate<class_1297> predicate, double maxDistance) {
        class_1937 world = source.method_37908();
        double closestDistance = maxDistance;
        class_1297 closestEntity = null;
        class_243 closestHitPos = null;
        for (class_1297 entity : world.method_8390(class_1297.class, boundingBox, predicate)) {
            Optional hit;
            class_238 entityBox;
            double distance;
            class_243 hitPos;
            if (entity == source || !(hit = (entityBox = entity.method_5829()).method_992(start, end)).isPresent() || !((distance = start.method_1022(hitPos = (class_243)hit.get())) < closestDistance)) continue;
            closestEntity = entity;
            closestHitPos = hitPos;
            closestDistance = distance;
        }
        if (closestEntity != null) {
            return new class_3966(closestEntity, closestHitPos);
        }
        return null;
    }

    public static class_3965 rayCast(double range, float yaw, float pitch, boolean includeFluids) {
        class_1297 entity = mc.method_1560();
        if (entity == null || RayTraceUtil.mc.field_1687 == null) {
            return null;
        }
        class_243 start = entity.method_5836(1.0f);
        float pitchRad = pitch * 0.017453292f;
        float yawRad = -yaw * 0.017453292f;
        float cosPitch = (float)Math.cos((double)pitchRad);
        float sinPitch = (float)Math.sin((double)pitchRad);
        float cosYaw = (float)Math.cos((double)yawRad);
        float sinYaw = (float)Math.sin((double)yawRad);
        class_243 rotationVec = new class_243((double)(sinYaw * cosPitch), (double)(-sinPitch), (double)(cosYaw * cosPitch));
        class_243 end = start.method_1031(rotationVec.field_1352 * range, rotationVec.field_1351 * range, rotationVec.field_1350 * range);
        class_638 world = RayTraceUtil.mc.field_1687;
        class_3959.class_242 fluidHandling = includeFluids ? class_3959.class_242.field_1347 : class_3959.class_242.field_1348;
        class_3959 context = new class_3959(start, end, class_3959.class_3960.field_17559, fluidHandling, entity);
        return world.method_17742(context);
    }
}

