package com.kwad.components.p890ad.reward.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.motion.widget.Key;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.widget.KSFrameLayout;

/* JADX INFO: loaded from: classes5.dex */
public class HandSlideView extends KSFrameLayout {

    /* JADX INFO: renamed from: EL */
    private View f57681EL;

    /* JADX INFO: renamed from: EM */
    private AnimatorSet f57682EM;

    /* JADX INFO: renamed from: EN */
    private float f57683EN;

    /* JADX INFO: renamed from: EO */
    private float f57684EO;

    /* JADX INFO: renamed from: EP */
    private float f57685EP;

    /* JADX INFO: renamed from: EQ */
    private long f57686EQ;

    /* JADX INFO: renamed from: ER */
    private long f57687ER;

    /* JADX INFO: renamed from: ES */
    private int f57688ES;

    /* JADX INFO: renamed from: ET */
    private int f57689ET;

    /* JADX INFO: renamed from: iy */
    private ImageView f57690iy;
    private boolean started;

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.widget.HandSlideView$a */
    public interface InterfaceC13463a {
        void onHandSlideLoopEnd();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ int m62157b(HandSlideView handSlideView) {
        int i = handSlideView.f57689ET;
        handSlideView.f57689ET = i + 1;
        return i;
    }

    public HandSlideView(@NonNull Context context) {
        super(context);
        this.f57686EQ = 600L;
        this.f57687ER = 500L;
        this.f57688ES = 3;
        this.f57689ET = 0;
        this.started = false;
    }

    public HandSlideView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f57686EQ = 600L;
        this.f57687ER = 500L;
        this.f57688ES = 3;
        this.f57689ET = 0;
        this.started = false;
    }

    public HandSlideView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f57686EQ = 600L;
        this.f57687ER = 500L;
        this.f57688ES = 3;
        this.f57689ET = 0;
        this.started = false;
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    public final void init(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super.init(context, attributeSet);
        View.inflate(getContext(), C14385R.layout.ksad_hand_slide, this);
        this.f57690iy = (ImageView) findViewById(C14385R.id.ksad_hand_slide_hand);
        this.f57681EL = findViewById(C14385R.id.ksad_hand_slide_tail);
        this.f57683EN = getContext().getResources().getDimension(C14385R.dimen.ksad_hand_slide_up);
        this.f57684EO = getContext().getResources().getDimension(C14385R.dimen.ksad_hand_slide_tail_height_start);
        this.f57685EP = getContext().getResources().getDimension(C14385R.dimen.ksad_hand_slide_tail_height_end);
    }

    /* JADX INFO: renamed from: a */
    public final void m62162a(@Nullable final InterfaceC13463a interfaceC13463a) {
        this.started = true;
        AnimatorSet animatorSetM62158b = m62158b(this.f57690iy, this.f57681EL);
        this.f57682EM = animatorSetM62158b;
        animatorSetM62158b.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.widget.HandSlideView.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (HandSlideView.this.f57682EM == null) {
                    return;
                }
                HandSlideView.m62157b(HandSlideView.this);
                if (HandSlideView.this.f57689ET < HandSlideView.this.f57688ES) {
                    HandSlideView.this.f57682EM.start();
                    return;
                }
                HandSlideView.this.f57682EM.removeListener(this);
                InterfaceC13463a interfaceC13463a2 = interfaceC13463a;
                if (interfaceC13463a2 != null) {
                    interfaceC13463a2.onHandSlideLoopEnd();
                }
            }
        });
        this.f57682EM.start();
    }

    public final void destroy() {
        this.started = false;
        AnimatorSet animatorSet = this.f57682EM;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.f57682EM.cancel();
            this.f57682EM = null;
        }
    }

    public final boolean isStarted() {
        return this.started;
    }

    /* JADX INFO: renamed from: b */
    private AnimatorSet m62158b(View view, View view2) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", 0.0f, -this.f57683EN);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, Key.ROTATION, 30.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat3.setDuration(10L);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.f57684EO, this.f57685EP);
        valueAnimatorOfFloat.addUpdateListener(m62161t(view2));
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(this.f57686EQ);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, valueAnimatorOfFloat, objectAnimatorOfFloat4);
        animatorSet.setInterpolator(PathInterpolatorCompat.create(0.0f, 0.0f, 0.2f, 1.0f));
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(view2, "alpha", 1.0f, 0.0f));
        animatorSet2.setDuration(this.f57687ER);
        animatorSet2.setInterpolator(PathInterpolatorCompat.create(0.0f, 0.0f, 0.2f, 1.0f));
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playSequentially(animatorSet, animatorSet2);
        return animatorSet3;
    }

    /* JADX INFO: renamed from: t */
    private static ValueAnimator.AnimatorUpdateListener m62161t(final View view) {
        return new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.reward.widget.HandSlideView.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = (int) fFloatValue;
                    view.setLayoutParams(layoutParams);
                }
            }
        };
    }
}
