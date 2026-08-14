package com.heytap.mcssdk.p840f;

import android.util.Log;

/* JADX INFO: renamed from: com.heytap.mcssdk.f.c */
/* JADX INFO: loaded from: classes4.dex */
public class C12365c {

    /* JADX INFO: renamed from: b */
    public static String f52626b = "MCS";

    /* JADX INFO: renamed from: c */
    public static boolean f52627c = false;

    /* JADX INFO: renamed from: d */
    public static boolean f52628d = false;

    /* JADX INFO: renamed from: e */
    public static boolean f52629e = true;

    /* JADX INFO: renamed from: f */
    public static boolean f52630f = true;

    /* JADX INFO: renamed from: g */
    public static boolean f52631g = true;

    /* JADX INFO: renamed from: h */
    public static String f52632h = "-->";

    /* JADX INFO: renamed from: i */
    public static boolean f52633i = true;

    /* JADX INFO: renamed from: b */
    public static void m55999b(String str) {
        if (f52629e && f52633i) {
            Log.d("mcssdk---", f52626b + f52632h + str);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m56000e(String str) {
        if (f52631g && f52633i) {
            Log.e("mcssdk---", f52626b + f52632h + str);
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m56001e(String str, String str2) {
        if (f52631g && f52633i) {
            Log.e(str, f52626b + f52632h + str2);
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m56002f(boolean z) {
        f52633i = z;
        boolean z2 = z;
        f52627c = z2;
        f52629e = z2;
        f52628d = z2;
        f52630f = z2;
        f52631g = z2;
    }
}
