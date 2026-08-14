package com.kwad.components.p890ad.p930j;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.kwad.components.p890ad.widget.tailframe.appbar.C13567b;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: renamed from: com.kwad.components.ad.j.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13214a {

    /* JADX INFO: renamed from: CR */
    private View f56160CR;

    /* JADX INFO: renamed from: CS */
    private Button f56161CS;

    /* JADX INFO: renamed from: CU */
    private Button f56162CU;

    /* JADX INFO: renamed from: Ia */
    private View f56163Ia;

    /* JADX INFO: renamed from: Ng */
    private Runnable f56164Ng;

    /* JADX INFO: renamed from: Nh */
    private boolean f56165Nh = false;

    /* JADX INFO: renamed from: kV */
    @Nullable
    private Animator f56166kV;

    public C13214a(View view) {
        this.f56163Ia = view;
        initView();
    }

    private void initView() {
        this.f56161CS = (Button) this.f56163Ia.findViewById(C14385R.id.ksad_reward_apk_info_install_action);
        this.f56162CU = (Button) this.f56163Ia.findViewById(C14385R.id.ksad_reward_apk_info_install_start);
        this.f56160CR = this.f56163Ia.findViewById(C14385R.id.ksad_reward_apk_info_install_container);
    }

    /* JADX INFO: renamed from: jq */
    public final void m60538jq() {
        C14994c.m68247d("ApkInstallAnimHelper", "startAnimation");
        int height = this.f56160CR.getHeight();
        int width = this.f56160CR.getWidth();
        if (height == 0 || width == 0) {
            return;
        }
        if (this.f56166kV == null) {
            Animator animatorM60533a = m60533a(this.f56162CU, this.f56161CS, width, height, 1600L, 200L);
            this.f56166kV = animatorM60533a;
            animatorM60533a.addListener(new C13567b() { // from class: com.kwad.components.ad.j.a.1
                @Override // com.kwad.components.p890ad.widget.tailframe.appbar.C13567b, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(final Animator animator) {
                    if (C13214a.this.f56165Nh) {
                        return;
                    }
                    if (C13214a.this.f56164Ng == null) {
                        C13214a.this.f56164Ng = new Runnable() { // from class: com.kwad.components.ad.j.a.1.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                animator.start();
                            }
                        };
                    }
                    C15599by.m71276a(C13214a.this.f56164Ng, null, 1600L);
                }
            });
        }
        C14994c.m68247d("ApkInstallAnimHelper", "mAnimator isStarted: " + this.f56166kV.isStarted());
        if (!this.f56166kV.isStarted()) {
            C14994c.m68247d("ApkInstallAnimHelper", "mAnimator.start()");
            this.f56166kV.start();
        }
        this.f56165Nh = false;
    }

    /* JADX INFO: renamed from: ok */
    public final void m60540ok() {
        Animator animator = this.f56166kV;
        if (animator != null) {
            animator.cancel();
            this.f56166kV.removeAllListeners();
            this.f56165Nh = true;
        }
        Runnable runnable = this.f56164Ng;
        if (runnable != null) {
            C15599by.m71278b(runnable);
            this.f56164Ng = null;
        }
    }

    /* JADX INFO: renamed from: ol */
    public final void m60541ol() {
        this.f56165Nh = true;
    }

    /* JADX INFO: renamed from: lv */
    public final void m60539lv() {
        m60540ok();
    }

    /* JADX INFO: renamed from: a */
    private static Animator m60533a(final View view, View view2, int i, int i2, long j, long j2) {
        Animator animatorM60537d = m60537d(view, 200L);
        float f = i;
        float f2 = i2;
        Animator animatorM60532a = m60532a(view2, f, f2, 200L);
        animatorM60532a.addListener(new C13567b() { // from class: com.kwad.components.ad.j.a.2
            @Override // com.kwad.components.p890ad.widget.tailframe.appbar.C13567b, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                view.setAlpha(1.0f);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.width = 0;
                    layoutParams.height = 0;
                    view.setLayoutParams(layoutParams);
                }
            }
        });
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "scaleX", 1.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(1600L);
        Animator animatorM60537d2 = m60537d(view2, 200L);
        Animator animatorM60532a2 = m60532a(view, f, f2, 200L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(animatorM60537d, animatorM60532a, objectAnimatorOfFloat, animatorM60537d2, animatorM60532a2);
        return animatorSet;
    }

    /* JADX INFO: renamed from: d */
    private static Animator m60537d(View view, long j) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(j);
        objectAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f));
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: a */
    private static Animator m60532a(final View view, float f, final float f2, long j) {
        final float f3 = f / f2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, f2);
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f));
        final float dimension = view.getResources().getDimension(C14385R.dimen.ksad_reward_apk_info_card_actionbar_text_size);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.j.a.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f4 = f3 * fFloatValue;
                float f5 = f2;
                if (f5 != 0.0f) {
                    float f6 = (fFloatValue / f5) * dimension;
                    View view2 = view;
                    if (view2 instanceof TextView) {
                        ((TextView) view2).setTextSize(0, f6);
                    }
                }
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = (int) fFloatValue;
                    layoutParams.width = (int) f4;
                    view.setLayoutParams(layoutParams);
                }
            }
        });
        return valueAnimatorOfFloat;
    }
}
