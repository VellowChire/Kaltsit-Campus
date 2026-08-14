package com.byazt.p574ov;

import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.ov.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 206, 15})
public class C9376t {

    /* JADX INFO: renamed from: a */
    public int f41558a;

    /* JADX INFO: renamed from: t */
    public int f41559t;

    /* JADX INFO: renamed from: vf */
    public int[] f41560vf = new int[32];

    /* JADX INFO: renamed from: vf */
    public final void m44301vf() {
        this.f41558a = 0;
        this.f41559t = 0;
    }

    /* JADX INFO: renamed from: a */
    public final int m44297a() {
        int i = this.f41558a;
        if (i == 0) {
            return 0;
        }
        return this.f41560vf[i - 1];
    }

    /* JADX INFO: renamed from: vf */
    public final void m44302vf(int i, int i2) {
        if (this.f41559t == 0) {
            m44299i();
        }
        m44296mj();
        int i3 = this.f41558a;
        int i4 = i3 - 1;
        int[] iArr = this.f41560vf;
        int i5 = iArr[i4];
        int i6 = (i3 - 2) - (i5 * 2);
        int i7 = i5 + 1;
        iArr[i6] = i7;
        iArr[i4] = i;
        iArr[i3] = i2;
        iArr[i3 + 1] = i7;
        this.f41558a = i3 + 2;
    }

    /* JADX INFO: renamed from: t */
    public final void m44300t() {
        int[] iArr;
        int i;
        int i2 = this.f41558a;
        if (i2 == 0 || (i = (iArr = this.f41560vf)[i2 - 1]) == 0) {
            return;
        }
        int i3 = i - 1;
        int i4 = i2 - 3;
        iArr[i4] = i3;
        iArr[i4 - ((i3 * 2) + 1)] = i3;
        this.f41558a = i2 - 2;
    }

    /* JADX INFO: renamed from: dt */
    public final int m44298dt() {
        return this.f41559t;
    }

    /* JADX INFO: renamed from: i */
    public final void m44299i() {
        m44296mj();
        int i = this.f41558a;
        int[] iArr = this.f41560vf;
        iArr[i] = 0;
        iArr[i + 1] = 0;
        this.f41558a = i + 2;
        this.f41559t++;
    }

    /* JADX INFO: renamed from: w */
    public final void m44303w() {
        int i = this.f41558a;
        if (i != 0) {
            int i2 = this.f41560vf[i - 1] * 2;
            if ((i - 2) - i2 != 0) {
                this.f41558a = i - (i2 + 2);
                this.f41559t--;
            }
        }
    }

    /* JADX INFO: renamed from: mj */
    private void m44296mj() {
        int[] iArr = this.f41560vf;
        int length = iArr.length;
        int i = this.f41558a;
        int i2 = length - i;
        if (i2 <= 2) {
            int[] iArr2 = new int[(iArr.length + i2) * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            this.f41560vf = iArr2;
        }
    }
}
