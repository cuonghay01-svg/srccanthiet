/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.File
 *  java.io.IOException
 *  java.lang.Object
 *  java.lang.String
 *  java.nio.file.Files
 *  java.nio.file.LinkOption
 *  java.nio.file.Path
 *  java.nio.file.attribute.DosFileAttributeView
 *  java.util.List
 *  java.util.concurrent.CopyOnWriteArrayList
 *  net.minecraft.class_310
 *  net.minecraft.class_437
 *  ru.levin.modules.FunctionAnnotation
 *  ru.levin.modules.Type
 *  ru.levin.screens.unhook.UnHookScreen
 */
package ru.levin.modules.misc;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.DosFileAttributeView;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import net.minecraft.class_310;
import net.minecraft.class_437;
import ru.levin.events.Event;
import ru.levin.manager.Manager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionAnnotation;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.Type;
import ru.levin.modules.setting.BindSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.screens.unhook.UnHookScreen;

@FunctionAnnotation(name="UnHook", keywords={"SelfDestruct"}, desc="\u041e\u0442\u043a\u043b\u044e\u0447\u0435\u043d\u0438\u0435 \u0447\u0438\u0442\u0430 \u0434\u043b\u044f \u043f\u0440\u043e\u0445\u043e\u0436\u0434\u0435\u043d\u0438\u044f \u043f\u0440\u043e\u0432\u0435\u0440\u043a\u0438", type=Type.Misc)
public class UnHook
extends Function {
    public static BindSetting unHookKey = new BindSetting("\u041a\u043d\u043e\u043f\u043a\u0430 \u0432\u043e\u0437\u0432\u0440\u0430\u0442\u0430", 260);
    public static final List<Function> functionsToBack = new CopyOnWriteArrayList();

    public UnHook() {
        this.addSettings(unHookKey);
    }

    @Override
    public void onEvent(Event event) {
    }

    @Override
    protected void onEnable() {
        mc.method_1507((class_437)new UnHookScreen());
        super.onEnable();
    }

    public void onUnhook() {
        functionsToBack.clear();
        for (int i = 0; i < Manager.FUNCTION_MANAGER.getFunctions().size(); ++i) {
            Function function = (Function)Manager.FUNCTION_MANAGER.getFunctions().get(i);
            if (!function.state || function == this) continue;
            functionsToBack.add((Object)function);
            function.setState(false);
        }
        File folder = new File("C:\\ExosWare");
        if (folder.exists()) {
            try {
                Path folderPathObj = folder.toPath();
                DosFileAttributeView attributes = (DosFileAttributeView)Files.getFileAttributeView((Path)folderPathObj, DosFileAttributeView.class, (LinkOption[])new LinkOption[0]);
                attributes.setHidden(true);
            }
            catch (IOException folderPathObj) {
                // empty catch block
            }
        }
        this.toggle();
    }
}

