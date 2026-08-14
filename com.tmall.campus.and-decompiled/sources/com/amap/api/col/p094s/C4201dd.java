package com.amap.api.col.p094s;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.anythink.core.common.p157m.C4902f;
import java.util.Arrays;

/* JADX INFO: renamed from: com.amap.api.col.s.dd */
/* JADX INFO: compiled from: SPUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4201dd {

    /* JADX INFO: renamed from: a */
    public static byte[] f8705a;

    /* JADX INFO: renamed from: b */
    public static byte[] f8706b;

    /* JADX INFO: renamed from: c */
    public String f8707c;

    public C4201dd(String str) {
        this.f8707c = C4169bz.m6091a(TextUtils.isDigitsOnly(str) ? "SPUtil" : str);
    }

    /* JADX INFO: renamed from: a */
    public static void m6340a(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
            editorEdit.putString(str2, C4174cd.m6177g(m6349a(context, C4174cd.m6162a(str3))));
            m6341a(editorEdit);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m6349a(Context context, byte[] bArr) {
        try {
            return C4166bw.m6073b(m6348a(context), bArr, m6351b(context));
        } catch (Throwable unused) {
            return new byte[0];
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m6352b(Context context, byte[] bArr) {
        try {
            return C4166bw.m6070a(m6348a(context), bArr, m6351b(context));
        } catch (Exception unused) {
            return new byte[0];
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m6348a(Context context) {
        if (context == null) {
            return new byte[0];
        }
        byte[] bArr = f8705a;
        if (bArr != null && bArr.length > 0) {
            return bArr;
        }
        byte[] bytes = C4161br.m5925f(context).getBytes();
        f8705a = bytes;
        return bytes;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m6351b(Context context) {
        byte[] bArr = f8706b;
        if (bArr != null && bArr.length > 0) {
            return bArr;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(m6348a(context), 0, m6348a(context).length / 2);
        f8706b = bArrCopyOfRange;
        return bArrCopyOfRange;
    }

    /* JADX INFO: renamed from: a */
    public static String m6339a(Context context, String str, String str2) {
        if (context == null) {
            return "";
        }
        try {
            return C4174cd.m6153a(m6352b(context, C4174cd.m6171d(context.getSharedPreferences(str, 0).getString(str2, ""))));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static SharedPreferences.Editor m6338a(Context context, String str) {
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    return context.getSharedPreferences(str, 0).edit();
                }
            } catch (Throwable th) {
                C4194cx.m6297a(th, "sp", "ge");
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m6341a(SharedPreferences.Editor editor) {
        if (editor == null) {
            return;
        }
        try {
            editor.apply();
        } catch (Throwable th) {
            C4194cx.m6297a(th, "sp", "cm");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6346a(SharedPreferences.Editor editor, String str, boolean z) {
        try {
            editor.putBoolean(str, z);
        } catch (Throwable th) {
            C4198da.m6321c(th, "csp", "setPrefsStr");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6343a(SharedPreferences.Editor editor, String str, int i) {
        try {
            editor.putInt(str, i);
        } catch (Throwable th) {
            C4198da.m6321c(th, "csp", "putPrefsInt");
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m6347a(Context context, String str, String str2, boolean z) {
        try {
            return context.getSharedPreferences(str, 0).getBoolean(str2, z);
        } catch (Throwable th) {
            C4198da.m6321c(th, "csp", "gbv");
            return z;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m6336a(Context context, String str, String str2, int i) {
        try {
            return context.getSharedPreferences(str, 0).getInt(str2, i);
        } catch (Throwable th) {
            C4198da.m6321c(th, "csp", "giv");
            return i;
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m6337a(Context context, String str, String str2, long j) {
        try {
            return context.getSharedPreferences(str, 0).getLong(str2, j);
        } catch (Throwable th) {
            C4198da.m6321c(th, "csp", "glv");
            return j;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6344a(SharedPreferences.Editor editor, String str, long j) {
        if (editor == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            editor.putLong(str, j);
        } catch (Throwable th) {
            C4198da.m6321c(th, "csp", "plv");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6345a(SharedPreferences.Editor editor, String str, String str2) {
        if (editor != null) {
            try {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    editor.putString(str, str2);
                }
            } catch (Throwable th) {
                C4194cx.m6297a(th, "sp", C4902f.f15209bf);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m6350b(Context context, String str, String str2, String str3) {
        if (context == null) {
            return null;
        }
        try {
            return context.getSharedPreferences(str, 0).getString(str2, str3);
        } catch (Throwable th) {
            C4198da.m6321c(th, "csp", "gsv");
            return str3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6342a(SharedPreferences.Editor editor, String str) {
        if (editor != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                editor.remove(str);
            } catch (Throwable th) {
                C4194cx.m6297a(th, "sp", "rk");
            }
        }
    }
}
