package com.byazt.p428i;

import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.i.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 73, 71})
public class C8199dt {

    /* JADX INFO: renamed from: a */
    public final int f35830a;

    /* JADX INFO: renamed from: dt */
    public int f35831dt;

    /* JADX INFO: renamed from: t */
    public double f35832t = -1.0d;

    /* JADX INFO: renamed from: vf */
    public final double f35833vf;

    public C8199dt(double d) {
        this.f35833vf = d;
        this.f35830a = d == 0.0d ? Integer.MAX_VALUE : (int) Math.ceil(1.0d / d);
    }

    /* JADX INFO: renamed from: vf */
    public void m37243vf(double d) {
        double d2 = 1.0d - this.f35833vf;
        int i = this.f35831dt;
        if (i > this.f35830a) {
            this.f35832t = Math.exp((d2 * Math.log(this.f35832t)) + (this.f35833vf * Math.log(d)));
        } else if (i > 0) {
            double d3 = (d2 * ((double) i)) / (((double) i) + 1.0d);
            this.f35832t = Math.exp((d3 * Math.log(this.f35832t)) + ((1.0d - d3) * Math.log(d)));
        } else {
            this.f35832t = d;
        }
        this.f35831dt++;
    }

    /* JADX INFO: renamed from: vf */
    public double m37242vf() {
        return this.f35832t;
    }
}
