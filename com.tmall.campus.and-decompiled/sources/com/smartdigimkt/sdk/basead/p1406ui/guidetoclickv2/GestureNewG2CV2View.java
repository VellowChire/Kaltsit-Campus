package com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.smartdigimkt.p1310d2.C17706y;
import com.smartdigimkt.p1310d2.InterfaceC17669g0;
import com.smartdigimkt.p1423v3.AbstractC19107d;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class GestureNewG2CV2View extends BaseG2CV2View {

    /* JADX INFO: renamed from: h */
    public ImageView f69710h;

    /* JADX INFO: renamed from: i */
    public ImageView f69711i;

    /* JADX INFO: renamed from: j */
    public TextView f69712j;

    /* JADX INFO: renamed from: k */
    public AnimatorSet f69713k;

    /* JADX INFO: renamed from: l */
    public int f69714l;

    /* JADX INFO: renamed from: m */
    public int f69715m;

    /* JADX INFO: renamed from: n */
    public float f69716n;

    /* JADX INFO: renamed from: o */
    public float f69717o;

    /* JADX INFO: renamed from: p */
    public int f69718p;

    /* JADX INFO: renamed from: q */
    public InterfaceC17669g0 f69719q;

    /* JADX INFO: renamed from: r */
    public int f69720r;

    public GestureNewG2CV2View(Context context) {
        super(context);
        this.f69720r = -1;
    }

    /* JADX INFO: renamed from: b */
    public final void m77825b() {
        AnimatorSet animatorSet = this.f69713k;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.f69713k = null;
        }
        if (this.f69713k == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f69710h, "translationX", this.f69714l, -r5);
            objectAnimatorOfFloat.setDuration(1000L);
            objectAnimatorOfFloat.setRepeatCount(-1);
            objectAnimatorOfFloat.setRepeatMode(2);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f69710h, "translationY", 0.0f, (-this.f69715m) / 2, 0.0f);
            objectAnimatorOfFloat2.setDuration(1000L);
            objectAnimatorOfFloat2.setRepeatCount(-1);
            objectAnimatorOfFloat2.setRepeatMode(2);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.f69713k = animatorSet2;
            animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            this.f69713k.start();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public final void initView(int i, int i2) {
        LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_v2_gesture_v2", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        this.f69718p = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        this.f69710h = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_slide_finger", "id"));
        this.f69711i = (ImageView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_white_line", "id"));
        this.f69712j = (TextView) findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_g2c_slide_hint", "id"));
        this.f69714l = AbstractC19247k.m78321a(getContext(), 32.0f);
        this.f69715m = AbstractC19247k.m78321a(getContext(), 10.0f);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        InterfaceC17669g0 interfaceC17669g0;
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        while (true) {
            if (parent.getParent() == null) {
                interfaceC17669g0 = null;
                break;
            } else {
                if (parent instanceof InterfaceC17669g0) {
                    interfaceC17669g0 = (InterfaceC17669g0) parent;
                    break;
                }
                parent = parent.getParent();
            }
        }
        this.f69719q = interfaceC17669g0;
        if (interfaceC17669g0 != null) {
            interfaceC17669g0.setCallback(new C17706y(this));
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC17669g0 interfaceC17669g0 = this.f69719q;
        if (interfaceC17669g0 != null) {
            interfaceC17669g0.setCallback(null);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float f = 50;
        if (getMeasuredWidth() < AbstractC19247k.m78321a(getContext(), f)) {
            m77821a();
            return;
        }
        int measuredHeight = getMeasuredHeight();
        if (measuredHeight < AbstractC19247k.m78321a(getContext(), f)) {
            m77821a();
            return;
        }
        if (measuredHeight >= AbstractC19247k.m78321a(getContext(), f) && measuredHeight < AbstractC19247k.m78321a(getContext(), 80.0f)) {
            if (this.f69720r == 12) {
                return;
            }
            this.f69720r = 12;
            this.f69714l = AbstractC19247k.m78321a(getContext(), 18.0f);
            this.f69715m = AbstractC19247k.m78321a(getContext(), 6.0f);
            ImageView imageView = this.f69711i;
            if (imageView != null) {
                AbstractC19107d.m78049a(AbstractC19247k.m78321a(getContext(), 118.0f), AbstractC19247k.m78321a(getContext(), 21.0f), imageView);
            }
            ImageView imageView2 = this.f69710h;
            if (imageView2 != null) {
                AbstractC19107d.m78049a(AbstractC19247k.m78321a(getContext(), 18.0f), AbstractC19247k.m78321a(getContext(), 19.0f), imageView2);
            }
            TextView textView = this.f69712j;
            if (textView != null) {
                textView.setVisibility(8);
            }
            m77825b();
            return;
        }
        if (measuredHeight < AbstractC19247k.m78321a(getContext(), 80.0f) || measuredHeight > AbstractC19247k.m78321a(getContext(), 110.0f)) {
            if (this.f69720r == 10) {
                return;
            }
            this.f69720r = 10;
            TextView textView2 = this.f69712j;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            m77825b();
            return;
        }
        if (this.f69720r == 11) {
            return;
        }
        this.f69720r = 11;
        this.f69714l = AbstractC19247k.m78321a(getContext(), 22.0f);
        this.f69715m = AbstractC19247k.m78321a(getContext(), 6.0f);
        ImageView imageView3 = this.f69711i;
        if (imageView3 != null) {
            AbstractC19107d.m78049a(AbstractC19247k.m78321a(getContext(), 142.0f), AbstractC19247k.m78321a(getContext(), 24.0f), imageView3);
        }
        ImageView imageView4 = this.f69710h;
        if (imageView4 != null) {
            AbstractC19107d.m78049a(AbstractC19247k.m78321a(getContext(), 22.0f), AbstractC19247k.m78321a(getContext(), 24.0f), imageView4);
        }
        TextView textView3 = this.f69712j;
        if (textView3 != null) {
            textView3.setVisibility(0);
            if (this.f69712j.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f69712j.getLayoutParams();
                layoutParams.topMargin = AbstractC19247k.m78321a(getContext(), 2.0f);
                this.f69712j.setLayoutParams(layoutParams);
            }
        }
        m77825b();
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public final void pauseAnim() {
        AnimatorSet animatorSet = this.f69713k;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public void release() {
        super.release();
        AnimatorSet animatorSet = this.f69713k;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.BaseG2CV2View
    public final void resumeAnim() {
        AnimatorSet animatorSet = this.f69713k;
        if (animatorSet != null) {
            animatorSet.start();
        }
    }
}
