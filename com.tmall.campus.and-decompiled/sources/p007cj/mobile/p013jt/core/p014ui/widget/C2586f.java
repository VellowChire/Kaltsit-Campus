package p007cj.mobile.p013jt.core.p014ui.widget;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.f */
/* JADX INFO: loaded from: classes.dex */
public final class C2586f implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2589g f4044a;

    public C2586f(C2589g c2589g) {
        this.f4044a = c2589g;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f4044a.f4048b.setAlpha((int) ((1.0f - fFloatValue) * 255.0f));
        C2589g c2589g = this.f4044a;
        c2589g.f4053g = (fFloatValue * 20.0f) + 1.0f;
        c2589g.invalidateSelf();
    }
}
