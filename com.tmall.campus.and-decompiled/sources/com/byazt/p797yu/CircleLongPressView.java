package com.byazt.p797yu;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.byazt.p505ln.C8822n;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p823zt.C11195g;
import com.byazt.p823zt.C11201y;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 151, 1382})
public class CircleLongPressView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public ImageView f50125a;

    /* JADX INFO: renamed from: dt */
    public TextView f50126dt;

    /* JADX INFO: renamed from: i */
    public RingProgressView f50127i;

    /* JADX INFO: renamed from: t */
    public ImageView f50128t;

    /* JADX INFO: renamed from: vf */
    public Context f50129vf;

    /* JADX INFO: renamed from: w */
    public AnimatorSet f50130w;

    public CircleLongPressView(Context context) {
        super(context);
        this.f50130w = new AnimatorSet();
        this.f50129vf = context;
        m53581i();
        m53582w();
    }

    /* JADX INFO: renamed from: i */
    private void m53581i() {
        FrameLayout frameLayout = new FrameLayout(this.f50129vf);
        this.f50127i = new RingProgressView(this.f50129vf);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) C11201y.m54956vf(this.f50129vf, 95.0f), (int) C11201y.m54956vf(this.f50129vf, 95.0f));
        layoutParams.gravity = 17;
        frameLayout.addView(this.f50127i, layoutParams);
        this.f50125a = new ImageView(this.f50129vf);
        int iM41060vf = C8822n.m41060vf(this.f50129vf, 60.0f);
        this.f50125a.setImageDrawable(C11195g.m54932vf(1, null, null, new int[]{iM41060vf, iM41060vf}, Integer.valueOf(C8822n.m41060vf(this.f50129vf, 1.0f)), Integer.valueOf(Color.parseColor("#80FFFFFF"))));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) C11201y.m54956vf(this.f50129vf, 75.0f), (int) C11201y.m54956vf(this.f50129vf, 75.0f));
        layoutParams2.gravity = 17;
        frameLayout.addView(this.f50125a, layoutParams2);
        this.f50128t = new ImageView(this.f50129vf);
        int iM41060vf2 = C8822n.m41060vf(this.f50129vf, 50.0f);
        this.f50128t.setImageDrawable(C11195g.m54932vf(1, Integer.valueOf(Color.parseColor("#80FFFFFF")), null, new int[]{iM41060vf2, iM41060vf2}, null, null));
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams((int) C11201y.m54956vf(this.f50129vf, 63.0f), (int) C11201y.m54956vf(this.f50129vf, 63.0f));
        layoutParams3.gravity = 17;
        frameLayout.addView(this.f50128t, layoutParams3);
        addView(frameLayout);
        TextView textView = new TextView(this.f50129vf);
        this.f50126dt = textView;
        textView.setTextColor(-1);
        this.f50126dt.setMaxLines(1);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 81;
        addView(this.f50126dt, layoutParams4);
    }

    /* JADX INFO: renamed from: w */
    private void m53582w() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f50128t, "scaleX", 1.0f, 0.9f);
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat.setRepeatMode(2);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f50128t, "scaleY", 1.0f, 0.9f);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        this.f50130w.setDuration(800L);
        this.f50130w.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
    }

    public void setGuideText(String str) {
        this.f50126dt.setText(str);
    }

    /* JADX INFO: renamed from: vf */
    public void m53586vf() {
        this.f50130w.start();
    }

    /* JADX INFO: renamed from: a */
    public void m53583a() {
        this.f50130w.cancel();
    }

    /* JADX INFO: renamed from: t */
    public void m53585t() {
        this.f50127i.m53679vf();
    }

    /* JADX INFO: renamed from: dt */
    public void m53584dt() {
        this.f50127i.m53677a();
        this.f50127i.m53678t();
    }
}
