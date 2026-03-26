/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.File
 *  java.io.IOException
 *  java.io.PrintStream
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.nio.charset.Charset
 *  java.nio.charset.StandardCharsets
 *  java.nio.file.Files
 *  java.nio.file.LinkOption
 *  java.nio.file.OpenOption
 *  java.nio.file.Path
 *  java.nio.file.Paths
 *  java.nio.file.StandardOpenOption
 *  java.nio.file.attribute.FileAttribute
 *  java.util.List
 *  java.util.Objects
 *  java.util.concurrent.CopyOnWriteArrayList
 *  java.util.function.Consumer
 *  java.util.function.Function
 *  java.util.function.Predicate
 *  java.util.stream.Stream
 *  net.minecraft.class_310
 */
package ru.levin.manager.friendManager;

import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.class_310;
import ru.levin.manager.friendManager.Friend;

public final class FriendManager {
    public final List<Friend> friends = new CopyOnWriteArrayList();
    private final Path FRIENDS_FILE;

    public FriendManager() {
        this.FRIENDS_FILE = Paths.get((String)((File)Objects.requireNonNull((Object)class_310.method_1551().field_1697)).getAbsolutePath(), (String[])new String[]{"files", "friends.ew"});
    }

    public void init() {
        try {
            Files.createDirectories((Path)this.FRIENDS_FILE.getParent(), (FileAttribute[])new FileAttribute[0]);
            if (Files.notExists((Path)this.FRIENDS_FILE, (LinkOption[])new LinkOption[0])) {
                Files.createFile((Path)this.FRIENDS_FILE, (FileAttribute[])new FileAttribute[0]);
            } else {
                this.readFriends();
            }
        }
        catch (IOException e) {
            System.err.println("FriendManager init error: " + e.getMessage());
        }
    }

    public void addFriend(String name) {
        if (name == null || name.isBlank() || this.isFriend(name)) {
            return;
        }
        this.friends.add((Object)new Friend(name));
        this.updateFile();
    }

    public boolean isFriend(String name) {
        return name != null && this.friends.stream().anyMatch(f -> f.getName().equalsIgnoreCase(name));
    }

    public void removeFriend(String name) {
        if (name == null) {
            return;
        }
        this.friends.removeIf(f -> f.getName().equalsIgnoreCase(name));
        this.updateFile();
    }

    public void clearFriends() {
        this.friends.clear();
        this.updateFile();
    }

    public List<Friend> getFriends() {
        return List.copyOf(this.friends);
    }

    private void updateFile() {
        try {
            Files.write((Path)this.FRIENDS_FILE, (Iterable)this.friends.stream().map(Friend::getName).toList(), (Charset)StandardCharsets.UTF_8, (OpenOption[])new OpenOption[]{StandardOpenOption.TRUNCATE_EXISTING});
        }
        catch (IOException e) {
            System.err.println("Failed to update friends file: " + e.getMessage());
        }
    }

    private void readFriends() {
        try {
            Files.lines((Path)this.FRIENDS_FILE, (Charset)StandardCharsets.UTF_8).map(String::trim).filter(s -> !s.isEmpty()).forEach(name -> this.friends.add((Object)new Friend((String)name)));
        }
        catch (IOException e) {
            System.err.println("Failed to read friends file: " + e.getMessage());
        }
    }
}

