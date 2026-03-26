/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 *  com.mojang.blaze3d.systems.RenderSystem
 *  java.awt.Rectangle
 *  java.lang.Math
 *  java.lang.Object
 *  java.util.List
 *  net.minecraft.class_1041
 *  net.minecraft.class_310
 */
package ru.levin.util.render;

import com.google.common.collect.Lists;
import com.mojang.blaze3d.systems.RenderSystem;
import java.awt.Rectangle;
import java.util.List;
import net.minecraft.class_1041;
import net.minecraft.class_310;
import ru.levin.manager.IMinecraft;

public final class Scissor {
    private static State state = new State();
    private static final List<State> stateStack = Lists.newArrayListWithCapacity((int)8);

    public static void push() {
        stateStack.add((Object)new State(state));
        Scissor.updateScissor();
    }

    public static void pop() {
        if (!stateStack.isEmpty()) {
            state = (State)stateStack.remove(stateStack.size() - 1);
            Scissor.updateScissor();
        }
    }

    public static void unset() {
        RenderSystem.disableScissor();
        Scissor.state.enabled = false;
    }

    public static void setFromComponentCoordinates(double x, double y, double width, double height) {
        double scale = IMinecraft.mc.method_22683().method_4495();
        Scissor.set((int)(x * scale), IMinecraft.mc.method_22683().method_4507() - (int)((y + height) * scale), (int)(width * scale), (int)(height * scale));
    }

    public static void set(int x, int y, int width, int height) {
        Rectangle current = Scissor.state.enabled ? new Rectangle(Scissor.state.x, Scissor.state.y, Scissor.state.width, Scissor.state.height) : new Rectangle(0, 0, IMinecraft.mc.method_22683().method_4480(), IMinecraft.mc.method_22683().method_4507());
        Rectangle target = new Rectangle(x + Scissor.state.transX, y + Scissor.state.transY, width, height);
        Rectangle result = current.intersection(target);
        Scissor.state.enabled = true;
        Scissor.state.x = result.x;
        Scissor.state.y = result.y;
        Scissor.state.width = Math.max((int)result.width, (int)0);
        Scissor.state.height = Math.max((int)result.height, (int)0);
        RenderSystem.enableScissor((int)Scissor.state.x, (int)Scissor.state.y, (int)Scissor.state.width, (int)Scissor.state.height);
    }

    public static void translate(int x, int y) {
        Scissor.state.transX = x;
        Scissor.state.transY = y;
    }

    private static void updateScissor() {
        if (Scissor.state.enabled) {
            RenderSystem.enableScissor((int)Scissor.state.x, (int)Scissor.state.y, (int)Scissor.state.width, (int)Scissor.state.height);
        } else {
            RenderSystem.disableScissor();
        }
    }

    private static final class State
    implements IMinecraft {
        boolean enabled;
        int transX;
        int transY;
        int x;
        int y;
        int width;
        int height;

        State() {
        }

        State(State other) {
            this.enabled = other.enabled;
            this.transX = other.transX;
            this.transY = other.transY;
            this.x = other.x;
            this.y = other.y;
            this.width = other.width;
            this.height = other.height;
        }
    }

}

