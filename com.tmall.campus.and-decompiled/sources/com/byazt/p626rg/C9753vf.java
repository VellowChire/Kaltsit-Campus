package com.byazt.p626rg;

import android.annotation.SuppressLint;
import android.graphics.PointF;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.rg.vf */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1354, 16})
public class C9753vf {

    /* JADX INFO: renamed from: a */
    public final PointF f43865a;

    /* JADX INFO: renamed from: t */
    public final PointF f43866t;

    /* JADX INFO: renamed from: vf */
    public final PointF f43867vf;

    public C9753vf() {
        this.f43867vf = new PointF();
        this.f43865a = new PointF();
        this.f43866t = new PointF();
    }

    public C9753vf(PointF pointF, PointF pointF2, PointF pointF3) {
        this.f43867vf = pointF;
        this.f43865a = pointF2;
        this.f43866t = pointF3;
    }

    /* JADX INFO: renamed from: vf */
    public void m46998vf(float f, float f2) {
        this.f43867vf.set(f, f2);
    }

    /* JADX INFO: renamed from: vf */
    public PointF m46997vf() {
        return this.f43867vf;
    }

    /* JADX INFO: renamed from: a */
    public void m46994a(float f, float f2) {
        this.f43865a.set(f, f2);
    }

    /* JADX INFO: renamed from: a */
    public PointF m46993a() {
        return this.f43865a;
    }

    /* JADX INFO: renamed from: t */
    public void m46996t(float f, float f2) {
        this.f43866t.set(f, f2);
    }

    /* JADX INFO: renamed from: t */
    public PointF m46995t() {
        return this.f43866t;
    }

    @SuppressLint({"DefaultLocale"})
    public String toString() {
        return String.format("v=%.2f,%.2f cp1=%.2f,%.2f cp2=%.2f,%.2f", Float.valueOf(this.f43866t.x), Float.valueOf(this.f43866t.y), Float.valueOf(this.f43867vf.x), Float.valueOf(this.f43867vf.y), Float.valueOf(this.f43865a.x), Float.valueOf(this.f43865a.y));
    }
}
