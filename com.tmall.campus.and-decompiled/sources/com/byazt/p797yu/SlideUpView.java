package com.byazt.p797yu;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.byazt.p395gq.C8046dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p633ro.C9786a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p823zt.C11201y;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 151, 873})
public class SlideUpView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    public ImageView f50337a;

    /* JADX INFO: renamed from: dt */
    public TextView f50338dt;

    /* JADX INFO: renamed from: fo */
    public String f50339fo;

    /* JADX INFO: renamed from: g */
    public AnimatorSet f50340g;

    /* JADX INFO: renamed from: i */
    public TextView f50341i;

    /* JADX INFO: renamed from: mj */
    public AnimatorSet f50342mj;

    /* JADX INFO: renamed from: t */
    public ImageView f50343t;

    /* JADX INFO: renamed from: vf */
    public ImageView f50344vf;

    /* JADX INFO: renamed from: w */
    public AnimatorSet f50345w;

    /* JADX INFO: renamed from: y */
    public AnimatorSet f50346y;

    /* JADX INFO: renamed from: z */
    public int f50347z;

    public SlideUpView(Context context) {
        super(context);
        this.f50345w = new AnimatorSet();
        this.f50342mj = new AnimatorSet();
        this.f50346y = new AnimatorSet();
        this.f50340g = new AnimatorSet();
        this.f50347z = 100;
        mo53599vf(context);
    }

    public SlideUpView(Context context, String str) {
        super(context);
        this.f50345w = new AnimatorSet();
        this.f50342mj = new AnimatorSet();
        this.f50346y = new AnimatorSet();
        this.f50340g = new AnimatorSet();
        this.f50347z = 100;
        setClipChildren(false);
        this.f50339fo = str;
        mo53599vf(context);
    }

    /* JADX INFO: renamed from: vf */
    public void mo53599vf(Context context) {
        if (context == null) {
            context = C8046dt.getContext();
        }
        if ("5".equals(this.f50339fo)) {
            addView(C9786a.m47172w(context));
            this.f50347z = (int) (((double) this.f50347z) * 1.25d);
        } else {
            addView(C9786a.m47168i(context));
        }
        this.f50344vf = (ImageView) findViewById(2097610734);
        this.f50337a = (ImageView) findViewById(2097610735);
        this.f50338dt = (TextView) findViewById(2097610730);
        this.f50343t = (ImageView) findViewById(2097610733);
        this.f50341i = (TextView) findViewById(2097610731);
    }

    public AnimatorSet getSlideUpAnimatorSet() {
        return this.f50345w;
    }

    /* JADX INFO: renamed from: vf */
    public void mo53598vf() {
        m53700t();
        this.f50345w.start();
        this.f50345w.addListener(new AnimatorListenerAdapter() { // from class: com.byazt.yu.SlideUpView.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                SlideUpView.this.postDelayed(new Runnable() { // from class: com.byazt.yu.SlideUpView.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        SlideUpView.this.f50345w.start();
                    }
                }, 200L);
            }
        });
    }

    /* JADX INFO: renamed from: t */
    public void m53700t() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f50344vf, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f50344vf, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f50344vf, "translationY", 0.0f, C11201y.m54956vf(getContext(), -this.f50347z));
        objectAnimatorOfFloat3.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, (int) C11201y.m54956vf(getContext(), this.f50347z));
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.yu.SlideUpView.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (SlideUpView.this.f50343t != null) {
                    Integer num = (Integer) valueAnimator.getAnimatedValue();
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) SlideUpView.this.f50343t.getLayoutParams();
                    layoutParams.height = num.intValue();
                    SlideUpView.this.f50343t.setLayoutParams(layoutParams);
                }
            }
        });
        valueAnimatorOfInt.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.f50343t, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.f50343t, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.f50337a, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this.f50337a, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(this.f50337a, "scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(this.f50337a, "scaleY", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(this.f50337a, "translationY", 0.0f, C11201y.m54956vf(getContext(), -this.f50347z));
        objectAnimatorOfFloat10.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        this.f50342mj.setDuration(50L);
        this.f50340g.setDuration(1500L);
        this.f50346y.setDuration(50L);
        this.f50342mj.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat7, objectAnimatorOfFloat5);
        this.f50346y.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat6, objectAnimatorOfFloat8, objectAnimatorOfFloat9, objectAnimatorOfFloat4);
        this.f50340g.playTogether(objectAnimatorOfFloat3, valueAnimatorOfInt, objectAnimatorOfFloat10);
        this.f50345w.playSequentially(this.f50346y, this.f50340g, this.f50342mj);
    }

    /* JADX INFO: renamed from: a */
    public void mo53597a() {
        try {
            AnimatorSet animatorSet = this.f50345w;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = this.f50346y;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            AnimatorSet animatorSet3 = this.f50342mj;
            if (animatorSet3 != null) {
                animatorSet3.cancel();
            }
            AnimatorSet animatorSet4 = this.f50340g;
            if (animatorSet4 != null) {
                animatorSet4.cancel();
            }
        } catch (Exception e) {
            C8826qa.m41126t(e.getMessage());
        }
    }

    public void setGuideText(String str) {
        TextView textView = this.f50338dt;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public void setSlideText(String str) {
        if (this.f50341i != null) {
            if (TextUtils.isEmpty(str)) {
                this.f50341i.setText("");
            } else {
                this.f50341i.setText(str);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        mo53597a();
    }
}
