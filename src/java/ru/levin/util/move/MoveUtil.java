/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Math
 *  java.lang.Object
 *  net.minecraft.class_2246
 *  net.minecraft.class_2248
 *  net.minecraft.class_2338
 *  net.minecraft.class_238
 *  net.minecraft.class_243
 *  net.minecraft.class_2680
 *  net.minecraft.class_310
 *  net.minecraft.class_3532
 *  net.minecraft.class_638
 *  net.minecraft.class_744
 *  net.minecraft.class_746
 */
package ru.levin.util.move;

import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_238;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_638;
import net.minecraft.class_744;
import net.minecraft.class_746;
import ru.levin.events.impl.input.EventKeyBoard;
import ru.levin.manager.IMinecraft;

public class MoveUtil
implements IMinecraft {
    public static boolean isMoving() {
        return MoveUtil.mc.field_1724 != null && MoveUtil.mc.field_1687 != null && MoveUtil.mc.field_1724.field_3913 != null && ((double)MoveUtil.mc.field_1724.field_3913.field_3905 != 0.0 || (double)MoveUtil.mc.field_1724.field_3913.field_3907 != 0.0);
    }

    public static boolean isInWeb() {
        class_238 box = MoveUtil.mc.field_1724.method_5829();
        for (int x = class_3532.method_15357((double)box.field_1323); x <= class_3532.method_15357((double)box.field_1320); ++x) {
            for (int y = class_3532.method_15357((double)box.field_1322); y <= class_3532.method_15357((double)box.field_1325); ++y) {
                for (int z = class_3532.method_15357((double)box.field_1321); z <= class_3532.method_15357((double)box.field_1324); ++z) {
                    class_238 blockBox;
                    class_2338 blockPos = new class_2338(x, y, z);
                    if (!MoveUtil.mc.field_1687.method_8320(blockPos).method_27852(class_2246.field_10343) || !(blockBox = new class_238(blockPos)).method_994(box)) continue;
                    return true;
                }
            }
        }
        return false;
    }

    public static void setSpeed(float motion) {
        float forward = MoveUtil.mc.field_1724.field_3913.field_3905;
        float strafe = MoveUtil.mc.field_1724.field_3913.field_3907;
        float yaw = MoveUtil.mc.field_1724.method_36454();
        if (forward == 0.0f && strafe == 0.0f) {
            MoveUtil.mc.field_1724.method_18800(0.0, MoveUtil.mc.field_1724.method_18798().field_1351, 0.0);
        } else {
            if (forward != 0.0f) {
                if (strafe > 0.0f) {
                    yaw += forward > 0.0f ? -45.0f : 45.0f;
                } else if (strafe < 0.0f) {
                    yaw += forward > 0.0f ? 45.0f : -45.0f;
                }
                strafe = 0.0f;
                forward = forward > 0.0f ? 1.0f : -1.0f;
            }
            double rad = Math.toRadians((double)(yaw + 90.0f));
            double x = (double)(forward * motion) * Math.cos((double)rad) + (double)(strafe * motion) * Math.sin((double)rad);
            double z = (double)(forward * motion) * Math.sin((double)rad) - (double)(strafe * motion) * Math.cos((double)rad);
            MoveUtil.mc.field_1724.method_18800(x, MoveUtil.mc.field_1724.method_18798().field_1351, z);
        }
    }

    public static void fixMovement(EventKeyBoard event, float yaw) {
        float forward = event.getMovementForward();
        float strafe = event.getMovementStrafe();
        double angle = class_3532.method_15338((double)Math.toDegrees((double)MoveUtil.direction(MoveUtil.mc.field_1724.method_6128() ? yaw : MoveUtil.mc.field_1724.method_36454(), forward, strafe)));
        if (forward == 0.0f && strafe == 0.0f) {
            return;
        }
        float closestForward = 0.0f;
        float closestStrafe = 0.0f;
        float closestDifference = Float.MAX_VALUE;
        for (float predictedForward = -1.0f; predictedForward <= 1.0f; predictedForward += 1.0f) {
            for (float predictedStrafe = -1.0f; predictedStrafe <= 1.0f; predictedStrafe += 1.0f) {
                double predictedAngle;
                double difference;
                if (predictedStrafe == 0.0f && predictedForward == 0.0f || !((difference = Math.abs((double)(angle - (predictedAngle = class_3532.method_15338((double)Math.toDegrees((double)MoveUtil.direction(yaw, predictedForward, predictedStrafe))))))) < (double)closestDifference)) continue;
                closestDifference = (float)difference;
                closestForward = predictedForward;
                closestStrafe = predictedStrafe;
            }
        }
        event.setMovementForward(closestForward);
        event.setMovementStrafe(closestStrafe);
    }

    public static double direction(float rotationYaw, double moveForward, double moveStrafing) {
        if (moveForward < 0.0) {
            rotationYaw += 180.0f;
        }
        float forward = 1.0f;
        if (moveForward < 0.0) {
            forward = -0.5f;
        } else if (moveForward > 0.0) {
            forward = 0.5f;
        }
        if (moveStrafing > 0.0) {
            rotationYaw -= 90.0f * forward;
        }
        if (moveStrafing < 0.0) {
            rotationYaw += 90.0f * forward;
        }
        return Math.toRadians((double)rotationYaw);
    }

    public static double getSpeed() {
        return Math.hypot((double)MoveUtil.mc.field_1724.method_18798().field_1352, (double)MoveUtil.mc.field_1724.method_18798().field_1350);
    }

    public static double[] forward(double d) {
        float f = MoveUtil.mc.field_1724.field_3913.field_3905;
        float f2 = MoveUtil.mc.field_1724.field_3913.field_3907;
        float f3 = MoveUtil.mc.field_1724.method_36454();
        if (f != 0.0f) {
            if (f2 > 0.0f) {
                f3 += (float)(f > 0.0f ? -45 : 45);
            } else if (f2 < 0.0f) {
                f3 += (float)(f > 0.0f ? 45 : -45);
            }
            f2 = 0.0f;
            if (f > 0.0f) {
                f = 1.0f;
            } else if (f < 0.0f) {
                f = -1.0f;
            }
        }
        double d2 = Math.sin((double)Math.toRadians((double)(f3 + 90.0f)));
        double d3 = Math.cos((double)Math.toRadians((double)(f3 + 90.0f)));
        double d4 = (double)f * d * d3 + (double)f2 * d * d2;
        double d5 = (double)f * d * d2 - (double)f2 * d * d3;
        return new double[]{d4, d5};
    }

    public static void setMotion(double speed) {
        double forward = MoveUtil.mc.field_1724.field_3913.field_3905;
        double strafe = MoveUtil.mc.field_1724.field_3913.field_3907;
        float yaw = MoveUtil.mc.field_1724.method_36454();
        if (forward == 0.0 && strafe == 0.0) {
            MoveUtil.mc.field_1724.method_18800(0.0, MoveUtil.mc.field_1724.method_18798().field_1351, 0.0);
        } else {
            if (forward != 0.0) {
                if (strafe > 0.0) {
                    yaw += (float)(forward > 0.0 ? -45 : 45);
                } else if (strafe < 0.0) {
                    yaw += (float)(forward > 0.0 ? 45 : -45);
                }
                strafe = 0.0;
                if (forward > 0.0) {
                    forward = 1.0;
                } else if (forward < 0.0) {
                    forward = -1.0;
                }
            }
            double sin = class_3532.method_15374((float)((float)Math.toRadians((double)(yaw + 90.0f))));
            double cos = class_3532.method_15362((float)((float)Math.toRadians((double)(yaw + 90.0f))));
            MoveUtil.mc.field_1724.method_18800(forward * speed * cos + strafe * speed * sin, MoveUtil.mc.field_1724.method_18798().field_1351, forward * speed * sin - strafe * speed * cos);
        }
    }
}

