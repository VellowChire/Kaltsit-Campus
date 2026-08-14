package com.meizu.cloud.pushsdk.p1186c.p1189c;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.c.d */
/* JADX INFO: loaded from: classes5.dex */
public class C16592d {
    /* JADX INFO: renamed from: a */
    public static boolean m72574a(String str) {
        return "POST".equals(str) || "PUT".equals(str) || "PATCH".equals(str) || "PROPPATCH".equals(str) || "REPORT".equals(str);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m72575b(String str) {
        return m72574a(str) || "OPTIONS".equals(str) || "DELETE".equals(str) || "PROPFIND".equals(str) || "MKCOL".equals(str) || "LOCK".equals(str);
    }
}
