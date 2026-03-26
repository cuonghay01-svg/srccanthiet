/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.BufferedReader
 *  java.io.BufferedWriter
 *  java.io.File
 *  java.io.FileReader
 *  java.io.FileWriter
 *  java.io.IOException
 *  java.io.Reader
 *  java.io.Writer
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.Throwable
 *  java.util.HashSet
 *  java.util.Objects
 *  java.util.Set
 *  net.minecraft.class_1792
 *  net.minecraft.class_2960
 *  net.minecraft.class_310
 *  net.minecraft.class_7922
 *  net.minecraft.class_7923
 */
package ru.levin.manager.modulesManager;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import net.minecraft.class_1792;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_7922;
import net.minecraft.class_7923;

public class ChestStealerManager {
    private final File file;
    private final Set<class_1792> whitelist = new HashSet();

    public ChestStealerManager() {
        this.file = new File(new File((File)Objects.requireNonNull((Object)class_310.method_1551().field_1697), "files/modules"), "cheststealer.ew");
        this.load();
        if (this.whitelist.isEmpty()) {
            this.addDefaultItems();
            this.save();
        }
    }

    private void addDefaultItems() {
        this.addItem("minecraft:totem_of_undying");
        this.addItem("minecraft:player_head");
    }

    public boolean addItem(String name) {
        class_1792 item;
        class_2960 id = class_2960.method_12829((String)name);
        if (id != null && class_7923.field_41178.method_10250(id) && this.whitelist.add((Object)(item = (class_1792)class_7923.field_41178.method_63535(id)))) {
            this.save();
            return true;
        }
        return false;
    }

    public boolean removeItem(String name) {
        class_1792 item;
        class_2960 id = class_2960.method_12829((String)name);
        if (id != null && class_7923.field_41178.method_10250(id) && this.whitelist.remove((Object)(item = (class_1792)class_7923.field_41178.method_63535(id)))) {
            this.save();
            return true;
        }
        return false;
    }

    public boolean isAllowed(class_1792 item) {
        return this.whitelist.contains((Object)item);
    }

    public Set<class_1792> getWhitelist() {
        return this.whitelist;
    }

    private void save() {
        try {
            this.file.getParentFile().mkdirs();
            BufferedWriter writer = new BufferedWriter((Writer)new FileWriter(this.file));
            try {
                for (class_1792 item : this.whitelist) {
                    class_2960 id = class_7923.field_41178.method_10221((Object)item);
                    writer.write(id.toString());
                    writer.newLine();
                }
            }
            catch (Throwable throwable) {
                try {
                    writer.close();
                }
                catch (Throwable item) {
                    throwable.addSuppressed(item);
                }
                throw throwable;
            }
            writer.close();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void load() {
        this.whitelist.clear();
        if (!this.file.exists()) {
            return;
        }
        try {
            BufferedReader reader = new BufferedReader((Reader)new FileReader(this.file));
            try {
                String line;
                while ((line = reader.readLine()) != null) {
                    class_2960 id = class_2960.method_12829((String)line.trim());
                    if (id == null || !class_7923.field_41178.method_10250(id)) continue;
                    this.whitelist.add((Object)((class_1792)class_7923.field_41178.method_63535(id)));
                }
            }
            catch (Throwable line) {
                try {
                    reader.close();
                }
                catch (Throwable id) {
                    line.addSuppressed(id);
                }
                throw line;
            }
            reader.close();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
}

