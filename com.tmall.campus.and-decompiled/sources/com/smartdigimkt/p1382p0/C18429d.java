package com.smartdigimkt.p1382p0;

import com.smartdigimkt.p1364m0.C18201c;
import com.smartdigimkt.p1364m0.C18204f;
import com.smartdigimkt.p1364m0.InterfaceC18200b;
import com.smartdigimkt.p1364m0.InterfaceC18202d;
import com.smartdigimkt.p1420v0.C19091k;
import com.smartdigimkt.p1420v0.C19092l;
import com.smartdigimkt.p1420v0.C19097q;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: renamed from: com.smartdigimkt.p0.d */
/* JADX INFO: loaded from: classes6.dex */
public final class C18429d implements InterfaceC18202d {

    /* JADX INFO: renamed from: a */
    public final C19092l f68142a = new C19092l();

    /* JADX INFO: renamed from: b */
    public final C19091k f68143b = new C19091k();

    /* JADX INFO: renamed from: c */
    public C19097q f68144c;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0030  */
    @Override // com.smartdigimkt.p1364m0.InterfaceC18202d
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C18201c mo77273a(C18204f c18204f) {
        int i;
        InterfaceC18200b c18434i;
        int i2;
        int i3;
        long j;
        ArrayList arrayList;
        boolean z;
        boolean z2;
        long j2;
        boolean z3;
        long j3;
        int iM78021j;
        int iM78016e;
        int iM78016e2;
        boolean z4;
        long jM78017f;
        List list;
        long j4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        long j5;
        int i4;
        int i5;
        int iM78016e3;
        boolean z9;
        long jM78017f2;
        int i6 = 32;
        boolean z10 = true;
        C19097q c19097q = this.f68144c;
        if (c19097q != null) {
            if (c18204f.f67622f != (c19097q.f70361a == LongCompanionObject.MAX_VALUE ? 0L : c19097q.f70363c == -9223372036854775807L ? -9223372036854775807L : c19097q.f70362b)) {
                C19097q c19097q2 = new C19097q(c18204f.f66570d);
                this.f68144c = c19097q2;
                c19097q2.m78031a(c18204f.f66570d - c18204f.f67622f);
            }
        }
        ByteBuffer byteBuffer = c18204f.f66569c;
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        C19092l c19092l = this.f68142a;
        c19092l.f70348a = bArrArray;
        c19092l.f70350c = iLimit;
        c19092l.f70349b = 0;
        C19091k c19091k = this.f68143b;
        c19091k.f70344a = bArrArray;
        c19091k.f70347d = iLimit;
        c19091k.f70345b = 4;
        c19091k.f70346c = 7;
        if (4 >= iLimit) {
            throw new IllegalStateException();
        }
        long jM78007a = (((long) c19091k.m78007a(1)) << 32) | ((long) this.f68143b.m78007a(32));
        C19091k c19091k2 = this.f68143b;
        int i7 = c19091k2.f70345b;
        c19091k2.f70345b = i7 + 2;
        int i8 = c19091k2.f70346c;
        int i9 = i8 + 4;
        c19091k2.f70346c = i9;
        if (i9 > 7) {
            c19091k2.f70345b = i7 + 3;
            c19091k2.f70346c = i8 - 4;
        }
        int i10 = c19091k2.f70345b;
        if (i10 < 0 || (i10 >= (i = c19091k2.f70347d) && !(i10 == i && c19091k2.f70346c == 0))) {
            throw new IllegalStateException();
        }
        int iM78007a = c19091k2.m78007a(12);
        int iM78007a2 = this.f68143b.m78007a(8);
        C19092l c19092l2 = this.f68142a;
        c19092l2.m78014c(c19092l2.f70349b + 14);
        if (iM78007a2 == 0) {
            c18434i = new C18434i();
        } else if (iM78007a2 != 255) {
            long j6 = 1000;
            if (iM78007a2 == 4) {
                C19092l c19092l3 = this.f68142a;
                int iM78016e4 = c19092l3.m78016e();
                ArrayList arrayList2 = new ArrayList(iM78016e4);
                int i11 = 0;
                while (i11 < iM78016e4) {
                    long jM78017f3 = c19092l3.m78017f();
                    boolean z11 = (c19092l3.m78016e() & 128) != 0 ? z10 : false;
                    ArrayList arrayList3 = new ArrayList();
                    if (z11) {
                        i2 = iM78016e4;
                        i3 = i6;
                        j = j6;
                        arrayList = arrayList3;
                        z = false;
                        z2 = false;
                        j2 = -9223372036854775807L;
                        z3 = false;
                        j3 = -9223372036854775807L;
                        iM78021j = 0;
                        iM78016e = 0;
                        iM78016e2 = 0;
                    } else {
                        int iM78016e5 = c19092l3.m78016e();
                        boolean z12 = (iM78016e5 & 128) != 0 ? z10 : false;
                        boolean z13 = (iM78016e5 & 64) != 0 ? z10 : false;
                        boolean z14 = (iM78016e5 & i6) != 0 ? z10 : false;
                        long jM78017f4 = z13 ? c19092l3.m78017f() : -9223372036854775807L;
                        if (z13) {
                            i2 = iM78016e4;
                        } else {
                            int iM78016e6 = c19092l3.m78016e();
                            ArrayList arrayList4 = new ArrayList(iM78016e6);
                            int i12 = 0;
                            while (i12 < iM78016e6) {
                                arrayList4.add(new C18436k(c19092l3.m78016e(), 0, c19092l3.m78017f()));
                                i12++;
                                iM78016e6 = iM78016e6;
                                iM78016e4 = iM78016e4;
                            }
                            i2 = iM78016e4;
                            arrayList3 = arrayList4;
                        }
                        if (z14) {
                            long jM78016e = c19092l3.m78016e();
                            z4 = (jM78016e & 128) != 0;
                            i3 = 32;
                            j = 1000;
                            jM78017f = ((((jM78016e & 1) << 32) | c19092l3.m78017f()) * 1000) / 90;
                        } else {
                            i3 = 32;
                            j = 1000;
                            z4 = false;
                            jM78017f = -9223372036854775807L;
                        }
                        z3 = z4;
                        j3 = jM78017f;
                        arrayList = arrayList3;
                        z = z12;
                        z2 = z13;
                        j2 = jM78017f4;
                        iM78021j = c19092l3.m78021j();
                        iM78016e = c19092l3.m78016e();
                        iM78016e2 = c19092l3.m78016e();
                    }
                    arrayList2.add(new C18437l(jM78017f3, z11, z, z2, arrayList, j2, z3, j3, iM78021j, iM78016e, iM78016e2));
                    i11++;
                    z10 = true;
                    i6 = i3;
                    j6 = j;
                    iM78016e4 = i2;
                }
                c18434i = new C18438m(arrayList2);
            } else if (iM78007a2 == 5) {
                C19092l c19092l4 = this.f68142a;
                C19097q c19097q3 = this.f68144c;
                long jM78017f5 = c19092l4.m78017f();
                boolean z15 = (c19092l4.m78016e() & 128) != 0;
                List listEmptyList = Collections.emptyList();
                if (z15) {
                    list = listEmptyList;
                    j4 = -9223372036854775807L;
                    z5 = false;
                    z6 = false;
                    z7 = false;
                    z8 = false;
                    j5 = -9223372036854775807L;
                    i4 = 0;
                    i5 = 0;
                    iM78016e3 = 0;
                } else {
                    int iM78016e7 = c19092l4.m78016e();
                    boolean z16 = (iM78016e7 & 128) != 0;
                    boolean z17 = (iM78016e7 & 64) != 0;
                    boolean z18 = (iM78016e7 & 32) != 0;
                    boolean z19 = (iM78016e7 & 16) != 0;
                    long jM77409a = (!z17 || z19) ? -9223372036854775807L : C18440o.m77409a(c19092l4, jM78007a);
                    if (!z17) {
                        int iM78016e8 = c19092l4.m78016e();
                        ArrayList arrayList5 = new ArrayList(iM78016e8);
                        for (int i13 = 0; i13 < iM78016e8; i13++) {
                            int iM78016e9 = c19092l4.m78016e();
                            long jM77409a2 = !z19 ? C18440o.m77409a(c19092l4, jM78007a) : -9223372036854775807L;
                            arrayList5.add(new C18431f(iM78016e9, jM77409a2, c19097q3.m78032b(jM77409a2), 0));
                        }
                        listEmptyList = arrayList5;
                    }
                    if (z18) {
                        long jM78016e2 = c19092l4.m78016e();
                        z9 = (jM78016e2 & 128) != 0;
                        jM78017f2 = ((((jM78016e2 & 1) << 32) | c19092l4.m78017f()) * 1000) / 90;
                    } else {
                        z9 = false;
                        jM78017f2 = -9223372036854775807L;
                    }
                    int iM78021j2 = c19092l4.m78021j();
                    int iM78016e10 = c19092l4.m78016e();
                    iM78016e3 = c19092l4.m78016e();
                    z8 = z9;
                    i4 = iM78021j2;
                    list = listEmptyList;
                    j5 = jM78017f2;
                    z7 = z19;
                    z5 = z16;
                    i5 = iM78016e10;
                    z6 = z17;
                    j4 = jM77409a;
                }
                c18434i = new C18432g(jM78017f5, z15, z5, z6, z7, j4, c19097q3.m78032b(j4), list, z8, j5, i4, i5, iM78016e3);
            } else if (iM78007a2 != 6) {
                c18434i = null;
            } else {
                C19092l c19092l5 = this.f68142a;
                C19097q c19097q4 = this.f68144c;
                long jM77409a3 = C18440o.m77409a(c19092l5, jM78007a);
                c18434i = new C18440o(jM77409a3, c19097q4.m78032b(jM77409a3));
            }
        } else {
            C19092l c19092l6 = this.f68142a;
            long jM78017f6 = c19092l6.m78017f();
            int i14 = iM78007a - 4;
            byte[] bArr = new byte[i14];
            c19092l6.m78010a(bArr, 0, i14);
            c18434i = new C18427b(jM78017f6, bArr, jM78007a);
        }
        return c18434i == null ? new C18201c(new InterfaceC18200b[0]) : new C18201c(c18434i);
    }
}
