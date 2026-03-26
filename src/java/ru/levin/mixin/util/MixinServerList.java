/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.llamalad7.mixinextras.sugar.Local
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashSet
 *  java.util.List
 *  java.util.Set
 *  java.util.function.Predicate
 *  java.util.stream.Stream
 *  net.minecraft.class_2499
 *  net.minecraft.class_2520
 *  net.minecraft.class_641
 *  net.minecraft.class_642
 *  net.minecraft.class_642$class_8678
 *  org.spongepowered.asm.mixin.Final
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.Shadow
 *  org.spongepowered.asm.mixin.Unique
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.Redirect
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package ru.levin.mixin.util;

import com.llamalad7.mixinextras.sugar.Local;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.class_2499;
import net.minecraft.class_2520;
import net.minecraft.class_641;
import net.minecraft.class_642;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.levin.manager.ClientManager;

@Mixin(value={class_641.class})
public class MixinServerList {
    @Unique
    private final List<class_642> serverTop = List.of((Object)new class_642("\u041b\u0443\u0447\u0448\u0438\u0439 HvH \u0441\u0435\u0440\u0432\u0435\u0440!", "mc.furryhvh.ru", class_642.class_8678.field_45611));
    @Shadow
    @Final
    private List<class_642> field_3749;
    @Shadow
    @Final
    private List<class_642> field_39438;

    @Inject(method={"loadFile"}, at={@At(value="FIELD", target="Lnet/minecraft/client/option/ServerList;hiddenServers:Ljava/util/List;", ordinal=0)})
    private void loadFileHook(CallbackInfo ci) {
        if (ClientManager.legitMode) {
            this.field_3749.removeIf(si -> this.serverTop.stream().anyMatch(top -> top.field_3761.equals((Object)si.field_3761)));
        } else {
            for (class_642 top : this.serverTop) {
                boolean exists = this.field_3749.stream().anyMatch(si -> si.field_3761.equals((Object)top.field_3761));
                if (exists) continue;
                this.field_3749.add((Object)top);
            }
        }
        this.removeDuplicates();
    }

    @Unique
    private void removeDuplicates() {
        this.removeDuplicatesFromList(this.field_3749);
        this.removeDuplicatesFromList(this.field_39438);
    }

    @Unique
    private void removeDuplicatesFromList(List<class_642> list) {
        HashSet seen = new HashSet();
        list.removeIf(arg_0 -> MixinServerList.lambda$removeDuplicatesFromList$3((Set)seen, arg_0));
    }

    @Redirect(method={"saveFile"}, at=@At(value="INVOKE", target="Lnet/minecraft/nbt/NbtList;add(Ljava/lang/Object;)Z", ordinal=0))
    private boolean saveFileHook(class_2499 instance, Object o, @Local(ordinal=0) class_642 info) {
        if (!ClientManager.legitMode && this.serverTop.stream().anyMatch(top -> top.field_3761.equals((Object)info.field_3761))) {
            return true;
        }
        return instance.add((Object)((class_2520)o));
    }

    private static /* synthetic */ boolean lambda$removeDuplicatesFromList$3(Set seen, class_642 si) {
        return !seen.add((Object)si.field_3761);
    }
}

