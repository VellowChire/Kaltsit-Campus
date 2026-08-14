package com.smartdigimkt.p1396r1;

import android.animation.ValueAnimator;
import android.view.View;
import com.smartdigimkt.sdk.basead.p1406ui.BaseSdkSplashATView;
import com.smartdigimkt.sdk.basead.p1406ui.SplashEndCardView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.b1 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18582b1 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ View f68538a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ BaseSdkSplashATView f68539b;

    public C18582b1(BaseSdkSplashATView baseSdkSplashATView, View view) {
        this.f68539b = baseSdkSplashATView;
        this.f68538a = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        SplashEndCardView splashEndCardView = this.f68539b.f69135f0;
        if (splashEndCardView != null) {
            splashEndCardView.setAlpha(fFloatValue);
        }
        View view = this.f68538a;
        if (view != null) {
            view.setAlpha((float) (1.0d - ((((double) fFloatValue) - 0.2d) * 1.25d)));
        }
    }
}
