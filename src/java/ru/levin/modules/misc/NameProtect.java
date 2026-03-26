/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  java.lang.Object
 *  java.lang.String
 *  net.minecraft.class_310
 *  net.minecraft.class_320
 */
package ru.levin.modules.misc;

import com.mojang.authlib.GameProfile;
import net.minecraft.class_310;
import net.minecraft.class_320;
import ru.levin.events.Event;
import ru.levin.manager.Manager;
import ru.levin.manager.friendManager.FriendManager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.Type;
import ru.levin.modules.setting.BooleanSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.modules.setting.TextSetting;

@FunctionAnnotation(name="NameProtect", desc="", type=Type.Misc)
public class NameProtect
extends Function {
    public final TextSetting text = new TextSetting("\u041d\u0438\u043a", "levin1337");
    public final BooleanSetting friend = new BooleanSetting("\u0421\u043a\u0440\u044b\u0432\u0430\u0442\u044c \u0434\u0440\u0443\u0437\u0435\u0439", true);

    public NameProtect() {
        this.addSettings(this.text, this.friend);
    }

    public String getCustomName() {
        return Manager.FUNCTION_MANAGER.nameProtect.state ? this.text.getValue().replaceAll("&", "\u00a7") : mc.method_53462().getName();
    }

    public String getProtectedName(String originalName) {
        if (!Manager.FUNCTION_MANAGER.nameProtect.state) {
            return originalName;
        }
        if (this.isSelf(originalName)) {
            return this.applyFormatting(this.text.getValue());
        }
        if (this.friend.get() && Manager.FRIEND_MANAGER.isFriend(originalName)) {
            return this.applyFormatting(this.text.getValue());
        }
        return originalName;
    }

    private String applyFormatting(String name) {
        return name.replace('&', '\u00a7');
    }

    private boolean isSelf(String name) {
        return name.equals((Object)mc.method_1548().method_1676());
    }

    @Override
    public void onEvent(Event event) {
    }
}

