package com.p1450ta.utdid2.android.utils;

import android.os.Build;

/* JADX INFO: loaded from: classes6.dex */
public class BuildCompatUtils {
    public static boolean isAtLeastM() {
        return true;
    }

    public static boolean isAtLeastQ() {
        if (Build.VERSION.SDK_INT >= 29) {
            return true;
        }
        String str = Build.VERSION.CODENAME;
        return str.length() == 1 && str.charAt(0) >= 'Q' && str.charAt(0) <= 'Z';
    }
}
