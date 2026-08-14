package com.amap.api.col.p0933l;

/* JADX INFO: renamed from: com.amap.api.col.3l.jq */
/* JADX INFO: compiled from: TCell.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4063jq extends C4101la {
    /* JADX INFO: renamed from: a */
    public static int m5219a(C4099kz c4099kz, int i, byte b, int i2, int i3) {
        c4099kz.m5454b(4);
        m5225c(c4099kz, i3);
        m5224b(c4099kz, i2);
        m5222a(c4099kz, i);
        m5221a(c4099kz, b);
        return m5218a(c4099kz);
    }

    /* JADX INFO: renamed from: a */
    private static void m5222a(C4099kz c4099kz, int i) {
        c4099kz.m5455b(0, i);
    }

    /* JADX INFO: renamed from: a */
    public static void m5221a(C4099kz c4099kz, byte b) {
        c4099kz.m5444a(1, b);
    }

    /* JADX INFO: renamed from: b */
    private static void m5224b(C4099kz c4099kz, int i) {
        c4099kz.m5455b(2, i);
    }

    /* JADX INFO: renamed from: a */
    public static int m5220a(C4099kz c4099kz, int[] iArr) {
        c4099kz.m5446a(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            c4099kz.m5443a(iArr[length]);
        }
        return c4099kz.m5440a();
    }

    /* JADX INFO: renamed from: c */
    private static void m5225c(C4099kz c4099kz, int i) {
        c4099kz.m5455b(3, i);
    }

    /* JADX INFO: renamed from: b */
    public static int m5223b(C4099kz c4099kz, int[] iArr) {
        c4099kz.m5446a(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            c4099kz.m5443a(iArr[length]);
        }
        return c4099kz.m5440a();
    }

    /* JADX INFO: renamed from: a */
    private static int m5218a(C4099kz c4099kz) {
        return c4099kz.m5452b();
    }
}
