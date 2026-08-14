package com.smartdigimkt.sdk.basead.p1406ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.smartdigimkt.p1396r1.C18610e5;
import com.smartdigimkt.p1442y4.AbstractC19247k;

/* JADX INFO: loaded from: classes6.dex */
public class SimpleGuideToClickView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    public WaveAnimImageView f69411a;

    /* JADX INFO: renamed from: b */
    public WaveAnimImageView f69412b;

    /* JADX INFO: renamed from: c */
    public ImageView f69413c;

    /* JADX INFO: renamed from: d */
    public float f69414d;

    /* JADX INFO: renamed from: e */
    public float f69415e;

    /* JADX INFO: renamed from: f */
    public float f69416f;

    /* JADX INFO: renamed from: g */
    public float f69417g;

    /* JADX INFO: renamed from: h */
    public float f69418h;

    /* JADX INFO: renamed from: i */
    public float f69419i;

    /* JADX INFO: renamed from: j */
    public ValueAnimator f69420j;

    /* JADX INFO: renamed from: k */
    public ValueAnimator f69421k;

    /* JADX INFO: renamed from: l */
    public ScaleAnimation f69422l;

    public SimpleGuideToClickView(Context context) {
        super(context);
    }

    public void init(int i, int i2, int i3, int i4, int i5) {
        Context context = getContext();
        LayoutInflater.from(context).inflate(i, this);
        this.f69414d = 0.8f;
        this.f69415e = 0.05f;
        this.f69416f = i2;
        this.f69417g = i4;
        this.f69418h = i3;
        this.f69419i = i5;
        this.f69411a = (WaveAnimImageView) findViewById(AbstractC19247k.m78322a(context, "myoffer_wave_anim_image", "id"));
        this.f69412b = (WaveAnimImageView) findViewById(AbstractC19247k.m78322a(context, "myoffer_wave_anim_image2", "id"));
        this.f69420j = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f69421k = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f69413c = (ImageView) findViewById(AbstractC19247k.m78322a(context, "myoffer_guide_to_click_finger", "id"));
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.1f, 1.0f, 1.1f);
        this.f69422l = scaleAnimation;
        scaleAnimation.setRepeatMode(2);
        this.f69422l.setRepeatCount(-1);
        this.f69422l.setDuration(333L);
        setClipChildren(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f69413c != null) {
            startAnim(this.f69420j, this.f69411a, 0L);
            startAnim(this.f69421k, this.f69412b, 800L);
            this.f69413c.startAnimation(this.f69422l);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f69420j;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f69420j.removeAllUpdateListeners();
            this.f69420j.cancel();
        }
        ValueAnimator valueAnimator2 = this.f69421k;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
            this.f69421k.removeAllUpdateListeners();
            this.f69421k.cancel();
        }
        ScaleAnimation scaleAnimation = this.f69422l;
        if (scaleAnimation != null) {
            scaleAnimation.cancel();
        }
    }

    public void startAnim(ValueAnimator valueAnimator, WaveAnimImageView waveAnimImageView, long j) {
        if (valueAnimator != null) {
            valueAnimator.setRepeatMode(1);
            valueAnimator.setRepeatCount(-1);
            valueAnimator.setDuration(1400L);
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.removeAllListeners();
            valueAnimator.addUpdateListener(new C18610e5(this, waveAnimImageView));
            valueAnimator.setStartDelay(j);
            valueAnimator.start();
        }
    }

    public SimpleGuideToClickView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SimpleGuideToClickView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
