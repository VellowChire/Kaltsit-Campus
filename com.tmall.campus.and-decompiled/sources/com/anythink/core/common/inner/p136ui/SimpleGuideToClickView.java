package com.anythink.core.common.inner.p136ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.anythink.core.common.inner.p136ui.WaveAnimImageView;
import com.anythink.core.common.p202v.C5202p;

/* JADX INFO: loaded from: classes2.dex */
public class SimpleGuideToClickView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    WaveAnimImageView f14313a;

    /* JADX INFO: renamed from: b */
    WaveAnimImageView f14314b;

    /* JADX INFO: renamed from: c */
    ImageView f14315c;

    /* JADX INFO: renamed from: d */
    float f14316d;

    /* JADX INFO: renamed from: e */
    float f14317e;

    /* JADX INFO: renamed from: f */
    float f14318f;

    /* JADX INFO: renamed from: g */
    float f14319g;

    /* JADX INFO: renamed from: h */
    float f14320h;

    /* JADX INFO: renamed from: i */
    float f14321i;

    /* JADX INFO: renamed from: j */
    final int f14322j;

    /* JADX INFO: renamed from: k */
    final int f14323k;

    /* JADX INFO: renamed from: l */
    final float f14324l;

    /* JADX INFO: renamed from: m */
    ValueAnimator f14325m;

    /* JADX INFO: renamed from: n */
    ValueAnimator f14326n;

    /* JADX INFO: renamed from: o */
    ScaleAnimation f14327o;

    public SimpleGuideToClickView(Context context) {
        super(context);
        this.f14322j = 1000;
        this.f14323k = 200;
        this.f14324l = 0.71428573f;
    }

    public SimpleGuideToClickView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14322j = 1000;
        this.f14323k = 200;
        this.f14324l = 0.71428573f;
    }

    public SimpleGuideToClickView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f14322j = 1000;
        this.f14323k = 200;
        this.f14324l = 0.71428573f;
    }

    public void init(int i, int i2, int i3, int i4, int i5) {
        Context context = getContext();
        LayoutInflater.from(context).inflate(i, this);
        this.f14316d = 0.8f;
        this.f14317e = 0.05f;
        this.f14318f = i2;
        this.f14319g = i4;
        this.f14320h = i3;
        this.f14321i = i5;
        this.f14313a = (WaveAnimImageView) findViewById(C5202p.m14641a(context, "myoffer_wave_anim_image", "id"));
        this.f14314b = (WaveAnimImageView) findViewById(C5202p.m14641a(context, "myoffer_wave_anim_image2", "id"));
        this.f14325m = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f14326n = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f14315c = (ImageView) findViewById(C5202p.m14641a(context, "myoffer_guide_to_click_finger", "id"));
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.1f, 1.0f, 1.1f);
        this.f14327o = scaleAnimation;
        scaleAnimation.setRepeatMode(2);
        this.f14327o.setRepeatCount(-1);
        this.f14327o.setDuration(333L);
        setClipChildren(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f14315c != null) {
            startAnim(this.f14325m, this.f14313a, 0L);
            startAnim(this.f14326n, this.f14314b, 800L);
            this.f14315c.startAnimation(this.f14327o);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f14325m;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f14325m.removeAllUpdateListeners();
            this.f14325m.cancel();
        }
        ValueAnimator valueAnimator2 = this.f14326n;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
            this.f14326n.removeAllUpdateListeners();
            this.f14326n.cancel();
        }
        ScaleAnimation scaleAnimation = this.f14327o;
        if (scaleAnimation != null) {
            scaleAnimation.cancel();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m11180a() {
        if (this.f14315c != null) {
            startAnim(this.f14325m, this.f14313a, 0L);
            startAnim(this.f14326n, this.f14314b, 800L);
            this.f14315c.startAnimation(this.f14327o);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m11181b() {
        ValueAnimator valueAnimator = this.f14325m;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f14325m.removeAllUpdateListeners();
            this.f14325m.cancel();
        }
        ValueAnimator valueAnimator2 = this.f14326n;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
            this.f14326n.removeAllUpdateListeners();
            this.f14326n.cancel();
        }
        ScaleAnimation scaleAnimation = this.f14327o;
        if (scaleAnimation != null) {
            scaleAnimation.cancel();
        }
    }

    public void startAnim(ValueAnimator valueAnimator, final WaveAnimImageView waveAnimImageView, long j) {
        if (valueAnimator != null) {
            valueAnimator.setRepeatMode(1);
            valueAnimator.setRepeatCount(-1);
            valueAnimator.setDuration(1400L);
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.removeAllListeners();
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.anythink.core.common.inner.ui.SimpleGuideToClickView.1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    float f;
                    float fFloatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                    if (fFloatValue > 0.71428573f) {
                        waveAnimImageView.setVisibility(4);
                        return;
                    }
                    float f2 = fFloatValue / 0.71428573f;
                    SimpleGuideToClickView simpleGuideToClickView = SimpleGuideToClickView.this;
                    float f3 = simpleGuideToClickView.f14320h;
                    float f4 = ((simpleGuideToClickView.f14321i - f3) * f2) + f3;
                    float f5 = simpleGuideToClickView.f14318f + ((simpleGuideToClickView.f14319g - f3) * f2);
                    double d = f2;
                    if (d < 0.2d) {
                        float f6 = simpleGuideToClickView.f14316d;
                        f = (float) (((double) f6) + ((1.0d - (((double) (f2 * 1.0f)) / 0.2d)) * ((double) (simpleGuideToClickView.f14317e - f6))));
                    } else {
                        float f7 = simpleGuideToClickView.f14316d;
                        f = (float) (((double) f7) + ((((d - 0.2d) * 1.0d) / 0.8d) * ((double) (simpleGuideToClickView.f14317e - f7))));
                    }
                    try {
                        if (simpleGuideToClickView.getVisibility() == 0) {
                            waveAnimImageView.setWaveAnimParams(new WaveAnimImageView.C4773a(f4, f5, f));
                            if (waveAnimImageView.getVisibility() != 0) {
                                waveAnimImageView.setVisibility(0);
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
            });
            valueAnimator.setStartDelay(j);
            valueAnimator.start();
        }
    }
}
