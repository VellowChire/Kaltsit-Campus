package com.smartdigimkt.p1396r1;

import android.animation.ValueAnimator;
import com.smartdigimkt.sdk.basead.p1406ui.GuideToClickV2View;
import com.smartdigimkt.sdk.basead.p1406ui.WaveAnimImageView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.w2 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18744w2 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WaveAnimImageView f68737a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ GuideToClickV2View f68738b;

    public C18744w2(GuideToClickV2View guideToClickV2View, WaveAnimImageView waveAnimImageView) {
        this.f68738b = guideToClickV2View;
        this.f68737a = waveAnimImageView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (fFloatValue > 0.71428573f) {
            this.f68737a.setVisibility(4);
            return;
        }
        float f2 = fFloatValue / 0.71428573f;
        GuideToClickV2View guideToClickV2View = this.f68738b;
        float f3 = guideToClickV2View.f69251i;
        float f4 = ((guideToClickV2View.f69252j - f3) * f2) + f3;
        float f5 = ((guideToClickV2View.f69250h - f3) * f2) + guideToClickV2View.f69249g;
        double d = f2;
        if (d < 0.2d) {
            float f6 = guideToClickV2View.f69247e;
            f = (float) (((1.0d - (((double) (f2 * 1.0f)) / 0.2d)) * ((double) (guideToClickV2View.f69248f - f6))) + ((double) f6));
        } else {
            float f7 = guideToClickV2View.f69247e;
            f = (float) (((((d - 0.2d) * 1.0d) / 0.8d) * ((double) (guideToClickV2View.f69248f - f7))) + ((double) f7));
        }
        try {
            if (guideToClickV2View.getVisibility() == 0) {
                this.f68737a.setWaveAnimParams(new C18691o6(f4, f5, f));
                if (this.f68737a.getVisibility() != 0) {
                    this.f68737a.setVisibility(0);
                }
            }
        } catch (Throwable unused) {
        }
    }
}
