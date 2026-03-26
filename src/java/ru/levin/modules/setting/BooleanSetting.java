/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Boolean
 *  java.lang.Object
 *  java.lang.String
 *  java.util.function.Supplier
 */
package ru.levin.modules.setting;

import java.util.function.Supplier;
import ru.levin.modules.setting.Setting;

public class BooleanSetting
extends Setting {
    private String name;
    private String desc;
    private boolean status;
    private Supplier<Boolean> visible;

    public BooleanSetting(String name, boolean status) {
        this.name = name;
        this.status = status;
        this.setVisible((Supplier<Boolean>)((Supplier)() -> true));
    }

    public BooleanSetting(String name, boolean status, String desc) {
        this.name = name;
        this.status = status;
        this.desc = desc;
        this.setVisible((Supplier<Boolean>)((Supplier)() -> true));
    }

    public BooleanSetting(String name, boolean status, Supplier<Boolean> visible) {
        this.name = name;
        this.status = status;
        this.setVisible(visible);
    }

    public BooleanSetting(String name, boolean status, String desc, Supplier<Boolean> visible) {
        this.name = name;
        this.status = status;
        this.desc = desc;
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

    public String getDesc() {
        return this.desc;
    }

    public boolean get() {
        return this.status;
    }

    public void set(boolean value) {
        this.status = value;
    }
}

