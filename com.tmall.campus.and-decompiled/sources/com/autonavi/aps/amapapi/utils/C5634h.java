package com.autonavi.aps.amapapi.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.alipay.sdk.p048m.p087u.C3775c;

/* JADX INFO: renamed from: com.autonavi.aps.amapapi.utils.h */
/* JADX INFO: compiled from: SPUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C5634h {
    /* JADX INFO: renamed from: a */
    public static SharedPreferences.Editor m17725a(Context context, String str) {
        return context.getSharedPreferences(str, 0).edit();
    }

    /* JADX INFO: renamed from: a */
    public static void m17728a(SharedPreferences.Editor editor) {
        if (editor == null) {
            return;
        }
        editor.apply();
    }

    /* JADX INFO: renamed from: a */
    public static void m17729a(SharedPreferences.Editor editor, String str) {
        try {
            editor.remove(str);
        } catch (Throwable th) {
            C5628b.m17647a(th, "SpUtil", "setPrefsLong");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m17731a(SharedPreferences.Editor editor, String str, long j) {
        try {
            editor.putLong(str, j);
        } catch (Throwable th) {
            C5628b.m17647a(th, "SpUtil", "setPrefsLong");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m17733a(SharedPreferences.Editor editor, String str, boolean z) {
        try {
            editor.putBoolean(str, z);
        } catch (Throwable th) {
            C5628b.m17647a(th, "SpUtil", "updatePrefsBoolean");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m17732a(SharedPreferences.Editor editor, String str, String str2) {
        try {
            editor.putString(str, str2);
        } catch (Throwable th) {
            C5628b.m17647a(th, "SpUtil", "setPrefsStr");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m17730a(SharedPreferences.Editor editor, String str, int i) {
        try {
            editor.putInt(str, i);
        } catch (Throwable th) {
            C5628b.m17647a(th, "SpUtil", "setPrefsInt");
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m17724a(Context context, String str, String str2, long j) {
        try {
            return context.getSharedPreferences(str, 0).getLong(str2, j);
        } catch (Throwable th) {
            C5628b.m17647a(th, "SpUtil", "getPrefsLong");
            return j;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m17723a(Context context, String str, String str2, int i) {
        try {
            return context.getSharedPreferences(str, 0).getInt(str2, i);
        } catch (Throwable th) {
            C5628b.m17647a(th, "SpUtil", "getPrefsInt");
            return i;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m17734a(Context context, String str, String str2, boolean z) {
        try {
            return context.getSharedPreferences(str, 0).getBoolean(str2, z);
        } catch (Throwable th) {
            C5628b.m17647a(th, "SpUtil", "getPrefsBoolean");
            return z;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m17727a(Context context, String str, String str2, String str3) {
        try {
            return context.getSharedPreferences(str, 0).getString(str2, str3);
        } catch (Throwable th) {
            C5628b.m17647a(th, "SpUtil", "getPrefsInt");
            return str3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m17726a(Context context) {
        return context == null ? C3775c.f5562a : m17727a(context, "pref", "smac", C3775c.f5562a);
    }
}
