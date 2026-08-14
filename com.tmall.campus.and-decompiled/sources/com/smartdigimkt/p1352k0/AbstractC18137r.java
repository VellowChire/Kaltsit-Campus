package com.smartdigimkt.p1352k0;

import com.smartdigimkt.p1346j0.C18091b;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import com.smartdigimkt.p1420v0.C19092l;
import java.io.EOFException;

/* JADX INFO: renamed from: com.smartdigimkt.k0.r */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18137r {

    /* JADX INFO: renamed from: a */
    public static final int[] f67381a = {AbstractC19100t.m78036a("isom"), AbstractC19100t.m78036a("iso2"), AbstractC19100t.m78036a("iso3"), AbstractC19100t.m78036a("iso4"), AbstractC19100t.m78036a("iso5"), AbstractC19100t.m78036a("iso6"), AbstractC19100t.m78036a("avc1"), AbstractC19100t.m78036a("hvc1"), AbstractC19100t.m78036a("hev1"), AbstractC19100t.m78036a("mp41"), AbstractC19100t.m78036a("mp42"), AbstractC19100t.m78036a("3g2a"), AbstractC19100t.m78036a("3g2b"), AbstractC19100t.m78036a("3gr6"), AbstractC19100t.m78036a("3gs6"), AbstractC19100t.m78036a("3ge6"), AbstractC19100t.m78036a("3gg6"), AbstractC19100t.m78036a("M4V "), AbstractC19100t.m78036a("M4A "), AbstractC19100t.m78036a("f4v "), AbstractC19100t.m78036a("kddi"), AbstractC19100t.m78036a("M4VP"), AbstractC19100t.m78036a("qt  "), AbstractC19100t.m78036a("MSNV")};

    /* JADX INFO: renamed from: a */
    public static boolean m77233a(C18091b c18091b, boolean z) throws InterruptedException, EOFException {
        boolean z2;
        boolean z3;
        int i;
        long j = c18091b.f67114c;
        long j2 = -1;
        if (j == -1 || j > 4096) {
            j = 4096;
        }
        int i2 = (int) j;
        C19092l c19092l = new C19092l(64);
        int i3 = 0;
        boolean z4 = false;
        while (i3 < i2) {
            c19092l.m78012b(8);
            byte[] bArr = c19092l.f70348a;
            if (c18091b.m77184a(8)) {
                System.arraycopy(c18091b.f67116e, c18091b.f67117f - 8, bArr, 0, 8);
            }
            long jM78017f = c19092l.m78017f();
            int iM78008a = c19092l.m78008a();
            if (jM78017f == 1) {
                byte[] bArr2 = c19092l.f70348a;
                if (c18091b.m77184a(8)) {
                    System.arraycopy(c18091b.f67116e, c18091b.f67117f - 8, bArr2, 8, 8);
                }
                if (16 > c19092l.f70348a.length) {
                    throw new IllegalArgumentException();
                }
                c19092l.f70350c = 16;
                i = 16;
                jM78017f = c19092l.m78020i();
            } else {
                if (jM78017f == 0) {
                    long j3 = c18091b.f67114c;
                    if (j3 != j2) {
                        jM78017f = ((long) 8) + (j3 - c18091b.f67115d);
                    }
                }
                i = 8;
            }
            long j4 = i;
            if (jM78017f < j4) {
                return false;
            }
            i3 += i;
            if (iM78008a != AbstractC18122c.f67166C) {
                if (iM78008a == AbstractC18122c.f67184L || iM78008a == AbstractC18122c.f67188N) {
                    z2 = true;
                    z3 = true;
                    break;
                }
                if ((((long) i3) + jM78017f) - j4 >= i2) {
                    break;
                }
                int i4 = (int) (jM78017f - j4);
                i3 += i4;
                if (iM78008a == AbstractC18122c.f67204b) {
                    if (i4 < 8) {
                        return false;
                    }
                    c19092l.m78012b(i4);
                    byte[] bArr3 = c19092l.f70348a;
                    if (c18091b.m77184a(i4)) {
                        System.arraycopy(c18091b.f67116e, c18091b.f67117f - i4, bArr3, 0, i4);
                    }
                    int i5 = i4 / 4;
                    for (int i6 = 0; i6 < i5; i6++) {
                        if (i6 != 1) {
                            int iM78008a2 = c19092l.m78008a();
                            if ((iM78008a2 >>> 8) != AbstractC19100t.m78036a("3gp")) {
                                for (int i7 : f67381a) {
                                    if (i7 != iM78008a2) {
                                    }
                                }
                            }
                            z4 = true;
                            break;
                        }
                        c19092l.m78014c(c19092l.f70349b + 4);
                    }
                    if (!z4) {
                        return false;
                    }
                } else if (i4 != 0) {
                    c18091b.m77184a(i4);
                }
                j2 = -1;
            }
        }
        z2 = true;
        z3 = false;
        if (z4 && z == z3) {
            return z2;
        }
        return false;
    }
}
