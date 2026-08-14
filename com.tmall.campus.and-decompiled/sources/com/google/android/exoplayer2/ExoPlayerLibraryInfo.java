package com.google.android.exoplayer2;

import java.util.HashSet;

/* JADX INFO: loaded from: classes4.dex */
public final class ExoPlayerLibraryInfo {
    public static final HashSet<String> registeredModules = new HashSet<>();
    public static String registeredModulesString = "goog.exo.core";

    public static synchronized String registeredModules() {
        return registeredModulesString;
    }

    public static synchronized void registerModule(String str) {
        if (registeredModules.add(str)) {
            String str2 = registeredModulesString;
            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 2 + String.valueOf(str).length());
            sb.append(str2);
            sb.append(", ");
            sb.append(str);
            registeredModulesString = sb.toString();
        }
    }
}
