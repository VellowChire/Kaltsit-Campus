package com.smartdigimkt.p1396r1;

import android.animation.ValueAnimator;
import com.smartdigimkt.sdk.basead.p1406ui.GuideToClickView;
import com.smartdigimkt.sdk.basead.p1406ui.WaveAnimImageView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.y2 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18758y2 implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WaveAnimImageView f68753a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ GuideToClickView f68754b;

    public C18758y2(GuideToClickView guideToClickView, WaveAnimImageView waveAnimImageView) {
        this.f68754b = guideToClickView;
        this.f68753a = waveAnimImageView;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float f;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (fFloatValue > 0.71428573f) {
            this.f68753a.setVisibility(4);
            return;
        }
        float f2 = fFloatValue / 0.71428573f;
        GuideToClickView guideToClickView = this.f68754b;
        float f3 = guideToClickView.f69264i;
        float f4 = ((guideToClickView.f69265j - f3) * f2) + f3;
        float f5 = ((guideToClickView.f69263h - f3) * f2) + guideToClickView.f69262g;
        double d = f2;
        if (d < 0.2d) {
            float f6 = guideToClickView.f69260e;
            f = (float) (((1.0d - (((double) (f2 * 1.0f)) / 0.2d)) * ((double) (guideToClickView.f69261f - f6))) + ((double) f6));
        } else {
            float f7 = guideToClickView.f69260e;
            f = (float) (((((d - 0.2d) * 1.0d) / 0.8d) * ((double) (guideToClickView.f69261f - f7))) + ((double) f7));
        }
        try {
            if (guideToClickView.getVisibility() == 0) {
                this.f68753a.setWaveAnimParams(new C18691o6(f4, f5, f));
                if (this.f68753a.getVisibility() != 0) {
                    this.f68753a.setVisibility(0);
                }
            }
        } catch (Throwable unused) {
        }
    }
}
