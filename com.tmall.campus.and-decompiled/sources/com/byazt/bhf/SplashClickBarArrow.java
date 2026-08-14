package com.byazt.bhf;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.byazt.p505ln.C8819lg;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SAVED_HOST_TIME, 1761})
public class SplashClickBarArrow extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public RelativeLayout f30057a;

    /* JADX INFO: renamed from: dt */
    public ImageView f30058dt;

    /* JADX INFO: renamed from: fo */
    public boolean f30059fo;

    /* JADX INFO: renamed from: g */
    public RelativeLayout f30060g;

    /* JADX INFO: renamed from: i */
    public ImageView f30061i;

    /* JADX INFO: renamed from: l */
    public AnimatorSet f30062l;

    /* JADX INFO: renamed from: mj */
    public ImageView f30063mj;

    /* JADX INFO: renamed from: t */
    public ImageView f30064t;

    /* JADX INFO: renamed from: vf */
    public ImageView f30065vf;

    /* JADX INFO: renamed from: w */
    public FrameLayout f30066w;

    /* JADX INFO: renamed from: y */
    public SplashDiffuseView f30067y;

    /* JADX INFO: renamed from: z */
    public int f30068z;

    /* JADX INFO: renamed from: com.byazt.bhf.SplashClickBarArrow$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SAVED_HOST_TIME, 2412})
    public static class InterpolatorC7210vf implements Interpolator {
        private InterpolatorC7210vf() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return f <= 0.38f ? f * 2.631579f : (f * (-1.6129032f)) + 1.6129032f;
        }
    }

    public SplashClickBarArrow(Context context) {
        super(context);
        this.f30059fo = true;
        this.f30062l = new AnimatorSet();
        m29535a(context);
    }

    /* JADX INFO: renamed from: vf */
    public void m29543vf(int i) {
        this.f30068z = i;
        m29541vf();
    }

    /* JADX INFO: renamed from: vf */
    private View m29539vf(Context context) {
        Resources resources = context.getResources();
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        frameLayout.setClipChildren(false);
        frameLayout.setLayoutParams(layoutParams);
        this.f30065vf = new ImageView(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 14.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics()));
        this.f30065vf.setId(2114387592);
        layoutParams2.gravity = 16;
        C8819lg.m41041vf(context, "tt_splash_click_bar_go", (View) this.f30065vf, 320);
        this.f30065vf.setLayoutParams(layoutParams2);
        frameLayout.addView(this.f30065vf);
        C11112ab.m54270vf((View) this.f30065vf, 8);
        RelativeLayout relativeLayout = new RelativeLayout(context);
        this.f30057a = relativeLayout;
        relativeLayout.setId(2114387591);
        new FrameLayout.LayoutParams(-2, -2).gravity = 16;
        this.f30057a.setPadding(C11112ab.m54256t(context, 4.0f), 0, 0, 0);
        frameLayout.addView(this.f30057a);
        C11112ab.m54270vf((View) this.f30057a, 8);
        ImageView imageView = new ImageView(context);
        this.f30064t = imageView;
        imageView.setId(2114387590);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()));
        this.f30064t.setAlpha(0.0f);
        C8819lg.m41042vf(context, "tt_splash_arrow", this.f30064t, 160);
        this.f30064t.setLayoutParams(layoutParams3);
        this.f30057a.addView(this.f30064t);
        ImageView imageView2 = new ImageView(context);
        this.f30058dt = imageView2;
        imageView2.setId(2114387589);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()));
        this.f30058dt.setAlpha(0.0f);
        C8819lg.m41041vf(context, "tt_splash_arrow", (View) this.f30058dt, 160);
        this.f30058dt.setLayoutParams(layoutParams4);
        this.f30057a.addView(this.f30058dt);
        ImageView imageView3 = new ImageView(context);
        this.f30061i = imageView3;
        imageView3.setId(2114387588);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 8.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()));
        this.f30061i.setAlpha(0.0f);
        C8819lg.m41041vf(context, "tt_splash_arrow", (View) this.f30061i, 160);
        this.f30061i.setLayoutParams(layoutParams5);
        this.f30057a.addView(this.f30061i);
        View view = new View(context);
        view.setLayoutParams(new RelativeLayout.LayoutParams(-1, (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics())));
        this.f30057a.addView(view);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.f30066w = frameLayout2;
        frameLayout2.setId(2114387587);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, -1);
        this.f30066w.setClipChildren(false);
        this.f30066w.setLayoutParams(layoutParams6);
        frameLayout.addView(this.f30066w);
        C11112ab.m54270vf((View) this.f30066w, 8);
        RelativeLayout relativeLayout2 = new RelativeLayout(context);
        this.f30060g = relativeLayout2;
        relativeLayout2.setId(2114387586);
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(-1, -1);
        this.f30060g.setClipChildren(false);
        this.f30060g.setLayoutParams(layoutParams7);
        this.f30066w.addView(this.f30060g);
        ImageView imageView4 = new ImageView(context);
        this.f30063mj = imageView4;
        imageView4.setId(2114387585);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 50.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 50.0f, resources.getDisplayMetrics()));
        C8819lg.m41042vf(context, "tt_splash_hand", this.f30063mj, 320);
        this.f30063mj.setLayoutParams(layoutParams8);
        this.f30060g.addView(this.f30063mj);
        C11112ab.m54270vf((View) this.f30063mj, 4);
        return frameLayout;
    }

    /* JADX INFO: renamed from: a */
    private void m29535a(Context context) {
        View viewM29539vf = m29539vf(getContext());
        if (viewM29539vf == null) {
            return;
        }
        addView(viewM29539vf);
        SplashDiffuseView splashDiffuseView = new SplashDiffuseView(getContext());
        this.f30067y = splashDiffuseView;
        this.f30066w.addView(splashDiffuseView, 0);
        ViewGroup.LayoutParams layoutParams = this.f30067y.getLayoutParams();
        layoutParams.width = -1;
        layoutParams.height = -1;
        this.f30067y.setVisibility(4);
    }

    public Animator getAnimator() {
        return this.f30062l;
    }

    /* JADX INFO: renamed from: vf */
    private void m29541vf() {
        this.f30065vf.setVisibility(8);
        this.f30057a.setVisibility(8);
        int i = this.f30068z;
        if (i == 1) {
            this.f30057a.setVisibility(0);
            m29534a();
            return;
        }
        if (i == 2) {
            this.f30066w.setVisibility(0);
            post(new Runnable() { // from class: com.byazt.bhf.SplashClickBarArrow.1
                @Override // java.lang.Runnable
                public void run() {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) SplashClickBarArrow.this.f30060g.getLayoutParams();
                    layoutParams.topMargin = (int) ((SplashClickBarArrow.this.f30067y.getMeasuredHeight() / 2.0f) - C11112ab.m54256t(SplashClickBarArrow.this.getContext(), 5.0f));
                    layoutParams.leftMargin = (int) ((SplashClickBarArrow.this.f30067y.getMeasuredWidth() / 2.0f) - C11112ab.m54256t(SplashClickBarArrow.this.getContext(), 5.0f));
                    layoutParams.bottomMargin = (int) (((-SplashClickBarArrow.this.f30067y.getMeasuredHeight()) / 2.0f) + C11112ab.m54256t(SplashClickBarArrow.this.getContext(), 5.0f));
                    layoutParams.rightMargin = (int) (((-SplashClickBarArrow.this.f30067y.getMeasuredWidth()) / 2.0f) + C11112ab.m54256t(SplashClickBarArrow.this.getContext(), 5.0f));
                    SplashClickBarArrow.this.f30060g.setLayoutParams(layoutParams);
                }
            });
            m29538t();
        } else {
            if (i == 3 || i == 4 || i == 5 || i == 7) {
                return;
            }
            this.f30065vf.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m29534a() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f30064t, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setInterpolator(new InterpolatorC7210vf());
        objectAnimatorOfFloat.setDuration(1300L);
        objectAnimatorOfFloat.setStartDelay(700L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(1);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f30064t, "translationX", 0.0f, C11112ab.m54256t(getContext(), 20.0f));
        objectAnimatorOfFloat2.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        objectAnimatorOfFloat2.setDuration(1300L);
        objectAnimatorOfFloat2.setStartDelay(700L);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        objectAnimatorOfFloat2.setRepeatMode(1);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f30058dt, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat3.setInterpolator(new InterpolatorC7210vf());
        objectAnimatorOfFloat3.setDuration(1300L);
        objectAnimatorOfFloat3.setStartDelay(500L);
        objectAnimatorOfFloat3.setRepeatCount(-1);
        objectAnimatorOfFloat3.setRepeatMode(1);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.f30058dt, "translationX", C11112ab.m54256t(getContext(), 23.0f));
        objectAnimatorOfFloat4.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        objectAnimatorOfFloat4.setDuration(1300L);
        objectAnimatorOfFloat4.setStartDelay(500L);
        objectAnimatorOfFloat4.setRepeatCount(-1);
        objectAnimatorOfFloat4.setRepeatMode(1);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.f30061i, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat5.setInterpolator(new InterpolatorC7210vf());
        objectAnimatorOfFloat5.setDuration(1300L);
        objectAnimatorOfFloat5.setStartDelay(200L);
        objectAnimatorOfFloat5.setRepeatCount(-1);
        objectAnimatorOfFloat5.setRepeatMode(1);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.f30061i, "translationX", C11112ab.m54256t(getContext(), 25.0f));
        objectAnimatorOfFloat6.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        objectAnimatorOfFloat6.setDuration(1300L);
        objectAnimatorOfFloat6.setStartDelay(200L);
        objectAnimatorOfFloat6.setRepeatCount(-1);
        objectAnimatorOfFloat6.setRepeatMode(1);
        this.f30062l.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat3, objectAnimatorOfFloat5, objectAnimatorOfFloat2, objectAnimatorOfFloat4, objectAnimatorOfFloat6);
    }

    /* JADX INFO: renamed from: t */
    private void m29538t() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f30063mj, "scaleX", 1.0f, 0.9f);
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.setRepeatMode(2);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.byazt.bhf.SplashClickBarArrow.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(SplashClickBarArrow.this.f30063mj, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat2.setDuration(200L);
                objectAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
                objectAnimatorOfFloat2.start();
                SplashClickBarArrow.this.f30063mj.setVisibility(0);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                if (SplashClickBarArrow.this.f30059fo) {
                    SplashClickBarArrow.this.f30067y.m29572vf();
                }
                SplashClickBarArrow.this.f30059fo = !r2.f30059fo;
            }
        });
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f30063mj, "scaleY", 1.0f, 0.9f);
        objectAnimatorOfFloat2.setDuration(1000L);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        this.f30062l.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        this.f30062l.setStartDelay(1000L);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            AnimatorSet animatorSet = this.f30062l;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
        } catch (Exception e) {
            C8826qa.m41126t(e.getMessage());
        }
    }
}
