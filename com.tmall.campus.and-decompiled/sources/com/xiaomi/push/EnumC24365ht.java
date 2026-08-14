package com.xiaomi.push;

/* JADX INFO: renamed from: com.xiaomi.push.ht */
/* JADX INFO: loaded from: classes8.dex */
public enum EnumC24365ht {
    RegIdExpired(0),
    PackageUnregistered(1),
    Init(2);


    /* JADX INFO: renamed from: a */
    private final int f77274a;

    EnumC24365ht(int i) {
        this.f77274a = i;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC24365ht m85303a(int i) {
        if (i == 0) {
            return RegIdExpired;
        }
        if (i == 1) {
            return PackageUnregistered;
        }
        if (i != 2) {
            return null;
        }
        return Init;
    }

    /* JADX INFO: renamed from: a */
    public int m85304a() {
        return this.f77274a;
    }
}
