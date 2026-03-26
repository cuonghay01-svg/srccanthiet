/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.awt.Font
 *  java.io.InputStream
 *  java.lang.Exception
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Objects
 */
package ru.levin.manager.fontManager;

import java.awt.Font;
import java.io.InputStream;
import java.util.Objects;
import ru.levin.manager.fontManager.RenderFonts;

public class FontUtils {
    public final String fontsDir = "/assets/exosware/font/";
    public volatile RenderFonts[] comfortaa = new RenderFonts[256];
    public static volatile RenderFonts[] durman = new RenderFonts[256];
    public static volatile RenderFonts[] glitched = new RenderFonts[256];
    public static volatile RenderFonts[] icons = new RenderFonts[256];
    public static volatile RenderFonts[] monsterrat = new RenderFonts[256];
    public static volatile RenderFonts[] profont = new RenderFonts[256];
    public static volatile RenderFonts[] sf_bold = new RenderFonts[256];
    public static volatile RenderFonts[] sf_medium = new RenderFonts[256];
    public static volatile RenderFonts[] iconsWex = new RenderFonts[256];
    public static volatile RenderFonts[] gilroy = new RenderFonts[256];
    public static volatile RenderFonts[] gilroy_bold = new RenderFonts[256];
    public static volatile RenderFonts[] hud = new RenderFonts[256];
    public static volatile RenderFonts[] icomoon = new RenderFonts[256];
    private boolean initialized = false;

    public synchronized void init() {
        if (this.initialized) {
            return;
        }
        this.initializationFont(this.comfortaa, "comfortaa.ttf");
        this.initializationFont(durman, "durman.ttf");
        this.initializationFont(glitched, "glitched.ttf");
        this.initializationFont(icons, "icons.ttf");
        this.initializationFont(monsterrat, "monsterrat.ttf");
        this.initializationFont(profont, "profont.ttf");
        this.initializationFont(sf_bold, "sf_bold.ttf");
        this.initializationFont(sf_medium, "sf_medium.ttf");
        this.initializationFont(iconsWex, "iconsWex.ttf");
        this.initializationFont(hud, "hud.ttf");
        this.initializationFont(gilroy, "gilroy.ttf");
        this.initializationFont(gilroy_bold, "gilroy-bold.ttf");
        this.initializationFont(icomoon, "icomoon.ttf");
        this.initialized = true;
    }

    private void initializationFont(RenderFonts[] fontArray, String fontName) {
        if (fontArray == null) {
            return;
        }
        try {
            Font font = Font.createFont((int)0, (InputStream)((InputStream)Objects.requireNonNull((Object)FontUtils.class.getResourceAsStream("/assets/exosware/font/" + fontName))));
            for (int i = 1; i < fontArray.length; ++i) {
                fontArray[i] = new RenderFonts(font, i);
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}

