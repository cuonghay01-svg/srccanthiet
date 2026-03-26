/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.CharSequence
 *  java.lang.Object
 *  java.lang.String
 *  java.util.List
 *  java.util.function.Predicate
 *  java.util.stream.Stream
 *  net.minecraft.class_310
 *  net.minecraft.class_320
 *  net.minecraft.class_5223
 *  net.minecraft.class_746
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.ModifyArg
 */
package ru.levin.mixin.util;

import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Stream;
import net.minecraft.class_310;
import net.minecraft.class_320;
import net.minecraft.class_5223;
import net.minecraft.class_746;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import ru.levin.manager.IMinecraft;
import ru.levin.manager.Manager;
import ru.levin.manager.friendManager.Friend;
import ru.levin.manager.friendManager.FriendManager;
import ru.levin.modules.FunctionManager;
import ru.levin.modules.misc.NameProtect;
import ru.levin.modules.setting.BooleanSetting;

@Mixin(value={class_5223.class})
public class MixinTextVisitFactory {
    @ModifyArg(at=@At(value="INVOKE", target="Lnet/minecraft/text/TextVisitFactory;visitFormatted(Ljava/lang/String;ILnet/minecraft/text/Style;Lnet/minecraft/text/Style;Lnet/minecraft/text/CharacterVisitor;)Z", ordinal=0), method={"visitFormatted(Ljava/lang/String;ILnet/minecraft/text/Style;Lnet/minecraft/text/CharacterVisitor;)Z"}, index=0)
    private static String adjustText(String text) {
        return MixinTextVisitFactory.protect(text);
    }

    private static String protect(String string) {
        if (Manager.FUNCTION_MANAGER != null) {
            if (!Manager.FUNCTION_MANAGER.nameProtect.state || IMinecraft.mc.field_1724 == null) {
                return string;
            }
            String me = IMinecraft.mc.method_1548().method_1676();
            if (string.contains((CharSequence)me) || Manager.FRIEND_MANAGER.friends.stream().anyMatch(i -> i.getName().contains((CharSequence)string)) && Manager.FUNCTION_MANAGER.nameProtect.friend.get()) {
                return string.replace((CharSequence)me, (CharSequence)Manager.FUNCTION_MANAGER.nameProtect.getCustomName());
            }
        }
        return string;
    }
}

