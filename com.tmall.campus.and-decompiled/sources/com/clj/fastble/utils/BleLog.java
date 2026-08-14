package com.clj.fastble.utils;

import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public final class BleLog {
    public static String defaultTag = "FastBle";
    public static boolean isPrint = true;

    /* JADX INFO: renamed from: i */
    public static void m55675i(String str) {
        if (!isPrint || str == null) {
            return;
        }
        Log.i(defaultTag, str);
    }

    /* JADX INFO: renamed from: w */
    public static void m55676w(String str) {
        if (!isPrint || str == null) {
            return;
        }
        Log.w(defaultTag, str);
    }

    /* JADX INFO: renamed from: e */
    public static void m55674e(String str) {
        if (!isPrint || str == null) {
            return;
        }
        Log.e(defaultTag, str);
    }
}
