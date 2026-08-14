package com.kwad.components.p890ad.reward.presenter;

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
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.p942e.AbstractC13273a;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13279g;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13287o;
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
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.widget.C15642a;
import com.kwad.sdk.wrapper.C15668m;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.t */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13448t extends C13385b implements View.OnClickListener, InterfaceC13287o, InterfaceC15042b {

    /* JADX INFO: renamed from: hu */
    private C15044d f57614hu;

    /* JADX INFO: renamed from: hw */
    private Vibrator f57615hw;

    /* JADX INFO: renamed from: kN */
    private ViewGroup f57616kN;

    /* JADX INFO: renamed from: kO */
    private TextView f57617kO;

    /* JADX INFO: renamed from: kP */
    private TextView f57618kP;

    /* JADX INFO: renamed from: kQ */
    private ImageView f57619kQ;

    /* JADX INFO: renamed from: kR */
    private FrameLayout f57620kR;

    /* JADX INFO: renamed from: kS */
    private ImageView f57621kS;

    /* JADX INFO: renamed from: kT */
    private FrameLayout f57622kT;

    /* JADX INFO: renamed from: kU */
    private TextView f57623kU;

    /* JADX INFO: renamed from: kV */
    @Nullable
    private Animator f57624kV;
    private InterfaceC13279g mPlayEndPageListener = new AbstractC13273a() { // from class: com.kwad.components.ad.reward.presenter.t.1
        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13279g
        /* JADX INFO: renamed from: dd */
        public final void mo59968dd() {
            if (ViewOnClickListenerC13448t.this.f57616kN != null) {
                ViewOnClickListenerC13448t.this.f57616kN.setVisibility(8);
            }
            if (ViewOnClickListenerC13448t.this.f57622kT != null) {
                ViewOnClickListenerC13448t.this.f57622kT.setVisibility(8);
            }
            if (ViewOnClickListenerC13448t.this.f57614hu != null) {
                ViewOnClickListenerC13448t.this.f57614hu.m68506cc(ViewOnClickListenerC13448t.this.getContext());
            }
            if (ViewOnClickListenerC13448t.this.f57624kV != null) {
                ViewOnClickListenerC13448t.this.f57624kV.cancel();
                ViewOnClickListenerC13448t.this.f57624kV = null;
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
        return C14445a.m66659h(getContext(), C14385R.dimen.ksad_reward_shake_tips_title_marginBottom) + C14445a.m66659h(getContext(), C14385R.dimen.ksad_reward_shake_tips_height);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.f57143uj.mAdTemplate);
        this.f57143uj.m61052a(this);
        this.f57143uj.m61068b(this.mPlayEndPageListener);
        m62115dy();
        initView();
        m62111a(adInfoM69168eO);
        float fM69136ez = C15133b.m69136ez(adInfoM69168eO);
        boolean zM69127eu = C15133b.m69127eu(adInfoM69168eO);
        boolean zM69073eA = C15133b.m69073eA(adInfoM69168eO);
        C15044d c15044d = this.f57614hu;
        if (c15044d == null) {
            C15044d c15044d2 = new C15044d(zM69127eu, fM69136ez);
            this.f57614hu = c15044d2;
            c15044d2.m68504bG(zM69073eA);
            this.f57614hu.m68503a(this);
        } else {
            c15044d.m68507m(fM69136ez);
        }
        this.f57614hu.m68505cb(getContext());
        Context context = getContext();
        if (context != null) {
            this.f57615hw = (Vibrator) context.getSystemService("vibrator");
        }
    }

    /* JADX INFO: renamed from: dy */
    private void m62115dy() {
        final int dimensionPixelSize;
        int dimensionPixelSize2;
        final AdBaseFrameLayout adBaseFrameLayout = (AdBaseFrameLayout) findViewById(C14385R.id.ksad_root_container);
        ViewGroup viewGroup = (ViewGroup) C15668m.m71590a(getContext(), C14385R.layout.ksad_shake_center, adBaseFrameLayout, false);
        this.f57616kN = viewGroup;
        viewGroup.setVisibility(0);
        Resources resources = this.f57616kN.getResources();
        try {
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
        }
        boolean z = C15132a.m68882bl(C15136e.m69168eO(this.f57143uj.mAdTemplate)) == 8;
        final int dimensionPixelSize3 = resources.getDimensionPixelSize(C14385R.dimen.ksad_reward_shake_tips_icon_marginLeft);
        if (this.f57143uj.mScreenOrientation == 1) {
            dimensionPixelSize = resources.getDimensionPixelSize(C14385R.dimen.ksad_reward_shake_tips_icon_marginBottom) + C14445a.m66635a(getContext(), 50.0f);
        } else if (z) {
            dimensionPixelSize = resources.getDimensionPixelSize(C14385R.dimen.ksad_reward_shake_tips_icon_live_shop_marginBottom);
        } else {
            dimensionPixelSize = resources.getDimensionPixelSize(C14385R.dimen.ksad_reward_shake_tips_icon_marginBottom);
        }
        if (this.f57143uj.mScreenOrientation == 1) {
            dimensionPixelSize2 = resources.getDimensionPixelSize(C14385R.dimen.ksad_reward_shake_tips_title_marginBottom) + C14445a.m66635a(getContext(), 50.0f);
        } else if (z) {
            dimensionPixelSize2 = resources.getDimensionPixelSize(C14385R.dimen.ksad_reward_shake_tips_title_live_shop_marginBottom);
        } else {
            dimensionPixelSize2 = resources.getDimensionPixelSize(C14385R.dimen.ksad_reward_shake_tips_title_marginBottom);
        }
        int dimensionPixelSize4 = resources.getDimensionPixelSize(C14385R.dimen.ksad_reward_shake_tips_height);
        FrameLayout frameLayout = (FrameLayout) C15668m.m71590a(getContext(), C14385R.layout.ksad_shake_tips_title, adBaseFrameLayout, false);
        this.f57622kT = frameLayout;
        this.f57623kU = (TextView) frameLayout.findViewById(C14385R.id.ksad_shake_tips_label);
        this.f57622kT.setVisibility(4);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, dimensionPixelSize4);
        layoutParams.leftMargin = dimensionPixelSize3;
        layoutParams.bottomMargin = dimensionPixelSize2;
        layoutParams.gravity = 83;
        adBaseFrameLayout.addView(this.f57622kT, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        adBaseFrameLayout.addView(this.f57616kN, layoutParams2);
        C14552c.m67139b(this.f57143uj.mAdTemplate, 185, (JSONObject) null);
        this.f57616kN.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.presenter.t.6
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                int height = adBaseFrameLayout.getHeight();
                ViewOnClickListenerC13448t viewOnClickListenerC13448t = ViewOnClickListenerC13448t.this;
                viewOnClickListenerC13448t.f57624kV = viewOnClickListenerC13448t.m62106a(dimensionPixelSize3, height - dimensionPixelSize);
                if (ViewOnClickListenerC13448t.this.f57624kV != null) {
                    ViewOnClickListenerC13448t.this.f57624kV.start();
                }
            }
        });
    }

    private void initView() {
        this.f57617kO = (TextView) this.f57616kN.findViewById(C14385R.id.ksad_shake_center_title);
        this.f57618kP = (TextView) this.f57616kN.findViewById(C14385R.id.ksad_shake_center_sub_title);
        this.f57619kQ = (ImageView) this.f57616kN.findViewById(C14385R.id.ksad_shake_center_icon);
        this.f57620kR = (FrameLayout) this.f57616kN.findViewById(C14385R.id.ksad_shake_center_circle_area);
        this.f57621kS = (ImageView) this.f57616kN.findViewById(C14385R.id.ksad_shake_center_circle_area_bg);
        this.f57617kO.setOnClickListener(this);
        this.f57618kP.setOnClickListener(this);
        this.f57620kR.setOnClickListener(this);
        this.f57623kU.setOnClickListener(this);
    }

    /* JADX INFO: renamed from: a */
    private void m62111a(AdInfo adInfo) {
        String strM69075eC = C15133b.m69075eC(adInfo);
        TextView textView = this.f57617kO;
        if (textView != null) {
            textView.setText(strM69075eC);
        }
        TextView textView2 = this.f57623kU;
        if (textView2 != null) {
            textView2.setText(strM69075eC);
        }
        String strM62110a = m62110a(this.f57143uj, adInfo);
        TextView textView3 = this.f57618kP;
        if (textView3 != null) {
            textView3.setText("或点击" + strM62110a);
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m62110a(C13290g c13290g, AdInfo adInfo) {
        String strM69077eE = C15133b.m69077eE(adInfo);
        C13609d c13609d = c13290g.mApkDownloadHelper;
        if (!C15132a.m68802aL(adInfo) || c13609d == null) {
            return strM69077eE;
        }
        int iM63313qn = c13609d.m63313qn();
        AdMatrixInfo.DownloadTexts downloadTextsM69079eG = C15133b.m69079eG(adInfo);
        if (iM63313qn == 8) {
            return downloadTextsM69079eG.installAppLabel;
        }
        if (iM63313qn == 12) {
            return downloadTextsM69079eG.openAppLabel;
        }
        return downloadTextsM69079eG.adActionDescription;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    /* JADX INFO: renamed from: a */
    public Animator m62106a(float f, float f2) {
        if (this.f57616kN == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        Resources resources = this.f57616kN.getResources();
        Animator animatorM64764a = C13981x.m64764a((View) this.f57619kQ, (Interpolator) null, 100L, 16.0f);
        animatorM64764a.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.presenter.t.7
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                ViewOnClickListenerC13448t.this.f57619kQ.setPivotX(ViewOnClickListenerC13448t.this.f57619kQ.getWidth());
                ViewOnClickListenerC13448t.this.f57619kQ.setPivotY(ViewOnClickListenerC13448t.this.f57619kQ.getHeight());
            }
        });
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f57616kN, "translationX", f - (this.f57616kN.getLeft() + (this.f57616kN.getWidth() / 2.0f)));
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f57616kN, "translationY", f2 - (this.f57616kN.getTop() + (this.f57616kN.getHeight() / 2.0f)));
        float dimension = resources.getDimension(C14385R.dimen.ksad_reward_shake_tips_height);
        final float dimension2 = resources.getDimension(C14385R.dimen.ksad_reward_shake_tips_icon_size);
        float width = this.f57620kR.getWidth();
        float width2 = this.f57619kQ.getWidth();
        if (width == 0.0f || width2 == 0.0f) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(width, dimension);
        valueAnimatorOfFloat.addUpdateListener(new AbstractC13565a(this.f57621kS) { // from class: com.kwad.components.ad.reward.presenter.t.8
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
        valueAnimatorOfFloat2.addUpdateListener(new AbstractC13565a(this.f57619kQ) { // from class: com.kwad.components.ad.reward.presenter.t.9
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
        final int dimensionPixelSize = resources.getDimensionPixelSize(C14385R.dimen.ksad_reward_shake_tips_icon_stroke_size);
        ValueAnimator valueAnimatorOfArgb = C15642a.ofArgb(color, color2);
        valueAnimatorOfArgb.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.reward.presenter.t.10
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                try {
                    int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    GradientDrawable gradientDrawable = (GradientDrawable) ViewOnClickListenerC13448t.this.f57621kS.getBackground();
                    gradientDrawable.mutate();
                    gradientDrawable.setColor(iIntValue);
                    if (iIntValue == color2) {
                        gradientDrawable.setStroke(dimensionPixelSize, -1);
                    }
                    ViewOnClickListenerC13448t.this.f57621kS.setBackground(gradientDrawable);
                } catch (Throwable th) {
                    C14994c.printStackTrace(th);
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.setDuration(200L);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.reward.presenter.t.11
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                try {
                    float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    ViewOnClickListenerC13448t.this.f57617kO.setAlpha(fFloatValue);
                    ViewOnClickListenerC13448t.this.f57618kP.setAlpha(fFloatValue);
                } catch (Throwable th) {
                    C14994c.printStackTrace(th);
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(this.f57617kO.getHeight(), 0.0f);
        valueAnimatorOfFloat4.addUpdateListener(new AbstractC13565a(this.f57617kO) { // from class: com.kwad.components.ad.reward.presenter.t.12
            @Override // com.kwad.components.p890ad.widget.AbstractC13565a
            /* JADX INFO: renamed from: a */
            public final void mo60031a(ViewGroup.LayoutParams layoutParams, Object obj) {
                layoutParams.height = (int) ((Float) obj).floatValue();
            }
        });
        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(this.f57618kP.getHeight(), 0.0f);
        valueAnimatorOfFloat5.addUpdateListener(new AbstractC13565a(this.f57618kP) { // from class: com.kwad.components.ad.reward.presenter.t.13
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
        animatorClone.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.presenter.t.2

            /* JADX INFO: renamed from: kX */
            private boolean f57632kX = false;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                ViewOnClickListenerC13448t.this.f57619kQ.setPivotX(dimension2);
                ViewOnClickListenerC13448t.this.f57619kQ.setPivotY(dimension2);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                this.f57632kX = true;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (this.f57632kX) {
                    return;
                }
                animatorClone.start();
            }
        });
        final ViewGroup.LayoutParams layoutParams = this.f57622kT.getLayoutParams();
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, resources.getDimension(C14385R.dimen.ksad_reward_shake_tips_width)).setDuration(500L);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.reward.presenter.t.3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                try {
                    ViewOnClickListenerC13448t.this.f57622kT.setVisibility(0);
                    layoutParams.width = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
                    ViewOnClickListenerC13448t.this.f57622kT.setLayoutParams(layoutParams);
                } catch (Throwable th) {
                    C14994c.printStackTrace(th);
                }
            }
        });
        animatorSet3.playTogether(animatorClone, duration, ObjectAnimator.ofFloat(this.f57623kU, "alpha", 0.0f, 1.0f).setDuration(500L));
        animatorSet.playSequentially(animatorM64764a, animatorM64764a.clone(), animatorM64764a.clone(), valueAnimatorOfFloat3, animatorSet2, animatorSet3);
        return animatorSet;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        ViewGroup viewGroup = this.f57616kN;
        if (viewGroup != null) {
            if (viewGroup.getParent() != null) {
                ((ViewGroup) this.f57616kN.getParent()).removeView(this.f57616kN);
            }
            this.f57616kN = null;
        }
        C15599by.m71277b(getContext(), this.f57615hw);
        this.f57615hw = null;
        Animator animator = this.f57624kV;
        if (animator != null) {
            animator.cancel();
            this.f57624kV = null;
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
            C15599by.m71276a(new Runnable() { // from class: com.kwad.components.ad.reward.presenter.t.4
                @Override // java.lang.Runnable
                public final void run() {
                    ViewOnClickListenerC13448t.this.f57614hu.m68502NJ();
                }
            }, null, 500L);
            return;
        }
        C13290g c13290g = this.f57143uj;
        if (c13290g != null && !c13290g.m61096hh()) {
            C14554b c14554b = new C14554b();
            c14554b.m67246j(d);
            this.f57143uj.m61048a(1, getContext(), 157, 1, 0L, false, c14554b);
        }
        C15599by.m71276a(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.presenter.t.5
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14994c.m68247d("RewardShakePresenter", "onShakeEvent openGate2");
                ViewOnClickListenerC13448t.this.f57614hu.m68502NJ();
            }
        }, null, 500L);
        C15136e.m69168eO(this.f57143uj.mAdTemplate);
        if (this.f57143uj.m61096hh()) {
            return;
        }
        C15599by.m71275a(getContext(), this.f57615hw);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (C15133b.m69129ev(C15136e.m69168eO(this.f57143uj.mAdTemplate))) {
            this.f57143uj.m61046a(1, getContext(), 158, 1);
        }
    }
}
