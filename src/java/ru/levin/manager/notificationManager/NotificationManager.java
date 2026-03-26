/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.concurrent.CopyOnWriteArrayList
 *  net.minecraft.class_1041
 *  net.minecraft.class_2350
 *  net.minecraft.class_2350$class_2352
 *  net.minecraft.class_310
 *  net.minecraft.class_332
 *  ru.levin.manager.notificationManager.Notification
 *  ru.levin.manager.notificationManager.NotificationType
 *  ru.levin.util.animations.Animation
 */
package ru.levin.manager.notificationManager;

import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.class_1041;
import net.minecraft.class_2350;
import net.minecraft.class_310;
import net.minecraft.class_332;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.notificationManager.Notification;
import ru.levin.manager.notificationManager.NotificationType;
import ru.levin.util.animations.Animation;
import ru.levin.util.math.MathUtil;

public class NotificationManager
implements IMinecraft {
    private final CopyOnWriteArrayList<Notification> notifications = new CopyOnWriteArrayList();

    public void add(NotificationType type, String name, String desc, int time) {
        this.notifications.add((Object)new Notification(type, name, desc, time));
    }

    public void draw(class_332 context) {
        int yoffset = 0;
        for (Notification notification : this.notifications) {
            long totalDuration;
            long timePassed = System.currentTimeMillis() - notification.getTime();
            if (timePassed > (totalDuration = (long)notification.times * 1000L) - 222L) {
                notification.animation.setDirection(class_2350.class_2352.field_11060);
            }
            notification.alpha = (float)notification.animation.getOutput();
            if (timePassed > totalDuration) {
                notification.animationy.setDirection(class_2350.class_2352.field_11060);
            }
            if (notification.animationy.finished(class_2350.class_2352.field_11060)) {
                this.notifications.remove((Object)notification);
                continue;
            }
            float fixedRightPadding = 8.0f;
            float width = notification.getWidth();
            float baseX = (float)mc.method_22683().method_4486() - width - fixedRightPadding;
            float baseY = mc.method_22683().method_4502() - 30;
            notification.animationy.setEndPoint((double)((float)yoffset * 1.1f));
            notification.animationy.setDuration(300);
            float y = notification.animationy.getDirection() == class_2350.class_2352.field_11060 ? baseY - (float)((double)notification.draw(context) * notification.animationy.getOutput()) : baseY - notification.draw(context) * (float)yoffset * 1.1f;
            float x = baseX;
            if (notification.animation.getDirection() == class_2350.class_2352.field_11060) {
                double output = notification.animation.getOutput();
                x = baseX + (float)((double)width * (1.0 - output));
            }
            notification.setX(x);
            if (y <= notification.getY()) {
                notification.setY(y);
            } else {
                notification.setY(MathUtil.fast(notification.getY(), y, 10.0f));
            }
            ++yoffset;
        }
    }
}

