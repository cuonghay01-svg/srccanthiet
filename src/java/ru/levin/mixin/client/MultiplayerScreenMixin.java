/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.util.HashMap
 *  java.util.List
 *  net.minecraft.class_2561
 *  net.minecraft.class_310
 *  net.minecraft.class_320
 *  net.minecraft.class_364
 *  net.minecraft.class_4068
 *  net.minecraft.class_4185
 *  net.minecraft.class_4185$class_7840
 *  net.minecraft.class_437
 *  net.minecraft.class_500
 *  net.minecraft.class_6379
 *  org.spongepowered.asm.mixin.Mixin
 *  org.spongepowered.asm.mixin.injection.At
 *  org.spongepowered.asm.mixin.injection.Inject
 *  org.spongepowered.asm.mixin.injection.callback.CallbackInfo
 */
package ru.levin.mixin.client;

import java.util.HashMap;
import java.util.List;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_320;
import net.minecraft.class_364;
import net.minecraft.class_4068;
import net.minecraft.class_4185;
import net.minecraft.class_437;
import net.minecraft.class_500;
import net.minecraft.class_6379;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.levin.manager.Manager;
import ru.levin.manager.proxyManager.GuiProxy;
import ru.levin.manager.proxyManager.Proxy;
import ru.levin.manager.proxyManager.ProxyManager;
import ru.levin.mixin.iface.ScreenAccessor;

@Mixin(value={class_500.class})
public class MultiplayerScreenMixin {
    @Inject(method={"init()V"}, at={@At(value="INVOKE", target="Lnet/minecraft/client/gui/screen/multiplayer/MultiplayerScreen;updateButtonActivationStates()V")})
    public void multiplayerGuiOpen(CallbackInfo ci) {
        ProxyManager pm = Manager.PROXY_MANAGER;
        String playerName = ProxyManager.mc.method_1548().method_1676();
        if (!playerName.equals((Object)pm.lastPlayerName)) {
            pm.lastPlayerName = playerName;
            ProxyManager.proxy = (Proxy)pm.accounts.getOrDefault((Object)playerName, (Object)((Proxy)pm.accounts.getOrDefault((Object)"", (Object)new Proxy())));
        }
        class_500 screen = (class_500)this;
        ProxyManager.proxyMenuButton = class_4185.method_46430((class_2561)class_2561.method_43470((String)("\u041f\u0440\u043e\u043a\u0441\u0438: " + ProxyManager.getLastUsedProxyIp())), b -> ProxyManager.mc.method_1507((class_437)new GuiProxy((class_437)screen))).method_46434(screen.field_22789 - 320, 479, 100, 20).method_46431();
        ScreenAccessor sa = (ScreenAccessor)screen;
        sa.getDrawables().add((Object)ProxyManager.proxyMenuButton);
        sa.getSelectables().add((Object)ProxyManager.proxyMenuButton);
        sa.getChildren().add((Object)ProxyManager.proxyMenuButton);
    }
}

