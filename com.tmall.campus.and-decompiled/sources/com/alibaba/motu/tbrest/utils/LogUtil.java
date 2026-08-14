package com.alibaba.motu.tbrest.utils;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public class LogUtil {
    /* JADX INFO: renamed from: d */
    public static void m1944d(String str) {
        Log.d("RestApi", str);
    }

    /* JADX INFO: renamed from: w */
    public static void m1948w(String str, Throwable th) {
        Log.w("RestApi", str, th);
    }

    /* JADX INFO: renamed from: i */
    public static void m1947i(String str) {
        Log.i("RestApi", str);
    }

    /* JADX INFO: renamed from: e */
    public static void m1945e(String str) {
        Log.e("RestApi", str);
    }

    /* JADX INFO: renamed from: e */
    public static void m1946e(String str, Throwable th) {
        Log.e("RestApi", str, th);
    }
}
