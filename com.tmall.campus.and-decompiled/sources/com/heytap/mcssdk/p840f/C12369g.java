package com.heytap.mcssdk.p840f;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.heytap.mcssdk.f.g */
/* JADX INFO: loaded from: classes4.dex */
public class C12369g {
    /* JADX INFO: renamed from: a */
    public static int m56011a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException e) {
                C12365c.m56000e("parseInt--NumberFormatException" + e.getMessage());
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public static String m56012a(int[] iArr) {
        StringBuilder sb = new StringBuilder();
        for (int i : iArr) {
            sb.append((char) i);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m56013a(Context context, String str) {
        try {
            context.getPackageManager().getPackageInfo(str, 1);
            return true;
        } catch (PackageManager.NameNotFoundException e) {
            C12365c.m56000e("isExistPackage NameNotFoundException:" + e.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m56014a(Context context, String str, String str2) {
        ApplicationInfo applicationInfo;
        try {
            applicationInfo = context.getPackageManager().getApplicationInfo(str, 128);
        } catch (PackageManager.NameNotFoundException e) {
            C12365c.m56000e("isSupportPush NameNotFoundException:" + e.getMessage());
            applicationInfo = null;
        }
        return applicationInfo != null && applicationInfo.metaData.getBoolean(str2, false);
    }

    /* JADX INFO: renamed from: b */
    public static int m56015b(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0).versionCode;
        } catch (Exception e) {
            C12365c.m55999b("getVersionCode--Exception:" + e.getMessage());
            return 0;
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m56016c(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0).versionName;
        } catch (Exception e) {
            C12365c.m55999b("getVersionName--Exception:" + e.getMessage());
            return null;
        }
    }
}
