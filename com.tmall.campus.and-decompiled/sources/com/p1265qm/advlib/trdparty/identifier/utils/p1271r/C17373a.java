package com.p1265qm.advlib.trdparty.identifier.utils.p1271r;

import android.text.TextUtils;
import android.util.Log;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.r.a */
/* JADX INFO: loaded from: classes6.dex */
public class C17373a {

    /* JADX INFO: renamed from: a */
    public static boolean f64574a = false;

    /* JADX INFO: renamed from: b */
    private static boolean f64575b = false;

    /* JADX INFO: renamed from: c */
    private static String f64576c = "HH";

    /* JADX INFO: renamed from: a */
    public static void m76066a(Object obj) {
        m76067a(f64576c, obj);
    }

    /* JADX INFO: renamed from: b */
    public static void m76070b(Object obj) {
        if (f64575b && f64574a) {
            m76071b(f64576c, obj);
        }
    }

    /* JADX INFO: renamed from: c */
    private static String m76072c(Object obj) {
        return String.valueOf(obj == null ? "[null]" : obj.toString().trim().length() == 0 ? "[\"\"]" : obj.toString().trim());
    }

    /* JADX INFO: renamed from: a */
    public static void m76067a(Object obj, Object obj2) {
        if (f64575b && f64574a) {
            Log.d(m76072c(obj), m76072c(obj2));
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m76071b(Object obj, Object obj2) {
        if (f64575b && f64574a) {
            Log.e(m76072c(obj), m76072c(obj2));
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m76069a(Throwable th) {
        if (f64575b && f64574a) {
            StringBuilder sb = new StringBuilder();
            Exception exc = (Exception) th;
            sb.append("Exception:");
            sb.append(exc.getClass());
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
            sb.append("Message:");
            sb.append(exc.getMessage());
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
            sb.append("Trace:");
            for (StackTraceElement stackTraceElement : exc.getStackTrace()) {
                sb.append(stackTraceElement.toString());
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
            m76070b(sb.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m76068a(String str) {
        if (f64575b && f64574a && !TextUtils.isEmpty(str)) {
            if (str.length() <= 3072) {
                Log.d(f64576c, str);
                return;
            }
            while (str.length() > 3072) {
                String strSubstring = str.substring(0, 3072);
                str = str.replace(strSubstring, "");
                Log.d(f64576c, ">> " + strSubstring);
            }
            Log.d(f64576c, ">> " + str);
        }
    }
}
