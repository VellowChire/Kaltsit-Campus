package com.beizi.fusion;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;

/* JADX INFO: renamed from: com.beizi.fusion.f7 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6191f7 {

    /* JADX INFO: renamed from: com.beizi.fusion.f7$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f23975a;

        public a(View view) {
            this.f23975a = view;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            try {
                View view = this.f23975a;
                if (view != null) {
                    view.setVisibility(8);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m21177a(View view, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7;
        int i8;
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        ObjectAnimator objectAnimatorOfFloat3;
        ObjectAnimator objectAnimator;
        if (view == null) {
            return;
        }
        try {
            i7 = view.getContext().getResources().getDisplayMetrics().widthPixels;
        } catch (Exception e) {
            e = e;
            i7 = 0;
        }
        try {
            i8 = view.getContext().getResources().getDisplayMetrics().heightPixels;
        } catch (Exception e2) {
            e = e2;
            e.printStackTrace();
            i8 = 0;
        }
        if (i5 == 0) {
            view.setTranslationY(-view.getHeight());
            float f = i3;
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", f, f);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationY", -i2, i4);
        } else if (i5 == 1) {
            float f2 = -i;
            view.setTranslationX(f2);
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", f2, i3);
            float f3 = i4;
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationY", f3, f3);
        } else {
            if (i5 != 2) {
                if (i5 != 3) {
                    objectAnimator = null;
                    objectAnimatorOfFloat3 = null;
                } else {
                    float f4 = i8;
                    view.setTranslationY(f4);
                    float f5 = i3;
                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "translationX", f5, f5);
                    objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "translationY", f4, i4);
                    objectAnimator = objectAnimatorOfFloat4;
                }
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimator, objectAnimatorOfFloat3);
                animatorSet.setDuration(i6);
                animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
                animatorSet.start();
            }
            float f6 = i7;
            view.setTranslationX(f6);
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", f6, i3);
            float f7 = i4;
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationY", f7, f7);
        }
        ObjectAnimator objectAnimator2 = objectAnimatorOfFloat;
        objectAnimatorOfFloat3 = objectAnimatorOfFloat2;
        objectAnimator = objectAnimator2;
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(objectAnimator, objectAnimatorOfFloat3);
        animatorSet2.setDuration(i6);
        animatorSet2.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet2.start();
    }

    /* JADX INFO: renamed from: a */
    public static void m21176a(View view, int i, int i2, int i3, int i4) {
        TranslateAnimation translateAnimation;
        if (view == null) {
            return;
        }
        try {
            if (view.getVisibility() == 8) {
                return;
            }
            if (i3 == 0) {
                translateAnimation = new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 1, -1.0f);
            } else if (i3 == 1) {
                translateAnimation = new TranslateAnimation(1, 0.0f, 1, -1.0f, 1, 0.0f, 1, 0.0f);
            } else if (i3 != 2) {
                translateAnimation = i3 != 3 ? null : new TranslateAnimation(1, 0.0f, 1, 0.0f, 1, 0.0f, 0, i2);
            } else {
                translateAnimation = new TranslateAnimation(1, 0.0f, 0, i, 1, 0.0f, 1, 0.0f);
            }
            translateAnimation.setDuration(i4);
            translateAnimation.setAnimationListener(new a(view));
            view.startAnimation(translateAnimation);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
