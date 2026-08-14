package com.byazt.p448iu;

import com.byazt.p401gx.C8083dt;
import com.byazt.p401gx.C8085g;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Arrays;

/* JADX INFO: renamed from: com.byazt.iu.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1111, 71})
public class C8431dt {

    /* JADX INFO: renamed from: a */
    public final int[] f37073a;

    /* JADX INFO: renamed from: vf */
    public final float[] f37074vf;

    public C8431dt(float[] fArr, int[] iArr) {
        this.f37074vf = fArr;
        this.f37073a = iArr;
    }

    /* JADX INFO: renamed from: vf */
    public float[] m38529vf() {
        return this.f37074vf;
    }

    /* JADX INFO: renamed from: a */
    public int[] m38525a() {
        return this.f37073a;
    }

    /* JADX INFO: renamed from: t */
    public int m38526t() {
        return this.f37073a.length;
    }

    /* JADX INFO: renamed from: vf */
    public void m38528vf(C8431dt c8431dt, C8431dt c8431dt2, float f) {
        if (c8431dt.f37073a.length != c8431dt2.f37073a.length) {
            throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + c8431dt.f37073a.length + " vs " + c8431dt2.f37073a.length + ")");
        }
        for (int i = 0; i < c8431dt.f37073a.length; i++) {
            this.f37074vf[i] = C8085g.m36286vf(c8431dt.f37074vf[i], c8431dt2.f37074vf[i], f);
            this.f37073a[i] = C8083dt.m36263vf(f, c8431dt.f37073a[i], c8431dt2.f37073a[i]);
        }
    }

    /* JADX INFO: renamed from: vf */
    public C8431dt m38527vf(float[] fArr) {
        int[] iArr = new int[fArr.length];
        for (int i = 0; i < fArr.length; i++) {
            iArr[i] = m38524vf(fArr[i]);
        }
        return new C8431dt(fArr, iArr);
    }

    /* JADX INFO: renamed from: vf */
    private int m38524vf(float f) {
        int iBinarySearch = Arrays.binarySearch(this.f37074vf, f);
        if (iBinarySearch >= 0) {
            return this.f37073a[iBinarySearch];
        }
        int i = -(iBinarySearch + 1);
        if (i == 0) {
            return this.f37073a[0];
        }
        int[] iArr = this.f37073a;
        if (i == iArr.length - 1) {
            return iArr[iArr.length - 1];
        }
        float[] fArr = this.f37074vf;
        int i2 = i - 1;
        float f2 = fArr[i2];
        return C8083dt.m36263vf((f - f2) / (fArr[i] - f2), iArr[i2], iArr[i]);
    }
}
