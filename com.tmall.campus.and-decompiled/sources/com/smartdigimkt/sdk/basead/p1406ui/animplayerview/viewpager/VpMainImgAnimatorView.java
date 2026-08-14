package com.smartdigimkt.sdk.basead.p1406ui.animplayerview.viewpager;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1415u1.InterfaceC19013m;
import com.smartdigimkt.p1433x1.C19194c;
import com.smartdigimkt.p1433x1.C19195d;
import com.smartdigimkt.p1433x1.HandlerC19192a;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.WrapRoundImageView;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class VpMainImgAnimatorView extends RelativeLayout implements InterfaceC19013m {

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ int f69606l = 0;

    /* JADX INFO: renamed from: a */
    public WrapRoundImageView f69607a;

    /* JADX INFO: renamed from: b */
    public WrapRoundImageView f69608b;

    /* JADX INFO: renamed from: c */
    public CircleIndicatorView f69609c;

    /* JADX INFO: renamed from: d */
    public CircleIndicatorView f69610d;

    /* JADX INFO: renamed from: e */
    public int f69611e;

    /* JADX INFO: renamed from: f */
    public float f69612f;

    /* JADX INFO: renamed from: g */
    public float f69613g;

    /* JADX INFO: renamed from: h */
    public final HandlerC19192a f69614h;

    /* JADX INFO: renamed from: i */
    public ObjectAnimator f69615i;

    /* JADX INFO: renamed from: j */
    public ObjectAnimator f69616j;

    /* JADX INFO: renamed from: k */
    public AnimatorSet f69617k;

    public VpMainImgAnimatorView(Context context) {
        this(context, null);
    }

    /* JADX INFO: renamed from: a */
    public final void m77816a() {
        WrapRoundImageView wrapRoundImageView = this.f69607a;
        float translationX = wrapRoundImageView.getTranslationX();
        float f = this.f69612f;
        if (translationX != f) {
            f = this.f69613g;
        }
        float translationX2 = wrapRoundImageView.getTranslationX();
        float f2 = this.f69612f;
        if (translationX2 == f2) {
            f2 = -this.f69613g;
        }
        float[] fArr = {f, f2};
        WrapRoundImageView wrapRoundImageView2 = this.f69608b;
        float translationX3 = wrapRoundImageView2.getTranslationX();
        float f3 = this.f69612f;
        if (translationX3 != f3) {
            f3 = this.f69613g;
        }
        float translationX4 = wrapRoundImageView2.getTranslationX();
        float f4 = this.f69612f;
        if (translationX4 == f4) {
            f4 = -this.f69613g;
        }
        float[] fArr2 = {f3, f4};
        ObjectAnimator objectAnimator = this.f69615i;
        WrapRoundImageView wrapRoundImageView3 = this.f69607a;
        float f5 = fArr[0];
        float f6 = fArr[1];
        if (objectAnimator == null) {
            objectAnimator = new ObjectAnimator();
            objectAnimator.setPropertyName("translationX");
            objectAnimator.addListener(new C19195d(this, wrapRoundImageView3));
        }
        objectAnimator.setTarget(wrapRoundImageView3);
        objectAnimator.setFloatValues(f5, f6);
        this.f69615i = objectAnimator;
        ObjectAnimator objectAnimator2 = this.f69616j;
        WrapRoundImageView wrapRoundImageView4 = this.f69608b;
        float f7 = fArr2[0];
        float f8 = fArr2[1];
        if (objectAnimator2 == null) {
            objectAnimator2 = new ObjectAnimator();
            objectAnimator2.setPropertyName("translationX");
            objectAnimator2.addListener(new C19195d(this, wrapRoundImageView4));
        }
        objectAnimator2.setTarget(wrapRoundImageView4);
        objectAnimator2.setFloatValues(f7, f8);
        this.f69616j = objectAnimator2;
        if (this.f69617k == null) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f69617k = animatorSet;
            animatorSet.playTogether(this.f69615i, this.f69616j);
            this.f69617k.setDuration(500L);
            this.f69617k.setInterpolator(new AccelerateDecelerateInterpolator());
            this.f69617k.addListener(new C19194c(this));
        }
        this.f69617k.start();
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19013m
    public void addMainView(Bitmap bitmap, WrapRoundImageView... wrapRoundImageViewArr) {
        if (wrapRoundImageViewArr == null || bitmap == null || wrapRoundImageViewArr.length < 2) {
            return;
        }
        removeAllViews();
        this.f69607a = wrapRoundImageViewArr[0];
        this.f69608b = wrapRoundImageViewArr[1];
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        layoutParams2.addRule(13);
        this.f69607a.setLayoutParams(layoutParams);
        this.f69608b.setLayoutParams(layoutParams2);
        addView(this.f69607a);
        addView(this.f69608b);
        int i = getContext().getResources().getDisplayMetrics().widthPixels;
        int i2 = getContext().getResources().getDisplayMetrics().heightPixels;
        this.f69607a.setBitmapAndResize(bitmap, i, i2);
        this.f69608b.setBitmapAndResize(bitmap, i, i2);
        ViewGroup.LayoutParams layoutParams3 = this.f69607a.getLayoutParams();
        this.f69611e = layoutParams3.width;
        int i3 = layoutParams3.height;
        ViewGroup.LayoutParams layoutParams4 = getLayoutParams();
        layoutParams4.width = this.f69611e;
        layoutParams4.height = i3;
        setLayoutParams(layoutParams4);
        float translationX = this.f69607a.getTranslationX();
        this.f69612f = translationX;
        float f = translationX + this.f69611e;
        this.f69613g = f;
        this.f69608b.setTranslationX(f);
        this.f69609c = new CircleIndicatorView(getContext());
        this.f69610d = new CircleIndicatorView(getContext());
        int iM78321a = AbstractC19247k.m78321a(getContext(), 8.0f);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(iM78321a, iM78321a);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(iM78321a, iM78321a);
        layoutParams6.leftMargin = AbstractC19247k.m78321a(getContext(), 4.0f);
        linearLayout.addView(this.f69609c, layoutParams5);
        linearLayout.addView(this.f69610d, layoutParams6);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(12);
        layoutParams7.addRule(14);
        layoutParams7.bottomMargin = AbstractC19247k.m78321a(getContext(), 3.0f);
        addView(linearLayout, layoutParams7);
        m77817b();
    }

    /* JADX INFO: renamed from: b */
    public final void m77817b() {
        WrapRoundImageView wrapRoundImageView;
        if (this.f69609c == null || this.f69610d == null || (wrapRoundImageView = this.f69607a) == null) {
            return;
        }
        if (wrapRoundImageView.getTranslationX() == this.f69612f) {
            this.f69609c.setSelectStatus(true);
            this.f69610d.setSelectStatus(false);
        } else {
            this.f69609c.setSelectStatus(false);
            this.f69610d.setSelectStatus(true);
        }
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19012l
    public void pause() {
        AnimatorSet animatorSet = this.f69617k;
        if (animatorSet != null) {
            animatorSet.pause();
        }
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19013m
    public void release() {
        stop();
    }

    public void resume() {
        AnimatorSet animatorSet = this.f69617k;
        if (animatorSet != null) {
            animatorSet.resume();
            return;
        }
        HandlerC19192a handlerC19192a = this.f69614h;
        if (handlerC19192a != null) {
            handlerC19192a.removeMessages(100);
            this.f69614h.sendEmptyMessageDelayed(100, 1500L);
        }
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19012l
    public void setBitmapResources(List<Bitmap> list) {
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19012l
    public void start() {
        if (this.f69617k != null) {
            resume();
            return;
        }
        HandlerC19192a handlerC19192a = this.f69614h;
        if (handlerC19192a != null) {
            handlerC19192a.sendEmptyMessageDelayed(100, 1500L);
        }
    }

    @Override // com.smartdigimkt.p1415u1.InterfaceC19012l
    public void stop() {
        HandlerC19192a handlerC19192a = this.f69614h;
        if (handlerC19192a != null) {
            handlerC19192a.removeMessages(100);
        }
        ObjectAnimator objectAnimator = this.f69615i;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
            this.f69615i = null;
        }
        ObjectAnimator objectAnimator2 = this.f69616j;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllListeners();
            this.f69616j = null;
        }
        AnimatorSet animatorSet = this.f69617k;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.f69617k.cancel();
            this.f69617k = null;
        }
    }

    public VpMainImgAnimatorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public VpMainImgAnimatorView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f69614h = new HandlerC19192a(this, Looper.getMainLooper());
    }
}
