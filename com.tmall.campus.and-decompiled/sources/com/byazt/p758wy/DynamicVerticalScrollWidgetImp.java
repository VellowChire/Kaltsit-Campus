package com.byazt.p758wy;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.byazt.p265ar.C7047y;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 65, 2390})
public class DynamicVerticalScrollWidgetImp extends DynamicBaseWidgetImp implements InterfaceC10625i {

    /* JADX INFO: renamed from: a */
    public ObjectAnimator f48319a;

    /* JADX INFO: renamed from: c */
    public int f48320c;

    /* JADX INFO: renamed from: cp */
    public Runnable f48321cp;

    /* JADX INFO: renamed from: ot */
    public boolean f48322ot;

    /* JADX INFO: renamed from: vf */
    public ObjectAnimator f48323vf;

    public DynamicVerticalScrollWidgetImp(Context context, DynamicRootView dynamicRootView, C7047y c7047y) {
        super(context, dynamicRootView, c7047y);
        this.f48320c = 0;
        this.f48322ot = false;
        this.f48321cp = new Runnable() { // from class: com.byazt.wy.DynamicVerticalScrollWidgetImp.1
            @Override // java.lang.Runnable
            public void run() {
                DynamicVerticalScrollWidgetImp.this.m51733g();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m51733g() {
        View childAt;
        final View childAt2;
        final View childAt3 = getChildAt(this.f48320c);
        int i = this.f48320c;
        if (i == 0) {
            this.f48322ot = false;
        }
        boolean z = i + 1 >= getChildCount() || ((ViewGroup) getChildAt(this.f48320c + 1)).getChildCount() <= 0;
        if (!this.f48220ju.m27459fo().m27112i().m27416vf() && z) {
            this.f48322ot = true;
            childAt2 = getChildAt(this.f48320c - 1);
            this.f48323vf = ObjectAnimator.ofFloat(childAt3, "translationY", 0.0f, (this.f48230y + getChildAt(this.f48320c).getHeight()) / 2);
        } else {
            if (z) {
                childAt = getChildAt((this.f48320c + 2) % getChildCount());
            } else {
                childAt = getChildAt((this.f48320c + 1) % getChildCount());
            }
            this.f48323vf = ObjectAnimator.ofFloat(childAt3, "translationY", 0.0f, (-(this.f48230y + getChildAt(this.f48320c).getHeight())) / 2);
            if (z) {
                this.f48320c++;
            }
            childAt2 = childAt;
        }
        this.f48323vf.setInterpolator(new LinearInterpolator());
        this.f48323vf.addListener(new Animator.AnimatorListener() { // from class: com.byazt.wy.DynamicVerticalScrollWidgetImp.2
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
                childAt3.setVisibility(8);
            }
        });
        if (this.f48322ot) {
            this.f48319a = ObjectAnimator.ofFloat(childAt2, "translationY", (-(this.f48230y + childAt2.getHeight())) / 2, 0.0f);
        } else {
            this.f48319a = ObjectAnimator.ofFloat(childAt2, "translationY", (this.f48230y + childAt2.getHeight()) / 2, 0.0f);
        }
        this.f48319a.setInterpolator(new LinearInterpolator());
        this.f48319a.addListener(new Animator.AnimatorListener() { // from class: com.byazt.wy.DynamicVerticalScrollWidgetImp.3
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
                childAt2.setVisibility(0);
            }
        });
        this.f48323vf.setDuration(500L);
        this.f48319a.setDuration(500L);
        this.f48323vf.start();
        this.f48319a.start();
        if (this.f48322ot) {
            this.f48320c--;
        } else {
            int i2 = this.f48320c + 1;
            this.f48320c = i2;
            this.f48320c = i2 % getChildCount();
        }
        postDelayed(this.f48321cp, C3774b.f5560a);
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
        postDelayed(this.f48321cp, 2500L);
    }

    @Override // com.byazt.p758wy.DynamicBaseWidget, com.byazt.p758wy.InterfaceC10625i
    /* JADX INFO: renamed from: a */
    public void mo40753a() {
        removeCallbacks(this.f48321cp);
        ObjectAnimator objectAnimator = this.f48323vf;
        if (objectAnimator != null) {
            objectAnimator.removeAllUpdateListeners();
            this.f48323vf.cancel();
        }
        ObjectAnimator objectAnimator2 = this.f48319a;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllUpdateListeners();
            this.f48319a.cancel();
        }
        super.mo40753a();
    }
}
