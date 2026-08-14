package com.byazt.oqi;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.p505ln.C8819lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"ViewConstructor"})
@InterfaceC10114vf(m49241vf = {0, 1, 445, 2505})
public class SlideUpLoadMoreArrow extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public final AnimatorSet f41481a;

    /* JADX INFO: renamed from: vf */
    public final int f41482vf;

    /* JADX INFO: renamed from: com.byazt.oqi.SlideUpLoadMoreArrow$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 445, 2169})
    public static class InterpolatorC9353vf implements Interpolator {
        private InterpolatorC9353vf() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return f <= 0.38f ? f * 2.631579f : (f * (-1.6129032f)) + 1.6129032f;
        }
    }

    public SlideUpLoadMoreArrow(Context context, int i, boolean z) {
        super(context);
        this.f41481a = new AnimatorSet();
        if (z) {
            m44214t();
        }
        this.f41482vf = i;
        m44213dt();
    }

    /* JADX INFO: renamed from: t */
    private void m44214t() {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{Color.parseColor("#DD000000"), 0});
        gradientDrawable.setShape(0);
        gradientDrawable.setGradientType(0);
        setBackground(gradientDrawable);
    }

    /* JADX INFO: renamed from: dt */
    private void m44213dt() {
        Context context = getContext();
        setOrientation(1);
        setClipChildren(false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = C11112ab.m54256t(context, 80.0f);
        layoutParams.gravity = 1;
        addView(m44215vf(getContext()), layoutParams);
        TextView textView = new TextView(context);
        textView.setTextColor(-1);
        if (Build.VERSION.SDK_INT >= 28) {
            textView.setLineHeight(C11112ab.m54256t(context, 17.0f));
        }
        textView.setTextSize(2, 12.0f);
        textView.setText("向上滑动浏览更多");
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = C11112ab.m54256t(context, 6.0f);
        layoutParams2.bottomMargin = C11112ab.m54256t(context, this.f41482vf);
        layoutParams2.gravity = 1;
        addView(textView, layoutParams2);
    }

    /* JADX INFO: renamed from: vf */
    private View m44215vf(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setClipChildren(false);
        linearLayout.setGravity(1);
        linearLayout.setOrientation(1);
        ImageView imageView = new ImageView(context);
        C8819lg.m41042vf(context, "tt_ic_back_light", imageView, 320);
        imageView.setAlpha(0.0f);
        linearLayout.addView(imageView, -1, -2);
        ImageView imageView2 = new ImageView(context);
        C8819lg.m41042vf(context, "tt_ic_back_light", imageView2, 320);
        imageView2.setAlpha(0.0f);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = C11112ab.m54256t(context, -8.0f);
        linearLayout.addView(imageView2, layoutParams);
        setClipChildren(false);
        m44216vf(imageView, imageView2);
        return linearLayout;
    }

    /* JADX INFO: renamed from: vf */
    private void m44216vf(View view, View view2) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setInterpolator(new InterpolatorC9353vf());
        objectAnimatorOfFloat.setDuration(1300L);
        objectAnimatorOfFloat.setStartDelay(700L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(1);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationY", 0.0f, C11112ab.m54256t(getContext(), -5.0f));
        objectAnimatorOfFloat2.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        objectAnimatorOfFloat2.setDuration(1300L);
        objectAnimatorOfFloat2.setStartDelay(700L);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        objectAnimatorOfFloat2.setRepeatMode(1);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat3.setInterpolator(new InterpolatorC9353vf());
        objectAnimatorOfFloat3.setDuration(1300L);
        objectAnimatorOfFloat3.setStartDelay(500L);
        objectAnimatorOfFloat3.setRepeatCount(-1);
        objectAnimatorOfFloat3.setRepeatMode(1);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view2, "translationY", C11112ab.m54256t(getContext(), -6.0f));
        objectAnimatorOfFloat4.setInterpolator(new PathInterpolator(0.2f, 0.0f, 0.3f, 1.0f));
        objectAnimatorOfFloat4.setDuration(1300L);
        objectAnimatorOfFloat4.setStartDelay(500L);
        objectAnimatorOfFloat4.setRepeatCount(-1);
        objectAnimatorOfFloat4.setRepeatMode(1);
        this.f41481a.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat3, objectAnimatorOfFloat2, objectAnimatorOfFloat4);
    }

    /* JADX INFO: renamed from: vf */
    public void m44218vf() {
        if (this.f41481a.isStarted()) {
            return;
        }
        this.f41481a.start();
    }

    /* JADX INFO: renamed from: a */
    public void m44217a() {
        if (this.f41481a.isRunning()) {
            this.f41481a.cancel();
        }
    }
}
