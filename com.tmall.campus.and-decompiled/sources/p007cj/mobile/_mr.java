package p007cj.mobile;

import android.graphics.Camera;
import android.graphics.Matrix;
import android.view.animation.Animation;
import android.view.animation.Transformation;

/* JADX INFO: loaded from: classes.dex */
public final class _mr extends Animation {

    /* JADX INFO: renamed from: _a */
    public final float f2016_a = -35.0f;

    /* JADX INFO: renamed from: _b */
    public final float f2017_b = 35.0f;

    /* JADX INFO: renamed from: _c */
    public final float f2018_c;

    /* JADX INFO: renamed from: _d */
    public final float f2019_d;

    /* JADX INFO: renamed from: _e */
    public Camera f2020_e;

    public _mr(float f, float f2) {
        this.f2018_c = f;
        this.f2019_d = f2;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        float f2 = this.f2016_a;
        float f3 = ((this.f2017_b - f2) * f) + f2;
        Matrix matrix = transformation.getMatrix();
        this.f2020_e.save();
        this.f2020_e.rotateY(f3);
        this.f2020_e.getMatrix(matrix);
        this.f2020_e.restore();
        matrix.preTranslate(-this.f2018_c, -this.f2019_d);
        matrix.postTranslate(this.f2018_c, this.f2019_d);
    }

    @Override // android.view.animation.Animation
    public final void initialize(int i, int i2, int i3, int i4) {
        super.initialize(i, i2, i3, i4);
        this.f2020_e = new Camera();
    }
}
