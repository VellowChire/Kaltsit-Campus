package com.smartdigimkt.sdk.basead.p1406ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.animation.ScaleAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.anythink.core.common.p114a.C4522b;
import com.smartdigimkt.p1383p1.C18444d;
import com.smartdigimkt.p1385p3.C18480o;
import com.smartdigimkt.p1396r1.C18751x2;
import com.smartdigimkt.p1396r1.C18758y2;
import com.smartdigimkt.p1419v.AbstractC19048a0;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class GuideToClickView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    public WaveAnimImageView f69256a;

    /* JADX INFO: renamed from: b */
    public WaveAnimImageView f69257b;

    /* JADX INFO: renamed from: c */
    public ImageView f69258c;

    /* JADX INFO: renamed from: d */
    public TextView f69259d;

    /* JADX INFO: renamed from: e */
    public float f69260e;

    /* JADX INFO: renamed from: f */
    public float f69261f;

    /* JADX INFO: renamed from: g */
    public float f69262g;

    /* JADX INFO: renamed from: h */
    public float f69263h;

    /* JADX INFO: renamed from: i */
    public float f69264i;

    /* JADX INFO: renamed from: j */
    public float f69265j;

    /* JADX INFO: renamed from: k */
    public ValueAnimator f69266k;

    /* JADX INFO: renamed from: l */
    public ValueAnimator f69267l;

    /* JADX INFO: renamed from: m */
    public ScaleAnimation f69268m;

    public GuideToClickView(Context context) {
        super(context);
        m77788a(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m77788a(Context context) {
        LayoutInflater.from(context).inflate(AbstractC19247k.m78322a(context, "myoffer_guide_to_click", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        setBackgroundColor(Color.parseColor("#66000000"));
        this.f69260e = 0.8f;
        this.f69261f = 0.05f;
        this.f69262g = AbstractC19247k.m78321a(context, 4.0f);
        this.f69263h = (int) ((context.getResources().getDisplayMetrics().density * 18.0f) + 0.5f);
        this.f69264i = (int) ((context.getResources().getDisplayMetrics().density * 2.0f) + 0.5f);
        this.f69265j = (int) ((context.getResources().getDisplayMetrics().density * 40.0f) + 0.5f);
        this.f69256a = (WaveAnimImageView) findViewById(AbstractC19247k.m78322a(context, "myoffer_wave_anim_image", "id"));
        this.f69257b = (WaveAnimImageView) findViewById(AbstractC19247k.m78322a(context, "myoffer_wave_anim_image2", "id"));
        this.f69266k = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f69267l = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f69258c = (ImageView) findViewById(AbstractC19247k.m78322a(context, "myoffer_guide_to_click_finger", "id"));
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.1f, 1.0f, 1.1f);
        this.f69268m = scaleAnimation;
        scaleAnimation.setRepeatMode(2);
        this.f69268m.setRepeatCount(-1);
        this.f69268m.setDuration(333L);
        this.f69259d = (TextView) findViewById(AbstractC19247k.m78322a(context, "myoffer_guide_to_click_hint", "id"));
        String strM77413b = C18444d.m77410a().m77413b(C4522b.d.f10995i);
        if (TextUtils.isEmpty(strM77413b)) {
            return;
        }
        AbstractC19048a0.m77961a().m77460a(new C18480o(3, strM77413b), -1, -1, new C18751x2(this));
    }

    public void hideBackground() {
        setBackgroundColor(0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        startAnim(this.f69266k, this.f69256a, 0L);
        startAnim(this.f69267l, this.f69257b, 800L);
        this.f69258c.startAnimation(this.f69268m);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f69266k;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.f69267l;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ScaleAnimation scaleAnimation = this.f69268m;
        if (scaleAnimation != null) {
            scaleAnimation.cancel();
        }
    }

    public void setFingerImageResource(Bitmap bitmap) {
        ImageView imageView = this.f69258c;
        if (imageView == null || bitmap == null) {
            return;
        }
        imageView.setImageBitmap(bitmap);
    }

    public void setFingerViewMode(int i) {
        int iM78321a;
        int iM78321a2;
        hideBackground();
        AbstractC19247k.m78321a(getContext(), 200.0f);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f69256a.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f69257b.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) this.f69258c.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.f69259d.getLayoutParams();
        switch (i) {
            case 501:
            case TypedValues.PositionType.TYPE_PERCENT_Y /* 507 */:
                layoutParams.addRule(14);
                layoutParams.addRule(13, 0);
                this.f69256a.setLayoutParams(layoutParams);
                layoutParams2.addRule(14);
                layoutParams2.addRule(13, 0);
                this.f69257b.setLayoutParams(layoutParams2);
                break;
            case 502:
            case 503:
                if (i == 502) {
                    iM78321a = AbstractC19247k.m78321a(getContext(), 100.0f);
                    this.f69259d.setTextSize(1, 14.0f);
                    this.f69263h = AbstractC19247k.m78321a(getContext(), 12.0f);
                    this.f69265j = AbstractC19247k.m78321a(getContext(), 30.0f);
                } else {
                    iM78321a = AbstractC19247k.m78321a(getContext(), 160.0f);
                    this.f69259d.setTextSize(1, 16.0f);
                }
                layoutParams.width = iM78321a;
                layoutParams.height = iM78321a;
                layoutParams.addRule(14);
                layoutParams.addRule(13, 0);
                layoutParams2.width = iM78321a;
                layoutParams2.height = iM78321a;
                layoutParams2.addRule(14);
                layoutParams2.addRule(13, 0);
                int i2 = iM78321a / 2;
                layoutParams3.width = i2;
                layoutParams3.height = (int) ((((double) iM78321a) / 2.0d) * 1.1d);
                layoutParams3.setMargins(i2, i2, 0, 0);
                break;
            case 504:
            case 505:
            case 506:
                if (i == 505 || i == 504) {
                    iM78321a2 = AbstractC19247k.m78321a(getContext(), 50.0f);
                    this.f69263h = AbstractC19247k.m78321a(getContext(), 6.0f);
                    this.f69265j = AbstractC19247k.m78321a(getContext(), 18.0f);
                } else {
                    iM78321a2 = AbstractC19247k.m78321a(getContext(), 120.0f);
                    this.f69263h = AbstractC19247k.m78321a(getContext(), 8.0f);
                    this.f69265j = AbstractC19247k.m78321a(getContext(), 24.0f);
                }
                layoutParams.width = iM78321a2;
                layoutParams.height = iM78321a2;
                layoutParams.addRule(15);
                layoutParams.addRule(13, 0);
                this.f69256a.setLayoutParams(layoutParams);
                layoutParams2.width = iM78321a2;
                layoutParams2.height = iM78321a2;
                layoutParams2.addRule(15);
                layoutParams2.addRule(13, 0);
                this.f69257b.setLayoutParams(layoutParams2);
                int i3 = iM78321a2 / 2;
                layoutParams3.width = i3;
                layoutParams3.height = (int) ((((double) iM78321a2) / 2.0d) * 1.1d);
                layoutParams3.setMargins(i3, i3, 0, 0);
                this.f69258c.setLayoutParams(layoutParams3);
                layoutParams4.addRule(14, 0);
                layoutParams4.addRule(3, 0);
                layoutParams4.addRule(15);
                layoutParams4.addRule(1, this.f69256a.getId());
                layoutParams4.setMargins(AbstractC19247k.m78321a(getContext(), 6.0f), 0, AbstractC19247k.m78321a(getContext(), 10.0f), 0);
                this.f69259d.setLayoutParams(layoutParams4);
                this.f69259d.setTextSize(1, 12.0f);
                break;
        }
    }

    public void startAnim(ValueAnimator valueAnimator, WaveAnimImageView waveAnimImageView, long j) {
        if (valueAnimator != null) {
            valueAnimator.setRepeatMode(1);
            valueAnimator.setRepeatCount(-1);
            valueAnimator.setDuration(1400L);
            valueAnimator.removeAllUpdateListeners();
            valueAnimator.removeAllListeners();
            valueAnimator.addUpdateListener(new C18758y2(this, waveAnimImageView));
            valueAnimator.setStartDelay(j);
            valueAnimator.start();
        }
    }

    public GuideToClickView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m77788a(context);
    }

    public GuideToClickView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m77788a(context);
    }
}
