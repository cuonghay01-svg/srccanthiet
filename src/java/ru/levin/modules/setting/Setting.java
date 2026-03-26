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

public class Setting {
    protected String name;
    protected Supplier<Boolean> visible;

    public boolean isVisible() {
        return (Boolean)this.visible.get();
    }

    public void setVisible(Supplier<Boolean> visible) {
        this.visible = visible;
    }

    public String getName() {
        return this.name;
    }
}

