package com.bytedance.sdk.openadsdk.core.activity.base;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Outline;
import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.byazt.lrx.SSWebView;
import com.byazt.p505ln.C8826qa;
import com.byazt.p624re.BottomGradientHintView;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11112ab;

/* JADX INFO: loaded from: classes4.dex */
public class TTSevenScreenWebPageActivity extends TTWebPageActivity {

    /* JADX INFO: renamed from: b */
    private View f52151b;

    /* JADX INFO: renamed from: bp */
    private int f52152bp;

    /* JADX INFO: renamed from: d */
    private boolean f52153d;

    /* JADX INFO: renamed from: dg */
    private BottomGradientHintView f52155dg;

    /* JADX INFO: renamed from: dh */
    private boolean f52156dh;

    /* JADX INFO: renamed from: em */
    private float f52157em;

    /* JADX INFO: renamed from: f */
    private int f52158f;

    /* JADX INFO: renamed from: if */
    private GestureDetector f52159if;

    /* JADX INFO: renamed from: jr */
    private GestureDetector f52160jr;

    /* JADX INFO: renamed from: k */
    private int f52161k;

    /* JADX INFO: renamed from: ls */
    private long f52162ls;

    /* JADX INFO: renamed from: m */
    private int f52163m;

    /* JADX INFO: renamed from: oi */
    private View f52166oi;

    /* JADX INFO: renamed from: or */
    private boolean f52167or;

    /* JADX INFO: renamed from: sh */
    private FrameLayout f52169sh;

    /* JADX INFO: renamed from: x */
    private float f52172x;

    /* JADX INFO: renamed from: xp */
    private float f52173xp;

    /* JADX INFO: renamed from: yf */
    private float f52174yf;

    /* JADX INFO: renamed from: yq */
    private float f52175yq;

    /* JADX INFO: renamed from: po */
    private boolean f52168po = false;

    /* JADX INFO: renamed from: ab */
    private boolean f52149ab = false;

    /* JADX INFO: renamed from: mp */
    private boolean f52164mp = false;

    /* JADX INFO: renamed from: o */
    private int f52165o = 0;

    /* JADX INFO: renamed from: u */
    private Rect f52171u = new Rect();

    /* JADX INFO: renamed from: au */
    private Rect f52150au = new Rect();

    /* JADX INFO: renamed from: dd */
    private Rect f52154dd = new Rect();

    /* JADX INFO: renamed from: tc */
    private boolean f52170tc = true;

    @Override // com.byazt.p452iz.BaseLandingPageActivity
    /* JADX INFO: renamed from: fo */
    public void mo38789fo() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity
    /* JADX INFO: renamed from: z */
    public int mo55571z() {
        return -1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity, com.byazt.p452iz.BaseLandingPageActivity
    /* JADX INFO: renamed from: mj */
    public View mo38792mj() {
        m55547ju();
        this.f52151b = super.mo38792mj();
        FrameLayout frameLayout = new FrameLayout(this);
        this.f52169sh = frameLayout;
        if (this.f52151b == null) {
            C8826qa.m41126t("mSevenScreenContainer is null");
            C10944h.m53426vf().m53487vf("sc_finish", (Throwable) null);
            finish();
            return this.f52169sh;
        }
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f52166oi = new View(this);
        this.f52166oi.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.f52166oi.setBackgroundColor(Integer.MIN_VALUE);
        this.f52166oi.setAlpha(0.0f);
        this.f52166oi.setVisibility(8);
        this.f52169sh.addView(this.f52166oi);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.topMargin = this.f52158f;
        this.f52151b.setLayoutParams(layoutParams);
        this.f52151b.setBackgroundColor(-1);
        this.f52169sh.addView(this.f52151b);
        return this.f52169sh;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m55563vf(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f52175yq = motionEvent.getY();
            this.f52173xp = 0.0f;
            return false;
        }
        if (action != 2) {
            return false;
        }
        float y = motionEvent.getY() - this.f52175yq;
        this.f52173xp = y;
        return this.f52170tc && y > 0.0f;
    }

    /* JADX INFO: renamed from: a */
    private boolean m55530a(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z = false;
        if (action == 0) {
            this.f52162ls = System.currentTimeMillis();
            this.f52172x = motionEvent.getX();
            this.f52174yf = motionEvent.getY();
            this.f52175yq = motionEvent.getY();
            this.f52173xp = 0.0f;
        } else if (action == 2) {
            float fAbs = Math.abs(motionEvent.getX() - this.f52172x);
            float fAbs2 = Math.abs(motionEvent.getY() - this.f52174yf);
            float fM54256t = C11112ab.m54256t(this.f37312i, 5.0f);
            if (fAbs > fM54256t || fAbs2 > fM54256t) {
                z = true;
            }
        }
        BottomGradientHintView bottomGradientHintView = this.f52155dg;
        if (bottomGradientHintView != null && bottomGradientHintView.getVisibility() == 0) {
            this.f52155dg.setVisibility(8);
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public boolean m55555t(MotionEvent motionEvent) {
        ImageView imageView = this.f37311h;
        if (imageView != null) {
            imageView.getHitRect(this.f52171u);
        }
        ImageView imageView2 = this.f37316lg;
        if (imageView2 != null) {
            imageView2.getHitRect(this.f52150au);
        }
        TextView textView = this.f37304cz;
        if (textView != null) {
            textView.getHitRect(this.f52154dd);
        }
        this.f52153d = this.f52171u.contains((int) motionEvent.getX(), (int) motionEvent.getY());
        this.f52167or = this.f52150au.contains((int) motionEvent.getX(), (int) motionEvent.getY());
        boolean zContains = this.f52154dd.contains((int) motionEvent.getX(), (int) motionEvent.getY());
        this.f52156dh = zContains;
        if (this.f52153d || this.f52167or || zContains || this.f52164mp || !this.f52168po) {
            return false;
        }
        return this.f52149ab ? m55563vf(motionEvent) : m55530a(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dt */
    public boolean m55536dt(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 2) {
                m55529a((int) Math.min(Math.max(this.f52157em + (motionEvent.getY() - this.f52175yq), 0.0f), this.f52163m));
                return true;
            }
            if (action != 3) {
                return false;
            }
        }
        int iM55549lg = m55549lg();
        if (!this.f52149ab) {
            int i = iM55549lg - this.f52158f;
            if (i > this.f52152bp) {
                m55534cz();
                return true;
            }
            if (Math.abs(i) > this.f52152bp) {
                m55545jq();
                return true;
            }
            m55558tn();
            return true;
        }
        if (iM55549lg > this.f52152bp) {
            m55558tn();
            return true;
        }
        this.f52149ab = false;
        m55545jq();
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity
    /* JADX INFO: renamed from: l */
    public LinearLayout mo55570l() {
        return new LinearLayout(this.f37312i) { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.1
            @Override // android.view.ViewGroup
            public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
                return TTSevenScreenWebPageActivity.this.m55555t(motionEvent);
            }

            @Override // android.view.View
            public boolean onTouchEvent(MotionEvent motionEvent) {
                if (TTSevenScreenWebPageActivity.this.f52164mp || !TTSevenScreenWebPageActivity.this.f52168po || TTSevenScreenWebPageActivity.this.f52153d || TTSevenScreenWebPageActivity.this.f52167or || TTSevenScreenWebPageActivity.this.f52156dh) {
                    return false;
                }
                return TTSevenScreenWebPageActivity.this.m55536dt(motionEvent) || super.onTouchEvent(motionEvent);
            }
        };
    }

    @Override // com.byazt.p452iz.BaseLandingPageActivity
    /* JADX INFO: renamed from: t */
    public void mo38793t() {
        super.mo38793t();
    }

    @Override // com.byazt.p452iz.BaseLandingPageActivity
    /* JADX INFO: renamed from: y */
    public boolean mo38802y() {
        if (!super.mo38802y()) {
            m55534cz();
        }
        return true;
    }

    @Override // com.byazt.p452iz.BaseLandingPageActivity
    /* JADX INFO: renamed from: dt */
    public void mo38788dt() {
        mo38799vf("detail_skip");
        m55534cz();
    }

    /* JADX INFO: renamed from: ju */
    private void m55547ju() {
        int i = getResources().getDisplayMetrics().heightPixels;
        this.f52163m = i;
        this.f52161k = i;
        this.f52158f = (int) (i * 0.3f);
        this.f52152bp = C11112ab.m54256t(this, 55.0f);
        this.f52165o = C11112ab.m54256t(this, 44.0f);
    }

    @Override // com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity, com.byazt.p452iz.BaseLandingPageActivity
    /* JADX INFO: renamed from: i */
    public void mo38791i() {
        super.mo38791i();
        this.f52155dg = new BottomGradientHintView(this);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, C11112ab.m54256t(this, 80.0f));
        layoutParams.gravity = 80;
        this.f52155dg.setVisibility(8);
        this.f52155dg.setAlpha(0.0f);
        this.f52169sh.addView(this.f52155dg, layoutParams);
    }

    @Override // com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity, com.byazt.p452iz.BaseLandingPageActivity
    /* JADX INFO: renamed from: w */
    public void mo38801w() {
        super.mo38801w();
        m55542h();
        m55553qa();
    }

    /* JADX INFO: renamed from: h */
    private void m55542h() {
        this.f52159if = new GestureDetector(this, new GestureDetector.SimpleOnGestureListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.12
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                if (!TTSevenScreenWebPageActivity.this.f52168po || TTSevenScreenWebPageActivity.this.f52164mp) {
                    return false;
                }
                TTSevenScreenWebPageActivity.this.m55534cz();
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent) {
                if (!TTSevenScreenWebPageActivity.this.f52168po || TTSevenScreenWebPageActivity.this.f52164mp) {
                    return false;
                }
                TTSevenScreenWebPageActivity.this.m55534cz();
                return true;
            }
        });
        this.f52160jr = new GestureDetector(this, new GestureDetector.SimpleOnGestureListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.17
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                if (!TTSevenScreenWebPageActivity.this.f52168po || TTSevenScreenWebPageActivity.this.f52164mp) {
                    return true;
                }
                TTSevenScreenWebPageActivity.this.f52175yq = motionEvent.getY();
                TTSevenScreenWebPageActivity.this.f52157em = r2.m55549lg();
                return true;
            }
        });
        this.f52166oi.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.18
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (TTSevenScreenWebPageActivity.this.f52168po) {
                    return TTSevenScreenWebPageActivity.this.f52159if.onTouchEvent(motionEvent);
                }
                return false;
            }
        });
        this.f52151b.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.19
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (TTSevenScreenWebPageActivity.this.f52168po) {
                    return TTSevenScreenWebPageActivity.this.f52160jr.onTouchEvent(motionEvent);
                }
                return false;
            }
        });
        SSWebView sSWebView = this.f37303cp;
        if (sSWebView != null) {
            sSWebView.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.20
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (TTSevenScreenWebPageActivity.this.f52168po && !TTSevenScreenWebPageActivity.this.f52149ab && !TTSevenScreenWebPageActivity.this.f52153d && !TTSevenScreenWebPageActivity.this.f52167or && !TTSevenScreenWebPageActivity.this.f52156dh) {
                        int action = motionEvent.getAction();
                        if (action != 0) {
                            if (action != 1) {
                                if (action == 2) {
                                    return true;
                                }
                                if (action != 3) {
                                    return false;
                                }
                            }
                            long jCurrentTimeMillis = System.currentTimeMillis() - TTSevenScreenWebPageActivity.this.f52162ls;
                            float fAbs = Math.abs(motionEvent.getX() - TTSevenScreenWebPageActivity.this.f52172x);
                            float fAbs2 = Math.abs(motionEvent.getY() - TTSevenScreenWebPageActivity.this.f52174yf);
                            int iM54256t = C11112ab.m54256t(TTSevenScreenWebPageActivity.this.f37312i, 5.0f);
                            if (jCurrentTimeMillis < 200) {
                                float f = iM54256t;
                                if (fAbs < f && fAbs2 < f) {
                                    return false;
                                }
                            }
                            return true;
                        }
                        TTSevenScreenWebPageActivity.this.f52162ls = System.currentTimeMillis();
                        TTSevenScreenWebPageActivity.this.f52172x = motionEvent.getX();
                        TTSevenScreenWebPageActivity.this.f52174yf = motionEvent.getY();
                    }
                    return false;
                }
            });
            this.f37303cp.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.21
                @Override // android.view.View.OnScrollChangeListener
                public void onScrollChange(View view, int i, int i2, int i3, int i4) {
                    TTSevenScreenWebPageActivity.this.f52170tc = i2 == 0;
                }
            });
        }
        ImageView imageView = this.f37311h;
        if (imageView != null) {
            imageView.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.22
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (motionEvent.getAction() == 1) {
                        view.performClick();
                    }
                    return true;
                }
            });
        }
        ImageView imageView2 = this.f37316lg;
        if (imageView2 != null) {
            imageView2.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.23
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (motionEvent.getAction() == 1) {
                        view.performClick();
                    }
                    return true;
                }
            });
        }
        TextView textView = this.f37304cz;
        if (textView != null) {
            textView.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.2
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (motionEvent.getAction() == 1) {
                        view.performClick();
                    }
                    return true;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m55529a(int i) {
        View view = this.f52151b;
        if (view == null) {
            return;
        }
        try {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
            layoutParams.topMargin = i;
            this.f52151b.setLayoutParams(layoutParams);
            this.f52157em = i;
        } catch (Exception e) {
            C10944h.m53426vf().m53487vf("sc_updateContainerTop", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: lg */
    public int m55549lg() {
        try {
            return ((FrameLayout.LayoutParams) this.f52151b.getLayoutParams()).topMargin;
        } catch (Exception e) {
            C10944h.m53426vf().m53487vf("sc_getContainerTop", e);
            return (int) this.f52157em;
        }
    }

    /* JADX INFO: renamed from: qa */
    private void m55553qa() {
        this.f52164mp = true;
        this.f52166oi.setVisibility(0);
        this.f52155dg.setVisibility(0);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (TTSevenScreenWebPageActivity.this.f52166oi != null) {
                    TTSevenScreenWebPageActivity.this.f52166oi.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                if (TTSevenScreenWebPageActivity.this.f52155dg != null) {
                    TTSevenScreenWebPageActivity.this.f52155dg.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
            }
        });
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.4
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (TTSevenScreenWebPageActivity.this.f52155dg != null) {
                    TTSevenScreenWebPageActivity.this.f52155dg.m46965vf();
                }
            }
        });
        valueAnimatorOfFloat.start();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.f52163m, this.f52158f);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                TTSevenScreenWebPageActivity.this.m55529a(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        valueAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.6
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                TTSevenScreenWebPageActivity.this.f52168po = true;
                TTSevenScreenWebPageActivity.this.f52164mp = false;
                TTSevenScreenWebPageActivity.this.f52157em = r3.f52158f;
                if (TTSevenScreenWebPageActivity.this.f52155dg != null) {
                    TTSevenScreenWebPageActivity.this.f52155dg.setVisibility(0);
                }
            }
        });
        valueAnimatorOfInt.start();
        m55561vf(C11112ab.m54256t(this, 20.0f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cz */
    public void m55534cz() {
        this.f52164mp = true;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.7
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (TTSevenScreenWebPageActivity.this.f52166oi != null) {
                    TTSevenScreenWebPageActivity.this.f52166oi.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
                if (TTSevenScreenWebPageActivity.this.f52155dg != null) {
                    TTSevenScreenWebPageActivity.this.f52155dg.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                }
            }
        });
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.8
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (TTSevenScreenWebPageActivity.this.f52166oi != null) {
                    TTSevenScreenWebPageActivity.this.f52166oi.setVisibility(8);
                }
                if (TTSevenScreenWebPageActivity.this.f52155dg != null) {
                    TTSevenScreenWebPageActivity.this.f52155dg.setVisibility(8);
                }
            }
        });
        valueAnimatorOfFloat.start();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(m55549lg(), this.f52163m);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.9
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                TTSevenScreenWebPageActivity.this.m55529a(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        valueAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.10
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                TTSevenScreenWebPageActivity.this.f52168po = false;
                TTSevenScreenWebPageActivity.this.f52149ab = false;
                TTSevenScreenWebPageActivity.this.f52164mp = false;
                TTSevenScreenWebPageActivity.this.finish();
            }
        });
        valueAnimatorOfInt.start();
    }

    /* JADX INFO: renamed from: jq */
    private void m55545jq() {
        if (this.f52164mp || this.f52149ab) {
            return;
        }
        this.f52164mp = true;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(m55549lg(), 0);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.11
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                TTSevenScreenWebPageActivity.this.m55529a(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        valueAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.13
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                TTSevenScreenWebPageActivity.this.f52149ab = true;
                TTSevenScreenWebPageActivity.this.f52164mp = false;
                TTSevenScreenWebPageActivity.this.f52157em = 0.0f;
                if (TTSevenScreenWebPageActivity.this.f52155dg != null) {
                    TTSevenScreenWebPageActivity.this.f52155dg.setVisibility(8);
                }
                TTSevenScreenWebPageActivity.this.m55561vf(0.0f);
            }
        });
        valueAnimatorOfInt.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m55561vf(final float f) {
        View view = this.f52151b;
        if (view != null) {
            view.setOutlineProvider(new ViewOutlineProvider() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.14
                @Override // android.view.ViewOutlineProvider
                public void getOutline(View view2, Outline outline) {
                    outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), f);
                }
            });
            this.f52151b.setClipToOutline(true);
        }
    }

    /* JADX INFO: renamed from: tn */
    private void m55558tn() {
        if (this.f52164mp || !this.f52168po) {
            return;
        }
        this.f52164mp = true;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(m55549lg(), this.f52158f);
        valueAnimatorOfInt.setDuration(300L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.15
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                TTSevenScreenWebPageActivity.this.m55529a(((Integer) valueAnimator.getAnimatedValue()).intValue());
            }
        });
        valueAnimatorOfInt.addListener(new AnimatorListenerAdapter() { // from class: com.bytedance.sdk.openadsdk.core.activity.base.TTSevenScreenWebPageActivity.16
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                TTSevenScreenWebPageActivity.this.f52149ab = false;
                TTSevenScreenWebPageActivity.this.f52164mp = false;
                TTSevenScreenWebPageActivity.this.f52157em = r2.f52158f;
            }
        });
        valueAnimatorOfInt.start();
        m55561vf(C11112ab.m54256t(this, 20.0f));
    }

    @Override // com.bytedance.sdk.openadsdk.core.activity.base.TTWebPageActivity, com.byazt.p452iz.BaseLandingPageActivity, com.byazt.p452iz.BaseThemeActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        BottomGradientHintView bottomGradientHintView = this.f52155dg;
        if (bottomGradientHintView != null) {
            bottomGradientHintView.m46964a();
        }
    }
}
