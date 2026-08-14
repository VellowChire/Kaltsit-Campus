package com.anythink.core.common.p164n.p166b.p167a.p170c;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.c.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C4961f {
    /* JADX INFO: renamed from: a */
    public static boolean m12140a(String str) {
        return str.equals("POST") || str.equals("PATCH") || str.equals("PUT") || str.equals("DELETE") || str.equals("MOVE");
    }

    /* JADX INFO: renamed from: b */
    public static boolean m12141b(String str) {
        return str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT");
    }

    /* JADX INFO: renamed from: c */
    public static boolean m12142c(String str) {
        return (str.equals("GET") || str.equals("HEAD")) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    private static boolean m12143d(String str) {
        return str.equals("PROPFIND");
    }

    /* JADX INFO: renamed from: e */
    private static boolean m12144e(String str) {
        return !str.equals("PROPFIND");
    }

    private C4961f() {
    }
}
