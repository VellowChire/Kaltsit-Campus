package com.kwad.framework.filedownloader.p1068f;

import android.util.Log;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.f.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C14292d {
    public static boolean aDr = false;

    /* JADX INFO: renamed from: a */
    public static void m65878a(Object obj, Throwable th, String str, Object... objArr) {
        m65876a(6, obj, th, str, objArr);
    }

    /* JADX INFO: renamed from: a */
    public static void m65877a(Object obj, String str, Object... objArr) {
        m65875a(6, obj, str, objArr);
    }

    /* JADX INFO: renamed from: b */
    public static void m65879b(Object obj, String str, Object... objArr) {
        m65875a(4, obj, str, objArr);
    }

    /* JADX INFO: renamed from: c */
    public static void m65880c(Object obj, String str, Object... objArr) {
        m65875a(3, obj, str, objArr);
    }

    /* JADX INFO: renamed from: d */
    public static void m65881d(Object obj, String str, Object... objArr) {
        m65875a(5, obj, str, objArr);
    }

    /* JADX INFO: renamed from: e */
    public static void m65882e(Object obj, String str, Object... objArr) {
        m65875a(2, obj, str, objArr);
    }

    /* JADX INFO: renamed from: a */
    private static void m65875a(int i, Object obj, String str, Object... objArr) {
        m65876a(i, obj, null, str, objArr);
    }

    /* JADX INFO: renamed from: a */
    private static void m65876a(int i, Object obj, Throwable th, String str, Object... objArr) {
        if (i < 5 && !aDr) {
            return;
        }
        Log.println(i, m65883j(obj), C14294f.m65906c(str, objArr));
        if (th != null) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: j */
    private static String m65883j(Object obj) {
        StringBuilder sb = new StringBuilder("FileDownloader.");
        sb.append((obj instanceof Class ? (Class) obj : obj.getClass()).getSimpleName());
        return sb.toString();
    }
}
