package com.kuaishou.weapon.p887p0;

import android.content.Context;
import android.os.Process;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.g */
/* JADX INFO: loaded from: classes5.dex */
public class C12995g {

    /* JADX INFO: renamed from: a */
    public static final String f54640a = "android.permission.INTERNET";

    /* JADX INFO: renamed from: b */
    public static final String f54641b = "android.permission.ACCESS_NETWORK_STATE";

    /* JADX INFO: renamed from: c */
    public static final String f54642c = "android.permission.READ_PHONE_STATE";

    /* JADX INFO: renamed from: d */
    public static final String f54643d = "android.permission.ACCESS_WIFI_STATE";

    /* JADX INFO: renamed from: e */
    public static final String f54644e = "android.permission.GET_TASKS";

    /* JADX INFO: renamed from: f */
    public static final String f54645f = "android.permission.GET_ACCOUNTS";

    /* JADX INFO: renamed from: g */
    public static final String f54646g = "android.permission.ACCESS_FINE_LOCATION";

    /* JADX INFO: renamed from: h */
    public static final String f54647h = "android.permission.ACCESS_COARSE_LOCATION";

    /* JADX INFO: renamed from: i */
    public static final String f54648i = "android.permission.READ_EXTERNAL_STORAGE";

    /* JADX INFO: renamed from: j */
    public static final String f54649j = "android.permission.WRITE_EXTERNAL_STORAGE";

    /* JADX INFO: renamed from: k */
    public static final String f54650k = "android.permission.BIND_ACCESSIBILITY_SERVICE";

    /* JADX INFO: renamed from: a */
    public static boolean m58589a(Context context, String[] strArr) {
        if (strArr == null) {
            return true;
        }
        try {
            for (String str : strArr) {
                if (m58588a(context, str) != 0) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m58588a(Context context, String str) {
        if (context == null || str == null) {
            return -1;
        }
        return context.checkPermission(str, Process.myPid(), Process.myUid());
    }
}
