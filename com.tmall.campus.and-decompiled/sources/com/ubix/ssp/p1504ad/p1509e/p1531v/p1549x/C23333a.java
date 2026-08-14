package com.ubix.ssp.p1504ad.p1509e.p1531v.p1549x;

import java.io.Serializable;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.v.x.a */
/* JADX INFO: loaded from: classes7.dex */
public class C23333a implements Comparable<C23333a>, Serializable {

    /* JADX INFO: renamed from: a */
    private double f73011a;

    /* JADX INFO: renamed from: b */
    private double f73012b;

    /* JADX INFO: renamed from: c */
    private double f73013c;

    /* JADX INFO: renamed from: d */
    private double f73014d;

    public C23333a(double d, double d2, double d3, double d4) {
        this.f73011a = d;
        this.f73012b = d2;
        this.f73013c = d3;
        this.f73014d = d4;
    }

    /* JADX INFO: renamed from: a */
    public double m80243a() {
        return this.f73013c * this.f73014d;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(C23333a c23333a) {
        return Double.compare(m80243a(), c23333a.m80243a());
    }

    /* JADX INFO: renamed from: b */
    public double m80245b() {
        return this.f73013c;
    }

    /* JADX INFO: renamed from: c */
    public double m80246c() {
        return this.f73014d;
    }

    /* JADX INFO: renamed from: d */
    public double m80247d() {
        return this.f73011a;
    }

    /* JADX INFO: renamed from: e */
    public double m80248e() {
        return this.f73012b;
    }
}
