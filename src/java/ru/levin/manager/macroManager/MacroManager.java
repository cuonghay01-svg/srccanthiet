/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.BufferedReader
 *  java.io.DataInputStream
 *  java.io.File
 *  java.io.FileInputStream
 *  java.io.InputStream
 *  java.io.InputStreamReader
 *  java.io.Reader
 *  java.lang.Exception
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
 *  java.nio.file.Files
 *  java.nio.file.OpenOption
 *  java.nio.file.Path
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.function.Consumer
 *  java.util.function.Predicate
 *  java.util.stream.Stream
 *  net.minecraft.class_310
 *  net.minecraft.class_634
 *  net.minecraft.class_746
 */
package ru.levin.manager.macroManager;

import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_746;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.macroManager.Macro;

public class MacroManager {
    public List<Macro> macros = new ArrayList();
    private static final File macroFile = new File(class_310.method_1551().field_1697, "\\files\\macros.ew");

    public List<Macro> getMacros() {
        return this.macros;
    }

    public void init() throws Exception {
        if (!macroFile.exists()) {
            macroFile.createNewFile();
        } else {
            this.readMacro();
        }
    }

    public void addMacros(Macro macro) {
        this.macros.add((Object)macro);
        this.updateFile();
    }

    public Macro getMacroByKey(int key) {
        for (Macro macro : this.macros) {
            if (macro.getKey() != key) continue;
            return macro;
        }
        return null;
    }

    public void deleteMacro(int key) {
        this.macros.removeIf(macro -> macro.getKey() == key);
        this.updateFile();
    }

    public void onKeyPressed(int key) {
        try {
            int processedKey = key >= 0 ? key : -(100 + key + 2);
            this.macros.stream().filter(macro -> macro.getKey() == processedKey).forEach(macro -> {
                String msg = macro.getMessage().trim();
                if (msg.startsWith("/")) {
                    IMinecraft.mc.field_1724.field_3944.method_45730(msg.substring(1));
                } else {
                    IMinecraft.mc.field_1724.field_3944.method_45729(msg);
                }
            });
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void updateFile() {
        try {
            StringBuilder builder = new StringBuilder();
            this.macros.forEach(macro -> builder.append(macro.getMessage()).append(":").append(String.valueOf((int)macro.getKey()).toUpperCase()).append("\n"));
            Files.write((Path)macroFile.toPath(), (byte[])builder.toString().getBytes(), (OpenOption[])new OpenOption[0]);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void readMacro() {
        try {
            String line;
            FileInputStream fileInputStream = new FileInputStream(macroFile.getAbsolutePath());
            BufferedReader reader = new BufferedReader((Reader)new InputStreamReader((InputStream)new DataInputStream((InputStream)fileInputStream)));
            while ((line = reader.readLine()) != null) {
                String curLine = line.trim();
                String command = curLine.split(":")[0];
                String key = curLine.split(":")[1];
                this.macros.add((Object)new Macro(command, Integer.parseInt((String)key)));
            }
            reader.close();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}

