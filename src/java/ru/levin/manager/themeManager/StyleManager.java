/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.io.File
 *  java.io.IOException
 *  java.io.PrintStream
 *  java.lang.Exception
 *  java.lang.Iterable
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.StringBuilder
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
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.Objects
 *  java.util.concurrent.CopyOnWriteArrayList
 *  java.util.function.Consumer
 *  java.util.function.Function
 *  java.util.function.Predicate
 *  java.util.stream.Stream
 *  net.minecraft.class_310
 *  ru.levin.manager.themeManager.Style
 *  ru.levin.manager.themeManager.StyleManager$HexColor
 */
package ru.levin.manager.themeManager;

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
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.class_310;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.themeManager.Style;
import ru.levin.manager.themeManager.StyleManager;

/*
 * Exception performing whole class analysis ignored.
 */
public class StyleManager
implements IMinecraft {
    private final List<Style> styles = new CopyOnWriteArrayList();
    private Style currentStyle;
    private final Path file;

    public StyleManager() {
        this.file = Paths.get((String)((File)Objects.requireNonNull((Object)StyleManager.mc.field_1697)).getAbsolutePath(), (String[])new String[]{"files", "themes.ew"});
    }

    public void init() {
        this.addStyle("\u041a\u043b\u0438\u0435\u043d\u0442\u0441\u043a\u0438\u0439", "#5433FF", "#00FFFF");
        this.addStyle("\u041e\u0441\u0435\u043d\u044c", "#FF7D00", "#FFD700");
        this.addStyle("\u041a\u0438\u0441\u043b\u043e\u0442\u043d\u044b\u0439", "#CCFF00", "#00FF00");
        this.addStyle("\u041e\u043a\u0435\u0430\u043d", "#0077BE", "#00B4D8");
        this.addStyle("\u0412\u0438\u0448\u043d\u0435\u0432\u044b\u0439", "#8B0000", "#FF1493");
        this.loadCustomThemes();
        if (!this.styles.isEmpty()) {
            this.currentStyle = (Style)this.styles.get(0);
        }
    }

    private /* varargs */ void addStyle(String name, String ... hexColors) {
        int[] colors = new int[hexColors.length];
        for (int i = 0; i < hexColors.length; ++i) {
            colors[i] = HexColor.toColor((String)hexColors[i]);
        }
        this.styles.add((Object)new Style(name, colors));
    }

    public void addCustomTheme(String name, int color1, int color2) {
        Style style = new Style(name, new int[]{color1, color2});
        this.styles.add((Object)style);
        this.saveCustomThemes();
    }

    public void removeStyle(Style style) {
        if (style == null) {
            return;
        }
        if (!this.styles.contains((Object)style)) {
            return;
        }
        if (!style.name.toLowerCase().startsWith("custom")) {
            return;
        }
        this.styles.remove((Object)style);
        this.saveCustomThemes();
        if (this.currentStyle == style) {
            this.currentStyle = !this.styles.isEmpty() ? (Style)this.styles.get(0) : null;
        }
    }

    public void setTheme(Style style) {
        if (this.styles.contains((Object)style)) {
            this.currentStyle = style;
        }
    }

    public Style getTheme() {
        return this.currentStyle;
    }

    public List<Style> getStyles() {
        return this.styles;
    }

    public int getFirstColor() {
        return this.currentStyle != null && this.currentStyle.colors.length > 0 ? this.currentStyle.colors[0] : -1;
    }

    public int getSecondColor() {
        return this.currentStyle != null && this.currentStyle.colors.length > 1 ? this.currentStyle.colors[1] : this.getFirstColor();
    }

    private void saveCustomThemes() {
        try {
            Files.createDirectories((Path)this.file.getParent(), (FileAttribute[])new FileAttribute[0]);
            ArrayList lines = new ArrayList();
            for (Style style : this.styles) {
                if (!style.name.toLowerCase().startsWith("custom")) continue;
                StringBuilder sb = new StringBuilder(style.name);
                for (int color : style.colors) {
                    sb.append(":").append(StyleManager.colorToHex(color));
                }
                lines.add((Object)sb.toString());
            }
            Files.write((Path)this.file, (Iterable)lines, (Charset)StandardCharsets.UTF_8, (OpenOption[])new OpenOption[]{StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING});
        }
        catch (IOException e) {
            System.err.println("Failed to save themes: " + e.getMessage());
        }
    }

    private void loadCustomThemes() {
        try {
            Files.createDirectories((Path)this.file.getParent(), (FileAttribute[])new FileAttribute[0]);
            if (Files.notExists((Path)this.file, (LinkOption[])new LinkOption[0])) {
                Files.createFile((Path)this.file, (FileAttribute[])new FileAttribute[0]);
                return;
            }
            Files.lines((Path)this.file, (Charset)StandardCharsets.UTF_8).map(String::trim).filter(s -> !s.isEmpty()).forEach(line -> {
                try {
                    String[] parts = line.split(":");
                    if (parts.length >= 3) {
                        String name = parts[0];
                        String hex1 = parts[1];
                        String hex2 = parts[2];
                        this.addStyle(name, hex1, hex2);
                    }
                }
                catch (Exception e) {
                    System.err.println("Failed to parse theme line: " + line);
                }
            });
        }
        catch (IOException e) {
            System.err.println("Failed to load themes: " + e.getMessage());
        }
    }

    private static String colorToHex(int color) {
        int rgb = color & 16777215;
        return "#" + String.format((String)"%06X", (Object[])new Object[]{rgb});
    }
}

