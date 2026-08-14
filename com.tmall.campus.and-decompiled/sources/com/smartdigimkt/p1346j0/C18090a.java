package com.smartdigimkt.p1346j0;

import com.smartdigimkt.p1420v0.AbstractC19100t;
import java.util.Arrays;

/* JADX INFO: renamed from: com.smartdigimkt.j0.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C18090a implements InterfaceC18100k {

    /* JADX INFO: renamed from: a */
    public final int f67106a;

    /* JADX INFO: renamed from: b */
    public final int[] f67107b;

    /* JADX INFO: renamed from: c */
    public final long[] f67108c;

    /* JADX INFO: renamed from: d */
    public final long[] f67109d;

    /* JADX INFO: renamed from: e */
    public final long[] f67110e;

    /* JADX INFO: renamed from: f */
    public final long f67111f;

    public C18090a(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f67107b = iArr;
        this.f67108c = jArr;
        this.f67109d = jArr2;
        this.f67110e = jArr3;
        int length = iArr.length;
        this.f67106a = length;
        if (length <= 0) {
            this.f67111f = 0L;
        } else {
            int i = length - 1;
            this.f67111f = jArr2[i] + jArr3[i];
        }
    }

    @Override // com.smartdigimkt.p1346j0.InterfaceC18100k
    /* JADX INFO: renamed from: a */
    public final C18098i mo77180a(long j) {
        int i;
        long[] jArr = this.f67110e;
        int i2 = AbstractC19100t.f70365a;
        int iBinarySearch = Arrays.binarySearch(jArr, j);
        if (iBinarySearch < 0) {
            i = -(iBinarySearch + 2);
        } else {
            while (true) {
                int i3 = iBinarySearch - 1;
                if (i3 < 0 || jArr[i3] != j) {
                    break;
                }
                iBinarySearch = i3;
            }
            i = iBinarySearch;
        }
        int iMax = Math.max(0, i);
        long[] jArr2 = this.f67110e;
        long j2 = jArr2[iMax];
        long[] jArr3 = this.f67108c;
        C18101l c18101l = new C18101l(j2, jArr3[iMax]);
        if (j2 >= j || iMax == this.f67106a - 1) {
            return new C18098i(c18101l, c18101l);
        }
        int i4 = iMax + 1;
        return new C18098i(c18101l, new C18101l(jArr2[i4], jArr3[i4]));
    }

    @Override // com.smartdigimkt.p1346j0.InterfaceC18100k
    /* JADX INFO: renamed from: a */
    public final boolean mo77181a() {
        return true;
    }

    @Override // com.smartdigimkt.p1346j0.InterfaceC18100k
    /* JADX INFO: renamed from: b */
    public final long mo77182b() {
        return this.f67111f;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.f67106a + ", sizes=" + Arrays.toString(this.f67107b) + ", offsets=" + Arrays.toString(this.f67108c) + ", timeUs=" + Arrays.toString(this.f67110e) + ", durationsUs=" + Arrays.toString(this.f67109d) + ")";
    }
}
