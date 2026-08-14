package com.amap.api.col.p0933l;

import com.autonavi.amap.mapcore.DPoint;

/* JADX INFO: renamed from: com.amap.api.col.3l.dg */
/* JADX INFO: compiled from: Bounds.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3892dg {

    /* JADX INFO: renamed from: a */
    public final double f6271a;

    /* JADX INFO: renamed from: b */
    public final double f6272b;

    /* JADX INFO: renamed from: c */
    public final double f6273c;

    /* JADX INFO: renamed from: d */
    public final double f6274d;

    /* JADX INFO: renamed from: e */
    public final double f6275e;

    /* JADX INFO: renamed from: f */
    public final double f6276f;

    public C3892dg(double d, double d2, double d3, double d4) {
        this.f6271a = d;
        this.f6272b = d3;
        this.f6273c = d2;
        this.f6274d = d4;
        this.f6275e = (d + d2) / 2.0d;
        this.f6276f = (d3 + d4) / 2.0d;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3835a(double d, double d2) {
        return this.f6271a <= d && d <= this.f6273c && this.f6272b <= d2 && d2 <= this.f6274d;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3838a(DPoint dPoint) {
        return m3835a(dPoint.f20472x, dPoint.f20473y);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3836a(double d, double d2, double d3, double d4) {
        return d < this.f6273c && this.f6271a < d2 && d3 < this.f6274d && this.f6272b < d4;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m3837a(C3892dg c3892dg) {
        return m3836a(c3892dg.f6271a, c3892dg.f6273c, c3892dg.f6272b, c3892dg.f6274d);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m3839b(C3892dg c3892dg) {
        return c3892dg.f6271a >= this.f6271a && c3892dg.f6273c <= this.f6273c && c3892dg.f6272b >= this.f6272b && c3892dg.f6274d <= this.f6274d;
    }
}
