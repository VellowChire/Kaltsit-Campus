package p007cj.mobile.p013jt.core.p014ui.widget;

import android.animation.ValueAnimator;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.d */
/* JADX INFO: loaded from: classes.dex */
public final class C2580d implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2583e f4031a;

    public C2580d(C2583e c2583e) {
        this.f4031a = c2583e;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        this.f4031a.f4037b.setAlpha((int) ((1.0f - fFloatValue) * 255.0f));
        C2583e c2583e = this.f4031a;
        c2583e.f4039d = ((fFloatValue * 0.5f) + 1.0f) * c2583e.f4041f;
        c2583e.invalidateSelf();
    }
}
