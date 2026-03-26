/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  com.google.gson.annotations.SerializedName
 *  java.lang.Enum
 *  java.lang.Integer
 *  java.lang.Object
 *  java.lang.String
 */
package ru.levin.manager.proxyManager;

import com.google.gson.annotations.SerializedName;

public class Proxy {
    @SerializedName(value="IP:PORT")
    public String ipPort = "";
    public ProxyType type = ProxyType.SOCKS5;
    public String username = "";
    public String password = "";

    public Proxy() {
    }

    public Proxy(boolean isSocks4, String ipPort, String username, String password) {
        this.type = isSocks4 ? ProxyType.SOCKS4 : ProxyType.SOCKS5;
        this.ipPort = ipPort;
        this.username = username;
        this.password = password;
    }

    public int getPort() {
        return Integer.parseInt((String)this.ipPort.split(":")[1]);
    }

    public String getIp() {
        return this.ipPort.split(":")[0];
    }

    public static final class ProxyType
    extends Enum<ProxyType> {
        public static final /* enum */ ProxyType SOCKS4 = new ProxyType();
        public static final /* enum */ ProxyType SOCKS5 = new ProxyType();
        private static final /* synthetic */ ProxyType[] $VALUES;

        public static ProxyType[] values() {
            return (ProxyType[])$VALUES.clone();
        }

        public static ProxyType valueOf(String name) {
            return (ProxyType)Enum.valueOf(ProxyType.class, (String)name);
        }

        private static /* synthetic */ ProxyType[] $values() {
            return new ProxyType[]{SOCKS4, SOCKS5};
        }

        static {
            $VALUES = ProxyType.$values();
        }
    }

}

