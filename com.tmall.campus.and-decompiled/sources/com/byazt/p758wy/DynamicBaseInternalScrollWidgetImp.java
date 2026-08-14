package com.byazt.p758wy;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.byazt.p265ar.C7047y;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 65, 1880})
public class DynamicBaseInternalScrollWidgetImp extends DynamicBaseWidgetImp implements InterfaceC10625i {

    /* JADX INFO: renamed from: a */
    public ObjectAnimator f48189a;

    /* JADX INFO: renamed from: c */
    public int f48190c;

    /* JADX INFO: renamed from: cp */
    public Runnable f48191cp;

    /* JADX INFO: renamed from: ot */
    public boolean f48192ot;

    /* JADX INFO: renamed from: vf */
    public ObjectAnimator f48193vf;

    public DynamicBaseInternalScrollWidgetImp(Context context, DynamicRootView dynamicRootView, C7047y c7047y) {
        super(context, dynamicRootView, c7047y);
        this.f48190c = 0;
        this.f48192ot = false;
        this.f48191cp = new Runnable() { // from class: com.byazt.wy.DynamicBaseInternalScrollWidgetImp.1
            @Override // java.lang.Runnable
            public void run() {
                DynamicBaseInternalScrollWidgetImp.this.m51675g();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m51675g() {
        final View childAt;
        final View childAt2 = getChildAt(this.f48190c);
        int i = this.f48190c;
        if (i == 0) {
            this.f48192ot = false;
        }
        if (i + 1 >= getChildCount() || ((ViewGroup) getChildAt(this.f48190c + 1)).getChildCount() <= 0) {
            this.f48192ot = true;
            childAt = getChildAt(this.f48190c - 1);
            this.f48193vf = ObjectAnimator.ofFloat(childAt2, "translationX", 0.0f, (this.f48223mj + getChildAt(this.f48190c).getWidth()) / 2);
        } else {
            childAt = getChildAt(this.f48190c + 1);
            this.f48193vf = ObjectAnimator.ofFloat(childAt2, "translationX", 0.0f, (-(this.f48223mj + getChildAt(this.f48190c).getWidth())) / 2);
        }
        this.f48193vf.setInterpolator(new LinearInterpolator());
        this.f48193vf.addListener(new Animator.AnimatorListener() { // from class: com.byazt.wy.DynamicBaseInternalScrollWidgetImp.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                childAt2.setVisibility(8);
            }
        });
        if (this.f48192ot) {
            this.f48189a = ObjectAnimator.ofFloat(childAt, "translationX", (-(this.f48223mj + childAt.getWidth())) / 2, 0.0f);
        } else {
            this.f48189a = ObjectAnimator.ofFloat(childAt, "translationX", (this.f48223mj + childAt.getWidth()) / 2, 0.0f);
        }
        this.f48189a.setInterpolator(new LinearInterpolator());
        this.f48189a.addListener(new Animator.AnimatorListener() { // from class: com.byazt.wy.DynamicBaseInternalScrollWidgetImp.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                childAt.setVisibility(0);
            }
        });
        this.f48193vf.setDuration(500L);
        this.f48189a.setDuration(500L);
        this.f48193vf.start();
        this.f48189a.start();
        if (this.f48192ot) {
            this.f48190c--;
        } else {
            this.f48190c++;
        }
        postDelayed(this.f48191cp, 2000L);
    }

    @Override // com.byazt.p758wy.DynamicBaseWidgetImp, com.byazt.p758wy.DynamicBaseWidget, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
            layoutParams.topMargin = (this.f48230y - layoutParams.height) / 2;
            childAt.setLayoutParams(layoutParams);
            if (i != 0) {
                childAt.setVisibility(8);
            }
        }
        postDelayed(this.f48191cp, 2500L);
    }

    @Override // com.byazt.p758wy.DynamicBaseWidget, com.byazt.p758wy.InterfaceC10625i
    /* JADX INFO: renamed from: a */
    public void mo40753a() {
        removeCallbacks(this.f48191cp);
        ObjectAnimator objectAnimator = this.f48193vf;
        if (objectAnimator != null) {
            objectAnimator.removeAllUpdateListeners();
            this.f48193vf.cancel();
        }
        ObjectAnimator objectAnimator2 = this.f48189a;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllUpdateListeners();
            this.f48189a.cancel();
        }
        super.mo40753a();
    }
}
