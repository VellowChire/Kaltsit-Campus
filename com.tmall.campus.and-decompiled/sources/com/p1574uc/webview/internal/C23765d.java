package com.p1574uc.webview.internal;

import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.uc.webview.internal.d */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23765d {

    /* JADX INFO: renamed from: a */
    private static Method f74315a;

    /* JADX INFO: renamed from: b */
    private static Method f74316b;

    /* JADX INFO: renamed from: c */
    private static Method f74317c;

    /* JADX INFO: renamed from: d */
    private static Method f74318d;

    /* JADX INFO: renamed from: e */
    private static Method f74319e;

    /* JADX INFO: renamed from: f */
    private static Method f74320f;

    static {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            try {
                f74315a = cls.getMethod("get", String.class);
            } catch (Throwable unused) {
            }
            try {
                f74316b = cls.getMethod("get", String.class, String.class);
            } catch (Throwable unused2) {
            }
            try {
                f74317c = cls.getMethod("getInt", String.class, Integer.TYPE);
            } catch (Throwable unused3) {
            }
            try {
                f74318d = cls.getMethod("getLong", String.class, Long.TYPE);
            } catch (Throwable unused4) {
            }
            try {
                f74319e = cls.getMethod("getBoolean", String.class, Boolean.TYPE);
            } catch (Throwable unused5) {
            }
            f74320f = cls.getMethod("set", String.class, String.class);
        } catch (Throwable unused6) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m81794a(String str, String str2) {
        Method method = f74316b;
        if (method != null) {
            return (String) method.invoke(null, str, str2);
        }
        Method method2 = f74315a;
        if (method2 != null) {
            return (String) method2.invoke(null, str);
        }
        return str2;
    }

    /* JADX INFO: renamed from: a */
    public static int m81793a(String str, int i) {
        Method method = f74317c;
        try {
            return method != null ? ((Integer) method.invoke(null, str, Integer.valueOf(i))).intValue() : Integer.valueOf(m81794a(str, Integer.toString(i))).intValue();
        } catch (Throwable unused) {
            return i;
        }
    }
}
