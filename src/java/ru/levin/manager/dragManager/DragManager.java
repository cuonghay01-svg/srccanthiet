/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.gson.Gson
 *  com.google.gson.GsonBuilder
 *  java.io.File
 *  java.io.FileWriter
 *  java.io.IOException
 *  java.io.PrintStream
 *  java.lang.Class
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 *  java.lang.Throwable
 *  java.nio.file.Files
 *  java.nio.file.Path
 *  java.util.Collection
 *  java.util.LinkedHashMap
 *  net.minecraft.class_310
 */
package ru.levin.manager.dragManager;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collection;
import java.util.LinkedHashMap;
import net.minecraft.class_310;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.dragManager.Dragging;

public class DragManager
implements IMinecraft {
    public static LinkedHashMap<String, Dragging> draggables = new LinkedHashMap();
    public final File DRAG_DATA;
    private final Gson GSON;

    public DragManager() {
        this.DRAG_DATA = new File(class_310.method_1551().field_1697, "\\files\\drag.ew");
        this.GSON = new GsonBuilder().setPrettyPrinting().excludeFieldsWithoutExposeAnnotation().create();
    }

    public void init() {
        if (!this.DRAG_DATA.exists()) {
            System.out.println("\u0424\u0430\u0439\u043b \u0441 \u043f\u043e\u0437\u0438\u0446\u0438\u044f\u043c\u0438 draggable \u043d\u0435 \u043d\u0430\u0439\u0434\u0435\u043d. \u0411\u0443\u0434\u0435\u0442 \u0441\u043e\u0437\u0434\u0430\u043d \u043d\u043e\u0432\u044b\u0439 \u0444\u0430\u0439\u043b \u043f\u043e\u0441\u043b\u0435 \u0441\u043e\u0445\u0440\u0430\u043d\u0435\u043d\u0438\u044f.");
            return;
        }
        try {
            Dragging[] loadedDrags = (Dragging[])this.GSON.fromJson(Files.readString((Path)this.DRAG_DATA.toPath()), Dragging[].class);
            if (loadedDrags != null) {
                for (Dragging dragging : loadedDrags) {
                    if (dragging == null) continue;
                    Dragging currentDrag = (Dragging)draggables.get((Object)dragging.getName());
                    if (currentDrag != null) {
                        currentDrag.setX(dragging.getX());
                        currentDrag.setY(dragging.getY());
                        draggables.put((Object)dragging.getName(), (Object)currentDrag);
                        continue;
                    }
                    draggables.put((Object)dragging.getName(), (Object)dragging);
                }
                System.out.println("\u041f\u043e\u0437\u0438\u0446\u0438\u0438 draggable \u044d\u043b\u0435\u043c\u0435\u043d\u0442\u043e\u0432 \u0437\u0430\u0433\u0440\u0443\u0436\u0435\u043d\u044b \u0438\u0437 \u0444\u0430\u0439\u043b\u0430.");
            } else {
                System.out.println("\u0414\u0430\u043d\u043d\u044b\u0435 \u0432 \u0444\u0430\u0439\u043b\u0435 \u043f\u0443\u0441\u0442\u044b \u0438\u043b\u0438 \u043f\u043e\u0432\u0440\u0435\u0436\u0434\u0435\u043d\u044b.");
            }
        }
        catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public void save() {
        if (!this.DRAG_DATA.exists()) {
            this.DRAG_DATA.getParentFile().mkdirs();
        }
        try {
            FileWriter writer = new FileWriter(this.DRAG_DATA);
            try {
                writer.write(this.GSON.toJson((Object)draggables.values()));
                System.out.println("\u041f\u043e\u0437\u0438\u0446\u0438\u0438 draggable \u044d\u043b\u0435\u043c\u0435\u043d\u0442\u043e\u0432 \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u0441\u043e\u0445\u0440\u0430\u043d\u0435\u043d\u044b \u0432 \u0444\u0430\u0439\u043b " + this.DRAG_DATA.getAbsolutePath());
            }
            catch (Throwable throwable) {
                try {
                    writer.close();
                }
                catch (Throwable throwable2) {
                    throwable.addSuppressed(throwable2);
                }
                throw throwable;
            }
            writer.close();
        }
        catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public void reset() {
        float off = 10.0f;
        for (Dragging dragging : draggables.values()) {
            float newX = dragging.getDefaultX() + 10;
            float newY = (float)dragging.getDefaultY() + off;
            dragging.setX(newX);
            dragging.setY(newY);
            dragging.targetX = newX;
            dragging.targetY = newY;
            off += dragging.getHeight() + 15.0f;
        }
        this.save();
    }
}

