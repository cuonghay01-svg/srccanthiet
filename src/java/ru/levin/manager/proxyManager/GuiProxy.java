/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.CharSequence
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 *  net.minecraft.class_124
 *  net.minecraft.class_2561
 *  net.minecraft.class_310
 *  net.minecraft.class_327
 *  net.minecraft.class_332
 *  net.minecraft.class_342
 *  net.minecraft.class_364
 *  net.minecraft.class_4185
 *  net.minecraft.class_4185$class_7840
 *  net.minecraft.class_4286
 *  net.minecraft.class_4286$class_8929
 *  net.minecraft.class_437
 *  net.minecraft.class_442
 *  net.minecraft.class_500
 *  net.minecraft.class_5348
 *  org.apache.commons.lang3.StringUtils
 */
package ru.levin.manager.proxyManager;

import net.minecraft.class_124;
import net.minecraft.class_2561;
import net.minecraft.class_310;
import net.minecraft.class_327;
import net.minecraft.class_332;
import net.minecraft.class_342;
import net.minecraft.class_364;
import net.minecraft.class_4185;
import net.minecraft.class_4286;
import net.minecraft.class_437;
import net.minecraft.class_442;
import net.minecraft.class_500;
import net.minecraft.class_5348;
import org.apache.commons.lang3.StringUtils;
import ru.levin.manager.Manager;
import ru.levin.manager.proxyManager.Proxy;
import ru.levin.manager.proxyManager.ProxyManager;

public class GuiProxy
extends class_437 {
    private boolean isSocks4;
    private class_342 ipPort;
    private class_342 username;
    private class_342 password;
    private class_4286 enabledCheck;
    private final class_437 parentScreen;
    private String msg = "";
    private int[] positionY;
    private int positionX;

    public GuiProxy(class_437 parentScreen) {
        super((class_2561)class_2561.method_43470((String)"proxy"));
        this.parentScreen = parentScreen;
    }

    private static boolean isValidIpPort(String ipP) {
        String[] split = ipP.split(":");
        if (split.length != 2 || !StringUtils.isNumeric((CharSequence)split[1])) {
            return false;
        }
        int port = Integer.parseInt((String)split[1]);
        return port >= 0 && port <= 65535;
    }

    private boolean checkProxy() {
        if (!GuiProxy.isValidIpPort(this.ipPort.method_1882())) {
            this.msg = String.valueOf((Object)class_124.field_1061) + "\u041d\u0435\u0432\u0435\u0440\u043d\u044b\u0439 \u043f\u043e\u0440\u0442";
            this.ipPort.method_25365(true);
            return false;
        }
        return true;
    }

    private void centerButtons(int amount, int buttonLength, int gap) {
        this.positionX = (this.field_22789 - buttonLength) / 2;
        this.positionY = new int[amount];
        int startY = (this.field_22790 - (amount - 1) * gap) / 2;
        for (int i = 0; i < amount; ++i) {
            this.positionY[i] = startY + gap * i;
        }
    }

    public boolean method_25404(int keyCode, int scanCode, int modifiers) {
        this.msg = "";
        return super.method_25404(keyCode, scanCode, modifiers);
    }

    public void method_25394(class_332 context, int mouseX, int mouseY, float partialTicks) {
        super.method_25394(context, mouseX, mouseY, partialTicks);
        if (this.enabledCheck.method_20372() && !GuiProxy.isValidIpPort(this.ipPort.method_1882())) {
            this.enabledCheck.method_25306();
        }
        context.method_25303(this.field_22793, "\u0422\u0438\u043f \u043f\u0440\u043e\u043a\u0441\u0438", this.positionX - 65, this.positionY[1] + 5, 10518656);
        context.method_25300(this.field_22793, "\u0410\u0432\u0442\u043e\u0440\u0438\u0437\u0430\u0446\u0438\u044f", this.field_22789 / 2, this.positionY[3] + 8, class_124.field_1068.method_532().intValue());
        context.method_25303(this.field_22793, "IP:PORT", this.positionX - 55, this.positionY[2] + 5, 10518656);
        this.ipPort.method_25394(context, mouseX, mouseY, partialTicks);
        this.username.method_25394(context, mouseX, mouseY, partialTicks);
        if (!this.isSocks4) {
            this.password.method_25394(context, mouseX, mouseY, partialTicks);
        }
    }

    public void method_25426() {
        ProxyManager pm = Manager.PROXY_MANAGER;
        this.centerButtons(10, 160, 26);
        this.isSocks4 = ProxyManager.proxy.type == Proxy.ProxyType.SOCKS4;
        this.method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43470((String)(this.isSocks4 ? "Socks 4" : "Socks 5")), b -> {
            this.isSocks4 = !this.isSocks4;
            b.method_25355((class_2561)class_2561.method_43470((String)(this.isSocks4 ? "Socks 4" : "Socks 5")));
        }).method_46434(this.positionX, this.positionY[1], 160, 20).method_46431());
        this.ipPort = new class_342(this.field_22793, this.positionX, this.positionY[2], 160, 20, (class_2561)class_2561.method_43470((String)""));
        this.ipPort.method_1852(ProxyManager.proxy.ipPort);
        this.ipPort.method_1880(1024);
        this.ipPort.method_25365(true);
        this.method_25429((class_364)this.ipPort);
        this.username = new class_342(this.field_22793, this.positionX, this.positionY[4], 160, 20, (class_2561)class_2561.method_43470((String)""));
        this.username.method_1852(ProxyManager.proxy.username);
        this.username.method_1880(255);
        this.method_25429((class_364)this.username);
        this.password = new class_342(this.field_22793, this.positionX, this.positionY[5], 160, 20, (class_2561)class_2561.method_43470((String)""));
        this.password.method_1852(ProxyManager.proxy.password);
        this.password.method_1880(255);
        this.method_25429((class_364)this.password);
        int posXButtons = (this.field_22789 - 160) / 2;
        this.method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43471((String)"\u0413\u043e\u0442\u043e\u0432\u043e"), b -> {
            if (!this.checkProxy()) {
                return;
            }
            ProxyManager.proxy = new Proxy(this.isSocks4, this.ipPort.method_1882(), this.username.method_1882(), this.password.method_1882());
            ProxyManager.proxyEnabled = this.enabledCheck.method_20372();
            pm.setDefaultProxy(ProxyManager.proxy);
            pm.saveConfig();
            this.field_22787.method_1507((class_437)new class_500((class_437)new class_442()));
        }).method_46434(posXButtons, this.positionY[8], 77, 20).method_46431());
        this.enabledCheck = class_4286.method_54787((class_2561)class_2561.method_43471((String)"\u0412\u043a\u043b\u044e\u0447\u0438\u0442\u044c"), (class_327)this.field_22793).method_54789((this.field_22789 - 15 - this.field_22793.method_27525((class_5348)class_2561.method_43471((String)"\u0412\u043a\u043b\u044e\u0447\u0438\u0442\u044c"))) / 2, this.positionY[7]).method_54794(ProxyManager.proxyEnabled).method_54788();
        this.method_37063((class_364)this.enabledCheck);
        this.method_37063((class_364)class_4185.method_46430((class_2561)class_2561.method_43471((String)"\u041d\u0430\u0437\u0430\u0434"), b -> this.field_22787.method_1507(this.parentScreen)).method_46434(posXButtons + 80 + 3, this.positionY[8], 77, 20).method_46431());
    }

    public void method_25419() {
        super.method_25419();
        this.msg = "";
    }
}

