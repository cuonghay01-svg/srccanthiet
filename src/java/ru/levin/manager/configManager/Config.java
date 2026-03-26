/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  java.io.File
 *  java.lang.Exception
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.util.List
 *  java.util.function.Consumer
 */
package ru.levin.manager.configManager;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.util.List;
import java.util.function.Consumer;
import ru.levin.manager.Manager;
import ru.levin.manager.configManager.ConfigManager;
import ru.levin.manager.themeManager.Style;
import ru.levin.manager.themeManager.StyleManager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionManager;
import ru.levin.protect.UserProfile;

public final class Config {
    private final File file;

    public Config(String name) {
        this.file = new File(Manager.CONFIG_MANAGER.CONFIG_DIR, name + ".cfg");
        if (!this.file.exists()) {
            try {
                this.file.createNewFile();
            }
            catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public JsonObject save() {
        JsonObject jsonObject = new JsonObject();
        JsonObject modulesObject = new JsonObject();
        Manager.FUNCTION_MANAGER.getFunctions().forEach(module -> modulesObject.add(module.name, (JsonElement)module.save()));
        jsonObject.add("Features", (JsonElement)modulesObject);
        JsonObject otherObject = new JsonObject();
        if (!otherObject.has("author")) {
            otherObject.addProperty("author", Manager.USER_PROFILE.getName());
        }
        if (!otherObject.has("time")) {
            otherObject.addProperty("time", (Number)System.currentTimeMillis());
        }
        if (Manager.STYLE_MANAGER.getTheme() != null) {
            otherObject.addProperty("theme", Manager.STYLE_MANAGER.getTheme().name);
        }
        jsonObject.add("Others", (JsonElement)otherObject);
        return jsonObject;
    }

    public void load(JsonObject object, String configuration, boolean start) {
        JsonObject otherObject;
        if (object.has("Features")) {
            JsonObject modulesObject = object.getAsJsonObject("Features");
            Manager.FUNCTION_MANAGER.getFunctions().forEach(module -> {
                if (!start && module.isState()) {
                    module.setState(false);
                }
                module.load(modulesObject.getAsJsonObject(module.name));
            });
        }
        if (object.has("Others") && (otherObject = object.getAsJsonObject("Others")).has("theme")) {
            String themeName = otherObject.get("theme").getAsString();
            Manager.STYLE_MANAGER.getStyles().forEach(style -> {
                if (style.name.equals((Object)themeName)) {
                    Manager.STYLE_MANAGER.setTheme((Style)style);
                }
            });
        }
    }

    public File getFile() {
        return this.file;
    }
}

