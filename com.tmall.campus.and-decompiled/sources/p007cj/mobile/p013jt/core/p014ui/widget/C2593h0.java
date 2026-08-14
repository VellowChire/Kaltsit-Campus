package p007cj.mobile.p013jt.core.p014ui.widget;

import android.animation.ValueAnimator;
import android.graphics.PointF;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.h0 */
/* JADX INFO: loaded from: classes.dex */
public final class C2593h0 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2610o0 f4072a;

    public C2593h0(C2610o0 c2610o0) {
        this.f4072a = c2610o0;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        this.f4072a.f4111d = (PointF) valueAnimator.getAnimatedValue();
        this.f4072a.invalidate();
    }
}
