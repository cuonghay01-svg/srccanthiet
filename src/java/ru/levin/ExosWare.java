/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.File
 *  java.io.IOException
 *  java.io.PrintStream
 *  java.lang.CharSequence
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.Process
 *  java.lang.Runnable
 *  java.lang.Runtime
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Thread
 *  java.nio.file.Files
 *  java.nio.file.LinkOption
 *  java.nio.file.Path
 *  java.nio.file.attribute.DosFileAttributeView
 *  java.util.Iterator
 *  java.util.LinkedHashMap
 *  java.util.List
 *  java.util.Objects
 *  java.util.function.Consumer
 *  net.fabricmc.api.ModInitializer
 *  net.minecraft.class_2960
 *  net.minecraft.class_310
 *  net.minecraft.class_437
 */
package ru.levin;

import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.attribute.DosFileAttributeView;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;
import net.fabricmc.api.ModInitializer;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_437;
import ru.levin.events.Event;
import ru.levin.events.impl.input.EventKey;
import ru.levin.manager.ClientManager;
import ru.levin.manager.Manager;
import ru.levin.manager.SyncManager;
import ru.levin.manager.accountManager.AccountManager;
import ru.levin.manager.commandManager.CommandManager;
import ru.levin.manager.configManager.ConfigManager;
import ru.levin.manager.dragManager.DragManager;
import ru.levin.manager.dragManager.Dragging;
import ru.levin.manager.fontManager.FontUtils;
import ru.levin.manager.friendManager.FriendManager;
import ru.levin.manager.ircManager.IrcManager;
import ru.levin.manager.macroManager.MacroManager;
import ru.levin.manager.modulesManager.ChestStealerManager;
import ru.levin.manager.notificationManager.NotificationManager;
import ru.levin.manager.proxyManager.ProxyManager;
import ru.levin.manager.staffManager.StaffManager;
import ru.levin.manager.themeManager.StyleManager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.misc.ClientSounds;
import ru.levin.modules.misc.Globals;
import ru.levin.modules.misc.UnHook;
import ru.levin.modules.render.ClickGUI;
import ru.levin.modules.setting.BindBooleanSetting;
import ru.levin.modules.setting.BindSetting;
import ru.levin.modules.setting.MultiSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.protect.NativeHelper;
import ru.levin.protect.UserProfile;
import ru.levin.util.color.ColorUtil;
import ru.levin.util.player.AudioUtil;
import ru.levin.util.render.providers.ResourceProvider;

public final class ExosWare
implements ModInitializer {
    private static ExosWare instance;
    private final File directory;
    private final File directoryAddon;
    public final String name = "ExosWare client";
    boolean initialized;

    public static ExosWare getInstance() {
        return instance;
    }

    public ExosWare() {
        instance = this;
        this.directory = new File((File)Objects.requireNonNull((Object)class_310.method_1551().field_1697), "files");
        this.directoryAddon = new File((File)Objects.requireNonNull((Object)class_310.method_1551().field_1697), "files/modules");
    }

    private void setupProtection() {
        NativeHelper.setProfile();
    }

    public void onInitialize() {
        this.setupProtection();
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            try {
                this.shutDown();
            }
            catch (Exception exception) {
                // empty catch block
            }
        }));
    }

    public void init() {
        this.ensureDirectoryExists();
        try {
            Manager.SYNC_MANAGER = new SyncManager();
            Manager.FUNCTION_MANAGER = new FunctionManager();
            Manager.STYLE_MANAGER = new StyleManager();
            Manager.STYLE_MANAGER.init();
            Manager.ACCOUNT_MANAGER = new AccountManager();
            Manager.ACCOUNT_MANAGER.init();
            Manager.FONT_MANAGER = new FontUtils();
            Manager.FONT_MANAGER.init();
            Manager.COMMAND_MANAGER = new CommandManager();
            Manager.DRAG_MANAGER = new DragManager();
            Manager.DRAG_MANAGER.init();
            Manager.MACROS_MANAGER = new MacroManager();
            Manager.MACROS_MANAGER.init();
            Manager.FRIEND_MANAGER = new FriendManager();
            Manager.FRIEND_MANAGER.init();
            Manager.STAFF_MANAGER = new StaffManager();
            Manager.STAFF_MANAGER.init();
            Manager.NOTIFICATION_MANAGER = new NotificationManager();
            Manager.CHESTSTEALER_MANAGER = new ChestStealerManager();
            Manager.PROXY_MANAGER = new ProxyManager();
            Manager.PROXY_MANAGER.init();
            Manager.IRC_MANAGER = new IrcManager();
            Manager.IRC_MANAGER.connect(Manager.USER_PROFILE.getName());
            Manager.CONFIG_MANAGER = new ConfigManager();
            Manager.CONFIG_MANAGER.init();
            ColorUtil.loadImage(ResourceProvider.color_image);
            if (Manager.FUNCTION_MANAGER.clientSounds.check.get("\u0412\u0445\u043e\u0434 \u0432 \u043a\u043b\u0438\u0435\u043d\u0442")) {
                AudioUtil.playSound("join.wav");
            }
            this.initialized = true;
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void keyPress(int key) {
        int processedKey = key >= 0 ? key : -(100 + key + 2);
        Event.call(new EventKey(processedKey));
        if (key == UnHook.unHookKey.getKey() && ClientManager.legitMode) {
            UnHook.functionsToBack.forEach(function -> function.setState(true));
            Iterator folder = new File("C:\\ExosWare");
            if (folder.exists()) {
                try {
                    Path folderPathObj = folder.toPath();
                    Iterator attributes = (DosFileAttributeView)Files.getFileAttributeView((Path)folderPathObj, DosFileAttributeView.class, (LinkOption[])new LinkOption[0]);
                    attributes.setHidden(false);
                }
                catch (IOException folderPathObj) {
                    // empty catch block
                }
            }
            UnHook.functionsToBack.clear();
            ClientManager.legitMode = false;
        }
        if (!ClientManager.legitMode) {
            for (Function module : Manager.FUNCTION_MANAGER.getFunctions()) {
                if (module.bind == processedKey) {
                    module.toggle();
                }
                for (Setting setting : module.getSettings()) {
                    if (!(setting instanceof BindBooleanSetting)) continue;
                    BindBooleanSetting bindSetting = (BindBooleanSetting)setting;
                    bindSetting.onKeyPress(key, true);
                }
            }
            if (key == Manager.FUNCTION_MANAGER.clickGUI.getBindCode()) {
                class_310.method_1551().method_1507((class_437)new ru.levin.screens.dropdown.ClickGUI());
            }
            if (Manager.MACROS_MANAGER != null) {
                Manager.MACROS_MANAGER.onKeyPressed(key);
            }
        }
    }

    public void shutDown() {
        Manager.DRAG_MANAGER.save();
        Manager.ACCOUNT_MANAGER.saveAccounts();
        Manager.ACCOUNT_MANAGER.saveLastAlt();
        Manager.CONFIG_MANAGER.saveConfiguration("autocfg");
        Manager.IRC_MANAGER.shutdown();
        Manager.FUNCTION_MANAGER.globals.clear();
        System.out.println("[-] Client shutdown");
    }

    public static void openURL(String url) {
        try {
            String os = System.getProperty((String)"os.name").toLowerCase();
            if (os.contains((CharSequence)"win")) {
                Runtime.getRuntime().exec(new String[]{"cmd", "/c", "start", url});
            } else if (os.contains((CharSequence)"mac")) {
                Runtime.getRuntime().exec(new String[]{"open", url});
            } else {
                Runtime.getRuntime().exec(new String[]{"xdg-open", url});
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Dragging createDrag(Function function, String name, float x, float y) {
        DragManager.draggables.put((Object)name, (Object)new Dragging(function, name, x, y));
        return (Dragging)DragManager.draggables.get((Object)name);
    }

    private void ensureDirectoryExists() {
        if (!this.directory.exists() && !this.directory.mkdirs()) {
            System.err.println("Failed to create directory: " + this.directory.getAbsolutePath());
        }
        if (!this.directoryAddon.exists() && !this.directoryAddon.mkdirs()) {
            System.err.println("Failed to create directory: " + this.directoryAddon.getAbsolutePath());
        }
    }

    public boolean isInitialized() {
        return this.initialized;
    }
}

