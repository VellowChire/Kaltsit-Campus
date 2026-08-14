package p007cj.mobile.p013jt.core.p014ui.widget;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.i0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2596i0 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2610o0 f4079a;

    public C2596i0(C2610o0 c2610o0) {
        this.f4079a = c2610o0;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        C2610o0 c2610o0 = this.f4079a;
        float f = 40.0f * fFloatValue;
        c2610o0.f4117j = f;
        c2610o0.f4118k = f + 10.0f;
        c2610o0.f4119l = (int) ((1.0f - fFloatValue) * 255.0f);
        c2610o0.invalidate();
    }
}
