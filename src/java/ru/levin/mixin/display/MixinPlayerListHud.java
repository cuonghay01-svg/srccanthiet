/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.mojang.authlib.GameProfile
 *  java.lang.Object
 *  java.lang.String
 *  java.util.ArrayList
 *  java.util.Collection
 *  java.util.Comparator
 *  java.util.List
 *  java.util.function.Function
 *  net.minecraft.class_1934
 *  net.minecraft.class_268
 *  net.minecraft.class_310
 *  net.minecraft.class_355
 *  net.minecraft.class_634
 *  net.minecraft.class_640
 *  net.minecraft.class_746
 *  net.minecraft.class_8144
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable
 */
package ru.levin.mixin.display;

import com.mojang.authlib.GameProfile;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;
import net.minecraft.class_1934;
import net.minecraft.class_268;
import net.minecraft.class_310;
import net.minecraft.class_355;
import net.minecraft.class_634;
import net.minecraft.class_640;
import net.minecraft.class_746;
import net.minecraft.class_8144;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.Manager;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.render.ExtraTab;

@Mixin(value={class_355.class})
public class MixinPlayerListHud {
    private static final Comparator<class_640> ENTRY_ORDERING = Comparator.comparingInt(entry -> entry.method_2958() == class_1934.field_9219 ? 1 : 0).thenComparing(entry -> (String)class_8144.method_49078((Object)entry.method_2955(), class_268::method_1197, (Object)"")).thenComparing(entry -> entry.method_2966().getName(), String::compareToIgnoreCase);

    @Inject(method={"collectPlayerEntries"}, at={@At(value="HEAD")}, cancellable=true)
    private void collectPlayerEntriesHook(CallbackInfoReturnable<List<class_640>> cir) {
        if (IMinecraft.mc.field_1724 == null || IMinecraft.mc.field_1724.field_3944 == null) {
            return;
        }
        int limit = Manager.FUNCTION_MANAGER.extraTab.state ? 200 : 80;
        ArrayList list = new ArrayList(IMinecraft.mc.field_1724.field_3944.method_45732());
        list.sort(ENTRY_ORDERING);
        if (list.size() > limit) {
            list = list.subList(0, limit);
        }
        cir.setReturnValue((Object)list);
    }
}

