package com.huawei.updatesdk.p860a.p861a.p866d.p867h;

/* JADX INFO: renamed from: com.huawei.updatesdk.a.a.d.h.d */
/* JADX INFO: loaded from: classes5.dex */
public class C12807d {

    /* JADX INFO: renamed from: a */
    private static int f53994a = -1;

    /* JADX INFO: renamed from: a */
    public static int m57709a() {
        if (f53994a == -1) {
            f53994a = ("zh".equals(C12806c.m57687a("ro.product.locale.language", "")) && "CN".equals(C12806c.m57687a("ro.product.locale.region", ""))) ? 0 : 1;
        }
        return f53994a;
    }
}
