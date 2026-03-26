/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  com.mojang.brigadier.Command
 *  com.mojang.brigadier.builder.ArgumentBuilder
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  java.io.File
 *  java.io.FileWriter
 *  java.io.IOException
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Process
 *  java.lang.Runtime
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.HashMap
 *  java.util.LinkedHashMap
 *  java.util.List
 *  java.util.Map
 *  java.util.Map$Entry
 *  java.util.Set
 *  java.util.function.Function
 *  java.util.function.ToIntFunction
 *  java.util.stream.IntStream
 *  java.util.stream.Stream
 *  net.minecraft.class_124
 *  net.minecraft.class_2172
 *  net.minecraft.class_2561
 *  net.minecraft.class_268
 *  net.minecraft.class_310
 *  net.minecraft.class_634
 *  net.minecraft.class_638
 *  net.minecraft.class_640
 *  net.minecraft.class_642
 */
package ru.levin.manager.commandManager.impl;

import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.function.ToIntFunction;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import net.minecraft.class_124;
import net.minecraft.class_2172;
import net.minecraft.class_2561;
import net.minecraft.class_268;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_638;
import net.minecraft.class_640;
import net.minecraft.class_642;
import ru.levin.manager.ClientManager;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.commandManager.Command;

public class ParseCommand
extends Command
implements IMinecraft {
    private static final File PARSE_DIR = new File(ParseCommand.mc.field_1697, "files\\parser");
    private static final Map<String, String> PRIVILEGE_REPLACEMENTS = new HashMap();

    public ParseCommand() {
        super("parse");
    }

    @Override
    public void execute(LiteralArgumentBuilder<class_2172> builder) {
        builder.then(ParseCommand.literal("start").executes(context -> {
            this.parsePlayers();
            return 1;
        }));
        builder.then(ParseCommand.literal("dir").executes(context -> {
            this.openDirectory();
            return 1;
        }));
    }

    private void parsePlayers() {
        if (!PARSE_DIR.exists() && !PARSE_DIR.mkdirs()) {
            ClientManager.message(String.valueOf((Object)class_124.field_1061) + "\u041e\u0448\u0438\u0431\u043a\u0430 \u0441\u043e\u0437\u0434\u0430\u043d\u0438\u044f \u0434\u0438\u0440\u0435\u043a\u0442\u043e\u0440\u0438\u0438!");
            return;
        }
        class_634 networkHandler = mc.method_1562();
        if (networkHandler == null) {
            ClientManager.message(String.valueOf((Object)class_124.field_1061) + "\u0412\u044b \u043d\u0435 \u043f\u043e\u0434\u043a\u043b\u044e\u0447\u0435\u043d\u044b \u043a \u0441\u0435\u0440\u0432\u0435\u0440\u0443!");
            return;
        }
        Collection playerEntries = networkHandler.method_2880();
        LinkedHashMap privilegeGroups = new LinkedHashMap();
        String serverIp = "unknown";
        if (mc.method_1558() != null) {
            serverIp = ParseCommand.mc.method_1558().field_3761;
        } else if (ParseCommand.mc.field_1687 != null) {
            serverIp = "localhost";
        }
        File file = this.getUniqueFileName(serverIp);
        try {
            FileWriter fileWriter;
            String privilege;
            class_268 team;
            class_2561 prefix;
            block16 : {
                fileWriter = new FileWriter(file);
                for (class_640 entry : playerEntries) {
                    team = entry.method_2955();
                    if (team == null || (prefix = team.method_1144()) == null) continue;
                    privilege = this.replaceChineseSymbols(prefix.getString());
                    privilegeGroups.computeIfAbsent((Object)privilege, k -> new ArrayList());
                }
                if (!privilegeGroups.isEmpty()) break block16;
                ClientManager.message(String.valueOf((Object)class_124.field_1054) + "\u041f\u0440\u0438\u0432\u0438\u043b\u0435\u0433\u0438\u0438 \u0432 \u0442\u0430\u0431\u0435 \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d\u044b!");
                fileWriter.close();
                return;
            }
            try {
                for (class_640 entry : playerEntries) {
                    team = entry.method_2955();
                    if (team == null || (prefix = team.method_1144()) == null) continue;
                    privilege = this.replaceChineseSymbols(prefix.getString());
                    String playerName = entry.method_2966().getName();
                    ((List)privilegeGroups.getOrDefault((Object)privilege, (Object)new ArrayList())).add((Object)playerName);
                }
                for (Map.Entry group : privilegeGroups.entrySet()) {
                    if (((List)group.getValue()).isEmpty()) continue;
                    fileWriter.write("// \u041f\u0440\u0438\u0432\u0438\u043b\u0435\u0433\u0438\u044f: " + (String)group.getKey() + "\n\n");
                    for (String player : (List)group.getValue()) {
                        fileWriter.write(player + "\n");
                    }
                    fileWriter.write("\n");
                }
                ClientManager.message(String.valueOf((Object)class_124.field_1060) + "\u0423\u0441\u043f\u0435\u0448\u043d\u043e! \u0421\u043f\u0430\u0440\u0448\u0435\u043d\u043e " + privilegeGroups.values().stream().mapToInt(List::size).sum() + " \u0438\u0433\u0440\u043e\u043a\u043e\u0432 \u043f\u043e " + privilegeGroups.size() + " \u043f\u0440\u0438\u0432\u0438\u043b\u0435\u0433\u0438\u044f\u043c");
                ClientManager.message(String.valueOf((Object)class_124.field_1080) + "\u0424\u0430\u0439\u043b \u0441\u043e\u0445\u0440\u0430\u043d\u0435\u043d \u043a\u0430\u043a: " + file.getName());
            }
            catch (Throwable throwable) {
                try {
                    fileWriter.close();
                }
                catch (Throwable group) {
                    throwable.addSuppressed(group);
                }
                throw throwable;
            }
            fileWriter.close();
        }
        catch (Exception e) {
            ClientManager.message(String.valueOf((Object)class_124.field_1061) + "\u041e\u0448\u0438\u0431\u043a\u0430: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private File getUniqueFileName(String baseName) {
        File file = new File(PARSE_DIR, baseName + ".txt");
        if (!file.exists()) {
            return file;
        }
        int counter = 2;
        while ((file = new File(PARSE_DIR, baseName + "_" + counter + ".txt")).exists()) {
            ++counter;
        }
        return file;
    }

    private String replaceChineseSymbols(String privilege) {
        for (Map.Entry entry : PRIVILEGE_REPLACEMENTS.entrySet()) {
            if (!privilege.contains((CharSequence)entry.getKey())) continue;
            return (String)entry.getValue();
        }
        return privilege;
    }

    private void openDirectory() {
        try {
            Runtime.getRuntime().exec("explorer \"" + PARSE_DIR.getAbsolutePath() + "\"");
        }
        catch (IOException e) {
            ClientManager.message(String.valueOf((Object)class_124.field_1061) + "\u041e\u0448\u0438\u0431\u043a\u0430 \u043e\u0442\u043a\u0440\u044b\u0442\u0438\u044f \u0434\u0438\u0440\u0435\u043a\u0442\u043e\u0440\u0438\u0438: " + e.getMessage());
        }
    }

    static {
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7a\u25cf\u00a7f \u00a7f\ua525 \u00a77\u00a77", (Object)"MODER");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7c\u25cf\u00a7f \u00a7f\ua525 \u00a77\u00a77", (Object)"MODER");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a76\u25cf\u00a7f \u00a7f\ua525 \u00a77\u00a77", (Object)"MODER");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7a\u25cf\u00a7f \u00a7f\ua509 \u00a77\u00a77", (Object)"HELPER");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7c\u25cf\u00a7f \u00a7f\ua509 \u00a77\u00a77", (Object)"HELPER");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a76\u25cf\u00a7f \u00a7f\ua509 \u00a77\u00a77", (Object)"HELPER");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7a\u25cf\u00a7f \u00a7f\ua501 \u00a77\u00a77", (Object)"MEDIA");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7c\u25cf\u00a7f \u00a7f\ua501 \u00a77\u00a77", (Object)"MEDIA");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a76\u25cf\u00a7f \u00a7f\ua501 \u00a77\u00a77", (Object)"MEDIA");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7a\u25cf\u00a7f \u00a7f\ua560 \u00a77\u00a77", (Object)"D.HELPER");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7c\u25cf\u00a7f \u00a7f\ua560 \u00a77\u00a77", (Object)"D.HELPER");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a76\u25cf\u00a7f \u00a7f\ua560 \u00a77\u00a77", (Object)"D.HELPER");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7c\u25cf\u00a7f \u00a7f\ua552 \u00a77\u00a77", (Object)"RABBIT");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7a\u25cf\u00a7f \u00a7f\ua552 \u00a77\u00a77", (Object)"RABBIT");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a76\u25cf\u00a7f \u00a7f\ua552 \u00a77\u00a77", (Object)"RABBIT");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7a\u25cf\u00a7f \u00a7f\ua544 \u00a77\u00a77", (Object)"DRACULA");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7c\u25cf\u00a7f \u00a7f\ua544 \u00a77\u00a77", (Object)"DRACULA");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a76\u25cf\u00a7f \u00a7f\ua544 \u00a77\u00a77", (Object)"DRACULA");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7a\u25cf\u00a7f \u00a7f\ua548 \u00a77\u00a77", (Object)"COBRA");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7c\u25cf\u00a7f \u00a7f\ua548 \u00a77\u00a77", (Object)"COBRA");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a76\u25cf\u00a7f \u00a7f\ua548 \u00a77\u00a77", (Object)"COBRA");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7a\u25cf\u00a7f \u00a7f\ua540 \u00a77\u00a77", (Object)"HYDRA");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7c\u25cf\u00a7f \u00a7f\ua540 \u00a77\u00a77", (Object)"HYDRA");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a76\u25cf\u00a7f \u00a7f\ua540 \u00a77\u00a77", (Object)"HYDRA");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7c\u25cf\u00a7f \u00a7f\ua556 \u00a77\u00a77", (Object)"BUNNY");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7a\u25cf\u00a7f \u00a7f\ua556 \u00a77\u00a77", (Object)"BUNNY");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a76\u25cf\u00a7f \u00a7f\ua556 \u00a77\u00a77", (Object)"BUNNY");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7c\u25cf\u00a7f \u00a7f\ua536 \u00a77\u00a77", (Object)"TIGER");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7a\u25cf\u00a7f \u00a7f\ua536 \u00a77\u00a77", (Object)"TIGER");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a76\u25cf\u00a7f \u00a7f\ua536 \u00a77\u00a77", (Object)"TIGER");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7a\u25cf\u00a7f \u00a7f\ua528 \u00a77\u00a77", (Object)"DRAGON");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7c\u25cf\u00a7f \u00a7f\ua528 \u00a77\u00a77", (Object)"DRAGON");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a76\u25cf\u00a7f \u00a7f\ua528 \u00a77\u00a77", (Object)"DRAGON");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7c\u25cf\u00a7f \u00a7f\ua524 \u00a77\u00a77", (Object)"IMPERATOR");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7a\u25cf\u00a7f \u00a7f\ua524 \u00a77\u00a77", (Object)"IMPERATOR");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a76\u25cf\u00a7f \u00a7f\ua524 \u00a77\u00a77", (Object)"IMPERATOR");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7a\u25cf\u00a7f \u00a7f\ua520 \u00a77\u00a77", (Object)"MAGISTER");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7c\u25cf\u00a7f \u00a7f\ua520 \u00a77\u00a77", (Object)"MAGISTER");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a76\u25cf\u00a7f \u00a7f\ua520 \u00a77\u00a77", (Object)"MAGISTER");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7a\u25cf\u00a7f \u00a7f\ua516 \u00a77\u00a77", (Object)"OVERLORD");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7c\u25cf\u00a7f \u00a7f\ua516 \u00a77\u00a77", (Object)"OVERLORD");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a76\u25cf\u00a7f \u00a7f\ua516 \u00a77\u00a77", (Object)"OVERLORD");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7c\u25cf\u00a7f \u00a7f\ua512 \u00a77\u00a77", (Object)"AVENGER");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7a\u25cf\u00a7f \u00a7f\ua512 \u00a77\u00a77", (Object)"AVENGER");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a76\u25cf\u00a7f \u00a7f\ua512 \u00a77\u00a77", (Object)"AVENGER");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7a\u25cf\u00a7f \u00a7f\ua508 \u00a77\u00a77", (Object)"TITAN");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7c\u25cf\u00a7f \u00a7f\ua508 \u00a77\u00a77", (Object)"TITAN");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a76\u25cf\u00a7f \u00a7f\ua508 \u00a77\u00a77", (Object)"TITAN");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7a\u25cf\u00a7f \u00a7f\ua504 \u00a77\u00a77", (Object)"HERO");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7c\u25cf\u00a7f \u00a7f\ua504 \u00a77\u00a77", (Object)"HERO");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a76\u25cf\u00a7f \u00a7f\ua504 \u00a77\u00a77", (Object)"HERO");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7c\u25cf\u00a7f \u00a7f\ua500 \u00a77\u00a77", (Object)"PLAYER");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a7a\u25cf\u00a7f \u00a7f\ua500 \u00a77\u00a77", (Object)"PLAYER");
        PRIVILEGE_REPLACEMENTS.put((Object)"\u00a76\u25cf\u00a7f \u00a7f\ua500 \u00a77\u00a77", (Object)"PLAYER");
    }
}

