/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.util.List
 *  net.minecraft.class_310
 *  net.minecraft.class_638
 *  net.minecraft.class_746
 */
package ru.levin.events;

import java.util.List;
import net.minecraft.class_310;
import net.minecraft.class_638;
import net.minecraft.class_746;
import ru.levin.manager.ClientManager;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.Manager;
import ru.levin.manager.SyncManager;
import ru.levin.modules.Function;
import ru.levin.modules.FunctionManager;

public class Event
implements IMinecraft {
    public boolean isCancel;

    public boolean isCancel() {
        return this.isCancel;
    }

    public void setCancel(boolean cancel) {
        this.isCancel = cancel;
    }

    public static void call(Event event) {
        if (Event.mc.field_1724 == null || Event.mc.field_1687 == null || event.isCancel()) {
            return;
        }
        if (!ClientManager.legitMode) {
            for (Function module : Manager.FUNCTION_MANAGER.getFunctions()) {
                if (!module.isState()) continue;
                module.onEvent(event);
            }
            Manager.SYNC_MANAGER.onEvent(event);
        }
    }
}

