package com.byazt.p637rs;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.byazt.p505ln.C8819lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 875, 898})
public class SmallSlideView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    public final C9837a f44146a;

    /* JADX INFO: renamed from: dt */
    public ObjectAnimator f44147dt;

    /* JADX INFO: renamed from: t */
    public ObjectAnimator f44148t;

    /* JADX INFO: renamed from: vf */
    public final View f44149vf;

    public SmallSlideView(Context context) {
        super(context);
        View c9838vf = new C9838vf(context);
        this.f44149vf = c9838vf;
        C9837a c9837a = new C9837a(context);
        this.f44146a = c9837a;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(C11112ab.m54256t(context, 10.0f), 0);
        layoutParams.setMargins(0, C11112ab.m54256t(context, 8.0f), 0, C11112ab.m54256t(context, 8.0f));
        layoutParams.addRule(14);
        layoutParams.addRule(12);
        addView(c9837a, layoutParams);
        addView(c9838vf);
        setLayoutParams(new LinearLayout.LayoutParams(C11112ab.m54256t(context, 80.0f), C11112ab.m54256t(context, 80.0f)));
    }

    /* JADX INFO: renamed from: vf */
    public void m47259vf() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f44149vf, "translationY", C11112ab.m54256t(getContext(), 30.0f), C11112ab.m54256t(getContext(), -20.0f));
        this.f44148t = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(800L);
        this.f44148t.setRepeatCount(1);
        this.f44148t.setRepeatMode(1);
        this.f44148t.start();
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this.f44146a, "newHeight", C11112ab.m54256t(getContext(), 0.0f), C11112ab.m54256t(getContext(), 48.0f));
        this.f44147dt = objectAnimatorOfInt;
        objectAnimatorOfInt.setDuration(800L);
        this.f44147dt.setRepeatCount(1);
        this.f44147dt.setRepeatMode(1);
        this.f44147dt.start();
    }

    /* JADX INFO: renamed from: a */
    public void m47258a() {
        ObjectAnimator objectAnimator = this.f44148t;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        ObjectAnimator objectAnimator2 = this.f44147dt;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
    }

    /* JADX INFO: renamed from: com.byazt.rs.SmallSlideView$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 875, 1641})
    public static class C9838vf extends FrameLayout {
        public C9838vf(Context context) {
            super(context);
            ImageView imageView = new ImageView(context);
            C8819lg.m41042vf(context, "tt_splash_slide_up_finger", imageView, 320);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.leftMargin = C11112ab.m54256t(context, 38.0f);
            layoutParams.bottomMargin = C11112ab.m54256t(context, 10.0f);
            ImageView imageView2 = new ImageView(context);
            C8819lg.m41042vf(context, "tt_splash_slide_up_circle", imageView2, 320);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
            int iM54256t = C11112ab.m54256t(context, 30.0f);
            layoutParams2.setMargins(iM54256t, iM54256t, iM54256t, iM54256t);
            addView(imageView2, layoutParams2);
            addView(imageView, layoutParams);
        }
    }

    /* JADX INFO: renamed from: com.byazt.rs.SmallSlideView$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 875, 2001})
    public static class C9837a extends FrameLayout {
        public C9837a(Context context) {
            super(context);
            ImageView imageView = new ImageView(context);
            C8819lg.m41041vf(context, "tt_splash_slide_up_bg", (View) imageView, 320);
            addView(imageView);
        }
    }
}
