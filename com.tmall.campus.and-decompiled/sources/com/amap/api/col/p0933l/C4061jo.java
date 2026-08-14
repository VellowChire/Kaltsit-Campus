package com.amap.api.col.p0933l;

/* JADX INFO: renamed from: com.amap.api.col.3l.jo */
/* JADX INFO: compiled from: RootTUploadData.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4061jo extends C4101la {
    /* JADX INFO: renamed from: a */
    public static int m5201a(C4099kz c4099kz, int i, int i2, int i3) {
        c4099kz.m5454b(3);
        m5207c(c4099kz, i3);
        m5206b(c4099kz, i2);
        m5204a(c4099kz, i);
        return m5200a(c4099kz);
    }

    /* JADX INFO: renamed from: a */
    private static void m5204a(C4099kz c4099kz, int i) {
        c4099kz.m5455b(0, i);
    }

    /* JADX INFO: renamed from: a */
    public static int m5202a(C4099kz c4099kz, byte[] bArr) {
        c4099kz.m5446a(1, bArr.length, 1);
        for (int length = bArr.length - 1; length >= 0; length--) {
            c4099kz.m5442a(bArr[length]);
        }
        return c4099kz.m5440a();
    }

    /* JADX INFO: renamed from: b */
    private static void m5206b(C4099kz c4099kz, int i) {
        c4099kz.m5455b(1, i);
    }

    /* JADX INFO: renamed from: b */
    public static int m5205b(C4099kz c4099kz, byte[] bArr) {
        c4099kz.m5446a(1, bArr.length, 1);
        for (int length = bArr.length - 1; length >= 0; length--) {
            c4099kz.m5442a(bArr[length]);
        }
        return c4099kz.m5440a();
    }

    /* JADX INFO: renamed from: c */
    private static void m5207c(C4099kz c4099kz, int i) {
        c4099kz.m5455b(2, i);
    }

    /* JADX INFO: renamed from: a */
    public static int m5203a(C4099kz c4099kz, int[] iArr) {
        c4099kz.m5446a(4, iArr.length, 4);
        for (int length = iArr.length - 1; length >= 0; length--) {
            c4099kz.m5443a(iArr[length]);
        }
        return c4099kz.m5440a();
    }

    /* JADX INFO: renamed from: a */
    public static int m5200a(C4099kz c4099kz) {
        return c4099kz.m5452b();
    }
}
