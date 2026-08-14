package com.ubix.ssp.p1504ad.p1509e.p1531v.p1552y;

import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.y.b */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC23343b {
    /* JADX INFO: renamed from: a */
    public static String m80309a(String str, String str2) {
        String str3;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str3 = (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e) {
            C23329t.m80218c("System property invoke error: " + e);
            str3 = null;
        }
        return str3 == null ? "" : str3;
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo80310a();

    /* JADX INFO: renamed from: b */
    public abstract String mo80311b();
}
