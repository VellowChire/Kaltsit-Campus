package com.mvlock.supriseble.utils;

import android.util.Log;

/* JADX INFO: loaded from: classes5.dex */
public final class LogUtil {
    public static boolean enableLog = false;

    /* JADX INFO: renamed from: i */
    public static void m73389i(String str, String str2) {
        if (enableLog) {
            Log.i(str, str2);
        }
    }
}
