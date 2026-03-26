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
 */
package ru.levin.manager.staffManager;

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

public class StaffManager {
    private static final List<String> staffNames = new ArrayList();
    private final File file;

    public StaffManager() {
        this.file = new File(class_310.method_1551().field_1697, "\\files\\staff.ew");
    }

    public void init() throws Exception {
        if (!this.file.exists()) {
            this.file.createNewFile();
        } else {
            this.readStaffs();
        }
    }

    public void addStaff(String name) {
        staffNames.add((Object)name);
        this.updateFile();
    }

    public boolean isStaff(String staffName) {
        return staffNames.stream().anyMatch(staff -> staff.equals((Object)staffName));
    }

    public void removeStaff(String name) {
        staffNames.removeIf(friend -> friend.equalsIgnoreCase(name));
    }

    public void clearStaffs() {
        staffNames.clear();
        this.updateFile();
    }

    public List<String> getStaffNames() {
        return staffNames;
    }

    public void updateFile() {
        try {
            StringBuilder builder = new StringBuilder();
            staffNames.forEach(friend -> builder.append(friend).append("\n"));
            Files.write((Path)this.file.toPath(), (byte[])builder.toString().getBytes(), (OpenOption[])new OpenOption[0]);
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void reload() {
        staffNames.clear();
        this.readStaffs();
    }

    private void readStaffs() {
        try {
            String line;
            BufferedReader reader = new BufferedReader((Reader)new InputStreamReader((InputStream)new DataInputStream((InputStream)new FileInputStream(this.file.getAbsolutePath()))));
            while ((line = reader.readLine()) != null) {
                staffNames.add((Object)line);
            }
            reader.close();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}

