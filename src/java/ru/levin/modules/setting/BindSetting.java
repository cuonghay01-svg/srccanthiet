/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.List
 *  java.util.function.Supplier
 */
package ru.levin.modules.setting;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import ru.levin.modules.setting.Setting;

public class BindSetting
extends Setting {
    private static final List<BindSetting> allBindings = new ArrayList();
    private Supplier<Boolean> visible;
    private int key;
    private String name;
    private boolean binding;

    public BindSetting(String name, int defaultKey) {
        this.name = name != null ? name : "\u041a\u043d\u043e\u043f\u043a\u0430";
        this.key = defaultKey;
        this.binding = false;
        allBindings.add((Object)this);
        this.setVisible((Supplier<Boolean>)((Supplier)() -> true));
    }

    public BindSetting(String name, int defaultKey, Supplier<Boolean> visible) {
        this.name = name != null ? name : "\u041a\u043d\u043e\u043f\u043a\u0430";
        this.key = defaultKey;
        this.binding = false;
        allBindings.add((Object)this);
        this.setVisible(visible);
    }

    @Override
    public boolean isVisible() {
        return this.visible != null && (Boolean)this.visible.get() != false;
    }

    @Override
    public void setVisible(Supplier<Boolean> visible) {
        this.visible = visible;
    }

    public int getKey() {
        return this.key;
    }

    public void setKey(int key) {
        this.key = key;
    }

    public boolean isBinding() {
        return this.binding;
    }

    public void setBinding(boolean binding) {
        this.binding = binding;
    }

    @Override
    public String getName() {
        return this.name;
    }
}

