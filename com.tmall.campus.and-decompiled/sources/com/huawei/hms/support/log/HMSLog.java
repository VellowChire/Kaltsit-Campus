package com.huawei.hms.support.log;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.huawei.hms.base.log.C12532a;

/* JADX INFO: loaded from: classes5.dex */
public class HMSLog {

    /* JADX INFO: renamed from: a */
    public static final C12532a f53659a = new C12532a();

    /* JADX INFO: renamed from: a */
    public static String m57333a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 16384);
                return "HMS-" + packageInfo.versionName + "(" + packageInfo.versionCode + ")";
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return "HMS-[unknown-version]";
    }

    /* JADX INFO: renamed from: d */
    public static void m57334d(String str, String str2) {
        f53659a.m56385a(3, str, str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m57337e(String str, String str2) {
        f53659a.m56385a(6, str, str2);
    }

    /* JADX INFO: renamed from: i */
    public static void m57339i(String str, String str2) {
        f53659a.m56385a(4, str, str2);
    }

    public static void init(Context context, int i, String str) {
        C12532a c12532a = f53659a;
        c12532a.m56386a(context, i, str);
        c12532a.m56387a(str, "============================================================================\n====== " + m57333a(context) + "\n============================================================================");
    }

    public static boolean isErrorEnable() {
        return f53659a.m56388a(6);
    }

    public static boolean isInfoEnable() {
        return f53659a.m56388a(4);
    }

    public static boolean isWarnEnable() {
        return f53659a.m56388a(5);
    }

    /* JADX INFO: renamed from: w */
    public static void m57340w(String str, String str2) {
        f53659a.m56385a(5, str, str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m57338e(String str, String str2, Throwable th) {
        f53659a.m56389b(6, str, str2, th);
    }

    /* JADX INFO: renamed from: e */
    public static void m57335e(String str, long j, String str2) {
        f53659a.m56385a(6, str, "[" + j + "] " + str2);
    }

    /* JADX INFO: renamed from: e */
    public static void m57336e(String str, long j, String str2, Throwable th) {
        f53659a.m56389b(6, str, "[" + j + "] " + str2, th);
    }
}
