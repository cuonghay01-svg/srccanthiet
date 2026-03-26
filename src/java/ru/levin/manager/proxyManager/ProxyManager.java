/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  com.google.gson.JsonParser
 *  java.io.File
 *  java.io.IOException
 *  java.io.PrintStream
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.lang.reflect.Type
 *  java.nio.charset.Charset
 *  java.nio.charset.StandardCharsets
 *  java.util.HashMap
 *  net.minecraft.class_310
 *  net.minecraft.class_4185
 *  org.apache.commons.io.FileUtils
 *  ru.levin.manager.proxyManager.Proxy
 *  ru.levin.manager.proxyManager.ProxyManager$1
 */
package ru.levin.manager.proxyManager;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import net.minecraft.class_310;
import net.minecraft.class_4185;
import org.apache.commons.io.FileUtils;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.proxyManager.Proxy;
import ru.levin.manager.proxyManager.ProxyManager;

/*
 * Exception performing whole class analysis.
 */
public class ProxyManager
implements IMinecraft {
    private final File CONFIG_PATH;
    public HashMap<String, Proxy> accounts;
    public String lastPlayerName;
    public static boolean proxyEnabled;
    public static Proxy proxy;
    public static Proxy lastUsedProxy;
    public static class_4185 proxyMenuButton;

    public ProxyManager() {
        this.CONFIG_PATH = new File(class_310.method_1551().field_1697, "files/proxy.ew");
        this.accounts = new HashMap();
        this.lastPlayerName = "";
    }

    public static String getLastUsedProxyIp() {
        return ProxyManager.lastUsedProxy.ipPort.isEmpty() ? "none" : lastUsedProxy.getIp();
    }

    public void init() {
        try {
            if (!this.CONFIG_PATH.exists() && !this.CONFIG_PATH.createNewFile()) {
                System.out.println("Error creating proxy config file");
                return;
            }
            String content = FileUtils.readFileToString((File)this.CONFIG_PATH, (Charset)StandardCharsets.UTF_8);
            if (!content.isEmpty()) {
                JsonObject json = JsonParser.parseString((String)content).getAsJsonObject();
                proxyEnabled = json.get("proxy-enabled").getAsBoolean();
                Type type = new /* Unavailable Anonymous Inner Class!! */.getType();
                this.accounts = (HashMap)new Gson().fromJson(json.get("accounts"), type);
                if (this.accounts == null) {
                    this.accounts = new HashMap();
                }
            }
        }
        catch (Exception e) {
            System.out.println("Error reading proxy config");
            e.printStackTrace();
        }
    }

    public void setDefaultProxy(Proxy proxy) {
        this.accounts.put((Object)"", (Object)proxy);
    }

    public void saveConfig() {
        try {
            JsonObject json = new JsonObject();
            json.addProperty("proxy-enabled", Boolean.valueOf((boolean)proxyEnabled));
            json.add("accounts", new Gson().toJsonTree(this.accounts));
            FileUtils.write((File)this.CONFIG_PATH, (CharSequence)new GsonBuilder().setPrettyPrinting().create().toJson((JsonElement)json), (Charset)StandardCharsets.UTF_8);
        }
        catch (IOException e) {
            System.out.println("Error saving proxy config");
            e.printStackTrace();
        }
    }

    static {
        proxyEnabled = false;
        proxy = new Proxy();
        lastUsedProxy = new Proxy();
    }
}

