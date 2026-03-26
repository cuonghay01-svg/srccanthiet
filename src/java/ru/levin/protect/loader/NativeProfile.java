/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 *  java.lang.System
 */
package ru.levin.protect.loader;

public class NativeProfile {
    private static String username = System.getProperty((String)"levin.username", (String)"N/A");
    private static String role = System.getProperty((String)"levin.role", (String)"Unknown role");
    private static String expiryDate = System.getProperty((String)"levin.expiry", (String)"Unknown date!");

    public NativeProfile(String name, String role, String expiry) {
        username = name;
        NativeProfile.role = role;
        expiryDate = expiry;
    }

    public static String getName() {
        return username;
    }

    public static String getRole() {
        return role;
    }

    public static String getExpiryDate() {
        return expiryDate;
    }
}

