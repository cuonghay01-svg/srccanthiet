/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.gson.JsonElement
 *  com.google.gson.JsonObject
 *  java.lang.Boolean
 *  java.lang.Class
 *  java.lang.Exception
 *  java.lang.Number
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.annotation.Annotation
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.List
 *  ru.levin.manager.notificationManager.NotificationType
 *  ru.levin.modules.FunctionAnnotation
 *  ru.levin.modules.Type
 *  ru.levin.modules.setting.BooleanSetting
 *  ru.levin.modules.setting.ModeSetting
 *  ru.levin.modules.setting.SliderSetting
 *  ru.levin.modules.setting.TextSetting
 */
package ru.levin.modules;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import ru.levin.events.Event;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.Manager;
import ru.levin.manager.notificationManager.NotificationManager;
import ru.levin.manager.notificationManager.NotificationType;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.Type;
import ru.levin.modules.misc.ClientSounds;
import ru.levin.modules.setting.BindBooleanSetting;
import ru.levin.modules.setting.BindSetting;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.ModeSetting;
import ru.levin.modules.setting.MultiSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.SliderSetting;
import ru.levin.modules.setting.TextSetting;
import ru.levin.util.player.AudioUtil;

public abstract class Function
implements IMinecraft {
    private final FunctionAnnotation initerFunctions = (FunctionAnnotation)this.getClass().getAnnotation(FunctionAnnotation.class);
    public String name;
    public String keywords;
    private Type category;
    public int bind;
    public String desc;
    public boolean state;
    public boolean expanded;
    private final ArrayList<Setting> settings = new ArrayList();

    public Function() {
        this.initializeProperties();
    }

    public Function(String name, Type category) {
        this.name = name;
        this.category = category;
        this.state = false;
        this.bind = 0;
    }

    private void initializeProperties() {
        this.name = this.initerFunctions.name();
        this.desc = this.initerFunctions.desc();
        this.category = this.initerFunctions.type();
        this.keywords = Arrays.toString((Object[])this.initerFunctions.keywords());
        this.state = false;
        this.bind = this.initerFunctions.key();
    }

    public abstract void onEvent(Event var1);

    public final void setState(boolean enabled) {
        if (this.state == enabled) {
            return;
        }
        this.state = enabled;
        try {
            if (this.state) {
                this.onEnable();
            } else {
                this.onDisable();
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void onEnable() {
    }

    protected void onDisable() {
    }

    public /* varargs */ void addSettings(Setting ... options) {
        this.settings.addAll((Collection)Arrays.asList((Object[])options));
    }

    public void toggle() {
        this.state = !this.state;
        try {
            if (this.state) {
                this.onEnable();
                this.playSound(true);
            } else {
                this.onDisable();
                this.playSound(false);
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        Manager.NOTIFICATION_MANAGER.add(this.state ? NotificationType.SUCCESS : NotificationType.REMOVED, this.name, "\u041c\u043e\u0434\u0443\u043b\u044c " + (this.state ? "\u0432\u043a\u043b\u044e\u0447\u0435\u043d!" : "\u0432\u044b\u043a\u043b\u044e\u0447\u0435\u043d!"), 2);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Lifted jumps to return sites
     */
    private void playSound(boolean enable) {
        clientSounds = Manager.FUNCTION_MANAGER.clientSounds;
        if (!clientSounds.state) {
            return;
        }
        var5_4 = mode = clientSounds.mode.get();
        var6_5 = -1;
        switch (var5_4.hashCode()) {
            case -1774937474: {
                if (!var5_4.equals((Object)"Type-1")) break;
                var6_5 = 0;
                break;
            }
            case -1774937473: {
                if (!var5_4.equals((Object)"Type-2")) break;
                var6_5 = 1;
                break;
            }
            case -1774937472: {
                if (!var5_4.equals((Object)"Type-3")) break;
                var6_5 = 2;
                break;
            }
            case -1774937471: {
                if (!var5_4.equals((Object)"Type-4")) break;
                var6_5 = 3;
            }
        }
        switch (var6_5) {
            case 0: {
                soundFile = enable != false ? "nuron.wav" : "nuroff.wav";
                ** break;
            }
            case 1: {
                soundFile = enable != false ? "akron.wav" : "akroff.wav";
                ** break;
            }
            case 2: {
                soundFile = enable != false ? "celon.wav" : "celoff.wav";
                ** break;
            }
            case 3: {
                soundFile = enable != false ? "enableold.wav" : "disableold.wav";
                ** break;
            }
        }
        return;
lbl36: // 4 sources:
        AudioUtil.playSound(soundFile);
    }

    public Type getCategory() {
        return this.category;
    }

    public boolean isState() {
        return this.state;
    }

    public List<Setting> getSettings() {
        return this.settings;
    }

    public int getBindCode() {
        return this.bind;
    }

    public void setBindCode(int key) {
        this.bind = key;
    }

    public JsonObject save() {
        JsonObject object = new JsonObject();
        object.addProperty("state", Boolean.valueOf((boolean)this.state));
        object.addProperty("keyIndex", (Number)this.bind);
        JsonObject propertiesObject = new JsonObject();
        for (Setting set : this.settings) {
            if (set instanceof BindBooleanSetting) {
                BindBooleanSetting bbs = (BindBooleanSetting)set;
                JsonObject bbsObject = new JsonObject();
                bbsObject.addProperty("state", Boolean.valueOf((boolean)bbs.get()));
                bbsObject.addProperty("bindKey", (Number)bbs.getBindKey());
                propertiesObject.add(bbs.getName(), (JsonElement)bbsObject);
                continue;
            }
            if (set instanceof BooleanSetting) {
                BooleanSetting bs = (BooleanSetting)set;
                propertiesObject.addProperty(set.getName(), Boolean.valueOf((boolean)bs.get()));
                continue;
            }
            if (set instanceof MultiSetting) {
                MultiSetting ms = (MultiSetting)set;
                propertiesObject.addProperty(set.getName(), ms.getConfigValue());
                continue;
            }
            if (set instanceof ModeSetting) {
                ModeSetting ms = (ModeSetting)set;
                propertiesObject.addProperty(set.getName(), ms.get());
                continue;
            }
            if (set instanceof SliderSetting) {
                SliderSetting ss = (SliderSetting)set;
                propertiesObject.addProperty(set.getName(), ss.get());
                continue;
            }
            if (set instanceof BindSetting) {
                BindSetting bs = (BindSetting)set;
                propertiesObject.addProperty(set.getName(), (Number)bs.getKey());
                continue;
            }
            if (!(set instanceof TextSetting)) continue;
            TextSetting ts = (TextSetting)set;
            propertiesObject.addProperty(set.getName(), ts.getValue());
        }
        object.add("Settings", (JsonElement)propertiesObject);
        return object;
    }

    public void load(JsonObject object) {
        JsonElement settingsElement;
        if (object == null) {
            return;
        }
        if (object.has("state")) {
            this.setState(object.get("state").getAsBoolean());
        }
        if (object.has("keyIndex")) {
            this.setBindCode(object.get("keyIndex").getAsInt());
        }
        if ((settingsElement = object.get("Settings")) == null || !settingsElement.isJsonObject()) {
            return;
        }
        JsonObject propertiesObject = settingsElement.getAsJsonObject();
        for (Setting set : this.settings) {
            String name = set.getName();
            if (!propertiesObject.has(name)) continue;
            if (set instanceof BindBooleanSetting) {
                BindBooleanSetting bbs = (BindBooleanSetting)set;
                if (propertiesObject.get(name).isJsonObject()) {
                    JsonObject bbsObject = propertiesObject.getAsJsonObject(name);
                    if (bbsObject.has("state")) {
                        bbs.set(bbsObject.get("state").getAsBoolean());
                    }
                    if (!bbsObject.has("bindKey")) continue;
                    bbs.setKey(bbsObject.get("bindKey").getAsInt());
                    continue;
                }
            }
            if (set instanceof BooleanSetting) {
                BooleanSetting bs = (BooleanSetting)set;
                bs.set(propertiesObject.get(name).getAsBoolean());
                continue;
            }
            if (set instanceof MultiSetting) {
                MultiSetting ms = (MultiSetting)set;
                ms.setConfigValue(propertiesObject.get(name).getAsString());
                continue;
            }
            if (set instanceof ModeSetting) {
                ModeSetting ms = (ModeSetting)set;
                ms.set(propertiesObject.get(name).getAsString());
                continue;
            }
            if (set instanceof SliderSetting) {
                SliderSetting ss = (SliderSetting)set;
                ss.set((double)propertiesObject.get(name).getAsFloat());
                continue;
            }
            if (set instanceof BindSetting) {
                BindSetting bs = (BindSetting)set;
                bs.setKey(propertiesObject.get(name).getAsInt());
                continue;
            }
            if (!(set instanceof TextSetting)) continue;
            TextSetting ts = (TextSetting)set;
            ts.setValue(propertiesObject.get(name).getAsString());
        }
    }
}

