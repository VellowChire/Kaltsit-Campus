package com.kwad.components.p890ad.reward.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Message;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.kwad.components.core.p1037t.C13970m;
import com.kwad.components.core.widget.C14209e;
import com.kwad.components.core.widget.KSCornerImageView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.HandlerC15610cc;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: loaded from: classes5.dex */
public class KsAuthorIconView extends FrameLayout implements HandlerC15610cc.a {

    /* JADX INFO: renamed from: Fm */
    private View f57713Fm;

    /* JADX INFO: renamed from: Fn */
    private View f57714Fn;

    /* JADX INFO: renamed from: ca */
    private final HandlerC15610cc f57715ca;

    /* JADX INFO: renamed from: eA */
    private ViewGroup f57716eA;

    /* JADX INFO: renamed from: eB */
    private KSCornerImageView f57717eB;

    /* JADX INFO: renamed from: eC */
    private KSCornerImageView f57718eC;

    /* JADX INFO: renamed from: eD */
    private KSCornerImageView f57719eD;

    /* JADX INFO: renamed from: eE */
    private KSCornerImageView f57720eE;

    /* JADX INFO: renamed from: eF */
    private TextView f57721eF;

    /* JADX INFO: renamed from: eG */
    private ImageView f57722eG;

    /* JADX INFO: renamed from: eH */
    private View f57723eH;

    /* JADX INFO: renamed from: eI */
    private View f57724eI;

    /* JADX INFO: renamed from: eJ */
    private View f57725eJ;

    /* JADX INFO: renamed from: eK */
    private View f57726eK;

    public KsAuthorIconView(@NonNull Context context) {
        super(context);
        this.f57715ca = new HandlerC15610cc(this);
        m62172A(context);
    }

    public KsAuthorIconView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f57715ca = new HandlerC15610cc(this);
        m62172A(context);
    }

    public KsAuthorIconView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f57715ca = new HandlerC15610cc(this);
        m62172A(context);
    }

    @RequiresApi(api = 21)
    public KsAuthorIconView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f57715ca = new HandlerC15610cc(this);
        m62172A(context);
    }

    /* JADX INFO: renamed from: A */
    private void m62172A(@NonNull Context context) {
        C15668m.inflate(context, C14385R.layout.ksad_author_icon, this);
        this.f57716eA = (ViewGroup) findViewById(C14385R.id.ksad_author_icon_frame);
        this.f57718eC = (KSCornerImageView) findViewById(C14385R.id.ksad_author_icon);
        this.f57717eB = (KSCornerImageView) findViewById(C14385R.id.ksad_author_icon_outer);
        this.f57719eD = (KSCornerImageView) findViewById(C14385R.id.ksad_author_animator);
        this.f57720eE = (KSCornerImageView) findViewById(C14385R.id.ksad_author_animator2);
        this.f57721eF = (TextView) findViewById(C14385R.id.ksad_fans_count);
        this.f57714Fn = findViewById(C14385R.id.ksad_fans_hot_icon);
        this.f57713Fm = findViewById(C14385R.id.ksad_author_btn_follow);
        this.f57722eG = (ImageView) findViewById(C14385R.id.ksad_author_arrow_down);
        this.f57724eI = findViewById(C14385R.id.ksad_origin_live_bottom_layout);
        this.f57723eH = findViewById(C14385R.id.ksad_top_layout);
        this.f57726eK = findViewById(C14385R.id.ksad_author_icon_layout);
        this.f57725eJ = findViewById(C14385R.id.ksad_top_flag_layout);
    }

    /* JADX INFO: renamed from: n */
    public final void m62179n(AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        String strM68948cv = C15132a.m68948cv(adInfoM69168eO);
        if (!TextUtils.isEmpty(strM68948cv)) {
            KSImageLoader.loadImage(this.f57718eC, strM68948cv, adTemplate);
        }
        int iM68882bl = C15132a.m68882bl(adInfoM69168eO);
        if (C15132a.m68925cY(C15136e.m69168eO(adTemplate))) {
            this.f57721eF.setText("直播中");
            this.f57714Fn.setVisibility(8);
            this.f57713Fm.setVisibility(8);
            if (iM68882bl == 8) {
                this.f57725eJ.setVisibility(8);
                this.f57722eG.setVisibility(8);
                this.f57724eI.setVisibility(0);
            } else {
                this.f57724eI.setVisibility(8);
                this.f57722eG.setVisibility(0);
                this.f57724eI.setVisibility(8);
            }
        } else {
            this.f57721eF.setText(C15132a.m68920cT(adInfoM69168eO));
        }
        this.f57715ca.sendEmptyMessageAtTime(1, 500L);
    }

    /* JADX INFO: renamed from: a */
    private static Animator m62173a(View view, int i) {
        if (view == null) {
            return null;
        }
        int width = view.getWidth();
        int height = view.getHeight();
        view.setPivotX(width / 2.0f);
        view.setPivotY(height);
        AnimatorSet animatorSet = new AnimatorSet();
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.42f, 0.0f, 1.0f, 1.0f);
        animatorSet.playTogether(ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 1.1f, 1.0f), ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 1.1f, 1.0f));
        animatorSet.setInterpolator(interpolatorCreate);
        animatorSet.setDuration(250L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        Interpolator interpolatorCreate2 = PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f);
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 1.1f, 1.0f), ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 1.1f, 1.0f));
        animatorSet2.setInterpolator(interpolatorCreate2);
        animatorSet2.setDuration(250L);
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playSequentially(animatorSet, animatorSet2);
        animatorSet3.setDuration(500L);
        return animatorSet3;
    }

    /* JADX INFO: renamed from: a */
    private static Animator m62175a(View view, boolean z) {
        float width = view.getWidth();
        if (width <= 0.0f) {
            return null;
        }
        float f = 0.9f * width;
        C14994c.m68247d("KsAuthorIconView", "getIconScaleAnimator size: " + width + ", endSize: " + f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(width, f);
        valueAnimatorOfFloat.addUpdateListener(m62177b(view, false));
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.42f, 0.0f, 1.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.setInterpolator(interpolatorCreate);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f, width);
        valueAnimatorOfFloat2.addUpdateListener(m62177b(view, false));
        Interpolator interpolatorCreate2 = PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f);
        valueAnimatorOfFloat2.setDuration(500L);
        valueAnimatorOfFloat2.setInterpolator(interpolatorCreate2);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        return animatorSet;
    }

    /* JADX INFO: renamed from: a */
    private Animator m62174a(View view, long j) {
        if (view == null || view.getWidth() == 0 || view.getHeight() == 0) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(view.getWidth(), getResources().getDimension(C14385R.dimen.ksad_reward_author_icon_width));
        valueAnimatorOfFloat.addUpdateListener(m62177b(view, false));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.42f, 0.0f, 1.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(j);
        animatorSet.setInterpolator(interpolatorCreate);
        animatorSet.playTogether(valueAnimatorOfFloat, objectAnimatorOfFloat);
        return animatorSet;
    }

    /* JADX INFO: renamed from: b */
    private static ValueAnimator.AnimatorUpdateListener m62177b(final View view, final boolean z) {
        return new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.reward.widget.KsAuthorIconView.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    int i = (int) fFloatValue;
                    layoutParams.width = i;
                    if (!z) {
                        layoutParams.height = i;
                    }
                    view.setLayoutParams(layoutParams);
                }
            }
        };
    }

    /* JADX INFO: renamed from: a */
    public final void m62178a(C14209e c14209e) {
        C13970m.m64723a(c14209e, this);
        this.f57722eG.setImageResource(C14385R.drawable.ksad_reward_follow_arrow_down);
        m62176a(c14209e, this.f57719eD.getBackground());
        m62176a(c14209e, this.f57717eB.getBackground());
        m62176a(c14209e, this.f57720eE.getBackground());
        m62176a(c14209e, this.f57716eA.getBackground());
    }

    /* JADX INFO: renamed from: a */
    private void m62176a(C14209e c14209e, Drawable drawable) {
        if (drawable instanceof GradientDrawable) {
            ((GradientDrawable) drawable).setStroke(getResources().getDimensionPixelSize(C14385R.dimen.ksad_reward_author_icon_stroke_width), c14209e.m65483zX());
        }
    }

    @Override // com.kwad.sdk.utils.HandlerC15610cc.a
    /* JADX INFO: renamed from: a */
    public final void mo59165a(Message message) {
        if (message.what != 1) {
            return;
        }
        final Animator animatorM62174a = m62174a((View) this.f57719eD, 900L);
        final Animator animatorM62174a2 = m62174a((View) this.f57720eE, 1000L);
        final Animator animatorM62175a = m62175a((View) this.f57718eC, false);
        final Animator animatorM62173a = m62173a(this.f57723eH, 500);
        if (animatorM62173a != null && animatorM62174a != null && animatorM62174a2 != null && animatorM62175a != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(animatorM62175a, animatorM62174a, animatorM62174a2);
            animatorSet.start();
            animatorM62175a.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.widget.KsAuthorIconView.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    animatorM62174a.start();
                    animatorM62174a2.start();
                    animatorM62175a.start();
                    animatorM62173a.start();
                }
            });
            return;
        }
        this.f57715ca.sendEmptyMessageDelayed(1, 500L);
    }
}
