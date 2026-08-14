package com.huawei.secure.android.common.encrypt.utils;

import android.util.Log;

/* JADX INFO: renamed from: com.huawei.secure.android.common.encrypt.utils.b */
/* JADX INFO: loaded from: classes5.dex */
public class C12763b {
    private static final String TAG = "SecurityComp10105302: ";

    /* JADX INFO: renamed from: c */
    public static void m57454c(String str, String str2) {
    }

    /* JADX INFO: renamed from: b */
    public static void m57453b(String str, String str2) {
        Log.v(m57458i(str), str2);
    }

    /* JADX INFO: renamed from: d */
    public static void m57455d(String str, String str2) {
        Log.i(m57458i(str), str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m57456e(String str, String str2) {
        Log.w(m57458i(str), str2);
    }

    /* JADX INFO: renamed from: f */
    public static void m57457f(String str, String str2) {
        Log.e(m57458i(str), str2);
    }

    /* JADX INFO: renamed from: a */
    public static void m57452a(String str, String str2, Throwable th) {
        Log.e(m57458i(str), str2, th);
    }

    /* JADX INFO: renamed from: i */
    private static String m57458i(String str) {
        return TAG + str;
    }
}
