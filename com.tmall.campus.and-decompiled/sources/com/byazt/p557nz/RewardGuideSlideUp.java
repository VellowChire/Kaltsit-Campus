package com.byazt.p557nz;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.byazt.ivl.C8460w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_ATLAS_ENC_UNKNOWN_ERROR, 1100})
public class RewardGuideSlideUp extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    public ImageView f41081a;

    /* JADX INFO: renamed from: dt */
    public AnimatorSet f41082dt;

    /* JADX INFO: renamed from: i */
    public final AnimatorSet f41083i;

    /* JADX INFO: renamed from: mj */
    public final AnimatorSet f41084mj;

    /* JADX INFO: renamed from: t */
    public ImageView f41085t;

    /* JADX INFO: renamed from: vf */
    public ImageView f41086vf;

    /* JADX INFO: renamed from: w */
    public final AnimatorSet f41087w;

    public RewardGuideSlideUp(Context context) {
        super(context);
        this.f41083i = new AnimatorSet();
        this.f41087w = new AnimatorSet();
        this.f41084mj = new AnimatorSet();
        m43689vf(context);
    }

    /* JADX INFO: renamed from: vf */
    private void m43689vf(Context context) {
        if (context == null) {
            context = C9390c.getContext();
        }
        addView(C8460w.m38741z(context));
        this.f41086vf = (ImageView) findViewById(2114387644);
        this.f41081a = (ImageView) findViewById(2114387939);
        this.f41085t = (ImageView) findViewById(2114387639);
    }

    /* JADX INFO: renamed from: vf */
    public void m43691vf() {
        this.f41082dt = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f41086vf, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f41086vf, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f41086vf, "translationY", 0.0f, C11112ab.m54256t(getContext(), -110.0f));
        objectAnimatorOfFloat3.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, C11112ab.m54256t(getContext(), 110.0f));
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.nz.RewardGuideSlideUp.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Integer num = (Integer) valueAnimator.getAnimatedValue();
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) RewardGuideSlideUp.this.f41081a.getLayoutParams();
                layoutParams.height = num.intValue();
                RewardGuideSlideUp.this.f41081a.setLayoutParams(layoutParams);
            }
        });
        valueAnimatorOfInt.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.f41081a, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.f41081a, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.f41085t, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this.f41085t, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(this.f41085t, "scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(this.f41085t, "scaleY", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(this.f41085t, "translationY", 0.0f, C11112ab.m54256t(getContext(), -110.0f));
        objectAnimatorOfFloat10.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        this.f41083i.setDuration(50L);
        this.f41084mj.setDuration(C3774b.f5560a);
        this.f41087w.setDuration(50L);
        this.f41083i.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat7, objectAnimatorOfFloat5);
        this.f41087w.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat6, objectAnimatorOfFloat8, objectAnimatorOfFloat9, objectAnimatorOfFloat4);
        this.f41084mj.playTogether(objectAnimatorOfFloat3, valueAnimatorOfInt, objectAnimatorOfFloat10);
        this.f41082dt.playSequentially(this.f41087w, this.f41084mj, this.f41083i);
    }

    public AnimatorSet getSlideUpAnimatorSet() {
        return this.f41082dt;
    }

    /* JADX INFO: renamed from: a */
    public void m43690a() {
        try {
            AnimatorSet animatorSet = this.f41082dt;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.f41087w;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            AnimatorSet animatorSet3 = this.f41083i;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            AnimatorSet animatorSet4 = this.f41084mj;
            if (animatorSet4 != null) {
                animatorSet4.cancel();
            }
        } catch (Throwable th) {
            C8826qa.m41126t(th.getMessage());
        }
    }
}
