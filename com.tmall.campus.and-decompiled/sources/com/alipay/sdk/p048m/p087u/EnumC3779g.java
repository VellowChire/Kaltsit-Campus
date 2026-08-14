package com.alipay.sdk.p048m.p087u;

/* JADX INFO: renamed from: com.alipay.sdk.m.u.g */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC3779g {
    WIFI(0, "WIFI"),
    NETWORK_TYPE_1(1, "unicom2G"),
    NETWORK_TYPE_2(2, "mobile2G"),
    NETWORK_TYPE_4(4, "telecom2G"),
    NETWORK_TYPE_5(5, "telecom3G"),
    NETWORK_TYPE_6(6, "telecom3G"),
    NETWORK_TYPE_12(12, "telecom3G"),
    NETWORK_TYPE_8(8, "unicom3G"),
    NETWORK_TYPE_3(3, "unicom3G"),
    NETWORK_TYPE_13(13, "LTE"),
    NETWORK_TYPE_11(11, "IDEN"),
    NETWORK_TYPE_9(9, "HSUPA"),
    NETWORK_TYPE_10(10, "HSPA"),
    NETWORK_TYPE_15(15, "HSPAP"),
    NETWORK_TYPE_20(20, "5G"),
    NONE(-1, "none");


    /* JADX INFO: renamed from: a */
    public int f5584a;

    /* JADX INFO: renamed from: b */
    public String f5585b;

    EnumC3779g(int i, String str) {
        this.f5584a = i;
        this.f5585b = str;
    }

    /* JADX INFO: renamed from: a */
    public final int m2962a() {
        return this.f5584a;
    }

    /* JADX INFO: renamed from: b */
    public final String m2963b() {
        return this.f5585b;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC3779g m2961a(int i) {
        for (EnumC3779g enumC3779g : values()) {
            if (enumC3779g.m2962a() == i) {
                return enumC3779g;
            }
        }
        return NONE;
    }
}
