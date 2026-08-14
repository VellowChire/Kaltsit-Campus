package com.alibaba.android.bindingx.core.internal;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class Euler {
    public String order;
    public boolean isEuler = true;

    /* JADX INFO: renamed from: x */
    public double f4344x = 0.0d;

    /* JADX INFO: renamed from: y */
    public double f4345y = 0.0d;

    /* JADX INFO: renamed from: z */
    public double f4346z = 0.0d;

    public void setValue(double d, double d2, double d3, String str) {
        this.f4344x = d;
        this.f4345y = d2;
        this.f4346z = d3;
        if (TextUtils.isEmpty(str)) {
            str = "XYZ";
        }
        this.order = str;
    }
}
