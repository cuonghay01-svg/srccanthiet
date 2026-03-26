/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.Arrays
 *  java.util.List
 *  java.util.function.Supplier
 */
package ru.levin.modules.setting;

import java.util.Arrays;
import java.util.List;
import java.util.function.Supplier;
import ru.levin.modules.setting.Setting;

public class ModeSetting
extends Setting {
    public boolean expanded;
    private List<String> modes;
    private String name;
    private String selected;
    private Supplier<Boolean> visible;
    public int modeOffset;

    public void resetModeOffset() {
        this.modeOffset = 0;
    }

    public void incrementModeOffset(int value) {
        this.modeOffset += value;
    }

    public int getModeOffset() {
        return this.expanded ? this.modeOffset : 0;
    }

    public /* varargs */ ModeSetting(String name, String selected, String ... modes) {
        this.name = name;
        this.selected = selected;
        this.modes = Arrays.asList((Object[])modes);
        this.setVisible((Supplier<Boolean>)((Supplier)() -> true));
    }

    public /* varargs */ ModeSetting(Supplier<Boolean> visible, String name, String selected, String ... modes) {
        this.name = name;
        this.selected = selected;
        this.modes = Arrays.asList((Object[])modes);
        this.setVisible(visible);
    }

    @Override
    public boolean isVisible() {
        return (Boolean)this.visible.get();
    }

    @Override
    public void setVisible(Supplier<Boolean> visible) {
        this.visible = visible;
    }

    @Override
    public String getName() {
        return this.name;
    }

    public String get() {
        return this.selected;
    }

    public boolean is(String name) {
        return this.selected.contains((CharSequence)name);
    }

    public void set(String in) {
        this.selected = in;
    }

    public int getIndex() {
        return this.modes.indexOf((Object)this.selected);
    }

    public int getIndex(String mode) {
        return this.modes.indexOf((Object)mode);
    }

    public List<String> getModes() {
        return this.modes;
    }
}

