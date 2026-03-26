/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  net.minecraft.class_10149
 *  net.minecraft.class_10156
 *  net.minecraft.class_290
 *  net.minecraft.class_293
 *  net.minecraft.class_2960
 */
package ru.levin.util.render.providers;

import net.minecraft.class_10149;
import net.minecraft.class_10156;
import net.minecraft.class_290;
import net.minecraft.class_293;
import net.minecraft.class_2960;

public final class ResourceProvider {
    public static final class_10156 TEXTURE_SHADER_KEY = new class_10156(ResourceProvider.getShaderIdentifier("texture"), class_290.field_1575, class_10149.field_53930);
    public static final class_10156 RECTANGLE_SHADER_KEY = new class_10156(ResourceProvider.getShaderIdentifier("rectangle"), class_290.field_1576, class_10149.field_53930);
    public static final class_10156 BLUR_SHADER_KEY = new class_10156(ResourceProvider.getShaderIdentifier("blur"), class_290.field_1576, class_10149.field_53930);
    public static final class_10156 RECTANGLE_BORDER_SHADER_KEY = new class_10156(ResourceProvider.getShaderIdentifier("border"), class_290.field_1576, class_10149.field_53930);
    public static final class_10156 GLASS_SHADER_KEY = new class_10156(ResourceProvider.getGlass("data"), class_290.field_1575, class_10149.field_53930);
    public static final class_2960 firefly = class_2960.method_60655((String)"exosware", (String)"images/particles/firefly.png");
    public static final class_2960 bloom = class_2960.method_60655((String)"exosware", (String)"images/particles/bloom.png");
    public static final class_2960 snowflake = class_2960.method_60655((String)"exosware", (String)"images/particles/snowflake.png");
    public static final class_2960 dollar = class_2960.method_60655((String)"exosware", (String)"images/particles/dollar.png");
    public static final class_2960 heart = class_2960.method_60655((String)"exosware", (String)"images/particles/heart.png");
    public static final class_2960 star = class_2960.method_60655((String)"exosware", (String)"images/particles/star.png");
    public static final class_2960 spark = class_2960.method_60655((String)"exosware", (String)"images/particles/spark.png");
    public static final class_2960 crown = class_2960.method_60655((String)"exosware", (String)"images/particles/crown.png");
    public static final class_2960 lightning = class_2960.method_60655((String)"exosware", (String)"images/particles/lightning.png");
    public static final class_2960 line = class_2960.method_60655((String)"exosware", (String)"images/particles/line.png");
    public static final class_2960 point = class_2960.method_60655((String)"exosware", (String)"images/particles/point.png");
    public static final class_2960 rhombus = class_2960.method_60655((String)"exosware", (String)"images/particles/rhombus.png");
    public static final class_2960 marker = class_2960.method_60655((String)"exosware", (String)"images/targetesp/target.png");
    public static final class_2960 marker2 = class_2960.method_60655((String)"exosware", (String)"images/targetesp/target2.png");
    public static final class_2960 CUSTOM_CAPE = class_2960.method_60655((String)"exosware", (String)"cape/cape.png");
    public static final class_2960 CUSTOM_ELYTRA = class_2960.method_60655((String)"exosware", (String)"cape/elytra.png");
    public static final class_2960 container = class_2960.method_60655((String)"exosware", (String)"images/hud/container.png");
    public static final class_2960 color_image = class_2960.method_60655((String)"exosware", (String)"images/gui/pick.png");

    private static class_2960 getGlass(String name) {
        return class_2960.method_60655((String)"exosware", (String)("core/glass/" + name));
    }

    private static class_2960 getShaderIdentifier(String name) {
        return class_2960.method_60655((String)"exosware", (String)("core/" + name));
    }
}

