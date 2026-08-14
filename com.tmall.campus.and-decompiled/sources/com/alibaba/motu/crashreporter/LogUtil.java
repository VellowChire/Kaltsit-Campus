package com.alibaba.motu.crashreporter;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class LogUtil {
    /* JADX INFO: renamed from: d */
    public static void m1939d(String str) {
        Log.d("MotuCrashSDK", str);
    }

    /* JADX INFO: renamed from: w */
    public static void m1943w(String str, Throwable th) {
        Log.w("MotuCrashSDK", str, th);
    }

    /* JADX INFO: renamed from: i */
    public static void m1942i(String str) {
        Log.i("MotuCrashSDK", str);
    }

    /* JADX INFO: renamed from: e */
    public static void m1940e(String str) {
        Log.e("MotuCrashSDK", str);
    }

    /* JADX INFO: renamed from: e */
    public static void m1941e(String str, Throwable th) {
        Log.e("MotuCrashSDK", str, th);
    }
}
