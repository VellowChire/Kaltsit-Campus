package com.beizi.fusion;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;

/* JADX INFO: renamed from: com.beizi.fusion.cq */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6126cq {

    /* JADX INFO: renamed from: com.beizi.fusion.cq$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f23386a;

        public a(View view) {
            this.f23386a = view;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f23386a.clearAnimation();
            this.f23386a.setTranslationX(0.0f);
            this.f23386a.setTranslationY(0.0f);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            this.f23386a.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.cq$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements Animation.AnimationListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f23387a;

        public b(View view) {
            this.f23387a = view;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            AbstractC6126cq.m20507b(this.f23387a);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m20506a(int i) {
        return i == 0 || i == 1 || i == 3 || i == 2;
    }

    /* JADX INFO: renamed from: b */
    public static void m20508b(View view, int i, long j) {
        if (view == null || !(view.getParent() instanceof ViewGroup)) {
            return;
        }
        if (!m20506a(i) || j <= 0) {
            m20507b(view);
            return;
        }
        float width = view.getWidth();
        float height = view.getHeight();
        TranslateAnimation translateAnimation = i != 0 ? i != 1 ? i != 2 ? i != 3 ? null : new TranslateAnimation(0.0f, width, 0.0f, 0.0f) : new TranslateAnimation(0.0f, 0.0f, 0.0f, height) : new TranslateAnimation(0.0f, -width, 0.0f, 0.0f) : new TranslateAnimation(0.0f, 0.0f, 0.0f, -height);
        if (translateAnimation == null) {
            m20507b(view);
            return;
        }
        translateAnimation.setDuration(j);
        translateAnimation.setFillAfter(true);
        translateAnimation.setAnimationListener(new b(view));
        view.startAnimation(translateAnimation);
    }

    /* JADX INFO: renamed from: a */
    public static void m20505a(final View view, ViewGroup viewGroup, final int i, final long j) {
        if (view == null || viewGroup == null) {
            return;
        }
        if (!m20506a(i) || j <= 0) {
            viewGroup.removeView(view);
            viewGroup.addView(view);
            view.setVisibility(0);
        } else {
            view.setVisibility(4);
            viewGroup.removeView(view);
            viewGroup.addView(view);
            viewGroup.post(new Runnable() { // from class: com.beizi.fusion.cq$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC6126cq.m20504a(view, i, j);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m20504a(View view, int i, long j) {
        TranslateAnimation translateAnimation;
        if (view.getParent() == null) {
            return;
        }
        float width = view.getWidth();
        float height = view.getHeight();
        if (i == 0) {
            translateAnimation = new TranslateAnimation(0.0f, 0.0f, -height, 0.0f);
        } else if (i == 1) {
            translateAnimation = new TranslateAnimation(-width, 0.0f, 0.0f, 0.0f);
        } else if (i != 2) {
            translateAnimation = i != 3 ? null : new TranslateAnimation(width, 0.0f, 0.0f, 0.0f);
        } else {
            translateAnimation = new TranslateAnimation(0.0f, 0.0f, height, 0.0f);
        }
        if (translateAnimation == null) {
            view.setVisibility(0);
            return;
        }
        translateAnimation.setDuration(j);
        translateAnimation.setFillAfter(true);
        translateAnimation.setAnimationListener(new a(view));
        view.startAnimation(translateAnimation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m20507b(View view) {
        if (view == null || view.getParent() == null) {
            return;
        }
        view.clearAnimation();
        view.setVisibility(8);
        ((ViewGroup) view.getParent()).removeView(view);
    }
}
