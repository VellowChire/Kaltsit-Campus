package com.byazt.p797yu;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.p265ar.C7040fo;
import com.byazt.p505ln.C8825pw;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 151, 1798})
public class ShakeAnimationView extends LinearLayout {

    /* JADX INFO: renamed from: a */
    public TextView f50307a;

    /* JADX INFO: renamed from: dt */
    public ImageView f50308dt;

    /* JADX INFO: renamed from: fo */
    public C7040fo f50309fo;

    /* JADX INFO: renamed from: g */
    public LinearLayout f50310g;

    /* JADX INFO: renamed from: i */
    public C8825pw f50311i;

    /* JADX INFO: renamed from: mj */
    public TextView f50312mj;

    /* JADX INFO: renamed from: t */
    public TextView f50313t;

    /* JADX INFO: renamed from: vf */
    public int f50314vf;

    /* JADX INFO: renamed from: w */
    public TextView f50315w;

    /* JADX INFO: renamed from: y */
    public InterfaceC10986vf f50316y;

    /* JADX INFO: renamed from: z */
    public boolean f50317z;

    /* JADX INFO: renamed from: com.byazt.yu.ShakeAnimationView$vf */
    public interface InterfaceC10986vf {
        /* JADX INFO: renamed from: vf */
        void mo38503vf(boolean z);
    }

    public ShakeAnimationView(Context context, View view, C7040fo c7040fo, boolean z, int i) {
        super(context);
        this.f50309fo = c7040fo;
        this.f50317z = z;
        this.f50314vf = i;
        mo53688vf(context, view);
    }

    /* JADX INFO: renamed from: vf */
    public void mo53688vf(Context context, View view) {
        addView(view);
        this.f50310g = (LinearLayout) findViewById(2097610727);
        this.f50308dt = (ImageView) findViewById(2097610725);
        this.f50307a = (TextView) findViewById(2097610724);
        this.f50313t = (TextView) findViewById(2097610726);
        this.f50315w = (TextView) findViewById(2097610723);
        this.f50312mj = (TextView) findViewById(2097610728);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.parseColor("#57000000"));
        this.f50310g.setBackground(gradientDrawable);
    }

    public void setShakeText(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f50315w.setVisibility(8);
            this.f50312mj.setVisibility(8);
        } else {
            this.f50315w.setText(str);
        }
    }

    public LinearLayout getShakeLayout() {
        return this.f50310g;
    }

    public void setOnShakeViewListener(InterfaceC10986vf interfaceC10986vf) {
        this.f50316y = interfaceC10986vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m53687vf() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.start();
        postDelayed(new RunnableC109831(), 500L);
    }

    /* JADX INFO: renamed from: com.byazt.yu.ShakeAnimationView$1 */
    @InterfaceC10114vf(m49241vf = {0, 1, 151, 1435})
    public class RunnableC109831 implements Runnable {
        public RunnableC109831() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ShakeAnimationView.this.f50308dt != null) {
                final RotateAnimation rotateAnimation = new RotateAnimation(-14.0f, 14.0f, 1, 0.9f, 1, 0.9f);
                rotateAnimation.setInterpolator(new InterpolatorC10985a(null));
                rotateAnimation.setDuration(1000L);
                rotateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.byazt.yu.ShakeAnimationView.1.1
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        ShakeAnimationView.this.postDelayed(new Runnable() { // from class: com.byazt.yu.ShakeAnimationView.1.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ShakeAnimationView.this.f50308dt.startAnimation(rotateAnimation);
                            }
                        }, 250L);
                    }
                });
                ShakeAnimationView.this.f50308dt.startAnimation(rotateAnimation);
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.yu.ShakeAnimationView$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 151, 1451})
    public static class InterpolatorC10985a implements Interpolator {
        private InterpolatorC10985a() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            return f <= 0.25f ? (f * (-2.0f)) + 0.5f : f <= 0.5f ? (f * 4.0f) - 1.0f : f <= 0.75f ? (f * (-4.0f)) + 3.0f : (f * 2.0f) - 1.5f;
        }

        public /* synthetic */ InterpolatorC10985a(RunnableC109831 runnableC109831) {
            this();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isShown()) {
            if (this.f50311i == null) {
                this.f50311i = new C8825pw(getContext().getApplicationContext(), 1, this.f50317z);
            }
            this.f50311i.m41111vf(new C8825pw.vf() { // from class: com.byazt.yu.ShakeAnimationView.2
                @Override // com.byazt.p505ln.C8825pw.vf
                /* JADX INFO: renamed from: vf */
                public void mo29568vf(int i) {
                    boolean zM41114vf = ShakeAnimationView.this.f50311i != null ? ShakeAnimationView.this.f50311i.m41114vf() : false;
                    if (i == 1 && ShakeAnimationView.this.isShown() && ShakeAnimationView.this.f50316y != null) {
                        ShakeAnimationView.this.f50316y.mo38503vf(zM41114vf);
                    }
                }
            });
            if (this.f50309fo != null) {
                this.f50311i.m41108vf(r0.m27102vf());
                this.f50311i.m41107t(this.f50309fo.m27098mj());
                this.f50311i.m41105t(this.f50309fo.m27091a());
                this.f50311i.m41104i(this.f50309fo.m27094dt());
                this.f50311i.m41100a(this.f50309fo.m27099t());
                this.f50311i.m41116w(this.f50309fo.m27096i());
                this.f50311i.m41112vf(this.f50309fo.m27105w());
                this.f50311i.m41102a(this.f50309fo.m27106y());
                this.f50311i.m41115vf(this.f50314vf);
            }
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        C8825pw c8825pw = this.f50311i;
        if (c8825pw != null) {
            if (z) {
                c8825pw.m41115vf(this.f50314vf);
            } else {
                c8825pw.m41101a(this.f50314vf);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C8825pw c8825pw = this.f50311i;
        if (c8825pw != null) {
            c8825pw.m41101a(this.f50314vf);
        }
    }
}
