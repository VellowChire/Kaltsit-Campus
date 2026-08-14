package com.amap.api.col.p094s;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.text.TextUtils;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: renamed from: com.amap.api.col.s.cy */
/* JADX INFO: compiled from: Log.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4195cy {

    /* JADX INFO: renamed from: a */
    public static final String f8671a = "/a/";

    /* JADX INFO: renamed from: b */
    public static final String f8672b = "b";

    /* JADX INFO: renamed from: c */
    public static final String f8673c = "c";

    /* JADX INFO: renamed from: d */
    public static final String f8674d = "d";

    /* JADX INFO: renamed from: h */
    public static final String f8675h = "e";

    /* JADX INFO: renamed from: i */
    public static final String f8676i = "f";

    /* JADX INFO: renamed from: l */
    public static long f8677l;

    /* JADX INFO: renamed from: m */
    public static Vector<C4173cc> f8678m = new Vector<>();

    /* JADX INFO: renamed from: a */
    public static String m6302a(Context context, String str) {
        return context.getSharedPreferences("AMSKLG_CFG", 0).getString(str, "");
    }

    @TargetApi(9)
    /* JADX INFO: renamed from: a */
    public static void m6305a(Context context, String str, String str2) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("AMSKLG_CFG", 0).edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: b */
    public static void m6308b(Context context, String str) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("AMSKLG_CFG", 0).edit();
        editorEdit.remove(str);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: c */
    public static String m6310c(Context context, String str) {
        return context.getFilesDir().getAbsolutePath() + f8671a + str;
    }

    /* JADX INFO: renamed from: a */
    public static void m6304a(final Context context) {
        try {
            if (System.currentTimeMillis() - f8677l < 60000) {
                return;
            }
            f8677l = System.currentTimeMillis();
            C4242es.m6581a().m6585b(new AbstractRunnableC4243et() { // from class: com.amap.api.col.s.cy.1
                @Override // com.amap.api.col.p094s.AbstractRunnableC4243et
                /* JADX INFO: renamed from: a */
                public final void mo5975a() {
                    try {
                        C4199db.m6333b(context);
                        C4199db.m6335d(context);
                        C4199db.m6334c(context);
                        C4225eb.m6535a(context);
                        C4222dz.m6528a(context);
                    } catch (RejectedExecutionException unused) {
                    } catch (Throwable th) {
                        C4198da.m6321c(th, "Lg", "proL");
                    }
                }
            });
        } catch (Throwable th) {
            C4198da.m6321c(th, "Lg", "proL");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6306a(C4173cc c4173cc) {
        try {
            synchronized (Looper.getMainLooper()) {
                try {
                    if (c4173cc == null) {
                        return;
                    }
                    if (f8678m.contains(c4173cc)) {
                        return;
                    }
                    f8678m.add(c4173cc);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static List<C4173cc> m6303a() {
        Vector<C4173cc> vector;
        try {
            synchronized (Looper.getMainLooper()) {
                vector = f8678m;
            }
            return vector;
        } catch (Throwable th) {
            th.printStackTrace();
            return f8678m;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m6307a(String[] strArr, String str) {
        if (strArr != null && str != null) {
            try {
                String[] strArrSplit = str.split("\n");
                for (String str2 : strArrSplit) {
                    String strTrim = str2.trim();
                    if (!TextUtils.isEmpty(strTrim) && strTrim.startsWith("at ") && strTrim.contains("uncaughtException")) {
                        return false;
                    }
                }
                for (String str3 : strArrSplit) {
                    if (m6309b(strArr, str3.trim())) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m6309b(String[] strArr, String str) {
        if (strArr != null && str != null) {
            try {
                for (String str2 : strArr) {
                    str = str.trim();
                    if (str.startsWith("at ")) {
                        if (str.contains(str2 + ".") && str.endsWith(")") && !str.contains("uncaughtException")) {
                            return true;
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }
}
