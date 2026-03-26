/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Enum
 *  java.lang.Object
 *  java.lang.String
 *  net.minecraft.class_4587
 */
package ru.levin.manager.notificationManager;

import net.minecraft.class_4587;
import ru.levin.util.render.RenderUtil;

public final class NotificationType
extends Enum<NotificationType> {
    public static final /* enum */ NotificationType INFO = new NotificationType("info.png");
    public static final /* enum */ NotificationType SUCCESS = new NotificationType("add.png");
    public static final /* enum */ NotificationType REMOVED = new NotificationType("remove.png");
    private final String texture;
    private static final /* synthetic */ NotificationType[] $VALUES;

    public static NotificationType[] values() {
        return (NotificationType[])$VALUES.clone();
    }

    public static NotificationType valueOf(String name) {
        return (NotificationType)Enum.valueOf(NotificationType.class, (String)name);
    }

    private NotificationType(String texture) {
        this.texture = texture;
    }

    public int renderIcon(class_4587 matrixStack, float x, float y, int color) {
        RenderUtil.drawTexture(matrixStack, "images/state/" + this.texture, x, y, 16.0f, 16.0f, 8.0f, color);
        return 0;
    }

    public String getTexture() {
        return this.texture;
    }

    private static /* synthetic */ NotificationType[] $values() {
        return new NotificationType[]{INFO, SUCCESS, REMOVED};
    }

    static {
        $VALUES = NotificationType.$values();
    }
}

