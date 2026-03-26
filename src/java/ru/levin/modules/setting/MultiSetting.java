/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Arrays
 *  java.util.Collection
 *  java.util.Collections
 *  java.util.LinkedHashSet
 *  java.util.List
 *  java.util.Set
 *  java.util.function.Consumer
 *  java.util.function.Predicate
 *  java.util.function.Supplier
 *  java.util.stream.Stream
 */
package ru.levin.modules.setting;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Stream;
import ru.levin.modules.setting.Setting;

public class MultiSetting
extends Setting {
    private final String name;
    private final List<String> modes;
    private final Set<String> selected;
    private Supplier<Boolean> visible;
    public boolean expanded;
    public int modeOffset;

    public int getModeOffset() {
        return this.modeOffset;
    }

    public MultiSetting(String name, String[] modes) {
        this(name, (Collection<String>)Collections.emptySet(), modes);
    }

    public MultiSetting(String name, Collection<String> selected, String[] modes) {
        this(name, selected, (List<String>)Arrays.asList((Object[])modes));
    }

    public MultiSetting(Supplier<Boolean> visible, String name, Collection<String> selected, String[] modes) {
        this(name, selected, (List<String>)Arrays.asList((Object[])modes), visible);
    }

    public MultiSetting(String name, Collection<String> selected, List<String> modes) {
        this.name = name;
        this.modes = new ArrayList(modes);
        this.selected = new LinkedHashSet();
        this.setVisible((Supplier<Boolean>)((Supplier)() -> true));
        this.setSelected(selected);
    }

    public MultiSetting(String name, Collection<String> selected, List<String> modes, Supplier<Boolean> visible) {
        this.name = name;
        this.modes = new ArrayList(modes);
        this.selected = new LinkedHashSet();
        this.setVisible(visible);
        this.setSelected(selected);
    }

    public void toggle(String mode) {
        if (this.modes.contains((Object)mode)) {
            if (this.selected.contains((Object)mode)) {
                this.selected.remove((Object)mode);
            } else {
                this.selected.add((Object)mode);
            }
        }
    }

    public void setSelected(Collection<String> modes) {
        this.selected.clear();
        modes.stream().filter(this.modes::contains).forEach(this.selected::add);
    }

    public void clearSelection() {
        this.selected.clear();
    }

    public boolean get(String name) {
        return this.selected.contains((Object)name);
    }

    public boolean hasAnySelected() {
        return !this.selected.isEmpty();
    }

    public String getConfigValue() {
        return String.join((CharSequence)",", this.selected);
    }

    public void setConfigValue(String value) {
        this.setSelected((Collection<String>)Arrays.asList((Object[])value.split(",")));
    }

    public List<String> getAvailableModes() {
        return new ArrayList(this.modes);
    }

    public Set<String> getSelectedModes() {
        return new LinkedHashSet(this.selected);
    }

    @Override
    public String getName() {
        return this.name;
    }

    public boolean isExpanded() {
        return this.expanded;
    }

    @Override
    public boolean isVisible() {
        return (Boolean)this.visible.get();
    }

    @Override
    public void setVisible(Supplier<Boolean> visible) {
        this.visible = visible;
    }

    public int getAllSelected() {
        return this.selected.size();
    }
}

