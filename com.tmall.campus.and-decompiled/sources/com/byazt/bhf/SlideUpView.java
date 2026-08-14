package com.byazt.bhf;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.byazt.p505ln.C8819lg;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SAVED_HOST_TIME, 873})
public class SlideUpView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    public ImageView f30039a;

    /* JADX INFO: renamed from: dt */
    public ImageView f30040dt;

    /* JADX INFO: renamed from: i */
    public AnimatorSet f30041i;

    /* JADX INFO: renamed from: mj */
    public AnimatorSet f30042mj;

    /* JADX INFO: renamed from: t */
    public ImageView f30043t;

    /* JADX INFO: renamed from: vf */
    public ImageView f30044vf;

    /* JADX INFO: renamed from: w */
    public AnimatorSet f30045w;

    /* JADX INFO: renamed from: y */
    public AnimatorSet f30046y;

    public SlideUpView(Context context) {
        super(context);
        m29525a(context);
    }

    /* JADX INFO: renamed from: vf */
    private View m29526vf(Context context) {
        Resources resources = context.getResources();
        RelativeLayout relativeLayout = new RelativeLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        relativeLayout.setGravity(16);
        relativeLayout.setClipChildren(false);
        relativeLayout.setLayoutParams(layoutParams);
        ImageView imageView = new ImageView(context);
        this.f30043t = imageView;
        imageView.setId(2114387639);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 60.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 60.0f, resources.getDisplayMetrics()));
        layoutParams2.addRule(14);
        layoutParams2.addRule(8, 2114387761);
        layoutParams2.bottomMargin = C11112ab.m54256t(context, -24.0f);
        C8819lg.m41041vf(context, "tt_splash_slide_up_circle", (View) this.f30043t, 320);
        this.f30043t.setAlpha(0.0f);
        this.f30043t.setLayoutParams(layoutParams2);
        relativeLayout.addView(this.f30043t);
        ImageView imageView2 = new ImageView(context);
        this.f30039a = imageView2;
        imageView2.setId(2114387939);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 0.0f, resources.getDisplayMetrics()));
        layoutParams3.addRule(14);
        layoutParams3.addRule(1, 2114387761);
        layoutParams3.addRule(8, 2114387761);
        C8819lg.m41041vf(context, "tt_splash_slide_up_bg", (View) this.f30039a, 320);
        layoutParams3.leftMargin = C11112ab.m54256t(context, -7.0f);
        this.f30039a.setLayoutParams(layoutParams3);
        relativeLayout.addView(this.f30039a);
        ImageView imageView3 = new ImageView(context);
        this.f30044vf = imageView3;
        imageView3.setId(2114387644);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 91.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 68.0f, resources.getDisplayMetrics()));
        layoutParams4.addRule(14);
        layoutParams4.addRule(1, 2114387761);
        layoutParams4.addRule(8, 2114387761);
        C8819lg.m41041vf(context, "tt_splash_slide_up_finger", (View) this.f30044vf, 320);
        layoutParams4.leftMargin = C11112ab.m54256t(context, -7.0f);
        layoutParams4.bottomMargin = C11112ab.m54256t(context, -20.0f);
        this.f30044vf.setAlpha(0.0f);
        this.f30044vf.setLayoutParams(layoutParams4);
        relativeLayout.addView(this.f30044vf);
        ImageView imageView4 = new ImageView(context);
        this.f30040dt = imageView4;
        imageView4.setId(2114387761);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams((int) TypedValue.applyDimension(1, 14.0f, resources.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 124.0f, resources.getDisplayMetrics()));
        layoutParams5.addRule(14);
        C8819lg.m41041vf(context, "tt_splash_slide_up_arrow", (View) this.f30040dt, 320);
        this.f30040dt.setLayoutParams(layoutParams5);
        relativeLayout.addView(this.f30040dt);
        return relativeLayout;
    }

    /* JADX INFO: renamed from: a */
    private void m29525a(Context context) {
        if (context == null) {
            context = C9390c.getContext();
        }
        View viewM29526vf = m29526vf(context);
        if (viewM29526vf == null) {
            return;
        }
        addView(viewM29526vf);
    }

    public AnimatorSet getSlideUpAnimatorSet() {
        return this.f30041i;
    }

    /* JADX INFO: renamed from: vf */
    public void m29529vf() {
        this.f30045w = new AnimatorSet();
        this.f30042mj = new AnimatorSet();
        this.f30046y = new AnimatorSet();
        this.f30041i = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f30044vf, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f30044vf, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f30044vf, "translationY", 0.0f, C11112ab.m54256t(getContext(), -110.0f));
        objectAnimatorOfFloat3.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, C11112ab.m54256t(getContext(), 110.0f));
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.bhf.SlideUpView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                Integer num = (Integer) valueAnimator.getAnimatedValue();
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) SlideUpView.this.f30039a.getLayoutParams();
                layoutParams.height = num.intValue();
                SlideUpView.this.f30039a.setLayoutParams(layoutParams);
            }
        });
        valueAnimatorOfInt.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.f30039a, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.f30039a, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.f30043t, "alpha", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this.f30043t, "alpha", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(this.f30043t, "scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(this.f30043t, "scaleY", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat10 = ObjectAnimator.ofFloat(this.f30043t, "translationY", 0.0f, C11112ab.m54256t(getContext(), -110.0f));
        objectAnimatorOfFloat10.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        this.f30045w.setDuration(50L);
        this.f30046y.setDuration(1500L);
        this.f30042mj.setDuration(50L);
        this.f30045w.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat7, objectAnimatorOfFloat5);
        this.f30042mj.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat6, objectAnimatorOfFloat8, objectAnimatorOfFloat9, objectAnimatorOfFloat4);
        this.f30046y.playTogether(objectAnimatorOfFloat3, valueAnimatorOfInt, objectAnimatorOfFloat10);
        this.f30041i.playSequentially(this.f30042mj, this.f30046y, this.f30045w);
    }

    /* JADX INFO: renamed from: a */
    public void m29528a() {
        AnimatorSet animatorSet = this.f30041i;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = this.f30042mj;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        AnimatorSet animatorSet3 = this.f30045w;
        if (animatorSet3 != null) {
            animatorSet3.cancel();
        }
        AnimatorSet animatorSet4 = this.f30046y;
        if (animatorSet4 != null) {
            animatorSet4.cancel();
        }
    }
}
