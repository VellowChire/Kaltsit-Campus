package p007cj.mobile.p013jt.common.log;

import android.util.Log;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.p013jt.core.AdSettings;

/* JADX INFO: renamed from: cj.mobile.jt.common.log.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2168a {
    /* JADX INFO: renamed from: a */
    public static void m1336a(String str, String str2) {
        if (AdSettings.isDebug()) {
            Log.i(str, m1340c(str2));
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m1339b(String str, String str2) {
        if (AdSettings.isDebug()) {
            Log.e(str, m1340c(str2));
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m1341c(String str, String str2) {
        if (AdSettings.isDebug()) {
            Log.w(str, m1340c(str2));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m1342d(String str) {
        if (AdSettings.isDebug()) {
            Log.i("DownloadWorker", m1340c(str));
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m1343e(String str) {
        if (AdSettings.isDebug()) {
            Log.i(m1334a(), m1340c(str));
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m1344f(String str) {
        if (AdSettings.isDebug()) {
            Log.w(m1334a(), m1340c(str));
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m1335a(String str) {
        if (AdSettings.isDebug()) {
            Log.d(m1334a(), m1340c(str));
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m1338b(String str) {
        if (AdSettings.isDebug()) {
            Log.e(m1334a(), m1340c(str));
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m1337a(String str, String str2, Exception exc) {
        if (AdSettings.isDebug()) {
            Log.e(str, m1340c(str2), exc);
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m1334a() {
        if (AdSettings.isDebug()) {
            return "JuTuiAdSdk";
        }
        String className = new Throwable().fillInStackTrace().getStackTrace()[2].getClassName();
        if (className.contains("$")) {
            return className.split("\\$")[1];
        }
        return className.contains(".") ? className.split("\\.")[className.split("\\.").length - 1] : className;
    }

    /* JADX INFO: renamed from: c */
    public static String m1340c(String str) {
        if (str == null) {
            str = "";
        }
        try {
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            if (stackTrace == null) {
                return "";
            }
            int i = 0;
            while (true) {
                if (i >= stackTrace.length) {
                    i = -1;
                    break;
                }
                boolean zEquals = stackTrace[i].getClassName().equals(C2168a.class.getName());
                i++;
                if (zEquals) {
                    break;
                }
            }
            if (i > 0 && i < stackTrace.length) {
                StackTraceElement stackTraceElement = stackTrace[i];
                StringBuilder sb = new StringBuilder();
                sb.append("{");
                sb.append("Thread:" + Thread.currentThread().getName() + SymbolExpUtil.SYMBOL_COMMA);
                sb.append(stackTraceElement.getClassName() + SymbolExpUtil.SYMBOL_COLON + stackTraceElement.getMethodName() + SymbolExpUtil.SYMBOL_COLON + stackTraceElement.getLineNumber());
                sb.append("} - ");
                sb.append(str);
                return sb.toString();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "";
    }
}
