package com.p1574uc.webview.internal.setup.component;

import android.util.Log;
import com.p1574uc.webview.internal.C23765d;
import java.lang.reflect.Method;
import java.util.Locale;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.component.h */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23778h {

    /* JADX INFO: renamed from: a */
    static final boolean f74446a;

    static {
        f74446a = C23765d.m81793a("debug.uc.patch.log", 0) > 0;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m81925a(int i) {
        return !f74446a && i <= 3;
    }

    /* JADX INFO: renamed from: a */
    public static void m81922a(String str, String str2) {
        m81920a(2, str, str2, (Throwable) null);
    }

    /* JADX INFO: renamed from: b */
    public static void m81926b(String str, String str2) {
        m81920a(3, str, str2, (Throwable) null);
    }

    /* JADX INFO: renamed from: c */
    public static void m81928c(String str, String str2) {
        m81920a(4, str, str2, (Throwable) null);
    }

    /* JADX INFO: renamed from: a */
    public static void m81923a(String str, String str2, Throwable th) {
        m81920a(5, str, str2, th);
    }

    /* JADX INFO: renamed from: a */
    public static void m81924a(String str, String str2, Object... objArr) {
        if (m81925a(2)) {
            return;
        }
        String strM81918a = m81918a(str2, objArr);
        Throwable thM81919a = m81919a(objArr);
        if (thM81919a != null) {
            m81920a(2, str, strM81918a, thM81919a);
        } else {
            m81920a(2, str, strM81918a, (Throwable) null);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m81927b(String str, String str2, Object... objArr) {
        if (m81925a(4)) {
            return;
        }
        String strM81918a = m81918a(str2, objArr);
        Throwable thM81919a = m81919a(objArr);
        if (thM81919a != null) {
            m81920a(4, str, strM81918a, thM81919a);
        } else {
            m81920a(4, str, strM81918a, (Throwable) null);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m81929c(String str, String str2, Object... objArr) {
        if (m81925a(5)) {
            return;
        }
        String strM81918a = m81918a(str2, objArr);
        Throwable thM81919a = m81919a(objArr);
        if (thM81919a != null) {
            m81920a(5, str, strM81918a, thM81919a);
        } else {
            m81920a(5, str, strM81918a, (Throwable) null);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m81921a(int i, String str, String str2, Object... objArr) {
        if (m81925a(i)) {
            return;
        }
        m81920a(i, str, m81918a(str2, objArr), m81919a(objArr));
    }

    /* JADX INFO: renamed from: a */
    private static void m81920a(int i, String str, String str2, Throwable th) {
        if (m81925a(i)) {
            return;
        }
        if (i == 99) {
            i = 2;
        }
        a.m81930a(i, str, str2);
        if (th != null) {
            a.m81930a(i, str, Log.getStackTraceString(th));
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.setup.component.h$a */
    /* JADX INFO: compiled from: U4Source */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static Method f74447a;

        static {
            try {
                f74447a = Class.forName("android.util.Log").getDeclaredMethod("println", Integer.TYPE, String.class, String.class);
            } catch (Throwable unused) {
            }
        }

        /* JADX INFO: renamed from: a */
        public static void m81930a(int i, String str, String str2) {
            StringBuilder sb = new StringBuilder();
            sb.append(i == 4 ? "I " : i == 5 ? "W " : "  ");
            sb.append(str);
            String string = sb.toString();
            int i2 = (i == 4 || i == 5) ? 6 : i;
            Method method = f74447a;
            if (method != null) {
                try {
                    method.invoke(null, Integer.valueOf(i2), string, str2);
                    return;
                } catch (Throwable unused) {
                    f74447a = null;
                }
            }
            Log.println(i, string, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m81918a(String str, Object... objArr) {
        return (objArr == null || objArr.length == 0) ? str : String.format(Locale.getDefault(), str, objArr);
    }

    /* JADX INFO: renamed from: a */
    private static Throwable m81919a(Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            return null;
        }
        Object obj = objArr[objArr.length - 1];
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        return null;
    }
}
