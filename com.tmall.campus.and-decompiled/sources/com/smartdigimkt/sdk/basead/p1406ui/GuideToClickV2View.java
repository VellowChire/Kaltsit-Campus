package com.smartdigimkt.sdk.basead.p1406ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.smartdigimkt.p1396r1.C18744w2;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class GuideToClickV2View extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    public WaveAnimImageView f69243a;

    /* JADX INFO: renamed from: b */
    public WaveAnimImageView f69244b;

    /* JADX INFO: renamed from: c */
    public ImageView f69245c;

    /* JADX INFO: renamed from: d */
    public TextView f69246d;

    /* JADX INFO: renamed from: e */
    public float f69247e;

    /* JADX INFO: renamed from: f */
    public float f69248f;

    /* JADX INFO: renamed from: g */
    public float f69249g;

    /* JADX INFO: renamed from: h */
    public float f69250h;

    /* JADX INFO: renamed from: i */
    public float f69251i;

    /* JADX INFO: renamed from: j */
    public float f69252j;

    /* JADX INFO: renamed from: k */
    public ValueAnimator f69253k;

    /* JADX INFO: renamed from: l */
    public ValueAnimator f69254l;

    /* JADX INFO: renamed from: m */
    public ScaleAnimation f69255m;

    public GuideToClickV2View(Context context) {
        super(context);
        m77787a(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m77787a(Context context) {
        LayoutInflater.from(context).inflate(AbstractC19247k.m78322a(context, "myoffer_guide_to_click_v2", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        setBackgroundColor(Color.parseColor("#66000000"));
        this.f69247e = 0.8f;
        this.f69248f = 0.05f;
        this.f69249g = AbstractC19247k.m78321a(context, 4.0f);
        this.f69250h = (int) ((context.getResources().getDisplayMetrics().density * 8.0f) + 0.5f);
        this.f69251i = (int) ((context.getResources().getDisplayMetrics().density * 2.0f) + 0.5f);
        this.f69252j = (int) ((context.getResources().getDisplayMetrics().density * 30.0f) + 0.5f);
        this.f69243a = (WaveAnimImageView) findViewById(AbstractC19247k.m78322a(context, "myoffer_wave_anim_image", "id"));
        this.f69244b = (WaveAnimImageView) findViewById(AbstractC19247k.m78322a(context, "myoffer_wave_anim_image2", "id"));
        this.f69253k = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f69254l = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f69245c = (ImageView) findViewById(AbstractC19247k.m78322a(context, "myoffer_guide_to_click_finger", "id"));
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.1f, 1.0f, 1.1f);
        this.f69255m = scaleAnimation;
        scaleAnimation.setRepeatMode(2);
        this.f69255m.setRepeatCount(-1);
        this.f69255m.setDuration(333L);
        this.f69246d = (TextView) findViewById(AbstractC19247k.m78322a(context, "myoffer_guide_to_click_hint", "id"));
    }

    public void hideBackground() {
        setBackgroundColor(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        startAnim(this.f69253k, this.f69243a, 0L);
        startAnim(this.f69254l, this.f69244b, 800L);
        this.f69245c.startAnimation(this.f69255m);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f69253k;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f69253k.removeAllUpdateListeners();
            this.f69253k.cancel();
        }
        ValueAnimator valueAnimator2 = this.f69254l;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
            this.f69254l.removeAllUpdateListeners();
            this.f69254l.cancel();
        }
        ScaleAnimation scaleAnimation = this.f69255m;
        if (scaleAnimation != null) {
            scaleAnimation.cancel();
        }
    }

    public void setFingerImageResource(Bitmap bitmap) {
        ImageView imageView = this.f69245c;
        if (imageView == null || bitmap == null) {
            return;
        }
        imageView.setImageBitmap(bitmap);
    }

    public void setFingerViewType(int i) {
        int iM78321a = AbstractC19247k.m78321a(getContext(), 84.0f);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f69243a.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f69244b.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.f69245c.getLayoutParams();
        if (i != 2) {
            if (i == 4 || i == 5 || i == 6) {
                int i2 = (int) (((double) iM78321a) * 0.5d);
                this.f69249g = AbstractC19247k.m78321a(getContext(), 2.0f);
                this.f69250h = AbstractC19247k.m78321a(getContext(), 4.0f);
                this.f69252j = AbstractC19247k.m78321a(getContext(), 8.0f);
                layoutParams.width = i2;
                layoutParams.height = i2;
                this.f69243a.setLayoutParams(layoutParams);
                layoutParams2.width = i2;
                layoutParams2.height = i2;
                this.f69244b.setLayoutParams(layoutParams2);
                layoutParams3.width = i2 / 3;
                layoutParams3.height = (int) ((((double) i2) / 3.0d) * 1.1d);
                int i3 = i2 / 2;
                layoutParams3.setMargins(i3, i3, 0, 0);
                this.f69245c.setLayoutParams(layoutParams3);
                this.f69246d.setVisibility(8);
                return;
            }
            return;
        }
        int i4 = (int) (((double) iM78321a) * 0.7d);
        this.f69249g = AbstractC19247k.m78321a(getContext(), 4.0f);
        this.f69250h = AbstractC19247k.m78321a(getContext(), 4.0f);
        this.f69252j = AbstractC19247k.m78321a(getContext(), 14.0f);
        layoutParams.width = i4;
        layoutParams.height = i4;
        this.f69243a.setLayoutParams(layoutParams);
        layoutParams2.width = i4;
        layoutParams2.height = i4;
        this.f69244b.setLayoutParams(layoutParams2);
        int i5 = i4 / 2;
        layoutParams3.width = i5;
        layoutParams3.height = (int) ((((double) i4) / 2.0d) * 1.1d);
        layoutParams3.setMargins((int) (((double) i5) * 0.9d), i5, 0, 0);
        this.f69245c.setLayoutParams(layoutParams3);
        this.f69246d.setVisibility(0);
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.f69246d.getLayoutParams();
        layoutParams4.topMargin = AbstractC19247k.m78321a(getContext(), 6.0f);
        this.f69246d.setLayoutParams(layoutParams4);
        this.f69246d.setTextSize(1, 14.0f);
    }

    public void startAnim(ValueAnimator valueAnimator, WaveAnimImageView waveAnimImageView, long j) {
        if (valueAnimator != null) {
            valueAnimator.setRepeatMode(1);
            valueAnimator.setRepeatCount(-1);
            valueAnimator.setDuration(1400L);
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.removeAllListeners();
            valueAnimator.addUpdateListener(new C18744w2(this, waveAnimImageView));
            valueAnimator.setStartDelay(j);
            valueAnimator.start();
        }
    }

    public GuideToClickV2View(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m77787a(context);
    }

    public GuideToClickV2View(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m77787a(context);
    }
}
