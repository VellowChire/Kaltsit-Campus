package com.kwad.components.p890ad.fullscreen.p912c.p913a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Vibrator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.kwad.components.core.p1037t.C13981x;
import com.kwad.components.core.p976e.p979c.AlertDialogC13602b;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.p890ad.fullscreen.p911b.C13140a;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.p942e.AbstractC13273a;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13279g;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13287o;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.components.p890ad.widget.AbstractC13565a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.p1117g.C15044d;
import com.kwad.sdk.core.p1117g.InterfaceC15042b;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.helper.SlideConvertHelper;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.widget.C15642a;
import com.kwad.sdk.widget.GestureDetectorOnGestureListenerC15649h;
import com.kwad.sdk.widget.InterfaceC15645d;
import com.kwad.sdk.wrapper.C15668m;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.fullscreen.c.a.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13149f extends C13385b implements InterfaceC13287o, InterfaceC15042b, InterfaceC15645d {

    /* JADX INFO: renamed from: hu */
    private C15044d f55715hu;

    /* JADX INFO: renamed from: hw */
    private Vibrator f55716hw;

    /* JADX INFO: renamed from: kN */
    private ViewGroup f55717kN;

    /* JADX INFO: renamed from: kO */
    private TextView f55718kO;

    /* JADX INFO: renamed from: kP */
    private TextView f55719kP;

    /* JADX INFO: renamed from: kQ */
    private ImageView f55720kQ;

    /* JADX INFO: renamed from: kR */
    private FrameLayout f55721kR;

    /* JADX INFO: renamed from: kS */
    private ImageView f55722kS;

    /* JADX INFO: renamed from: kT */
    private FrameLayout f55723kT;

    /* JADX INFO: renamed from: kU */
    private TextView f55724kU;

    /* JADX INFO: renamed from: kV */
    @Nullable
    private Animator f55725kV;
    private InterfaceC13279g mPlayEndPageListener = new AbstractC13273a() { // from class: com.kwad.components.ad.fullscreen.c.a.f.1
        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13279g
        /* JADX INFO: renamed from: dd */
        public final void mo59968dd() {
            if (C13149f.this.f55717kN != null) {
                C13149f.this.f55717kN.setVisibility(8);
            }
            if (C13149f.this.f55723kT != null) {
                C13149f.this.f55723kT.setVisibility(8);
            }
            if (C13149f.this.f55715hu != null) {
                C13149f.this.f55715hu.m68506cc(C13149f.this.getContext());
            }
            if (C13149f.this.f55725kV != null) {
                C13149f.this.f55725kV.cancel();
                C13149f.this.f55725kV = null;
            }
        }
    };

    @Override // com.kwad.sdk.core.p1117g.InterfaceC15042b
    /* JADX INFO: renamed from: cj */
    public final void mo59570cj() {
    }

    @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13287o
    /* JADX INFO: renamed from: dx */
    public final int mo60030dx() {
        return C14445a.m66659h(getContext(), C14385R.dimen.ksad_fullscreen_shake_tips_title_marginBottom) + C14445a.m66659h(getContext(), C14385R.dimen.ksad_fullscreen_shake_tips_height);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.f57143uj.mAdTemplate);
        if (C13140a.m59979b(getContext(), this.f57143uj.mAdTemplate)) {
            this.f57143uj.m61052a(this);
            this.f57143uj.m61068b(this.mPlayEndPageListener);
            m60024dy();
            initView();
            m60020a(adInfoM69168eO);
            float fM69130ew = C15133b.m69130ew(adInfoM69168eO);
            boolean zM69133ex = C15133b.m69133ex(adInfoM69168eO);
            boolean zM69135ey = C15133b.m69135ey(adInfoM69168eO);
            C15044d c15044d = this.f55715hu;
            if (c15044d == null) {
                C15044d c15044d2 = new C15044d(zM69133ex, fM69130ew);
                this.f55715hu = c15044d2;
                c15044d2.m68504bG(zM69135ey);
                this.f55715hu.m68503a(this);
            } else {
                c15044d.m68507m(fM69130ew);
            }
            this.f55715hu.m68505cb(getContext());
            Context context = getContext();
            if (context != null) {
                this.f55716hw = (Vibrator) context.getSystemService("vibrator");
            }
            C13140a.m59976H(getContext());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003c  */
    /* JADX INFO: renamed from: dy */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m60024dy() {
        boolean z;
        final int dimensionPixelSize;
        int dimensionPixelSize2;
        final AdBaseFrameLayout adBaseFrameLayout = (AdBaseFrameLayout) findViewById(C14385R.id.ksad_root_container);
        ViewGroup viewGroup = (ViewGroup) C15668m.m71590a(getContext(), C14385R.layout.ksad_shake_center, adBaseFrameLayout, false);
        this.f55717kN = viewGroup;
        viewGroup.setVisibility(0);
        Resources resources = this.f55717kN.getResources();
        try {
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
        }
        if (C15132a.m68882bl(C15136e.m69168eO(this.f57143uj.mAdTemplate)) == 8) {
            z = this.f57143uj.mScreenOrientation == 0;
        }
        if (z) {
            dimensionPixelSize = resources.getDimensionPixelSize(C14385R.dimen.ksad_fullscreen_shake_tips_icon_live_shop_marginBottom);
        } else {
            dimensionPixelSize = resources.getDimensionPixelSize(C14385R.dimen.ksad_fullscreen_shake_tips_icon_marginBottom);
        }
        final int dimensionPixelSize3 = resources.getDimensionPixelSize(C14385R.dimen.ksad_fullscreen_shake_tips_icon_marginLeft);
        if (z) {
            dimensionPixelSize2 = resources.getDimensionPixelSize(C14385R.dimen.ksad_fullscreen_shake_tips_title_live_shop_marginBottom);
        } else {
            dimensionPixelSize2 = resources.getDimensionPixelSize(C14385R.dimen.ksad_fullscreen_shake_tips_title_marginBottom);
        }
        int dimensionPixelSize4 = resources.getDimensionPixelSize(C14385R.dimen.ksad_fullscreen_shake_tips_height);
        FrameLayout frameLayout = (FrameLayout) C15668m.m71590a(getContext(), C14385R.layout.ksad_shake_tips_title, adBaseFrameLayout, false);
        this.f55723kT = frameLayout;
        this.f55724kU = (TextView) frameLayout.findViewById(C14385R.id.ksad_shake_tips_label);
        this.f55723kT.setVisibility(4);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, dimensionPixelSize4);
        layoutParams.leftMargin = dimensionPixelSize3;
        layoutParams.bottomMargin = dimensionPixelSize2;
        layoutParams.gravity = 83;
        adBaseFrameLayout.addView(this.f55723kT, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        adBaseFrameLayout.addView(this.f55717kN, layoutParams2);
        C14552c.m67139b(this.f57143uj.mAdTemplate, 185, (JSONObject) null);
        this.f55717kN.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.fullscreen.c.a.f.6
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                int height = adBaseFrameLayout.getHeight();
                C13149f c13149f = C13149f.this;
                c13149f.f55725kV = c13149f.m60015a(dimensionPixelSize3, height - dimensionPixelSize);
                if (C13149f.this.f55725kV != null) {
                    C13149f.this.f55725kV.start();
                }
            }
        });
    }

    private void initView() {
        this.f55718kO = (TextView) this.f55717kN.findViewById(C14385R.id.ksad_shake_center_title);
        this.f55719kP = (TextView) this.f55717kN.findViewById(C14385R.id.ksad_shake_center_sub_title);
        this.f55720kQ = (ImageView) this.f55717kN.findViewById(C14385R.id.ksad_shake_center_icon);
        this.f55721kR = (FrameLayout) this.f55717kN.findViewById(C14385R.id.ksad_shake_center_circle_area);
        this.f55722kS = (ImageView) this.f55717kN.findViewById(C14385R.id.ksad_shake_center_circle_area_bg);
        new GestureDetectorOnGestureListenerC15649h(getContext(), this.f55717kN, this);
    }

    /* JADX INFO: renamed from: a */
    private void m60020a(AdInfo adInfo) {
        String strM69074eB = C15133b.m69074eB(adInfo);
        TextView textView = this.f55718kO;
        if (textView != null) {
            textView.setText(strM69074eB);
        }
        TextView textView2 = this.f55724kU;
        if (textView2 != null) {
            textView2.setText(strM69074eB);
        }
        String strM60019a = m60019a(this.f57143uj, adInfo);
        TextView textView3 = this.f55719kP;
        if (textView3 != null) {
            textView3.setText("或点击" + strM60019a);
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m60019a(C13290g c13290g, AdInfo adInfo) {
        String strM69076eD = C15133b.m69076eD(adInfo);
        C13609d c13609d = c13290g.mApkDownloadHelper;
        if (!C15132a.m68802aL(adInfo) || c13609d == null) {
            return strM69076eD;
        }
        int iM63313qn = c13609d.m63313qn();
        AdMatrixInfo.DownloadTexts downloadTextsM69078eF = C15133b.m69078eF(adInfo);
        if (iM63313qn == 8) {
            return downloadTextsM69078eF.installAppLabel;
        }
        if (iM63313qn == 12) {
            return downloadTextsM69078eF.openAppLabel;
        }
        return downloadTextsM69078eF.adActionDescription;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    /* JADX INFO: renamed from: a */
    public Animator m60015a(float f, float f2) {
        if (this.f55717kN == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        Resources resources = this.f55717kN.getResources();
        Animator animatorM64764a = C13981x.m64764a((View) this.f55720kQ, (Interpolator) null, 100L, 16.0f);
        animatorM64764a.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.fullscreen.c.a.f.7
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                C13149f.this.f55720kQ.setPivotX(C13149f.this.f55720kQ.getWidth());
                C13149f.this.f55720kQ.setPivotY(C13149f.this.f55720kQ.getHeight());
            }
        });
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f55717kN, "translationX", f - (this.f55717kN.getLeft() + (this.f55717kN.getWidth() / 2.0f)));
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f55717kN, "translationY", f2 - (this.f55717kN.getTop() + (this.f55717kN.getHeight() / 2.0f)));
        float dimension = resources.getDimension(C14385R.dimen.ksad_fullscreen_shake_tips_height);
        final float dimension2 = resources.getDimension(C14385R.dimen.ksad_fullscreen_shake_tips_icon_size);
        float width = this.f55721kR.getWidth();
        float width2 = this.f55720kQ.getWidth();
        if (width == 0.0f || width2 == 0.0f) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(width, dimension);
        valueAnimatorOfFloat.addUpdateListener(new AbstractC13565a(this.f55722kS) { // from class: com.kwad.components.ad.fullscreen.c.a.f.8
            @Override // com.kwad.components.p890ad.widget.AbstractC13565a
            /* JADX INFO: renamed from: a */
            public final void mo60031a(ViewGroup.LayoutParams layoutParams, Object obj) {
                float fFloatValue = ((Float) obj).floatValue();
                if (layoutParams != null) {
                    int i = (int) fFloatValue;
                    layoutParams.height = i;
                    layoutParams.width = i;
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(width2, dimension2);
        valueAnimatorOfFloat2.addUpdateListener(new AbstractC13565a(this.f55720kQ) { // from class: com.kwad.components.ad.fullscreen.c.a.f.9
            @Override // com.kwad.components.p890ad.widget.AbstractC13565a
            /* JADX INFO: renamed from: a */
            public final void mo60031a(ViewGroup.LayoutParams layoutParams, Object obj) {
                float fFloatValue = ((Float) obj).floatValue();
                if (layoutParams != null) {
                    int i = (int) fFloatValue;
                    layoutParams.height = i;
                    layoutParams.width = i;
                }
            }
        });
        int color = resources.getColor(C14385R.color.ksad_shake_icon_bg_start_color);
        final int color2 = resources.getColor(C14385R.color.ksad_reward_main_color);
        final int dimensionPixelSize = resources.getDimensionPixelSize(C14385R.dimen.ksad_fullscreen_shake_tips_icon_stroke_size);
        ValueAnimator valueAnimatorOfArgb = C15642a.ofArgb(color, color2);
        valueAnimatorOfArgb.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.fullscreen.c.a.f.10
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                try {
                    int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    GradientDrawable gradientDrawable = (GradientDrawable) C13149f.this.f55722kS.getBackground();
                    gradientDrawable.mutate();
                    gradientDrawable.setColor(iIntValue);
                    if (iIntValue == color2) {
                        gradientDrawable.setStroke(dimensionPixelSize, -1);
                    }
                    C13149f.this.f55722kS.setBackground(gradientDrawable);
                } catch (Throwable th) {
                    C14994c.printStackTrace(th);
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.setDuration(200L);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.fullscreen.c.a.f.11
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                try {
                    float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    C13149f.this.f55718kO.setAlpha(fFloatValue);
                    C13149f.this.f55719kP.setAlpha(fFloatValue);
                } catch (Throwable th) {
                    C14994c.printStackTrace(th);
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(this.f55718kO.getHeight(), 0.0f);
        valueAnimatorOfFloat4.addUpdateListener(new AbstractC13565a(this.f55718kO) { // from class: com.kwad.components.ad.fullscreen.c.a.f.12
            @Override // com.kwad.components.p890ad.widget.AbstractC13565a
            /* JADX INFO: renamed from: a */
            public final void mo60031a(ViewGroup.LayoutParams layoutParams, Object obj) {
                layoutParams.height = (int) ((Float) obj).floatValue();
            }
        });
        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(this.f55719kP.getHeight(), 0.0f);
        valueAnimatorOfFloat5.addUpdateListener(new AbstractC13565a(this.f55719kP) { // from class: com.kwad.components.ad.fullscreen.c.a.f.13
            @Override // com.kwad.components.p890ad.widget.AbstractC13565a
            /* JADX INFO: renamed from: a */
            public final void mo60031a(ViewGroup.LayoutParams layoutParams, Object obj) {
                layoutParams.height = (int) ((Float) obj).floatValue();
            }
        });
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setDuration(500L);
        animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfArgb, valueAnimatorOfFloat4, valueAnimatorOfFloat5);
        AnimatorSet animatorSet3 = new AnimatorSet();
        final Animator animatorClone = animatorM64764a.clone();
        animatorClone.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.fullscreen.c.a.f.2

            /* JADX INFO: renamed from: kX */
            private boolean f55734kX = false;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                C13149f.this.f55720kQ.setPivotX(dimension2);
                C13149f.this.f55720kQ.setPivotY(dimension2);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                this.f55734kX = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (this.f55734kX) {
                    return;
                }
                animatorClone.start();
            }
        });
        final ViewGroup.LayoutParams layoutParams = this.f55723kT.getLayoutParams();
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, resources.getDimension(C14385R.dimen.ksad_fullscreen_shake_tips_width)).setDuration(500L);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.fullscreen.c.a.f.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                try {
                    C13149f.this.f55723kT.setVisibility(0);
                    layoutParams.width = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    C13149f.this.f55723kT.setLayoutParams(layoutParams);
                } catch (Throwable th) {
                    C14994c.printStackTrace(th);
                }
            }
        });
        animatorSet3.playTogether(animatorClone, duration, ObjectAnimator.ofFloat(this.f55724kU, "alpha", 0.0f, 1.0f).setDuration(500L));
        animatorSet.playSequentially(animatorM64764a, animatorM64764a.clone(), animatorM64764a.clone(), valueAnimatorOfFloat3, animatorSet2, animatorSet3);
        return animatorSet;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        ViewGroup viewGroup = this.f55717kN;
        if (viewGroup != null) {
            if (viewGroup.getParent() != null) {
                ((ViewGroup) this.f55717kN.getParent()).removeView(this.f55717kN);
            }
            this.f55717kN = null;
        }
        C15599by.m71277b(getContext(), this.f55716hw);
        this.f55716hw = null;
        Animator animator = this.f55725kV;
        if (animator != null) {
            animator.cancel();
            this.f55725kV = null;
        }
        this.f57143uj.m61077c(this.mPlayEndPageListener);
    }

    @Override // com.kwad.sdk.core.p1117g.InterfaceC15042b
    /* JADX INFO: renamed from: a */
    public final void mo59569a(double d) {
        C14962b.m68046LW();
        Activity currentActivity = C14962b.getCurrentActivity();
        Activity activity = getActivity();
        boolean z = activity != null && activity.equals(currentActivity);
        if (AlertDialogC13602b.m63143pG() || !z) {
            C15599by.m71276a(new Runnable() { // from class: com.kwad.components.ad.fullscreen.c.a.f.4
                @Override // java.lang.Runnable
                public final void run() {
                    C13149f.this.f55715hu.m68502NJ();
                }
            }, null, 500L);
            return;
        }
        if (this.f57143uj != null) {
            C14554b c14554b = new C14554b();
            c14554b.m67246j(d);
            this.f57143uj.m61048a(1, getContext(), 157, 1, 0L, false, c14554b);
        }
        C15599by.m71276a(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.fullscreen.c.a.f.5
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14994c.m68247d("ShakePresenter", "onShakeEvent openGate2");
                C13149f.this.f55715hu.m68502NJ();
            }
        }, null, 500L);
        C15599by.m71275a(getContext(), this.f55716hw);
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59076a(View view) {
        this.f57143uj.m61046a(1, getContext(), 158, 1);
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59077a(View view, float f, float f2, float f3, float f4) {
        if (SlideConvertHelper.m68772a(this.f57143uj.mAdTemplate, f, f2, f3, f4)) {
            this.f57143uj.m61046a(1, getContext(), 158, 1);
        }
    }
}
