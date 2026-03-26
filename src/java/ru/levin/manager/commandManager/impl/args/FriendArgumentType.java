/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mojang.brigadier.Message
 *  com.mojang.brigadier.StringReader
 *  com.mojang.brigadier.arguments.ArgumentType
 *  com.mojang.brigadier.context.CommandContext
 *  com.mojang.brigadier.exceptions.CommandSyntaxException
 *  com.mojang.brigadier.exceptions.DynamicCommandExceptionType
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
 *  net.minecraft.class_2561
 */
package ru.levin.manager.commandManager.impl.args;

import com.mojang.brigadier.Message;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Function;
import java.util.stream.Stream;
import net.minecraft.class_2172;
import net.minecraft.class_2561;
import ru.levin.manager.Manager;
import ru.levin.manager.friendManager.Friend;
import ru.levin.manager.friendManager.FriendManager;

public class FriendArgumentType
implements ArgumentType<String> {
    private static final DynamicCommandExceptionType NOT_FRIEND_EXCEPTION = new DynamicCommandExceptionType(name -> class_2561.method_43470((String)("\u0423 \u0442\u0435\u0431\u044f \u043d\u0435\u0442 \u0434\u0440\u0443\u0433\u0430 " + String.valueOf((Object)name))));

    public static FriendArgumentType create() {
        return new FriendArgumentType();
    }

    public String parse(StringReader reader) throws CommandSyntaxException {
        String name = reader.readString();
        if (!Manager.FRIEND_MANAGER.isFriend(name)) {
            throw NOT_FRIEND_EXCEPTION.create((Object)name);
        }
        return name;
    }

    public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
        List friendNames = Manager.FRIEND_MANAGER.getFriends().stream().map(f -> f.getName()).toList();
        return class_2172.method_9265((Iterable)friendNames, (SuggestionsBuilder)builder);
    }

    public Collection<String> getExamples() {
        return Manager.FRIEND_MANAGER.getFriends().stream().limit(5L).map(f -> f.getName()).toList();
    }
}

