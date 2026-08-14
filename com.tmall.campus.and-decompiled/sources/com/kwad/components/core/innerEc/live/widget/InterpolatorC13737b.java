package com.kwad.components.core.innerEc.live.widget;

import android.graphics.PointF;
import android.view.animation.Interpolator;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.widget.b */
/* JADX INFO: loaded from: classes5.dex */
public final class InterpolatorC13737b implements Interpolator {

    /* JADX INFO: renamed from: Yd */
    private int f59225Yd = 0;

    /* JADX INFO: renamed from: Ye */
    private final PointF f59226Ye;

    /* JADX INFO: renamed from: Yf */
    private final PointF f59227Yf;

    /* JADX INFO: renamed from: a */
    private static double m63817a(double d, double d2, double d3, double d4, double d5) {
        double d6 = 1.0d - d;
        double d7 = d * d;
        double d8 = d6 * d6;
        return (d8 * d6 * 0.0d) + (d8 * 3.0d * d * d3) + (d6 * 3.0d * d7 * d4) + (d7 * d * 1.0d);
    }

    public InterpolatorC13737b(float f, float f2, float f3, float f4) {
        PointF pointF = new PointF();
        this.f59226Ye = pointF;
        PointF pointF2 = new PointF();
        this.f59227Yf = pointF2;
        pointF.x = 0.42f;
        pointF.y = 0.0f;
        pointF2.x = 0.58f;
        pointF2.y = 1.0f;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        int i = this.f59225Yd;
        float f2 = f;
        while (true) {
            if (i >= 4096) {
                break;
            }
            f2 = (i * 1.0f) / 4096.0f;
            if (m63817a(f2, 0.0d, this.f59226Ye.x, this.f59227Yf.x, 1.0d) >= f) {
                this.f59225Yd = i;
                break;
            }
            i++;
        }
        double dM63817a = m63817a(f2, 0.0d, this.f59226Ye.y, this.f59227Yf.y, 1.0d);
        if (dM63817a > 0.999d) {
            this.f59225Yd = 0;
            dM63817a = 1.0d;
        }
        return (float) dM63817a;
    }
}
