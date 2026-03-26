/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.suggestion.Suggestions
 *  com.mojang.brigadier.suggestion.SuggestionsBuilder
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Collection
 *  java.util.List
 *  java.util.concurrent.CompletableFuture
 *  java.util.function.Function
 *  java.util.stream.Stream
 *  net.minecraft.class_2172
 *  net.minecraft.class_310
 *  net.minecraft.class_634
 *  net.minecraft.class_640
 *  net.minecraft.class_746
 */
package ru.levin.manager.commandManager.impl.args;

import com.mojang.authlib.GameProfile;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.stream.Stream;
import net.minecraft.class_2172;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_640;
import net.minecraft.class_746;
import ru.levin.manager.IMinecraft;

public class PlayerArgumentType
implements ArgumentType<String>,
IMinecraft {
    public static PlayerArgumentType create() {
        return new PlayerArgumentType();
    }

    public String parse(StringReader reader) throws CommandSyntaxException {
        return reader.readString();
    }

    public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
        List onlinePlayers = PlayerArgumentType.mc.field_1724.field_3944.method_2880().stream().map(entry -> entry.method_2966().getName()).toList();
        return class_2172.method_9265((Iterable)onlinePlayers, (SuggestionsBuilder)builder);
    }

    public Collection<String> getExamples() {
        return List.of((Object)"Steve", (Object)"Alex", (Object)"Notch", (Object)"levinPaster");
    }
}

