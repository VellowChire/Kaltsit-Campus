package com.byazt.p677ti;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.p271az.C7088k;
import com.byazt.p334dt.C7555a;
import com.byazt.p364fe.C7762a;
import com.byazt.p370fm.AbstractC7841vf;
import com.byazt.p370fm.NativeExpressView;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p730vw.C10374t;
import com.byazt.p817zn.C11112ab;

/* JADX INFO: renamed from: com.byazt.ti.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 468, 16})
public class C10122vf extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public NativeExpressView f45664a;

    /* JADX INFO: renamed from: dt */
    public C7088k f45665dt;

    /* JADX INFO: renamed from: fo */
    public String f45666fo;

    /* JADX INFO: renamed from: g */
    public boolean f45667g;

    /* JADX INFO: renamed from: i */
    public C7762a f45668i;

    /* JADX INFO: renamed from: mj */
    public C10374t f45669mj;

    /* JADX INFO: renamed from: t */
    public NativeExpressView f45670t;

    /* JADX INFO: renamed from: vf */
    public final Context f45671vf;

    /* JADX INFO: renamed from: w */
    public AbstractC7841vf f45672w;

    /* JADX INFO: renamed from: y */
    public int f45673y;

    public C10122vf(Context context, C7088k c7088k, C7762a c7762a) {
        super(context);
        this.f45666fo = C7555a.AD_TAG_BANNER;
        this.f45671vf = context;
        this.f45665dt = c7088k;
        this.f45668i = c7762a;
        mo49261vf();
    }

    /* JADX INFO: renamed from: vf */
    public void mo49261vf() {
        NativeExpressView nativeExpressView = new NativeExpressView(this.f45671vf, this.f45665dt, this.f45668i, this.f45666fo);
        this.f45664a = nativeExpressView;
        addView(nativeExpressView, new ViewGroup.LayoutParams(-1, -1));
    }

    /* JADX INFO: renamed from: vf */
    public void mo49262vf(C7088k c7088k, C7762a c7762a) {
        NativeExpressView nativeExpressView = new NativeExpressView(this.f45671vf, c7088k, c7762a, this.f45666fo);
        this.f45670t = nativeExpressView;
        nativeExpressView.setExpressInteractionListener(new AbstractC7841vf() { // from class: com.byazt.ti.vf.1
            @Override // com.byazt.p370fm.AbstractC7841vf
            /* JADX INFO: renamed from: vf */
            public void mo30497vf(View view, int i) {
                C10122vf c10122vf = C10122vf.this;
                AbstractC7841vf abstractC7841vf = c10122vf.f45672w;
                if (abstractC7841vf != null) {
                    abstractC7841vf.mo30497vf(c10122vf, i);
                }
            }

            @Override // com.byazt.p370fm.AbstractC7841vf
            /* JADX INFO: renamed from: vf */
            public void mo30496vf(View view, float f, float f2) {
                C10122vf.this.m49301vf(f, f2);
                C10122vf.this.m49302w();
            }
        });
        C11112ab.m54270vf((View) this.f45670t, 8);
        addView(this.f45670t, new ViewGroup.LayoutParams(-1, -1));
    }

    public void setVideoAdListener(C10374t c10374t) {
        this.f45669mj = c10374t;
    }

    public void setExpressInteractionListener(AbstractC7841vf abstractC7841vf) {
        this.f45672w = abstractC7841vf;
        NativeExpressView nativeExpressView = this.f45664a;
        if (nativeExpressView != null) {
            nativeExpressView.setExpressInteractionListener(new AbstractC7841vf() { // from class: com.byazt.ti.vf.2
                @Override // com.byazt.p370fm.AbstractC7841vf
                /* JADX INFO: renamed from: vf */
                public void mo30497vf(View view, int i) {
                    C10122vf c10122vf = C10122vf.this;
                    AbstractC7841vf abstractC7841vf2 = c10122vf.f45672w;
                    if (abstractC7841vf2 != null) {
                        abstractC7841vf2.mo30497vf(c10122vf, i);
                    }
                }

                @Override // com.byazt.p370fm.AbstractC7841vf
                /* JADX INFO: renamed from: vf */
                public void mo30498vf(View view, String str, int i) {
                    C10122vf c10122vf = C10122vf.this;
                    AbstractC7841vf abstractC7841vf2 = c10122vf.f45672w;
                    if (abstractC7841vf2 != null) {
                        abstractC7841vf2.mo30498vf(c10122vf, str, i);
                    }
                }

                @Override // com.byazt.p370fm.AbstractC7841vf
                /* JADX INFO: renamed from: vf */
                public void mo30496vf(View view, float f, float f2) {
                    if (!(view instanceof NativeExpressView) || !((NativeExpressView) view).m34438ot()) {
                        C10122vf.this.m49301vf(f, f2);
                    }
                    C10122vf c10122vf = C10122vf.this;
                    AbstractC7841vf abstractC7841vf2 = c10122vf.f45672w;
                    if (abstractC7841vf2 != null) {
                        abstractC7841vf2.mo30496vf(c10122vf, f, f2);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m49301vf(float f, float f2) {
        int iM54256t = C11112ab.m54256t(this.f45671vf, f);
        int iM54256t2 = C11112ab.m54256t(this.f45671vf, f2);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(iM54256t, iM54256t2);
        }
        layoutParams.width = iM54256t;
        layoutParams.height = iM54256t2;
        setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: i */
    public void mo49259i() {
        NativeExpressView nativeExpressView = this.f45664a;
        if (nativeExpressView != null) {
            nativeExpressView.m34439qa();
        }
    }

    /* JADX INFO: renamed from: dt */
    public void mo49258dt() {
        NativeExpressView nativeExpressView = this.f45664a;
        if (nativeExpressView != null) {
            removeView(nativeExpressView);
            this.f45664a.mo34384l();
            this.f45664a = null;
        }
        NativeExpressView nativeExpressView2 = this.f45670t;
        if (nativeExpressView2 != null) {
            removeView(nativeExpressView2);
            this.f45670t.mo34384l();
            this.f45670t = null;
        }
    }

    public NativeExpressView getCurView() {
        return this.f45664a;
    }

    public NativeExpressView getNextView() {
        return this.f45670t;
    }

    public void setDuration(int i) {
        this.f45673y = i;
    }

    /* JADX INFO: renamed from: vf */
    private ObjectAnimator m49300vf(NativeExpressView nativeExpressView) {
        return ObjectAnimator.ofFloat(nativeExpressView, "translationX", 0.0f, -getWidth());
    }

    /* JADX INFO: renamed from: a */
    private ObjectAnimator m49299a(NativeExpressView nativeExpressView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(nativeExpressView, "translationX", getWidth(), 0.0f);
        objectAnimatorOfFloat.addListener(new Animator.AnimatorListener() { // from class: com.byazt.ti.vf.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                C10122vf.this.f45667g = false;
            }
        });
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: t */
    public void mo49260t() {
        NativeExpressView nativeExpressView = this.f45670t;
        if (nativeExpressView != null) {
            nativeExpressView.m34439qa();
        }
    }

    /* JADX INFO: renamed from: w */
    public void m49302w() {
        if (this.f45667g || this.f45670t == null || this.f45664a == null) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(m49300vf(this.f45664a)).with(m49299a(this.f45670t));
        animatorSet.setDuration(this.f45673y).start();
        C11112ab.m54270vf((View) this.f45670t, 0);
        this.f45667g = true;
        NativeExpressView nativeExpressView = this.f45664a;
        this.f45664a = this.f45670t;
        this.f45670t = nativeExpressView;
        if (nativeExpressView != null) {
            removeView(nativeExpressView);
            this.f45670t.mo34384l();
            this.f45670t = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean mo49257a() {
        return this.f45670t != null;
    }
}
