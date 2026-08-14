package p007cj.mobile.p013jt.core.p014ui.widget;

import android.animation.ValueAnimator;
import android.graphics.PointF;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.j0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2599j0 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2610o0 f4082a;

    public C2599j0(C2610o0 c2610o0) {
        this.f4082a = c2610o0;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f4082a.f4111d = (PointF) valueAnimator.getAnimatedValue();
        this.f4082a.f4119l = (int) ((1.0f - valueAnimator.getAnimatedFraction()) * 255.0f);
        this.f4082a.invalidate();
    }
}
