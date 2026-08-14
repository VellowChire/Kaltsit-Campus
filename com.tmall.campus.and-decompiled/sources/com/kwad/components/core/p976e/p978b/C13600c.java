package com.kwad.components.core.p976e.p978b;

import com.kwad.sdk.core.p1100a.C14537c;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.kwad.components.core.e.b.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13600c {

    /* JADX INFO: renamed from: Qu */
    private final int[] f58637Qu;

    private C13600c(int[] iArr) {
        this.f58637Qu = iArr;
    }

    /* JADX INFO: renamed from: a */
    public static C13600c m63129a(int[] iArr) {
        return new C13600c(iArr);
    }

    /* JADX INFO: renamed from: a */
    private static long m63128a(long j, int[] iArr) {
        int i = 0;
        while (i < 8) {
            j = m63127a(i, iArr, j);
            i++;
        }
        while (i < 16) {
            j = m63130b(i, iArr, j);
            i++;
        }
        while (i < 24) {
            j = m63127a(i, iArr, j);
            i++;
        }
        while (i < 32) {
            j = m63130b(i, iArr, j);
            i++;
        }
        return j;
    }

    /* JADX INFO: renamed from: b */
    private static long m63131b(long j, int[] iArr) {
        int i = 31;
        while (i > 23) {
            j = m63133d(i, iArr, j);
            i--;
        }
        while (i > 15) {
            j = m63132c(i, iArr, j);
            i--;
        }
        while (i > 7) {
            j = m63133d(i, iArr, j);
            i--;
        }
        while (i >= 0) {
            j = m63132c(i, iArr, j);
            i--;
        }
        return j;
    }

    /* JADX INFO: renamed from: a */
    private static long m63127a(int i, int[] iArr, long j) {
        long j2 = j >>> 48;
        long j3 = (j >> 32) & 65535;
        long j4 = (j >> 16) & 65535;
        long jM63134e = ((j & 65535) ^ m63134e(i, iArr, j2)) ^ ((long) (i + 1));
        return (m63134e(i, iArr, j2) << 32) | (jM63134e << 48) | (j3 << 16) | j4;
    }

    /* JADX INFO: renamed from: b */
    private static long m63130b(int i, int[] iArr, long j) {
        long j2 = j >>> 48;
        long j3 = (j >> 16) & 65535;
        long jM63134e = m63134e(i, iArr, j2);
        return (((i + 1) ^ (j2 ^ ((j >> 32) & 65535))) << 16) | ((j & 65535) << 48) | (jM63134e << 32) | j3;
    }

    /* JADX INFO: renamed from: c */
    private static long m63132c(int i, int[] iArr, long j) {
        long j2 = j >>> 48;
        long j3 = (j >> 32) & 65535;
        long j4 = (j >> 16) & 65535;
        long jM63135f = m63135f(i, iArr, j3);
        return (((long) (i + 1)) ^ (j2 ^ j3)) | ((j & 65535) << 16) | (jM63135f << 48) | (j4 << 32);
    }

    /* JADX INFO: renamed from: d */
    private static long m63133d(int i, int[] iArr, long j) {
        long j2 = j >>> 48;
        long j3 = (j >> 32) & 65535;
        long jM63135f = m63135f(i, iArr, j3);
        return ((((long) (i + 1)) ^ (m63135f(i, iArr, j3) ^ ((j >> 16) & 65535))) << 32) | (jM63135f << 48) | ((j & 65535) << 16) | j2;
    }

    /* JADX INFO: renamed from: e */
    private static long m63134e(int i, int[] iArr, long j) {
        int i2 = (int) (j >>> 8);
        int i3 = (int) (j & 255);
        int i4 = i * 4;
        int i5 = iArr[i4 % 10];
        int i6 = iArr[(i4 + 1) % 10];
        int i7 = iArr[(i4 + 2) % 10];
        int i8 = iArr[(i4 + 3) % 10];
        int[] iArr2 = C13599b.f58636Qt;
        int i9 = iArr2[i5 ^ i3] ^ i2;
        int i10 = i3 ^ iArr2[i9 ^ i6];
        int i11 = i9 ^ iArr2[i10 ^ i7];
        return (((long) i11) << 8) | ((long) (iArr2[i8 ^ i11] ^ i10));
    }

    /* JADX INFO: renamed from: f */
    private static long m63135f(int i, int[] iArr, long j) {
        int i2 = (int) (255 & j);
        int i3 = (int) (j >>> 8);
        int i4 = i * 4;
        int i5 = iArr[(i4 + 3) % 10];
        int i6 = iArr[(i4 + 2) % 10];
        int i7 = iArr[(i4 + 1) % 10];
        int i8 = iArr[i4 % 10];
        int[] iArr2 = C13599b.f58636Qt;
        int i9 = iArr2[i5 ^ i3] ^ i2;
        int i10 = i3 ^ iArr2[i9 ^ i6];
        int i11 = i9 ^ iArr2[i10 ^ i7];
        return (((long) (iArr2[i8 ^ i11] ^ i10)) << 8) | ((long) i11);
    }

    /* JADX INFO: renamed from: C */
    public final String m63136C(long j) {
        return C14537c.m67039LO().encodeToString(ByteBuffer.allocate(8).putLong(m63128a(j, this.f58637Qu)).array());
    }

    /* JADX INFO: renamed from: an */
    public final long m63137an(String str) {
        byte[] bArrDecode = C14537c.m67042LR().decode(str);
        if (bArrDecode == null || bArrDecode.length != 8) {
            throw new RuntimeException("fail to decode: " + str);
        }
        return m63131b(ByteBuffer.wrap(bArrDecode).getLong(), this.f58637Qu);
    }
}
