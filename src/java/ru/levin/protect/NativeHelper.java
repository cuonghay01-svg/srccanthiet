/*
 * Decompiled with CFR 0.0.
 * 
 * Could not load the following classes:
 *  java.lang.Object
 *  java.lang.String
 */
package ru.levin.protect;

import ru.levin.manager.Manager;
import ru.levin.protect.UserProfile;

public class NativeHelper {
    public static void setProfile() {
        Manager.USER_PROFILE = new UserProfile("N/A", "User", "09.11.2025");
    }
}

