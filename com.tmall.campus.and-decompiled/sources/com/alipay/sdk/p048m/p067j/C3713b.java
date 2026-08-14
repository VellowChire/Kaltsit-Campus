package com.alipay.sdk.p048m.p067j;

import com.alipay.sdk.p048m.p087u.C3781i;

/* JADX INFO: renamed from: com.alipay.sdk.m.j.b */
/* JADX INFO: loaded from: classes2.dex */
public class C3713b {

    /* JADX INFO: renamed from: a */
    public static boolean f5054a = false;

    /* JADX INFO: renamed from: b */
    public static String f5055b;

    /* JADX INFO: renamed from: a */
    public static void m2577a(String str) {
        f5055b = str;
    }

    /* JADX INFO: renamed from: b */
    public static String m2579b() {
        EnumC3714c enumC3714cM2583b = EnumC3714c.m2583b(EnumC3714c.DOUBLE_REQUEST.m2587b());
        return m2576a(enumC3714cM2583b.m2587b(), enumC3714cM2583b.m2584a(), "");
    }

    /* JADX INFO: renamed from: c */
    public static boolean m2580c() {
        return f5054a;
    }

    /* JADX INFO: renamed from: d */
    public static String m2581d() {
        return f5055b;
    }

    /* JADX INFO: renamed from: e */
    public static String m2582e() {
        EnumC3714c enumC3714cM2583b = EnumC3714c.m2583b(EnumC3714c.PARAMS_ERROR.m2587b());
        return m2576a(enumC3714cM2583b.m2587b(), enumC3714cM2583b.m2584a(), "");
    }

    /* JADX INFO: renamed from: a */
    public static void m2578a(boolean z) {
        f5054a = z;
    }

    /* JADX INFO: renamed from: a */
    public static String m2575a() {
        EnumC3714c enumC3714cM2583b = EnumC3714c.m2583b(EnumC3714c.CANCELED.m2587b());
        return m2576a(enumC3714cM2583b.m2587b(), enumC3714cM2583b.m2584a(), "");
    }

    /* JADX INFO: renamed from: a */
    public static String m2576a(int i, String str, String str2) {
        return "resultStatus={" + i + "};memo={" + str + "};result={" + str2 + C3781i.f5608d;
    }
}
