package com.p1274qq.p1275e.comm.util;

import android.util.Log;

/* JADX INFO: loaded from: classes6.dex */
public class GDTLogger {
    public static final boolean DEBUG_ENABLE = false;

    /* JADX INFO: renamed from: d */
    public static void m76281d(String str) {
    }

    /* JADX INFO: renamed from: e */
    public static void m76282e(String str) {
        Log.e("gdt_ad_mob", str);
    }

    /* JADX INFO: renamed from: i */
    public static void m76284i(String str) {
    }

    /* JADX INFO: renamed from: w */
    public static void m76285w(String str) {
        Log.e("gdt_ad_mob", str);
    }

    /* JADX INFO: renamed from: e */
    public static void m76283e(String str, Throwable th) {
        if (th == null) {
            Log.e("gdt_ad_mob", str);
        } else {
            Log.e("gdt_ad_mob", str, th);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m76286w(String str, Throwable th) {
        if (th == null) {
            Log.w("gdt_ad_mob", str);
        } else {
            Log.w("gdt_ad_mob", str, th);
        }
    }
}
