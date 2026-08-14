package com.byazt.p624re;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.animation.CycleInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.p505ln.C8819lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import com.byazt.p823zt.C11201y;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1093, 1094})
public class BottomGradientHintView extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public AnimatorSet f43808a;

    /* JADX INFO: renamed from: vf */
    public ImageView f43809vf;

    public BottomGradientHintView(Context context) {
        super(context);
        this.f43808a = new AnimatorSet();
        m46963vf(context);
    }

    /* JADX INFO: renamed from: vf */
    private void m46963vf(Context context) {
        setLayoutParams(new LinearLayout.LayoutParams(-1, m46962vf(context, 80.0f)));
        setOrientation(1);
        setGravity(17);
        setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, Color.parseColor("#cc000000")}));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        TextView textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView.setText("向上滑动浏览更多");
        textView.setTextSize(14.0f);
        textView.setTextColor(-1);
        ImageView imageView = new ImageView(context);
        this.f43809vf = imageView;
        imageView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        C8819lg.m41041vf(context, "tt_splash_slide_up_10", (View) this.f43809vf, 320);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(m46962vf(context, 8.0f), m46962vf(context, 8.0f));
        layoutParams.leftMargin = m46962vf(context, 10.0f);
        this.f43809vf.setLayoutParams(layoutParams);
        linearLayout.addView(textView);
        linearLayout.addView(this.f43809vf);
        addView(linearLayout);
    }

    /* JADX INFO: renamed from: vf */
    public void m46965vf() {
        m46961t();
    }

    /* JADX INFO: renamed from: a */
    public void m46964a() {
        AnimatorSet animatorSet = this.f43808a;
        if (animatorSet == null || !animatorSet.isRunning()) {
            return;
        }
        this.f43808a.cancel();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m46964a();
    }

    /* JADX INFO: renamed from: t */
    private void m46961t() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f43809vf, "translationY", 0.0f, C11201y.m54956vf(getContext(), -3.0f));
        objectAnimatorOfFloat.setInterpolator(new CycleInterpolator(1.0f));
        objectAnimatorOfFloat.setDuration(1000L);
        objectAnimatorOfFloat.setRepeatCount(-1);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f43809vf, "alpha", 1.0f, 0.8f);
        objectAnimatorOfFloat2.setDuration(1000L);
        objectAnimatorOfFloat2.setInterpolator(new CycleInterpolator(1.0f));
        objectAnimatorOfFloat2.setRepeatCount(-1);
        this.f43808a.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        this.f43808a.setDuration(1000L);
        this.f43808a.start();
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i == 8) {
            m46964a();
        }
        super.setVisibility(i);
    }

    /* JADX INFO: renamed from: vf */
    private int m46962vf(Context context, float f) {
        return C11112ab.m54256t(context, f);
    }
}
