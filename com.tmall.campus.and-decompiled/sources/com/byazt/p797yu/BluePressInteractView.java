package com.byazt.p797yu;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.motion.widget.Key;
import com.byazt.p505ln.C8819lg;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 151, 2339})
public class BluePressInteractView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public ObjectAnimator f50098a;

    /* JADX INFO: renamed from: dt */
    public View f50099dt;

    /* JADX INFO: renamed from: fo */
    public Context f50100fo;

    /* JADX INFO: renamed from: g */
    public int f50101g;

    /* JADX INFO: renamed from: i */
    public View f50102i;

    /* JADX INFO: renamed from: mj */
    public ImageView f50103mj;

    /* JADX INFO: renamed from: t */
    public boolean f50104t;

    /* JADX INFO: renamed from: vf */
    public AnimatorSet f50105vf;

    /* JADX INFO: renamed from: w */
    public View f50106w;

    /* JADX INFO: renamed from: y */
    public int f50107y;

    public BluePressInteractView(Context context, int i, int i2) {
        super(context);
        this.f50104t = false;
        this.f50105vf = new AnimatorSet();
        this.f50107y = i;
        this.f50101g = i2;
        this.f50100fo = context;
        m53571t();
        m53569dt();
    }

    /* JADX INFO: renamed from: t */
    private void m53571t() {
        View view = new View(this.f50100fo);
        this.f50099dt = view;
        view.setBackground(m53572vf("#1A7BBEFF", "#337BBEFF"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (((double) this.f50107y) * 0.45d), (int) (((double) this.f50101g) * 0.45d));
        layoutParams.gravity = 17;
        this.f50099dt.setLayoutParams(layoutParams);
        addView(this.f50099dt);
        View view2 = new View(this.f50100fo);
        this.f50102i = view2;
        view2.setBackground(m53572vf("#337BBEFF", "#807BBEFF"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) (((double) this.f50107y) * 0.25d), (int) (((double) this.f50101g) * 0.25d));
        layoutParams2.gravity = 17;
        this.f50102i.setLayoutParams(layoutParams2);
        addView(this.f50102i);
        View view3 = new View(this.f50100fo);
        this.f50106w = view3;
        view3.setBackground(m53572vf("#807BBEFF", "#FF7BBEFF"));
        int i = this.f50107y;
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) (((double) i) * 0.25d), (int) (((double) i) * 0.25d));
        layoutParams3.gravity = 17;
        this.f50106w.setLayoutParams(layoutParams3);
        addView(this.f50106w);
        this.f50103mj = new ImageView(this.f50100fo);
        C8819lg.m41042vf(getContext(), "tt_blue_hand", this.f50103mj, 320);
        this.f50103mj.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams((int) (((double) this.f50107y) * 0.62d), (int) (((double) this.f50101g) * 0.53d));
        layoutParams4.gravity = 17;
        layoutParams4.topMargin = (layoutParams4.width / 2) - 5;
        layoutParams4.leftMargin = (layoutParams4.height / 2) - 5;
        this.f50103mj.setLayoutParams(layoutParams4);
        addView(this.f50103mj);
    }

    /* JADX INFO: renamed from: dt */
    private void m53569dt() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f50099dt, "scaleX", 1.0f, 2.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f50099dt, "scaleY", 1.0f, 2.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f50102i, "scaleX", 1.0f, 2.5f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.f50102i, "scaleY", 1.0f, 2.5f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.f50106w, "scaleX", 1.0f, 1.5f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.f50106w, "scaleY", 1.0f, 1.5f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(this.f50103mj, Key.ROTATION, 0.0f, -20.0f, 0.0f);
        this.f50098a = objectAnimatorOfFloat7;
        objectAnimatorOfFloat7.setDuration(1000L);
        this.f50105vf.setDuration(1500L);
        this.f50105vf.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f50105vf.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4).with(objectAnimatorOfFloat5).with(objectAnimatorOfFloat6);
        this.f50105vf.addListener(new Animator.AnimatorListener() { // from class: com.byazt.yu.BluePressInteractView.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (BluePressInteractView.this.f50104t) {
                    return;
                }
                BluePressInteractView.this.f50098a.start();
                BluePressInteractView.this.f50105vf.start();
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                BluePressInteractView.this.f50104t = true;
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    private GradientDrawable m53572vf(String str, String str2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.parseColor(str));
        gradientDrawable.setStroke(1, Color.parseColor(str2));
        return gradientDrawable;
    }

    /* JADX INFO: renamed from: vf */
    public void m53576vf() {
        this.f50104t = false;
        ObjectAnimator objectAnimator = this.f50098a;
        if (objectAnimator == null || this.f50105vf == null) {
            return;
        }
        objectAnimator.start();
        this.f50105vf.start();
    }

    /* JADX INFO: renamed from: a */
    public void m53575a() {
        this.f50104t = true;
        ObjectAnimator objectAnimator = this.f50098a;
        if (objectAnimator == null || this.f50105vf == null) {
            return;
        }
        objectAnimator.cancel();
        this.f50105vf.cancel();
    }
}
