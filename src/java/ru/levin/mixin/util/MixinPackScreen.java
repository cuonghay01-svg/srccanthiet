/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.File
 *  java.io.PrintStream
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.nio.file.Files
 *  java.nio.file.LinkOption
 *  java.nio.file.Path
 *  net.minecraft.class_5375
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Mutable
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package ru.levin.mixin.util;

import java.io.File;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import net.minecraft.class_5375;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.levin.manager.ClientManager;
import ru.levin.manager.commandManager.impl.UnHookCommand;

@Mixin(value={class_5375.class})
public abstract class MixinPackScreen {
    @Shadow
    @Final
    @Mutable
    private Path field_25474;

    @Inject(method={"init"}, at={@At(value="HEAD")})
    private void onInit(CallbackInfo ci) {
        if (ClientManager.legitMode) {
            try {
                String content;
                File customFile = UnHookCommand.CUSTOM_PATH_FILE;
                if (customFile.exists() && !(content = Files.readString((Path)customFile.toPath()).trim()).isEmpty()) {
                    Path customPath = Path.of((String)content, (String[])new String[0]);
                    if (Files.exists((Path)customPath, (LinkOption[])new LinkOption[0])) {
                        this.field_25474 = customPath;
                        System.out.println("\u041b\u0435\u0433\u0438\u0442 \u0440\u0435\u0436\u0438\u043c: \u041f\u0443\u0442\u044c \u043a \u0440\u0435\u0441\u0443\u0440\u0441\u043f\u0430\u043a\u0430\u043c \u0437\u0430\u043c\u0435\u043d\u0451\u043d \u043d\u0430 " + String.valueOf((Object)customPath));
                    } else {
                        System.err.println("\u041f\u0443\u0442\u044c \u0438\u0437 \u0444\u0430\u0439\u043b\u0430 \u043d\u0435 \u0441\u0443\u0449\u0435\u0441\u0442\u0432\u0443\u0435\u0442: " + String.valueOf((Object)customPath));
                    }
                }
            }
            catch (Exception e) {
                System.err.println("\u041e\u0448\u0438\u0431\u043a\u0430 \u043f\u0440\u0438 \u043f\u043e\u0434\u043c\u0435\u043d\u0435 \u043f\u0443\u0442\u0438 \u043a \u0440\u0435\u0441\u0443\u0440\u0441\u043f\u0430\u043a\u0430\u043c: " + e.getMessage());
            }
        }
    }
}

