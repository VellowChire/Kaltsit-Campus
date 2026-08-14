package com.byazt.p622rc;

import com.alipay.sdk.p048m.p087u.C3781i;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.rc.i */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1050, 73})
public class C9713i implements Comparable<C9713i> {

    /* JADX INFO: renamed from: a */
    public double f43698a;

    /* JADX INFO: renamed from: dt */
    public int f43699dt;

    /* JADX INFO: renamed from: t */
    public int f43700t;

    /* JADX INFO: renamed from: vf */
    public String f43701vf;

    public C9713i(String str, double d, int i, int i2) {
        this.f43701vf = str;
        this.f43698a = d;
        this.f43700t = i;
        this.f43699dt = i2;
    }

    /* JADX INFO: renamed from: vf */
    public String m46744vf() {
        return this.f43701vf;
    }

    /* JADX INFO: renamed from: a */
    public double m46740a() {
        return this.f43698a;
    }

    /* JADX INFO: renamed from: t */
    public int m46742t() {
        return this.f43700t;
    }

    /* JADX INFO: renamed from: dt */
    public int m46741dt() {
        return this.f43699dt;
    }

    public String toString() {
        return "{mCsjRitId:" + this.f43701vf + ",mEcpm:" + this.f43698a + ",mLoadSort:" + this.f43700t + ",mShowSort:" + this.f43699dt + C3781i.f5608d;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public int compareTo(C9713i c9713i) {
        if (c9713i == null) {
            return 1;
        }
        if (this.f43698a > c9713i.m46740a()) {
            return -1;
        }
        if (this.f43698a < c9713i.m46740a() || this.f43700t > c9713i.m46742t()) {
            return 1;
        }
        if (this.f43700t < c9713i.m46742t()) {
            return -1;
        }
        if (this.f43699dt > c9713i.m46741dt()) {
            return 1;
        }
        return this.f43699dt < c9713i.m46741dt() ? -1 : 0;
    }
}
