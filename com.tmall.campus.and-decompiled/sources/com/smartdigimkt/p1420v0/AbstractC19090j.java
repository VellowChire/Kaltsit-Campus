package com.smartdigimkt.p1420v0;

import android.util.Log;
import java.util.Arrays;

/* JADX INFO: renamed from: com.smartdigimkt.v0.j */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19090j {

    /* JADX INFO: renamed from: a */
    public static final byte[] f70340a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b */
    public static final float[] f70341b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* JADX INFO: renamed from: c */
    public static final Object f70342c = new Object();

    /* JADX INFO: renamed from: d */
    public static int[] f70343d = new int[10];

    /* JADX INFO: renamed from: a */
    public static int m78005a(int i, byte[] bArr) {
        int i2;
        synchronized (f70342c) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                while (true) {
                    if (i3 >= i - 2) {
                        i3 = i;
                        break;
                    }
                    try {
                        if (bArr[i3] == 0 && bArr[i3 + 1] == 0 && bArr[i3 + 2] == 3) {
                            break;
                        }
                        i3++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i3 < i) {
                    int[] iArr = f70343d;
                    if (iArr.length <= i4) {
                        f70343d = Arrays.copyOf(iArr, iArr.length * 2);
                    }
                    f70343d[i4] = i3;
                    i3 += 3;
                    i4++;
                }
            }
            i2 = i - i4;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                int i8 = f70343d[i7] - i6;
                System.arraycopy(bArr, i6, bArr, i5, i8);
                int i9 = i5 + i8;
                int i10 = i9 + 1;
                bArr[i9] = 0;
                i5 = i9 + 2;
                bArr[i10] = 0;
                i6 += i8 + 3;
            }
            System.arraycopy(bArr, i6, bArr, i5, i2 - i5);
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x014b  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C19089i m78006a(byte[] bArr, int i, int i2) {
        int iM78026c;
        float f;
        C19093m c19093m = new C19093m(bArr, i, i2);
        c19093m.m78027c(8);
        int iM78022a = c19093m.m78022a(8);
        c19093m.m78027c(16);
        c19093m.m78026c();
        int i3 = 1;
        if (iM78022a == 100 || iM78022a == 110 || iM78022a == 122 || iM78022a == 244 || iM78022a == 44 || iM78022a == 83 || iM78022a == 86 || iM78022a == 118 || iM78022a == 128 || iM78022a == 138) {
            iM78026c = c19093m.m78026c();
            if (iM78026c == 3) {
                c19093m.m78024b();
            }
            c19093m.m78026c();
            c19093m.m78026c();
            c19093m.m78028d();
            if (c19093m.m78024b()) {
                int i4 = iM78026c != 3 ? 8 : 12;
                int i5 = 0;
                while (i5 < i4) {
                    if (c19093m.m78024b()) {
                        int i6 = i5 < 6 ? 16 : 64;
                        int i7 = 8;
                        int i8 = 8;
                        for (int i9 = 0; i9 < i6; i9++) {
                            if (i7 != 0) {
                                int iM78026c2 = c19093m.m78026c();
                                i7 = (((((iM78026c2 + 1) / 2) * (iM78026c2 % 2 == 0 ? -1 : 1)) + i8) + 256) % 256;
                            }
                            if (i7 != 0) {
                                i8 = i7;
                            }
                        }
                    }
                    i5++;
                }
            }
        } else {
            iM78026c = 1;
        }
        c19093m.m78026c();
        int iM78026c3 = c19093m.m78026c();
        if (iM78026c3 == 0) {
            c19093m.m78026c();
        } else if (iM78026c3 == 1) {
            c19093m.m78024b();
            c19093m.m78026c();
            c19093m.m78026c();
            long jM78026c = c19093m.m78026c();
            for (int i10 = 0; i10 < jM78026c; i10++) {
                c19093m.m78026c();
            }
        }
        c19093m.m78026c();
        c19093m.m78028d();
        int iM78026c4 = c19093m.m78026c() + 1;
        int iM78026c5 = c19093m.m78026c() + 1;
        boolean zM78024b = c19093m.m78024b();
        int i11 = 2 - (zM78024b ? 1 : 0);
        int i12 = iM78026c5 * i11;
        if (!zM78024b) {
            c19093m.m78028d();
        }
        c19093m.m78028d();
        int i13 = iM78026c4 * 16;
        int i14 = i12 * 16;
        if (c19093m.m78024b()) {
            int iM78026c6 = c19093m.m78026c();
            int iM78026c7 = c19093m.m78026c();
            int iM78026c8 = c19093m.m78026c();
            int iM78026c9 = c19093m.m78026c();
            if (iM78026c != 0) {
                int i15 = iM78026c == 3 ? 1 : 2;
                i11 *= iM78026c != 1 ? 1 : 2;
                i3 = i15;
            }
            i13 -= (iM78026c6 + iM78026c7) * i3;
            i14 -= (iM78026c8 + iM78026c9) * i11;
        }
        if (c19093m.m78024b() && c19093m.m78024b()) {
            int iM78022a2 = c19093m.m78022a(8);
            if (iM78022a2 == 255) {
                int iM78022a3 = c19093m.m78022a(16);
                int iM78022a4 = c19093m.m78022a(16);
                if (iM78022a3 != 0 && iM78022a4 != 0) {
                    f = iM78022a3 / iM78022a4;
                }
            } else {
                float[] fArr = f70341b;
                if (iM78022a2 < 17) {
                    f = fArr[iM78022a2];
                } else {
                    Log.w("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iM78022a2);
                    f = 1.0f;
                }
            }
        } else {
            f = 1.0f;
        }
        return new C19089i(i13, i14, f);
    }
}
