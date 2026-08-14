package com.alibaba.android.bindingx.core.internal;

/* JADX INFO: loaded from: classes2.dex */
public class Vector3 {

    /* JADX INFO: renamed from: x */
    public double f4357x;

    /* JADX INFO: renamed from: y */
    public double f4358y;

    /* JADX INFO: renamed from: z */
    public double f4359z;

    public Vector3(double d, double d2, double d3) {
        this.f4357x = d;
        this.f4358y = d2;
        this.f4359z = d3;
    }

    public void set(double d, double d2, double d3) {
        this.f4357x = d;
        this.f4358y = d2;
        this.f4359z = d3;
    }

    public Vector3 applyQuaternion(Quaternion quaternion) {
        double d = this.f4357x;
        double d2 = this.f4358y;
        double d3 = this.f4359z;
        double d4 = quaternion.f4350x;
        double d5 = quaternion.f4351y;
        double d6 = quaternion.f4352z;
        double d7 = quaternion.f4349w;
        double d8 = ((d7 * d) + (d5 * d3)) - (d6 * d2);
        double d9 = ((d7 * d2) + (d6 * d)) - (d4 * d3);
        double d10 = ((d7 * d3) + (d4 * d2)) - (d5 * d);
        double d11 = -d4;
        double d12 = ((d * d11) - (d2 * d5)) - (d3 * d6);
        double d13 = -d6;
        double d14 = -d5;
        this.f4357x = (((d8 * d7) + (d12 * d11)) + (d9 * d13)) - (d10 * d14);
        this.f4358y = (((d9 * d7) + (d12 * d14)) + (d10 * d11)) - (d8 * d13);
        this.f4359z = (((d10 * d7) + (d12 * d13)) + (d8 * d14)) - (d9 * d11);
        return this;
    }
}
