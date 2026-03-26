/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParseException
 *  com.google.gson.JsonParser
 *  java.io.File
 *  java.io.FileInputStream
 *  java.io.FileOutputStream
 *  java.io.IOException
 *  java.io.InputStream
 *  java.io.InputStreamReader
 *  java.io.OutputStream
 *  java.io.OutputStreamWriter
 *  java.io.PrintStream
 *  java.io.Reader
 *  java.lang.ClassCastException
 *  java.lang.Exception
 *  java.lang.NullPointerException
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Throwable
 *  java.nio.charset.Charset
 *  java.nio.charset.StandardCharsets
 *  java.util.ArrayList
 *  java.util.List
 *  net.minecraft.class_310
 *  ru.levin.manager.configManager.Config
 */
package ru.levin.manager.configManager;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.Reader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.class_310;
import ru.levin.manager.ClientManager;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.configManager.Config;

public final class ConfigManager
implements IMinecraft {
    public final File CONFIG_DIR;
    private final File autoCfgDir;
    private final JsonParser jsonParser;

    public ConfigManager() {
        this.CONFIG_DIR = new File(class_310.method_1551().field_1697, "\\files\\configs");
        this.autoCfgDir = new File(class_310.method_1551().field_1697, "\\files\\configs\\AUTOCFG.cfg");
        this.jsonParser = new JsonParser();
    }

    public void init() throws Exception {
        if (!this.CONFIG_DIR.exists()) {
            this.CONFIG_DIR.mkdirs();
        } else if (this.autoCfgDir.exists()) {
            this.loadConfiguration("AUTOCFG", true);
            System.out.println("[+] \u0417\u0430\u0433\u0440\u0443\u0436\u0430\u044e AutoCfg...");
        } else {
            System.out.println("[-] AutoCfg \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d");
            this.autoCfgDir.createNewFile();
        }
    }

    public List<String> getAllConfigurations() {
        ArrayList configurations = new ArrayList();
        File[] files = this.CONFIG_DIR.listFiles();
        if (files != null) {
            for (File file : files) {
                if (!file.isFile() || !file.getName().endsWith(".cfg")) continue;
                String configName = file.getName().substring(0, file.getName().lastIndexOf(".cfg"));
                configurations.add((Object)configName);
            }
        }
        return configurations;
    }

    public void loadConfiguration(String configuration, boolean start) {
        Config config = this.findConfig(configuration);
        if (config == null) {
            ClientManager.message("\u041a\u043e\u043d\u0444\u0438\u0433 " + configuration + " \u043d\u0435 \u0431\u044b\u043b \u043d\u0430\u0439\u0434\u0435\u043d!");
            return;
        }
        try {
            JsonElement element = this.readJsonFromFile(config.getFile());
            if (element != null && element.isJsonObject()) {
                config.load(element.getAsJsonObject(), configuration, start);
                ClientManager.message("\u041a\u043e\u043d\u0444\u0438\u0433 " + configuration + " \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u0437\u0430\u0433\u0440\u0443\u0436\u0435\u043d.");
            } else {
                this.saveConfiguration(configuration);
                ClientManager.message("\u041a\u043e\u043d\u0444\u0438\u0433 " + configuration + " \u0431\u044b\u043b \u0441\u043e\u0437\u0434\u0430\u043d, \u0442\u0430\u043a \u043a\u0430\u043a \u043e\u0442\u0441\u0443\u0442\u0441\u0442\u0432\u043e\u0432\u0430\u043b \u0438\u043b\u0438 \u0431\u044b\u043b \u043f\u043e\u0432\u0440\u0435\u0436\u0434\u0451\u043d.");
            }
        }
        catch (JsonParseException e) {
            ClientManager.message("\u041e\u0448\u0438\u0431\u043a\u0430 \u0440\u0430\u0437\u0431\u043e\u0440\u0430 JSON-\u0441\u0442\u0440\u043e\u043a\u0438 \u0432 \u043a\u043e\u043d\u0444\u0438\u0433\u0435 " + configuration + "!");
        }
        catch (NullPointerException e) {
            ClientManager.message("\u041a\u043e\u043d\u0444\u0438\u0433 " + configuration + " \u0443\u0441\u0442\u0430\u0440\u0435\u043b \u0438 \u043d\u0435 \u043c\u043e\u0436\u0435\u0442 \u0431\u044b\u0442\u044c \u0437\u0430\u0433\u0440\u0443\u0436\u0435\u043d!");
        }
        catch (ClassCastException classCastException) {
            ClientManager.message("\u041a\u043e\u043d\u0444\u0438\u0433 " + configuration + " \u043f\u0443\u0441\u0442\u043e\u0439 \u0438\u043b\u0438 \u0441\u043e\u0434\u0435\u0440\u0436\u0438\u0442 \u043d\u0435\u043f\u0440\u0430\u0432\u0438\u043b\u044c\u043d\u044b\u0435 \u0434\u0430\u043d\u043d\u044b\u0435!");
        }
    }

    private JsonElement readJsonFromFile(File file) {
        JsonElement jsonElement;
        InputStreamReader reader = new InputStreamReader((InputStream)new FileInputStream(file), StandardCharsets.UTF_8);
        try {
            jsonElement = this.jsonParser.parse((Reader)reader);
        }
        catch (Throwable throwable) {
            try {
                try {
                    reader.close();
                }
                catch (Throwable throwable2) {
                    throwable.addSuppressed(throwable2);
                }
                throw throwable;
            }
            catch (IOException e) {
                e.printStackTrace();
                return null;
            }
        }
        reader.close();
        return jsonElement;
    }

    public void saveConfiguration(String configuration) {
        Config config = this.findConfig(configuration);
        if (config == null) {
            config = new Config(configuration);
        }
        this.writeJsonToFile(config.getFile(), (JsonElement)config.save());
        System.out.println("[+] \u041a\u043e\u043d\u0444\u0438\u0433 " + configuration + " \u0441\u043e\u0445\u0440\u0430\u043d\u0451\u043d");
    }

    private void writeJsonToFile(File file, JsonElement jsonElement) {
        try {
            OutputStreamWriter writer = new OutputStreamWriter((OutputStream)new FileOutputStream(file), StandardCharsets.UTF_8);
            try {
                String jsonString = new GsonBuilder().setPrettyPrinting().create().toJson(jsonElement);
                writer.write(jsonString);
            }
            catch (Throwable jsonString) {
                try {
                    writer.close();
                }
                catch (Throwable throwable) {
                    jsonString.addSuppressed(throwable);
                }
                throw jsonString;
            }
            writer.close();
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    public Config findConfig(String configName) {
        if (configName == null) {
            return null;
        }
        if (new File(this.CONFIG_DIR, configName + ".cfg").exists()) {
            return new Config(configName);
        }
        return null;
    }

    public void deleteConfig(String configName) {
        boolean deleted;
        File file;
        if (configName == null) {
            return;
        }
        Config config = this.findConfig(configName);
        if (config != null && (file = config.getFile()).exists() && !(deleted = file.delete())) {
            System.out.println("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0443\u0434\u0430\u043b\u0438\u0442\u044c \u043a\u043e\u043d\u0444\u0438\u0433 " + file.getAbsolutePath());
        }
    }
}

