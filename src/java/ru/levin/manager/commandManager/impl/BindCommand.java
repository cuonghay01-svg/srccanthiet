/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.Command
 *  com.mojang.brigadier.arguments.StringArgumentType
 *  com.mojang.brigadier.builder.ArgumentBuilder
 *  com.mojang.brigadier.builder.LiteralArgumentBuilder
 *  com.mojang.brigadier.builder.RequiredArgumentBuilder
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.suggestion.SuggestionProvider
 *  com.mojang.brigadier.suggestion.Suggestions
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 *  java.util.concurrent.CompletableFuture
 *  java.util.function.Consumer
 *  net.minecraft.class_124
 *  net.minecraft.class_2172
 */
package ru.levin.manager.commandManager.impl;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import net.minecraft.class_124;
import net.minecraft.class_2172;
import ru.levin.manager.ClientManager;
import ru.levin.manager.Manager;
import ru.levin.manager.commandManager.Command;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.render.ClickGUI;
import ru.levin.modules.setting.BindBooleanSetting;
import ru.levin.modules.setting.BindSetting;
import ru.levin.modules.setting.Setting;
import ru.levin.util.KeyMappings;

public class BindCommand
extends Command {
    public BindCommand() {
        super("bind");
    }

    @Override
    public void execute(LiteralArgumentBuilder<class_2172> root) {
        root.then(BindCommand.literal("add").then(BindCommand.arg("module", StringArgumentType.word()).suggests((arg_0, arg_1) -> this.suggestModules(arg_0, arg_1)).then(BindCommand.arg("key", StringArgumentType.word()).suggests((arg_0, arg_1) -> this.suggestKeys(arg_0, arg_1)).executes(ctx -> {
            String moduleName = StringArgumentType.getString((CommandContext)ctx, (String)"module");
            String keyName = StringArgumentType.getString((CommandContext)ctx, (String)"key").toUpperCase();
            this.addKeyBinding(moduleName, keyName);
            return 1;
        }))));
        root.then(BindCommand.literal("remove").then(BindCommand.arg("module", StringArgumentType.word()).suggests((arg_0, arg_1) -> this.suggestModules(arg_0, arg_1)).then(BindCommand.arg("key", StringArgumentType.word()).suggests((arg_0, arg_1) -> this.suggestKeys(arg_0, arg_1)).executes(ctx -> {
            String moduleName = StringArgumentType.getString((CommandContext)ctx, (String)"module");
            String keyName = StringArgumentType.getString((CommandContext)ctx, (String)"key").toUpperCase();
            this.removeKeyBinding(moduleName, keyName);
            return 1;
        }))));
        root.then(BindCommand.literal("list").executes(ctx -> {
            this.listBoundKeys();
            return 1;
        }));
        root.then(BindCommand.literal("clear").executes(ctx -> {
            this.clearAllBindings();
            return 1;
        }));
    }

    private CompletableFuture<Suggestions> suggestModules(CommandContext<class_2172> context, SuggestionsBuilder builder) {
        Manager.FUNCTION_MANAGER.getFunctions().forEach(f -> builder.suggest(f.name));
        return builder.buildFuture();
    }

    private CompletableFuture<Suggestions> suggestKeys(CommandContext<class_2172> context, SuggestionsBuilder builder) {
        KeyMappings.getAllKeys().forEach(((SuggestionsBuilder)builder)::suggest);
        return builder.buildFuture();
    }

    private void listBoundKeys() {
        ClientManager.message(String.valueOf((Object)class_124.field_1080) + "\u0421\u043f\u0438\u0441\u043e\u043a \u0432\u0441\u0435\u0445 \u043c\u043e\u0434\u0443\u043b\u0435\u0439 \u0441 \u043a\u043b\u0430\u0432\u0438\u0448\u0430\u043c\u0438:");
        for (Function f : Manager.FUNCTION_MANAGER.getFunctions()) {
            if (f.bind == 0) continue;
            String keyName = KeyMappings.keyMappings(f.bind);
            ClientManager.message(f.name + " [" + String.valueOf((Object)class_124.field_1080) + keyName + String.valueOf((Object)class_124.field_1070) + "]");
        }
    }

    private void clearAllBindings() {
        for (Function f : Manager.FUNCTION_MANAGER.getFunctions()) {
            if (f == Manager.FUNCTION_MANAGER.clickGUI) continue;
            f.bind = 0;
            for (Setting setting : f.getSettings()) {
                if (setting instanceof BindBooleanSetting) {
                    BindBooleanSetting bindBooleanSetting = (BindBooleanSetting)setting;
                    bindBooleanSetting.setKey(0);
                }
                if (!(setting instanceof BindSetting)) continue;
                BindSetting bindSetting = (BindSetting)setting;
                bindSetting.setKey(-1);
            }
        }
        ClientManager.message(String.valueOf((Object)class_124.field_1060) + "\u0412\u0441\u0435 \u043a\u043b\u0430\u0432\u0438\u0448\u0438 \u0431\u044b\u043b\u0438 \u043e\u0442\u0432\u044f\u0437\u0430\u043d\u044b (\u043a\u0440\u043e\u043c\u0435 ClickGUI)");
    }

    private void addKeyBinding(String moduleName, String keyName) {
        Function module = FunctionManager.get(moduleName);
        int key = KeyMappings.keyCode(keyName);
        if (module == null) {
            ClientManager.message("\u041c\u043e\u0434\u0443\u043b\u044c " + moduleName + " \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d!");
            return;
        }
        if (key == -1) {
            ClientManager.message("\u041a\u043b\u0430\u0432\u0438\u0448\u0430 " + keyName + " \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d\u0430!");
            return;
        }
        module.bind = key;
        ClientManager.message("\u041a\u043b\u0430\u0432\u0438\u0448\u0430 " + String.valueOf((Object)class_124.field_1080) + keyName + String.valueOf((Object)class_124.field_1068) + " \u0431\u044b\u043b\u0430 \u043f\u0440\u0438\u0432\u044f\u0437\u0430\u043d\u0430 \u043a \u043c\u043e\u0434\u0443\u043b\u044e " + String.valueOf((Object)class_124.field_1080) + module.name);
    }

    private void removeKeyBinding(String moduleName, String keyName) {
        Function module = FunctionManager.get(moduleName);
        if (module == null) {
            ClientManager.message("\u041c\u043e\u0434\u0443\u043b\u044c " + moduleName + " \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d!");
            return;
        }
        module.bind = 0;
        ClientManager.message("\u041a\u043b\u0430\u0432\u0438\u0448\u0430 " + String.valueOf((Object)class_124.field_1080) + keyName + String.valueOf((Object)class_124.field_1068) + " \u0431\u044b\u043b\u0430 \u043e\u0442\u0432\u044f\u0437\u0430\u043d\u0430 \u043e\u0442 \u043c\u043e\u0434\u0443\u043b\u044f " + String.valueOf((Object)class_124.field_1080) + module.name);
    }
}

