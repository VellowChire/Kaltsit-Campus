package com.smartdigimkt.p1396r1;

import android.animation.ValueAnimator;
import com.smartdigimkt.sdk.basead.p1406ui.SimpleGuideToClickView;
import com.smartdigimkt.sdk.basead.p1406ui.WaveAnimImageView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.e5 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18610e5 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WaveAnimImageView f68567a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ SimpleGuideToClickView f68568b;

    public C18610e5(SimpleGuideToClickView simpleGuideToClickView, WaveAnimImageView waveAnimImageView) {
        this.f68568b = simpleGuideToClickView;
        this.f68567a = waveAnimImageView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (fFloatValue > 0.71428573f) {
            this.f68567a.setVisibility(4);
            return;
        }
        float f2 = fFloatValue / 0.71428573f;
        SimpleGuideToClickView simpleGuideToClickView = this.f68568b;
        float f3 = simpleGuideToClickView.f69418h;
        float f4 = ((simpleGuideToClickView.f69419i - f3) * f2) + f3;
        float f5 = ((simpleGuideToClickView.f69417g - f3) * f2) + simpleGuideToClickView.f69416f;
        double d = f2;
        if (d < 0.2d) {
            float f6 = simpleGuideToClickView.f69414d;
            f = (float) (((1.0d - (((double) (f2 * 1.0f)) / 0.2d)) * ((double) (simpleGuideToClickView.f69415e - f6))) + ((double) f6));
        } else {
            float f7 = simpleGuideToClickView.f69414d;
            f = (float) (((((d - 0.2d) * 1.0d) / 0.8d) * ((double) (simpleGuideToClickView.f69415e - f7))) + ((double) f7));
        }
        try {
            if (simpleGuideToClickView.getVisibility() == 0) {
                this.f68567a.setWaveAnimParams(new C18691o6(f4, f5, f));
                if (this.f68567a.getVisibility() != 0) {
                    this.f68567a.setVisibility(0);
                }
            }
        } catch (Throwable unused) {
        }
    }
}
