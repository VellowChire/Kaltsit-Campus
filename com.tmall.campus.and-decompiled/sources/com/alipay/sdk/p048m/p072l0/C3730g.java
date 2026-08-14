package com.alipay.sdk.p048m.p072l0;

/* JADX INFO: renamed from: com.alipay.sdk.m.l0.g */
/* JADX INFO: loaded from: classes2.dex */
public class C3730g {
    /* JADX INFO: renamed from: a */
    public static String m2674a(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }
}
