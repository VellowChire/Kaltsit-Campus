package com.smartdigimkt.p1289a2;

import android.animation.ValueAnimator;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.smartdigimkt.a2.f */
/* JADX INFO: loaded from: classes6.dex */
public final class C17472f implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f65005a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17474h f65006b;

    public C17472f(C17474h c17474h, int i) {
        this.f65006b = c17474h;
        this.f65005a = i;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        float f = -iIntValue;
        this.f65006b.f65008a.f65009a.f69635k.setTranslationY(f);
        this.f65006b.f65008a.f65009a.f69627c.setTranslationY(f);
        this.f65006b.f65008a.f65009a.f69629e.setTranslationY(f);
        this.f65006b.f65008a.f65009a.f69632h.setTranslationY(f);
        this.f65006b.f65008a.f65009a.f69635k.setTranslationY(f);
        float f2 = iIntValue;
        this.f65006b.f65008a.f65009a.f69636l.setTranslationY(f2);
        RelativeLayout relativeLayout = this.f65006b.f65008a.f65009a.f69626b;
        if (relativeLayout != null) {
            relativeLayout.setAlpha(((f2 * 1.0f) / this.f65005a) * 0.8f);
        }
    }
}
