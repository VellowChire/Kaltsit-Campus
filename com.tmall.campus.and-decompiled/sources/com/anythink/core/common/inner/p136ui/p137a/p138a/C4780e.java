package com.anythink.core.common.inner.p136ui.p137a.p138a;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: renamed from: com.anythink.core.common.inner.ui.a.a.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C4780e extends AbstractC4776a {

    /* JADX INFO: renamed from: e */
    private float f14363e;

    public C4780e(View view) {
        super(view);
        this.f14363e = 0.95f;
    }

    @Override // com.anythink.core.common.inner.p136ui.p137a.p138a.AbstractC4776a
    /* JADX INFO: renamed from: e */
    public final ValueAnimator mo11190e() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, this.f14363e);
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.setRepeatMode(2);
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.anythink.core.common.inner.ui.a.a.e.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                View view = C4780e.this.f14342a;
                if (view == null || view.getVisibility() != 0) {
                    return;
                }
                C4780e.this.f14342a.setScaleX(fFloatValue);
                C4780e.this.f14342a.setScaleY(fFloatValue);
            }
        });
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: g */
    public final void m11197g() {
        this.f14363e = 0.85f;
    }
}
