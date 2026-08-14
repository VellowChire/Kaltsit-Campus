package com.huawei.secure.android.common.ssl.util;

import android.util.Log;

/* JADX INFO: renamed from: com.huawei.secure.android.common.ssl.util.g */
/* JADX INFO: loaded from: classes5.dex */
public class C12777g {

    /* JADX INFO: renamed from: a */
    private static final String f53916a = "SecurityComp10105306: ";

    /* JADX INFO: renamed from: a */
    public static void m57537a(String str, String str2) {
    }

    /* JADX INFO: renamed from: a */
    public static void m57538a(String str, String str2, Throwable th) {
        Log.e(m57536a(str), str2, th);
    }

    /* JADX INFO: renamed from: b */
    public static void m57539b(String str, String str2) {
        Log.e(m57536a(str), str2);
    }

    /* JADX INFO: renamed from: c */
    public static void m57540c(String str, String str2) {
        Log.i(m57536a(str), str2);
    }

    /* JADX INFO: renamed from: d */
    public static void m57541d(String str, String str2) {
        Log.v(m57536a(str), str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m57542e(String str, String str2) {
        Log.w(m57536a(str), str2);
    }

    /* JADX INFO: renamed from: a */
    private static String m57536a(String str) {
        return f53916a + str;
    }
}
