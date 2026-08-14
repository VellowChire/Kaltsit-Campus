package com.amap.api.col.p0933l;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Looper;
import android.text.TextUtils;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: renamed from: com.amap.api.col.3l.gt */
/* JADX INFO: compiled from: Log.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3985gt {

    /* JADX INFO: renamed from: a */
    public static final String f7098a = "/a/";

    /* JADX INFO: renamed from: b */
    public static final String f7099b = "b";

    /* JADX INFO: renamed from: c */
    public static final String f7100c = "c";

    /* JADX INFO: renamed from: d */
    public static final String f7101d = "d";

    /* JADX INFO: renamed from: h */
    public static final String f7102h = "e";

    /* JADX INFO: renamed from: i */
    public static final String f7103i = "f";

    /* JADX INFO: renamed from: j */
    public static final String f7104j = "j";

    /* JADX INFO: renamed from: k */
    public static final String f7105k = "k";

    /* JADX INFO: renamed from: l */
    public static long f7106l;

    /* JADX INFO: renamed from: m */
    public static Vector<C3956fr> f7107m = new Vector<>();

    /* JADX INFO: renamed from: a */
    public static String m4770a(Context context, String str) {
        return context.getSharedPreferences("AMSKLG_CFG", 0).getString(str, "");
    }

    @TargetApi(9)
    /* JADX INFO: renamed from: a */
    public static void m4773a(Context context, String str, String str2) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("AMSKLG_CFG", 0).edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: b */
    public static void m4776b(Context context, String str) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("AMSKLG_CFG", 0).edit();
        editorEdit.remove(str);
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: c */
    public static String m4778c(Context context, String str) {
        return context.getFilesDir().getAbsolutePath() + f7098a + str;
    }

    /* JADX INFO: renamed from: a */
    public static void m4772a(final Context context) {
        try {
            if (System.currentTimeMillis() - f7106l < 60000) {
                return;
            }
            f7106l = System.currentTimeMillis();
            C4047ja.m5149a().m5156a(new AbstractRunnableC4048jb() { // from class: com.amap.api.col.3l.gt.1
                @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
                public final void runTask() {
                    try {
                        C3988gw.m4806b(context);
                        C3988gw.m4808d(context);
                        C3988gw.m4807c(context);
                        C4029ij.m5091a(context);
                        C4027ih.m5083a(context);
                    } catch (RejectedExecutionException unused) {
                    } catch (Throwable th) {
                        C3987gv.m4789b(th, "Lg", "proL");
                    }
                }
            });
        } catch (Throwable th) {
            C3987gv.m4789b(th, "Lg", "proL");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4774a(C3956fr c3956fr) {
        try {
            synchronized (Looper.getMainLooper()) {
                try {
                    if (c3956fr == null) {
                        return;
                    }
                    if (f7107m.contains(c3956fr)) {
                        return;
                    }
                    f7107m.add(c3956fr);
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static List<C3956fr> m4771a() {
        Vector<C3956fr> vector;
        try {
            synchronized (Looper.getMainLooper()) {
                vector = f7107m;
            }
            return vector;
        } catch (Throwable th) {
            th.printStackTrace();
            return f7107m;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4775a(String[] strArr, String str) {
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
                    if (m4777b(strArr, str3.trim())) {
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
    public static boolean m4777b(String[] strArr, String str) {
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
