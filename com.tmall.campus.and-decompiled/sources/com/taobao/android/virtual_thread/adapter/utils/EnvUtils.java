package com.taobao.android.virtual_thread.adapter.utils;

import android.os.Build;
import android.os.Process;
import p007cj.mobile.p015wm.permission.RomHelper;

/* JADX INFO: loaded from: classes6.dex */
public class EnvUtils {
    public static boolean DEF_VALUE = false;

    private static boolean isBelow23(Switcher switcher) {
        return false;
    }

    public static boolean shouldVirtualThread(Switcher switcher) {
        return DEF_VALUE || !isRunning64Bit() || isHuaWei() || isBelow23(switcher);
    }

    public static boolean shouldVirtualThread() {
        return DEF_VALUE || !isRunning64Bit() || isHuaWei();
    }

    private static boolean isHuaWei() {
        if (Build.VERSION.SDK_INT > 28) {
            return false;
        }
        String str = Build.BRAND;
        return str.equalsIgnoreCase("HUAWEI") || str.equalsIgnoreCase(RomHelper.MANUFACTURER_HONOR);
    }

    public static boolean isRunning64Bit() {
        return Process.is64Bit();
    }
}
