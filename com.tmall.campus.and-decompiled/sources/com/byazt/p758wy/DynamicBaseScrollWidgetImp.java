package com.byazt.p758wy;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import com.byazt.p265ar.C7047y;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 65, 2021})
public class DynamicBaseScrollWidgetImp extends DynamicBaseWidgetImp implements InterfaceC10625i {

    /* JADX INFO: renamed from: a */
    public ObjectAnimator f48199a;

    /* JADX INFO: renamed from: c */
    public int f48200c;

    /* JADX INFO: renamed from: ot */
    public Runnable f48201ot;

    /* JADX INFO: renamed from: vf */
    public ObjectAnimator f48202vf;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m51677g() {
        final View childAt = getChildAt(this.f48200c);
        final View childAt2 = getChildAt((this.f48200c + 1) % getChildCount());
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(childAt, "translationY", 0.0f, (-(this.f48230y + getChildAt(this.f48200c).getHeight())) / 2);
        this.f48202vf = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        this.f48202vf.addListener(new Animator.AnimatorListener() { // from class: com.byazt.wy.DynamicBaseScrollWidgetImp.2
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
                childAt.setVisibility(8);
            }
        });
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(childAt2, "translationY", (this.f48230y + childAt2.getHeight()) / 2, 0.0f);
        this.f48199a = objectAnimatorOfFloat2;
        objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        this.f48199a.addListener(new Animator.AnimatorListener() { // from class: com.byazt.wy.DynamicBaseScrollWidgetImp.3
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
        this.f48202vf.setDuration(500L);
        this.f48199a.setDuration(500L);
        this.f48202vf.start();
        this.f48199a.start();
        int i = this.f48200c + 1;
        this.f48200c = i;
        this.f48200c = i % getChildCount();
        postDelayed(this.f48201ot, 2000L);
    }

    public DynamicBaseScrollWidgetImp(Context context, DynamicRootView dynamicRootView, C7047y c7047y) {
        super(context, dynamicRootView, c7047y);
        this.f48200c = 0;
        this.f48201ot = new Runnable() { // from class: com.byazt.wy.DynamicBaseScrollWidgetImp.1
            @Override // java.lang.Runnable
            public void run() {
                DynamicBaseScrollWidgetImp.this.m51677g();
            }
        };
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
        postDelayed(this.f48201ot, 2500L);
    }

    @Override // com.byazt.p758wy.DynamicBaseWidget, com.byazt.p758wy.InterfaceC10625i
    /* JADX INFO: renamed from: a */
    public void mo40753a() {
        removeCallbacks(this.f48201ot);
        ObjectAnimator objectAnimator = this.f48202vf;
        if (objectAnimator != null) {
            objectAnimator.removeAllUpdateListeners();
            this.f48202vf.cancel();
        }
        ObjectAnimator objectAnimator2 = this.f48199a;
        if (objectAnimator2 != null) {
            objectAnimator2.removeAllUpdateListeners();
            this.f48199a.cancel();
        }
        super.mo40753a();
    }
}
