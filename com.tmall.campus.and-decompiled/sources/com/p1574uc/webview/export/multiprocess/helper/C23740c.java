package com.p1574uc.webview.export.multiprocess.helper;

import android.util.Log;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import java.lang.reflect.Method;
import java.util.Locale;

/* JADX INFO: renamed from: com.uc.webview.export.multiprocess.helper.c */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23740c {

    /* JADX INFO: renamed from: a */
    public static boolean f74258a = false;

    /* JADX INFO: renamed from: b */
    private static String f74259b = "u4proc";

    /* JADX INFO: renamed from: c */
    private static int f74260c = -1;

    /* JADX INFO: renamed from: a */
    public static void m81747a(String str, int i, int i2) {
        StringBuilder sb = new StringBuilder("[");
        sb.append(str);
        sb.append(str.startsWith(DXMonitorConstant.DX_MONITOR_RENDER) ? Integer.valueOf(i) : "");
        sb.append("]");
        sb.append(f74259b);
        f74259b = sb.toString();
        f74260c = i2;
    }

    /* JADX INFO: renamed from: com.uc.webview.export.multiprocess.helper.c$a */
    /* JADX INFO: compiled from: U4Source */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static Method f74261a;

        static {
            try {
                f74261a = Class.forName("android.util.Log").getDeclaredMethod("println", Integer.TYPE, String.class, String.class);
            } catch (Throwable unused) {
            }
        }

        /* JADX INFO: renamed from: a */
        public static void m81757a(int i, String str, String str2) {
            StringBuilder sb = new StringBuilder();
            sb.append(i == 4 ? "I " : i == 5 ? "W " : "  ");
            sb.append(str);
            String string = sb.toString();
            if (i == 4 || i == 5) {
                i = 6;
            }
            Method method = f74261a;
            if (method != null) {
                try {
                    method.invoke(null, Integer.valueOf(i), string, str2);
                    return;
                } catch (Throwable unused) {
                    f74261a = null;
                }
            }
            Log.println(i, string, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m81744a(String str, Object... objArr) {
        if (objArr == null) {
            return str;
        }
        try {
            return objArr.length != 0 ? String.format(Locale.getDefault(), str, objArr) : str;
        } catch (Throwable unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    private static Throwable m81745a(Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            return null;
        }
        Object obj = objArr[objArr.length - 1];
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m81751a(int i) {
        return !f74258a && i <= 3;
    }

    /* JADX INFO: renamed from: a */
    private static void m81746a(int i, String str, String str2, Throwable th) {
        if (m81751a(i)) {
            return;
        }
        StringBuilder sb = new StringBuilder(str.length() + str2.length() + 16);
        if (f74260c > 0) {
            sb.append('[');
            sb.append(f74260c);
            sb.append("] ");
        }
        sb.append(str);
        sb.append(' ');
        sb.append(str2);
        a.m81757a(i, f74259b, sb.toString());
        if (th != null) {
            a.m81757a(i, f74259b, Log.getStackTraceString(th));
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81748a(String str, String str2) {
        m81746a(4, str, str2, null);
    }

    /* JADX INFO: renamed from: b */
    public static void m81752b(String str, String str2) {
        m81746a(5, str, str2, null);
    }

    /* JADX INFO: renamed from: a */
    public static void m81749a(String str, String str2, Throwable th) {
        m81746a(5, str, str2, th);
    }

    /* JADX INFO: renamed from: c */
    public static void m81755c(String str, String str2) {
        m81746a(6, str, str2, null);
    }

    /* JADX INFO: renamed from: b */
    public static void m81753b(String str, String str2, Throwable th) {
        m81746a(6, str, str2, th);
    }

    /* JADX INFO: renamed from: a */
    public static void m81750a(String str, String str2, Object... objArr) {
        if (m81751a(2)) {
            return;
        }
        String strM81744a = m81744a(str2, objArr);
        Throwable thM81745a = m81745a(objArr);
        if (thM81745a != null) {
            m81746a(2, str, strM81744a, thM81745a);
        } else {
            m81746a(2, str, strM81744a, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m81754b(String str, String str2, Object... objArr) {
        if (m81751a(4)) {
            return;
        }
        String strM81744a = m81744a(str2, objArr);
        Throwable thM81745a = m81745a(objArr);
        if (thM81745a != null) {
            m81746a(4, str, strM81744a, thM81745a);
        } else {
            m81746a(4, str, strM81744a, null);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m81756c(String str, String str2, Object... objArr) {
        if (m81751a(6)) {
            return;
        }
        String strM81744a = m81744a(str2, objArr);
        Throwable thM81745a = m81745a(objArr);
        if (thM81745a != null) {
            m81753b(str, strM81744a, thM81745a);
        } else {
            m81755c(str, strM81744a);
        }
    }
}
