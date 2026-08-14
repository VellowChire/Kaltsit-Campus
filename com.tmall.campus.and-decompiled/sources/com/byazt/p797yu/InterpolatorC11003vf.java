package com.byazt.p797yu;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.yu.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 151, 16})
public class InterpolatorC11003vf implements Interpolator {

    /* JADX INFO: renamed from: a */
    public PointF f50400a;

    /* JADX INFO: renamed from: dt */
    public PointF f50401dt;

    /* JADX INFO: renamed from: i */
    public PointF f50402i;

    /* JADX INFO: renamed from: t */
    public PointF f50403t;

    /* JADX INFO: renamed from: vf */
    public PointF f50404vf;

    public InterpolatorC11003vf(PointF pointF, PointF pointF2) throws IllegalArgumentException {
        this.f50403t = new PointF();
        this.f50401dt = new PointF();
        this.f50402i = new PointF();
        float f = pointF.x;
        if (f < 0.0f || f > 1.0f) {
            throw new IllegalArgumentException("startX value must be in the range [0, 1]");
        }
        float f2 = pointF2.x;
        if (f2 < 0.0f || f2 > 1.0f) {
            throw new IllegalArgumentException("endX value must be in the range [0, 1]");
        }
        this.f50404vf = pointF;
        this.f50400a = pointF2;
    }

    public InterpolatorC11003vf(float f, float f2, float f3, float f4) {
        this(new PointF(f, f2), new PointF(f3, f4));
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        return m53724vf(m53723a(f));
    }

    /* JADX INFO: renamed from: vf */
    public float m53724vf(float f) {
        PointF pointF = this.f50402i;
        PointF pointF2 = this.f50404vf;
        float f2 = pointF2.y * 3.0f;
        pointF.y = f2;
        PointF pointF3 = this.f50401dt;
        float f3 = ((this.f50400a.y - pointF2.y) * 3.0f) - f2;
        pointF3.y = f3;
        PointF pointF4 = this.f50403t;
        float f4 = (1.0f - pointF.y) - f3;
        pointF4.y = f4;
        return f * (pointF.y + ((pointF3.y + (f4 * f)) * f));
    }

    /* JADX INFO: renamed from: a */
    public float m53723a(float f) {
        float fM53722t = f;
        for (int i = 1; i < 14; i++) {
            float fM53721dt = m53721dt(fM53722t) - f;
            if (Math.abs(fM53721dt) < 0.001d) {
                break;
            }
            fM53722t -= fM53721dt / m53722t(fM53722t);
        }
        return fM53722t;
    }

    /* JADX INFO: renamed from: t */
    private float m53722t(float f) {
        return this.f50402i.x + (f * ((this.f50401dt.x * 2.0f) + (this.f50403t.x * 3.0f * f)));
    }

    /* JADX INFO: renamed from: dt */
    private float m53721dt(float f) {
        PointF pointF = this.f50402i;
        PointF pointF2 = this.f50404vf;
        float f2 = pointF2.x * 3.0f;
        pointF.x = f2;
        PointF pointF3 = this.f50401dt;
        float f3 = ((this.f50400a.x - pointF2.x) * 3.0f) - f2;
        pointF3.x = f3;
        PointF pointF4 = this.f50403t;
        float f4 = (1.0f - pointF.x) - f3;
        pointF4.x = f4;
        return f * (pointF.x + ((pointF3.x + (f4 * f)) * f));
    }
}
