package com.amap.api.col.p0933l;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.anythink.core.common.p157m.C4902f;
import java.util.Arrays;

/* JADX INFO: renamed from: com.amap.api.col.3l.hi */
/* JADX INFO: compiled from: SPUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4001hi {

    /* JADX INFO: renamed from: a */
    public static byte[] f7196a;

    /* JADX INFO: renamed from: b */
    public static byte[] f7197b;

    /* JADX INFO: renamed from: c */
    public String f7198c;

    public C4001hi(String str) {
        this.f7198c = C3952fn.m4467b(TextUtils.isDigitsOnly(str) ? "SPUtil" : str);
    }

    /* JADX INFO: renamed from: a */
    public static void m4890a(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(str, 0).edit();
            editorEdit.putString(str2, C3957fs.m4553g(m4899a(context, C3957fs.m4537a(str3))));
            m4891a(editorEdit);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m4899a(Context context, byte[] bArr) {
        try {
            return C3949fk.m4448b(m4898a(context), bArr, m4901b(context));
        } catch (Throwable unused) {
            return new byte[0];
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m4902b(Context context, byte[] bArr) {
        try {
            return C3949fk.m4445a(m4898a(context), bArr, m4901b(context));
        } catch (Exception unused) {
            return new byte[0];
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m4898a(Context context) {
        if (context == null) {
            return new byte[0];
        }
        byte[] bArr = f7196a;
        if (bArr != null && bArr.length > 0) {
            return bArr;
        }
        byte[] bytes = C3945fg.m4293f(context).getBytes();
        f7196a = bytes;
        return bytes;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m4901b(Context context) {
        byte[] bArr = f7197b;
        if (bArr != null && bArr.length > 0) {
            return bArr;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(m4898a(context), 0, m4898a(context).length / 2);
        f7197b = bArrCopyOfRange;
        return bArrCopyOfRange;
    }

    /* JADX INFO: renamed from: a */
    public static String m4889a(Context context, String str, String str2) {
        if (context == null) {
            return "";
        }
        try {
            return C3957fs.m4528a(m4902b(context, C3957fs.m4547d(context.getSharedPreferences(str, 0).getString(str2, ""))));
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static SharedPreferences.Editor m4888a(Context context, String str) {
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    return context.getSharedPreferences(str, 0).edit();
                }
            } catch (Throwable th) {
                C3984gs.m4765a(th, "sp", "ge");
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static void m4891a(SharedPreferences.Editor editor) {
        if (editor == null) {
            return;
        }
        try {
            editor.apply();
        } catch (Throwable th) {
            C3984gs.m4765a(th, "sp", "cm");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4896a(SharedPreferences.Editor editor, String str, boolean z) {
        try {
            editor.putBoolean(str, z);
        } catch (Throwable th) {
            C3987gv.m4789b(th, "csp", "setPrefsStr");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4893a(SharedPreferences.Editor editor, String str, int i) {
        try {
            editor.putInt(str, i);
        } catch (Throwable th) {
            C3987gv.m4789b(th, "csp", "putPrefsInt");
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4897a(Context context, String str, String str2, boolean z) {
        try {
            return context.getSharedPreferences(str, 0).getBoolean(str2, z);
        } catch (Throwable th) {
            C3987gv.m4789b(th, "csp", "gbv");
            return z;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m4886a(Context context, String str, String str2, int i) {
        try {
            return context.getSharedPreferences(str, 0).getInt(str2, i);
        } catch (Throwable th) {
            C3987gv.m4789b(th, "csp", "giv");
            return i;
        }
    }

    /* JADX INFO: renamed from: a */
    public static long m4887a(Context context, String str, String str2, long j) {
        try {
            return context.getSharedPreferences(str, 0).getLong(str2, j);
        } catch (Throwable th) {
            C3987gv.m4789b(th, "csp", "glv");
            return j;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4894a(SharedPreferences.Editor editor, String str, long j) {
        if (editor == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            editor.putLong(str, j);
        } catch (Throwable th) {
            C3987gv.m4789b(th, "csp", "plv");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4895a(SharedPreferences.Editor editor, String str, String str2) {
        if (editor != null) {
            try {
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    editor.putString(str, str2);
                }
            } catch (Throwable th) {
                C3984gs.m4765a(th, "sp", C4902f.f15209bf);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m4900b(Context context, String str, String str2, String str3) {
        if (context == null) {
            return null;
        }
        try {
            return context.getSharedPreferences(str, 0).getString(str2, str3);
        } catch (Throwable th) {
            C3987gv.m4789b(th, "csp", "gsv");
            return str3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4892a(SharedPreferences.Editor editor, String str) {
        if (editor != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                editor.remove(str);
            } catch (Throwable th) {
                C3984gs.m4765a(th, "sp", "rk");
            }
        }
    }
}
