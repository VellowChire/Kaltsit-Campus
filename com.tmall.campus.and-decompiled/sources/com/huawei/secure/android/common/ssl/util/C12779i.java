package com.huawei.secure.android.common.ssl.util;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.huawei.secure.android.common.ssl.util.i */
/* JADX INFO: loaded from: classes5.dex */
public class C12779i {

    /* JADX INFO: renamed from: a */
    private static final String f53918a = "aegis";

    /* JADX INFO: renamed from: b */
    private static SharedPreferences f53919b;

    /* JADX INFO: renamed from: a */
    public static long m57546a(String str, long j, Context context) {
        return m57550b(context).getLong(str, j);
    }

    /* JADX INFO: renamed from: b */
    public static synchronized SharedPreferences m57550b(Context context) {
        try {
            if (f53919b == null) {
                f53919b = context.createDeviceProtectedStorageContext().getSharedPreferences(f53918a, 0);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f53919b;
    }

    /* JADX INFO: renamed from: a */
    public static int m57545a(String str, int i, Context context) {
        return m57550b(context).getInt(str, i);
    }

    /* JADX INFO: renamed from: a */
    public static String m57547a(String str, String str2, Context context) {
        return m57550b(context).getString(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public static void m57549a(String str, Context context) {
        m57550b(context).edit().remove(str).apply();
    }

    /* JADX INFO: renamed from: a */
    public static void m57548a(Context context) {
        m57550b(context).edit().clear().apply();
    }

    /* JADX INFO: renamed from: b */
    public static void m57552b(String str, long j, Context context) {
        m57550b(context).edit().putLong(str, j).apply();
    }

    /* JADX INFO: renamed from: b */
    public static void m57551b(String str, int i, Context context) {
        m57550b(context).edit().putInt(str, i).apply();
    }

    /* JADX INFO: renamed from: b */
    public static void m57553b(String str, String str2, Context context) {
        m57550b(context).edit().putString(str, str2).apply();
    }
}
