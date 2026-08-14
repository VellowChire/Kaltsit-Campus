package com.byazt.p297cd;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.byazt.p433if.C8317w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.byazt.cd.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1348, 16})
public class C7333vf<T> {

    /* JADX INFO: renamed from: a */
    public T f30990a;

    /* JADX INFO: renamed from: dt */
    public final Interpolator f30991dt;

    /* JADX INFO: renamed from: fo */
    public final C8317w f30992fo;

    /* JADX INFO: renamed from: g */
    public PointF f30993g;

    /* JADX INFO: renamed from: h */
    public int f30994h;

    /* JADX INFO: renamed from: i */
    public final Interpolator f30995i;

    /* JADX INFO: renamed from: ju */
    public int f30996ju;

    /* JADX INFO: renamed from: l */
    public float f30997l;

    /* JADX INFO: renamed from: lg */
    public float f30998lg;

    /* JADX INFO: renamed from: mj */
    public Float f30999mj;

    /* JADX INFO: renamed from: qa */
    public float f31000qa;

    /* JADX INFO: renamed from: t */
    public final Interpolator f31001t;

    /* JADX INFO: renamed from: vf */
    public final T f31002vf;

    /* JADX INFO: renamed from: w */
    public final float f31003w;

    /* JADX INFO: renamed from: y */
    public PointF f31004y;

    /* JADX INFO: renamed from: z */
    public float f31005z;

    public C7333vf(C8317w c8317w, T t, T t2, Interpolator interpolator, float f, Float f2) {
        this.f31005z = -3987645.8f;
        this.f30997l = -3987645.8f;
        this.f30996ju = 784923401;
        this.f30994h = 784923401;
        this.f30998lg = Float.MIN_VALUE;
        this.f31000qa = Float.MIN_VALUE;
        this.f31004y = null;
        this.f30993g = null;
        this.f30992fo = c8317w;
        this.f31002vf = t;
        this.f30990a = t2;
        this.f31001t = interpolator;
        this.f30991dt = null;
        this.f30995i = null;
        this.f31003w = f;
        this.f30999mj = f2;
    }

    public C7333vf(C8317w c8317w, T t, T t2, Interpolator interpolator, Interpolator interpolator2, float f, Float f2) {
        this.f31005z = -3987645.8f;
        this.f30997l = -3987645.8f;
        this.f30996ju = 784923401;
        this.f30994h = 784923401;
        this.f30998lg = Float.MIN_VALUE;
        this.f31000qa = Float.MIN_VALUE;
        this.f31004y = null;
        this.f30993g = null;
        this.f30992fo = c8317w;
        this.f31002vf = t;
        this.f30990a = t2;
        this.f31001t = null;
        this.f30991dt = interpolator;
        this.f30995i = interpolator2;
        this.f31003w = f;
        this.f30999mj = f2;
    }

    public C7333vf(C8317w c8317w, T t, T t2, Interpolator interpolator, Interpolator interpolator2, Interpolator interpolator3, float f, Float f2) {
        this.f31005z = -3987645.8f;
        this.f30997l = -3987645.8f;
        this.f30996ju = 784923401;
        this.f30994h = 784923401;
        this.f30998lg = Float.MIN_VALUE;
        this.f31000qa = Float.MIN_VALUE;
        this.f31004y = null;
        this.f30993g = null;
        this.f30992fo = c8317w;
        this.f31002vf = t;
        this.f30990a = t2;
        this.f31001t = interpolator;
        this.f30991dt = interpolator2;
        this.f30995i = interpolator3;
        this.f31003w = f;
        this.f30999mj = f2;
    }

    public C7333vf(T t) {
        this.f31005z = -3987645.8f;
        this.f30997l = -3987645.8f;
        this.f30996ju = 784923401;
        this.f30994h = 784923401;
        this.f30998lg = Float.MIN_VALUE;
        this.f31000qa = Float.MIN_VALUE;
        this.f31004y = null;
        this.f30993g = null;
        this.f30992fo = null;
        this.f31002vf = t;
        this.f30990a = t;
        this.f31001t = null;
        this.f30991dt = null;
        this.f30995i = null;
        this.f31003w = Float.MIN_VALUE;
        this.f30999mj = Float.valueOf(Float.MAX_VALUE);
    }

    private C7333vf(T t, T t2) {
        this.f31005z = -3987645.8f;
        this.f30997l = -3987645.8f;
        this.f30996ju = 784923401;
        this.f30994h = 784923401;
        this.f30998lg = Float.MIN_VALUE;
        this.f31000qa = Float.MIN_VALUE;
        this.f31004y = null;
        this.f30993g = null;
        this.f30992fo = null;
        this.f31002vf = t;
        this.f30990a = t2;
        this.f31001t = null;
        this.f30991dt = null;
        this.f30995i = null;
        this.f31003w = Float.MIN_VALUE;
        this.f30999mj = Float.valueOf(Float.MAX_VALUE);
    }

    /* JADX INFO: renamed from: vf */
    public C7333vf<T> m30957vf(T t, T t2) {
        return new C7333vf<>(t, t2);
    }

    /* JADX INFO: renamed from: t */
    public float m30956t() {
        C8317w c8317w = this.f30992fo;
        if (c8317w == null) {
            return 0.0f;
        }
        if (this.f30998lg == Float.MIN_VALUE) {
            this.f30998lg = (this.f31003w - c8317w.m38074w()) / this.f30992fo.m38059jq();
        }
        return this.f30998lg;
    }

    /* JADX INFO: renamed from: dt */
    public float m30952dt() {
        if (this.f30992fo == null) {
            return 1.0f;
        }
        if (this.f31000qa == Float.MIN_VALUE) {
            if (this.f30999mj == null) {
                this.f31000qa = 1.0f;
            } else {
                this.f31000qa = m30956t() + ((this.f30999mj.floatValue() - this.f31003w) / this.f30992fo.m38059jq());
            }
        }
        return this.f31000qa;
    }

    /* JADX INFO: renamed from: i */
    public boolean m30954i() {
        return this.f31001t == null && this.f30991dt == null && this.f30995i == null;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m30958vf(float f) {
        return f >= m30956t() && f < m30952dt();
    }

    /* JADX INFO: renamed from: w */
    public float m30959w() {
        if (this.f31005z == -3987645.8f) {
            this.f31005z = ((Float) this.f31002vf).floatValue();
        }
        return this.f31005z;
    }

    /* JADX INFO: renamed from: mj */
    public float m30955mj() {
        if (this.f30997l == -3987645.8f) {
            this.f30997l = ((Float) this.f30990a).floatValue();
        }
        return this.f30997l;
    }

    /* JADX INFO: renamed from: y */
    public int m30960y() {
        if (this.f30996ju == 784923401) {
            this.f30996ju = ((Integer) this.f31002vf).intValue();
        }
        return this.f30996ju;
    }

    /* JADX INFO: renamed from: g */
    public int m30953g() {
        if (this.f30994h == 784923401) {
            this.f30994h = ((Integer) this.f30990a).intValue();
        }
        return this.f30994h;
    }

    public String toString() {
        return "Keyframe{startValue=" + this.f31002vf + ", endValue=" + this.f30990a + ", startFrame=" + this.f31003w + ", endFrame=" + this.f30999mj + ", interpolator=" + this.f31001t + DinamicTokenizer.TokenRBR;
    }
}
