package com.meishu.sdk.core.oaid;

import android.os.Build;

/* JADX INFO: renamed from: com.meishu.sdk.core.oaid.c */
/* JADX INFO: compiled from: OAIDRom.java */
/* JADX INFO: loaded from: classes5.dex */
public final class C15997c {
    /* JADX INFO: renamed from: a */
    public static String m71760a(String str, String str2) {
        String str3;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str3 = (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception e) {
            e.toString();
            str3 = null;
        }
        return str3 == null ? "" : str3;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m71761a() {
        return Build.MANUFACTURER.equalsIgnoreCase("HUAWEI") || Build.BRAND.equalsIgnoreCase("HUAWEI");
    }
}
