/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.mojang.brigadier.Command
 *  com.mojang.brigadier.arguments.IntegerArgumentType
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.ArgumentBuilder
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.suggestion.SuggestionProvider
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 *  java.awt.Color
 *  java.io.File
 *  java.io.IOException
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.reflect.Type
 *  java.nio.charset.Charset
 *  java.nio.charset.StandardCharsets
 *  java.nio.file.Files
 *  java.nio.file.LinkOption
 *  java.nio.file.OpenOption
 *  java.nio.file.Path
 *  java.nio.file.Paths
 *  java.nio.file.StandardOpenOption
 *  java.nio.file.attribute.FileAttribute
 *  java.util.Map
 *  java.util.Set
 *  java.util.concurrent.CompletableFuture
 *  java.util.concurrent.ConcurrentHashMap
 *  java.util.function.BiConsumer
 *  java.util.function.Consumer
 *  net.minecraft.class_1041
 *  net.minecraft.class_2172
 *  net.minecraft.class_2338
 *  net.minecraft.class_2382
 *  net.minecraft.class_243
 *  net.minecraft.class_310
 *  net.minecraft.class_4184
 *  net.minecraft.class_4587
 *  net.minecraft.class_746
 *  net.minecraft.class_757
 *  org.joml.Vector3d
 *  ru.levin.manager.commandManager.impl.WayPointCommand$1
 *  ru.levin.util.vector.VectorUtil
 */
package ru.levin.manager.commandManager.impl;

import com.google.gson.Gson;
import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.awt.Color;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import net.minecraft.class_1041;
import net.minecraft.class_2172;
import net.minecraft.class_2338;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_746;
import net.minecraft.class_757;
import org.joml.Vector3d;
import ru.levin.manager.ClientManager;
import ru.levin.manager.commandManager.Command;
import ru.levin.manager.commandManager.impl.WayPointCommand;
import ru.levin.manager.fontManager.FontUtils;
import ru.levin.manager.fontManager.RenderFonts;
import ru.levin.util.render.RenderUtil;
import ru.levin.util.vector.VectorUtil;

/*
 * Exception performing whole class analysis.
 */
public class WayPointCommand
extends Command {
    private final Path FILE;
    private final Gson GSON;
    private final Type TYPE;
    private static Map<String, class_2338> waypoints;

    public WayPointCommand() {
        super("way");
        this.FILE = Paths.get((String)WayPointCommand.mc.field_1697.getAbsolutePath(), (String[])new String[]{"files\\modules", "waypoints.ew"});
        this.GSON = new Gson();
        this.TYPE = new /* Unavailable Anonymous Inner Class!! */.getType();
        this.load();
    }

    @Override
    public void execute(LiteralArgumentBuilder<class_2172> builder) {
        builder.then(WayPointCommand.literal("add").then(((RequiredArgumentBuilder)WayPointCommand.arg("name", StringArgumentType.word()).executes(ctx -> {
            class_2338 pos = WayPointCommand.mc.field_1724.method_24515();
            String name = StringArgumentType.getString((CommandContext)ctx, (String)"name");
            waypoints.put((Object)name, (Object)pos);
            this.save();
            ClientManager.message("\u00a7a\u0422\u043e\u0447\u043a\u0430 \u00a7f" + name + " \u00a7a\u0441\u043e\u0445\u0440\u0430\u043d\u0435\u043d\u0430: " + pos.method_23854());
            return 1;
        })).then(WayPointCommand.arg("x", IntegerArgumentType.integer()).then(WayPointCommand.arg("y", IntegerArgumentType.integer()).then(WayPointCommand.arg("z", IntegerArgumentType.integer()).executes(ctx -> {
            String name = StringArgumentType.getString((CommandContext)ctx, (String)"name");
            int x = IntegerArgumentType.getInteger((CommandContext)ctx, (String)"x");
            int y = IntegerArgumentType.getInteger((CommandContext)ctx, (String)"y");
            int z = IntegerArgumentType.getInteger((CommandContext)ctx, (String)"z");
            class_2338 pos = new class_2338(x, y, z);
            waypoints.put((Object)name, (Object)pos);
            this.save();
            ClientManager.message("\u00a7a\u0422\u043e\u0447\u043a\u0430 \u00a7f" + name + " \u00a7a\u0441\u043e\u0445\u0440\u0430\u043d\u0435\u043d\u0430: " + pos.method_23854());
            return 1;
        }))))));
        builder.then(WayPointCommand.literal("remove").then(WayPointCommand.arg("name", StringArgumentType.word()).suggests((ctx, suggestionsBuilder) -> {
            waypoints.keySet().forEach(((SuggestionsBuilder)suggestionsBuilder)::suggest);
            return suggestionsBuilder.buildFuture();
        }).executes(ctx -> {
            String name = StringArgumentType.getString((CommandContext)ctx, (String)"name");
            if (waypoints.remove((Object)name) != null) {
                this.save();
                ClientManager.message("\u00a7a\u0422\u043e\u0447\u043a\u0430 \u00a7f" + name + " \u00a7a\u0443\u0434\u0430\u043b\u0435\u043d\u0430!");
            } else {
                ClientManager.message("\u00a7c\u0422\u0430\u043a\u043e\u0439 \u0442\u043e\u0447\u043a\u0438 \u043d\u0435\u0442!");
            }
            return 1;
        })));
        builder.then(WayPointCommand.literal("list").executes(ctx -> {
            if (waypoints.isEmpty()) {
                ClientManager.message("\u041d\u0435\u0442 \u0441\u043e\u0445\u0440\u0430\u043d\u0451\u043d\u043d\u044b\u0445 \u0442\u043e\u0447\u0435\u043a.");
            } else {
                ClientManager.message("\u0421\u043f\u0438\u0441\u043e\u043a \u0442\u043e\u0447\u0435\u043a:");
                waypoints.forEach((n, pos) -> ClientManager.message("\u00a7f" + n + " \u00a77\u2192 " + pos.method_23854()));
            }
            return 1;
        }));
    }

    public static void render(class_4587 matrices) {
        if (waypoints.isEmpty()) {
            return;
        }
        class_4184 camera = WayPointCommand.mc.field_1773.method_19418();
        class_243 camPos = camera.method_19326();
        int sw = mc.method_22683().method_4486();
        int sh = mc.method_22683().method_4502();
        waypoints.forEach((name, pos) -> {
            Vector3d sp = VectorUtil.toScreen((double)((double)pos.method_10263() + 0.5), (double)((double)pos.method_10264() + 1.5), (double)((double)pos.method_10260() + 0.5));
            if (sp.z() <= 0.0 || sp.x() < 0.0 || sp.x() > (double)sw || sp.y() < 0.0 || sp.y() > (double)sh) {
                return;
            }
            int dist = (int)camPos.method_1022(class_243.method_24954((class_2382)pos));
            String text = name + " [" + dist + "m]";
            float tw = FontUtils.durman[15].getWidth(text);
            float th = FontUtils.durman[15].getHeight();
            float px = 4.0f;
            float py = 1.5f;
            RenderUtil.drawRoundedRect(matrices, (float)sp.x() - tw / 2.0f - px, (float)sp.y() - th / 2.0f - py, tw + px * 2.0f, th + py * 2.0f, 1.5f, new Color(30, 30, 30, 150).getRGB());
            FontUtils.durman[15].centeredDraw(matrices, text, (float)sp.x(), (float)sp.y() - th / 2.0f - 0.5f, Color.WHITE.getRGB());
        });
    }

    private void save() {
        try {
            Files.createDirectories((Path)this.FILE.getParent(), (FileAttribute[])new FileAttribute[0]);
            Files.writeString((Path)this.FILE, (CharSequence)this.GSON.toJson(waypoints, this.TYPE), (Charset)StandardCharsets.UTF_8, (OpenOption[])new OpenOption[]{StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING});
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void load() {
        if (!Files.exists((Path)this.FILE, (LinkOption[])new LinkOption[0])) {
            return;
        }
        try {
            String json = Files.readString((Path)this.FILE, (Charset)StandardCharsets.UTF_8);
            waypoints = (Map)this.GSON.fromJson(json, this.TYPE);
            if (waypoints == null) {
                waypoints = new ConcurrentHashMap();
            }
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    static {
        waypoints = new ConcurrentHashMap();
    }
}

