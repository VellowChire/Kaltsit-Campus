package com.kwad.components.p890ad.draw.presenter.livecard;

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
public class KsLiveAuthorView extends FrameLayout implements HandlerC15610cc.a {

    /* JADX INFO: renamed from: ca */
    public final HandlerC15610cc f55206ca;

    /* JADX INFO: renamed from: eA */
    protected ViewGroup f55207eA;

    /* JADX INFO: renamed from: eB */
    protected KSCornerImageView f55208eB;

    /* JADX INFO: renamed from: eC */
    protected KSCornerImageView f55209eC;

    /* JADX INFO: renamed from: eD */
    protected KSCornerImageView f55210eD;

    /* JADX INFO: renamed from: eE */
    protected KSCornerImageView f55211eE;

    /* JADX INFO: renamed from: eF */
    private TextView f55212eF;

    /* JADX INFO: renamed from: eG */
    private ImageView f55213eG;

    /* JADX INFO: renamed from: eH */
    private View f55214eH;

    /* JADX INFO: renamed from: eI */
    private View f55215eI;

    /* JADX INFO: renamed from: eJ */
    private View f55216eJ;

    /* JADX INFO: renamed from: eK */
    protected View f55217eK;

    public KsLiveAuthorView(@NonNull Context context) {
        super(context);
        this.f55206ca = new HandlerC15610cc(this);
        mo59396A(context);
    }

    public KsLiveAuthorView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f55206ca = new HandlerC15610cc(this);
        mo59396A(context);
    }

    public KsLiveAuthorView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f55206ca = new HandlerC15610cc(this);
        mo59396A(context);
    }

    @RequiresApi(api = 21)
    public KsLiveAuthorView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f55206ca = new HandlerC15610cc(this);
        mo59396A(context);
    }

    /* JADX INFO: renamed from: A */
    public void mo59396A(@NonNull Context context) {
        C15668m.inflate(context, C14385R.layout.ksad_draw_author_icon, this);
        this.f55207eA = (ViewGroup) findViewById(C14385R.id.ksad_author_icon_frame);
        this.f55209eC = (KSCornerImageView) findViewById(C14385R.id.ksad_author_icon);
        this.f55208eB = (KSCornerImageView) findViewById(C14385R.id.ksad_author_icon_outer);
        this.f55210eD = (KSCornerImageView) findViewById(C14385R.id.ksad_author_animator);
        this.f55211eE = (KSCornerImageView) findViewById(C14385R.id.ksad_author_animator2);
        this.f55212eF = (TextView) findViewById(C14385R.id.ksad_fans_count);
        this.f55213eG = (ImageView) findViewById(C14385R.id.ksad_author_arrow_down);
        this.f55215eI = findViewById(C14385R.id.ksad_origin_live_bottom_layout);
        this.f55214eH = findViewById(C14385R.id.ksad_top_layout);
        this.f55217eK = findViewById(C14385R.id.ksad_author_icon_layout);
        this.f55216eJ = findViewById(C14385R.id.ksad_top_flag_layout);
    }

    /* JADX INFO: renamed from: n */
    public void mo59399n(AdTemplate adTemplate) {
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        String strM68948cv = C15132a.m68948cv(adInfoM69168eO);
        if (!TextUtils.isEmpty(strM68948cv)) {
            KSImageLoader.loadImage(this.f55209eC, strM68948cv, adTemplate);
        }
        int iM68883bm = C15132a.m68883bm(adInfoM69168eO);
        if (C15132a.m68925cY(C15136e.m69168eO(adTemplate))) {
            this.f55212eF.setText("直播中");
            if (iM68883bm == 8) {
                this.f55216eJ.setVisibility(8);
                this.f55213eG.setVisibility(8);
                this.f55215eI.setVisibility(0);
            } else {
                this.f55213eG.setVisibility(0);
                this.f55215eI.setVisibility(8);
            }
        } else {
            this.f55212eF.setText(C15132a.m68920cT(adInfoM69168eO));
        }
        this.f55206ca.sendEmptyMessageAtTime(1, 500L);
    }

    /* JADX INFO: renamed from: a */
    private static Animator m59392a(View view, int i) {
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
    public static Animator m59393a(View view, boolean z) {
        float width = view.getWidth();
        if (width <= 0.0f) {
            return null;
        }
        float f = 0.9f * width;
        C14994c.m68247d("KsLiveAuthorView", "getIconScaleAnimator size: " + width + ", endSize: " + f);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(width, f);
        valueAnimatorOfFloat.addUpdateListener(m59395b(view, false));
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.42f, 0.0f, 1.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(500L);
        valueAnimatorOfFloat.setInterpolator(interpolatorCreate);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f, width);
        valueAnimatorOfFloat2.addUpdateListener(m59395b(view, false));
        Interpolator interpolatorCreate2 = PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f);
        valueAnimatorOfFloat2.setDuration(500L);
        valueAnimatorOfFloat2.setInterpolator(interpolatorCreate2);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        return animatorSet;
    }

    /* JADX INFO: renamed from: a */
    public final Animator m59397a(View view, long j) {
        if (view == null || view.getWidth() == 0 || view.getHeight() == 0) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(view.getWidth(), getWaveEndSize());
        valueAnimatorOfFloat.addUpdateListener(m59395b(view, false));
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.42f, 0.0f, 1.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(j);
        animatorSet.setInterpolator(interpolatorCreate);
        animatorSet.playTogether(valueAnimatorOfFloat, objectAnimatorOfFloat);
        return animatorSet;
    }

    public float getWaveEndSize() {
        return getResources().getDimension(C14385R.dimen.ksad_draw_author_icon_width);
    }

    /* JADX INFO: renamed from: b */
    private static ValueAnimator.AnimatorUpdateListener m59395b(final View view, final boolean z) {
        return new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.draw.presenter.livecard.KsLiveAuthorView.1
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
    public final void m59398a(C14209e c14209e) {
        C13970m.m64723a(c14209e, this);
        this.f55213eG.setImageResource(C14385R.drawable.ksad_draw_follow_arrow_down);
        m59394a(c14209e, this.f55210eD.getBackground());
        m59394a(c14209e, this.f55208eB.getBackground());
        m59394a(c14209e, this.f55211eE.getBackground());
        m59394a(c14209e, this.f55207eA.getBackground());
    }

    /* JADX INFO: renamed from: a */
    private void m59394a(C14209e c14209e, Drawable drawable) {
        if (drawable instanceof GradientDrawable) {
            ((GradientDrawable) drawable).setStroke(getResources().getDimensionPixelSize(C14385R.dimen.ksad_draw_author_icon_stroke_width), c14209e.m65483zX());
        }
    }

    @Override // com.kwad.sdk.utils.HandlerC15610cc.a
    /* JADX INFO: renamed from: a */
    public void mo59165a(Message message) {
        if (message.what != 1) {
            return;
        }
        C14994c.m68247d("KsLiveAuthorView", "handleMsg MSG_CHECKING");
        final Animator animatorM59397a = m59397a((View) this.f55210eD, 900L);
        final Animator animatorM59397a2 = m59397a((View) this.f55211eE, 1000L);
        final Animator animatorM59393a = m59393a((View) this.f55209eC, false);
        final Animator animatorM59392a = m59392a(this.f55214eH, 500);
        if (animatorM59392a != null && animatorM59397a != null && animatorM59397a2 != null && animatorM59393a != null) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(animatorM59393a, animatorM59397a, animatorM59397a2);
            animatorSet.start();
            animatorM59393a.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.draw.presenter.livecard.KsLiveAuthorView.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(animatorM59397a, animatorM59397a2, animatorM59393a, animatorM59392a);
                    animatorSet2.start();
                }
            });
            return;
        }
        this.f55206ca.sendEmptyMessageDelayed(1, 500L);
    }
}
