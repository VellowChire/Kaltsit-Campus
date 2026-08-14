package com.smartdigimkt.p1395r0;

import com.smartdigimkt.p1315e0.C17775s;
import com.smartdigimkt.p1315e0.C17776t;
import com.smartdigimkt.p1334h0.C18001b;
import com.smartdigimkt.p1334h0.C18003d;
import com.smartdigimkt.p1346j0.C18102m;
import com.smartdigimkt.p1414u0.C18972a;
import com.smartdigimkt.p1414u0.C18973a0;
import com.smartdigimkt.p1414u0.HandlerC18997w;
import java.io.IOException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: renamed from: com.smartdigimkt.r0.h */
/* JADX INFO: loaded from: classes6.dex */
public final class C18548h implements InterfaceC18545f0 {

    /* JADX INFO: renamed from: a */
    public final int f68438a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C18550i f68439b;

    public C18548h(C18550i c18550i, int i) {
        this.f68439b = c18550i;
        this.f68438a = i;
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18545f0
    /* JADX INFO: renamed from: a */
    public final boolean mo77500a() {
        C18550i c18550i = this.f68439b;
        return !c18550i.f68474w && c18550i.f68447H == -9223372036854775807L && (c18550i.f68450K || c18550i.f68468q[this.f68438a].f68411c.m77518a());
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18545f0
    /* JADX INFO: renamed from: b */
    public final void mo77501b() throws IOException {
        C18550i c18550i = this.f68439b;
        C18973a0 c18973a0 = c18550i.f68460i;
        int i = c18550i.f68472u;
        IOException iOException = c18973a0.f70069c;
        if (iOException != null) {
            throw iOException;
        }
        HandlerC18997w handlerC18997w = c18973a0.f70068b;
        if (handlerC18997w != null) {
            if (i == Integer.MIN_VALUE) {
                i = handlerC18997w.f70135a;
            }
            IOException iOException2 = handlerC18997w.f70139e;
            if (iOException2 != null && handlerC18997w.f70140f > i) {
                throw iOException2;
            }
        }
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18545f0
    /* JADX INFO: renamed from: a */
    public final int mo77499a(C17776t c17776t, C18003d c18003d, boolean z) {
        int iM78021j;
        int i;
        int i2;
        int i3;
        int i4;
        C18550i c18550i = this.f68439b;
        int i5 = this.f68438a;
        if (c18550i.f68474w || c18550i.f68447H != -9223372036854775807L) {
            return -3;
        }
        C18543e0 c18543e0 = c18550i.f68468q[i5];
        boolean z2 = c18550i.f68450K;
        long j = c18550i.f68446G;
        C18537b0 c18537b0 = c18543e0.f68411c;
        C17775s c17775s = c18543e0.f68417i;
        C18535a0 c18535a0 = c18543e0.f68412d;
        synchronized (c18537b0) {
            iM78021j = 1;
            if (c18537b0.m77518a()) {
                int iM77520c = c18537b0.m77520c(c18537b0.f68396l);
                if (!z && c18537b0.f68392h[iM77520c] == c17775s) {
                    if (c18003d.f66569c == null && c18003d.f66571e == 0) {
                        i = -5;
                        i2 = -3;
                    } else {
                        c18003d.f66570d = c18537b0.f68390f[iM77520c];
                        c18003d.f66567a = c18537b0.f68389e[iM77520c];
                        c18535a0.f68377a = c18537b0.f68388d[iM77520c];
                        c18535a0.f68378b = c18537b0.f68387c[iM77520c];
                        c18535a0.f68379c = c18537b0.f68391g[iM77520c];
                        c18537b0.f68396l++;
                        i = -5;
                        i2 = -4;
                    }
                }
                c17776t.f65809a = c18537b0.f68392h[iM77520c];
                i = -5;
                i2 = -5;
            } else if (z2) {
                c18003d.f66567a = 4;
                i = -5;
                i2 = -4;
            } else {
                C17775s c17775s2 = c18537b0.f68401q;
                if (c17775s2 == null || (!z && c17775s2 == c17775s)) {
                    i = -5;
                    i2 = -3;
                } else {
                    c17776t.f65809a = c17775s2;
                    i = -5;
                    i2 = -5;
                }
            }
        }
        if (i2 == i) {
            c18543e0.f68417i = c17776t.f65809a;
            i3 = i;
            i4 = -4;
        } else if (i2 == -4) {
            if (!c18003d.m77009b(4)) {
                if (c18003d.f66570d < j) {
                    c18003d.f66567a = Integer.MIN_VALUE | c18003d.f66567a;
                }
                if (c18003d.m77009b(1073741824)) {
                    C18535a0 c18535a02 = c18543e0.f68412d;
                    long j2 = c18535a02.f68378b;
                    c18543e0.f68413e.m78012b(1);
                    c18543e0.m77528a(j2, c18543e0.f68413e.f70348a, 1);
                    long j3 = j2 + 1;
                    byte b = c18543e0.f68413e.f70348a[0];
                    boolean z3 = (b & 128) != 0;
                    int i6 = b & ByteCompanionObject.MAX_VALUE;
                    C18001b c18001b = c18003d.f66568b;
                    if (c18001b.f66561a == null) {
                        c18001b.f66561a = new byte[16];
                    }
                    c18543e0.m77528a(j3, c18001b.f66561a, i6);
                    long j4 = j3 + ((long) i6);
                    if (z3) {
                        c18543e0.f68413e.m78012b(2);
                        c18543e0.m77528a(j4, c18543e0.f68413e.f70348a, 2);
                        j4 += 2;
                        iM78021j = c18543e0.f68413e.m78021j();
                    }
                    C18001b c18001b2 = c18003d.f66568b;
                    int[] iArr = c18001b2.f66562b;
                    if (iArr == null || iArr.length < iM78021j) {
                        iArr = new int[iM78021j];
                    }
                    int[] iArr2 = iArr;
                    int[] iArr3 = c18001b2.f66563c;
                    if (iArr3 == null || iArr3.length < iM78021j) {
                        iArr3 = new int[iM78021j];
                    }
                    int[] iArr4 = iArr3;
                    if (z3) {
                        int i7 = iM78021j * 6;
                        c18543e0.f68413e.m78012b(i7);
                        c18543e0.m77528a(j4, c18543e0.f68413e.f70348a, i7);
                        j4 += (long) i7;
                        c18543e0.f68413e.m78014c(0);
                        for (int i8 = 0; i8 < iM78021j; i8++) {
                            iArr2[i8] = c18543e0.f68413e.m78021j();
                            iArr4[i8] = c18543e0.f68413e.m78019h();
                        }
                    } else {
                        iArr2[0] = 0;
                        iArr4[0] = c18535a02.f68377a - ((int) (j4 - c18535a02.f68378b));
                    }
                    C18102m c18102m = c18535a02.f68379c;
                    C18001b c18001b3 = c18003d.f66568b;
                    c18001b3.m77005a(iM78021j, iArr2, iArr4, c18102m.f67132b, c18001b3.f66561a, c18102m.f67131a, c18102m.f67133c, c18102m.f67134d);
                    long j5 = c18535a02.f68378b;
                    int i9 = (int) (j4 - j5);
                    c18535a02.f68378b = j5 + ((long) i9);
                    c18535a02.f68377a -= i9;
                }
                int i10 = c18543e0.f68412d.f68377a;
                ByteBuffer byteBuffer = c18003d.f66569c;
                if (byteBuffer == null) {
                    c18003d.f66569c = c18003d.m77007a(i10);
                } else {
                    int iCapacity = byteBuffer.capacity();
                    int iPosition = c18003d.f66569c.position();
                    int i11 = i10 + iPosition;
                    if (iCapacity < i11) {
                        ByteBuffer byteBufferM77007a = c18003d.m77007a(i11);
                        if (iPosition > 0) {
                            c18003d.f66569c.position(0);
                            c18003d.f66569c.limit(iPosition);
                            byteBufferM77007a.put(c18003d.f66569c);
                        }
                        c18003d.f66569c = byteBufferM77007a;
                    }
                }
                C18535a0 c18535a03 = c18543e0.f68412d;
                long j6 = c18535a03.f68378b;
                ByteBuffer byteBuffer2 = c18003d.f66569c;
                int i12 = c18535a03.f68377a;
                while (true) {
                    C18539c0 c18539c0 = c18543e0.f68415g;
                    if (j6 < c18539c0.f68403b) {
                        break;
                    }
                    c18543e0.f68415g = c18539c0.f68406e;
                }
                while (i12 > 0) {
                    int iMin = Math.min(i12, (int) (c18543e0.f68415g.f68403b - j6));
                    C18539c0 c18539c02 = c18543e0.f68415g;
                    C18972a c18972a = c18539c02.f68405d;
                    byteBuffer2.put(c18972a.f70065a, ((int) (j6 - c18539c02.f68402a)) + c18972a.f70066b, iMin);
                    i12 -= iMin;
                    j6 += (long) iMin;
                    C18539c0 c18539c03 = c18543e0.f68415g;
                    if (j6 == c18539c03.f68403b) {
                        c18543e0.f68415g = c18539c03.f68406e;
                    }
                }
            }
            i4 = -4;
            i3 = -4;
        } else {
            if (i2 != -3) {
                throw new IllegalStateException();
            }
            i4 = -4;
            i3 = -3;
        }
        if (i3 == i4) {
            c18550i.m77535a(i5);
        } else if (i3 == -3) {
            c18550i.m77538b(i5);
        }
        return i3;
    }

    @Override // com.smartdigimkt.p1395r0.InterfaceC18545f0
    /* JADX INFO: renamed from: a */
    public final int mo77498a(long j) {
        C18550i c18550i = this.f68439b;
        int i = this.f68438a;
        int i2 = 0;
        if (!c18550i.f68474w && c18550i.f68447H == -9223372036854775807L) {
            C18543e0 c18543e0 = c18550i.f68468q[i];
            if (c18550i.f68450K && j > c18543e0.m77530b()) {
                C18537b0 c18537b0 = c18543e0.f68411c;
                synchronized (c18537b0) {
                    int i3 = c18537b0.f68393i;
                    i2 = i3 - c18537b0.f68396l;
                    c18537b0.f68396l = i3;
                }
            } else {
                int iM77522a = c18543e0.m77522a(j, true);
                if (iM77522a != -1) {
                    i2 = iM77522a;
                }
            }
            if (i2 > 0) {
                c18550i.m77535a(i);
            } else {
                c18550i.m77538b(i);
            }
        }
        return i2;
    }
}
