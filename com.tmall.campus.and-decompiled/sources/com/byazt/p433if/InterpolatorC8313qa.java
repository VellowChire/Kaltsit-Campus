package com.byazt.p433if;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.view.animation.Interpolator;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.if.qa */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 307, 50})
public class InterpolatorC8313qa implements Interpolator {

    /* JADX INFO: renamed from: a */
    public final float[] f36634a;

    /* JADX INFO: renamed from: vf */
    public final float[] f36635vf;

    public InterpolatorC8313qa(Path path) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float length = pathMeasure.getLength();
        int i = (int) (length / 0.002f);
        int i2 = i + 1;
        this.f36635vf = new float[i2];
        this.f36634a = new float[i2];
        float[] fArr = new float[2];
        for (int i3 = 0; i3 < i2; i3++) {
            pathMeasure.getPosTan((i3 * length) / i, fArr, null);
            this.f36635vf[i3] = fArr[0];
            this.f36634a[i3] = fArr[1];
        }
    }

    public InterpolatorC8313qa(float f, float f2, float f3, float f4) {
        this(m38035vf(f, f2, f3, f4));
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        int length = this.f36635vf.length - 1;
        int i = 0;
        while (length - i > 1) {
            int i2 = (i + length) / 2;
            if (f < this.f36635vf[i2]) {
                length = i2;
            } else {
                i = i2;
            }
        }
        float[] fArr = this.f36635vf;
        float f2 = fArr[length];
        float f3 = fArr[i];
        float f4 = f2 - f3;
        if (f4 == 0.0f) {
            return this.f36634a[i];
        }
        float f5 = (f - f3) / f4;
        float[] fArr2 = this.f36634a;
        float f6 = fArr2[i];
        return f6 + (f5 * (fArr2[length] - f6));
    }

    /* JADX INFO: renamed from: vf */
    private static Path m38035vf(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(0.0f, 0.0f);
        path.cubicTo(f, f2, f3, f4, 1.0f, 1.0f);
        return path;
    }
}
