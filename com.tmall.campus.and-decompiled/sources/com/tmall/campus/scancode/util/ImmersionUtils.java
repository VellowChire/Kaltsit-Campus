package com.tmall.campus.scancode.util;

import android.content.Context;
import android.os.Build;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public class ImmersionUtils {
    public static final Set<String> deviceSet;

    static {
        HashSet hashSet = new HashSet();
        deviceSet = hashSet;
        hashSet.add("HUAWEI/CLT-TL01");
        hashSet.add("HUAWEI/COL-AL10");
        hashSet.add("Xiaomi/MI 8 SE");
        hashSet.add("Xiaomi/MIX 2S");
        hashSet.add("vivo/vivo NEX A");
        hashSet.add("vivo/vivo Y83");
        hashSet.add("HUAWEI/KNT-UL10");
    }

    public static int getStatusBarHeight(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static boolean isSupportImmersion() {
        return deviceSet.contains(Build.MANUFACTURER + "/" + Build.MODEL);
    }
}
