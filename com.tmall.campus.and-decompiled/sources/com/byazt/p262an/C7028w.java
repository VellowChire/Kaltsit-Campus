package com.byazt.p262an;

import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.an.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1710, 80})
public final class C7028w {
    /* JADX INFO: renamed from: vf */
    public static boolean m27027vf(String str) {
        return "POST".equals(str) || "PATCH".equals(str) || "PUT".equals(str) || "DELETE".equals(str) || "MOVE".equals(str);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m27023a(String str) {
        return "POST".equals(str) || "PUT".equals(str) || "PATCH".equals(str) || "PROPPATCH".equals(str) || "REPORT".equals(str);
    }

    /* JADX INFO: renamed from: t */
    public static boolean m27026t(String str) {
        return m27023a(str) || "OPTIONS".equals(str) || "DELETE".equals(str) || "PROPFIND".equals(str) || "MKCOL".equals(str) || "LOCK".equals(str);
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m27024dt(String str) {
        return "PROPFIND".equals(str);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m27025i(String str) {
        return !"PROPFIND".equals(str);
    }
}
