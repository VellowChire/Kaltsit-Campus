package com.kwad.components.p890ad.splashscreen.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.kwad.components.core.p1037t.C13981x;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.widget.KSFrameLayout;

/* JADX INFO: loaded from: classes5.dex */
public class KsShakeView extends KSFrameLayout {

    /* JADX INFO: renamed from: LL */
    private int f58319LL;

    /* JADX INFO: renamed from: LM */
    private float f58320LM;

    /* JADX INFO: renamed from: LN */
    @ColorInt
    private int f58321LN;

    /* JADX INFO: renamed from: LO */
    @ColorInt
    private int f58322LO;

    /* JADX INFO: renamed from: LP */
    @ColorInt
    private int f58323LP;

    /* JADX INFO: renamed from: LQ */
    private float f58324LQ;

    /* JADX INFO: renamed from: LR */
    private float f58325LR;

    /* JADX INFO: renamed from: LS */
    @DrawableRes
    private int f58326LS;

    /* JADX INFO: renamed from: LT */
    private Animator f58327LT;

    /* JADX INFO: renamed from: LU */
    private boolean f58328LU;

    /* JADX INFO: renamed from: iF */
    private ImageView f58329iF;

    /* JADX INFO: renamed from: iG */
    @Nullable
    private Animator f58330iG;
    private Paint mPaint;

    public KsShakeView(@NonNull Context context) {
        this(context, null, 0);
    }

    public KsShakeView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public KsShakeView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mPaint = new Paint();
        this.f58328LU = false;
        m62870a(context, attributeSet, i);
    }

    @SuppressLint({"CustomViewStyleable"})
    /* JADX INFO: renamed from: a */
    private void m62870a(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C14385R.styleable.ksad_KsShakeView, i, 0);
        this.f58320LM = typedArrayObtainStyledAttributes.getDimension(C14385R.styleable.ksad_KsShakeView_ksad_outerStrokeWidth, 1.0f);
        this.f58321LN = typedArrayObtainStyledAttributes.getColor(C14385R.styleable.ksad_KsShakeView_ksad_outerStrokeColor, Color.parseColor("#4DFFFFFF"));
        this.f58322LO = typedArrayObtainStyledAttributes.getColor(C14385R.styleable.ksad_KsShakeView_ksad_solidColor, Color.parseColor("#66000000"));
        this.f58319LL = typedArrayObtainStyledAttributes.getInteger(C14385R.styleable.ksad_KsShakeView_ksad_shakeViewStyle, 1);
        this.f58323LP = typedArrayObtainStyledAttributes.getColor(C14385R.styleable.ksad_KsShakeView_ksad_innerCircleStrokeColor, Color.parseColor("#B3FFFFFF"));
        this.f58324LQ = typedArrayObtainStyledAttributes.getDimension(C14385R.styleable.ksad_KsShakeView_ksad_innerCircleStrokeWidth, 1.0f);
        this.f58326LS = typedArrayObtainStyledAttributes.getResourceId(C14385R.styleable.ksad_KsShakeView_ksad_shakeIcon, C14385R.drawable.ksad_ic_shake_hand);
        this.f58325LR = typedArrayObtainStyledAttributes.getDimension(C14385R.styleable.ksad_KsShakeView_ksad_innerCirclePadding, C14445a.m66635a(context, 10.0f));
        typedArrayObtainStyledAttributes.recycle();
        this.f58329iF = new ImageView(getContext());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        addView(this.f58329iF, layoutParams);
        m62875oa();
    }

    /* JADX INFO: renamed from: oa */
    private void m62875oa() {
        this.f58329iF.setImageResource(this.f58326LS);
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: af */
    public final void mo59666af() {
        super.mo59666af();
        Animator animator = this.f58330iG;
        if (animator != null) {
            animator.cancel();
        }
    }

    @MainThread
    /* JADX INFO: renamed from: od */
    public final void m62878od() {
        this.f58328LU = false;
        Animator animator = this.f58330iG;
        if (animator != null) {
            animator.cancel();
            this.f58330iG = null;
        }
        Animator animatorM62869a = m62869a(this.f58329iF, 100L, 16.0f);
        this.f58330iG = animatorM62869a;
        if (animatorM62869a != null) {
            animatorM62869a.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.splashscreen.widget.KsShakeView.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator2) {
                    super.onAnimationEnd(animator2);
                    if (KsShakeView.this.f58328LU || KsShakeView.this.f58330iG == null) {
                        return;
                    }
                    KsShakeView.this.f58330iG.start();
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator2) {
                    super.onAnimationCancel(animator2);
                    KsShakeView.this.f58329iF.setRotation(0.0f);
                }
            });
            this.f58330iG.start();
        }
    }

    /* JADX INFO: renamed from: aC */
    public final void m62876aC(int i) {
        this.f58319LL = i;
        if (i == 2) {
            setIconDrawableRes(C14385R.drawable.ksad_ic_shake_phone);
        } else {
            setIconDrawableRes(C14385R.drawable.ksad_ic_shake_hand);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m62877b(AnimatorListenerAdapter animatorListenerAdapter) {
        this.f58328LU = true;
        Animator animator = this.f58330iG;
        if (animator != null) {
            animator.cancel();
        }
        this.f58329iF.setRotation(0.0f);
        int dimensionPixelSize = getResources().getDimensionPixelSize(C14385R.dimen.ksad_splash_shake_animator_height);
        Animator animator2 = this.f58327LT;
        if (animator2 != null) {
            animator2.cancel();
        }
        Animator animatorM62872b = m62872b(this, 100L, dimensionPixelSize);
        this.f58327LT = animatorM62872b;
        animatorM62872b.addListener(animatorListenerAdapter);
        this.f58327LT.start();
    }

    /* JADX INFO: renamed from: oe */
    public final void m62879oe() {
        Animator animator = this.f58330iG;
        if (animator != null) {
            animator.cancel();
        }
        Animator animator2 = this.f58327LT;
        if (animator2 != null) {
            animator2.cancel();
        }
        this.f58330iG = null;
        this.f58327LT = null;
    }

    @MainThread
    public void setIconDrawableRes(@DrawableRes int i) {
        ImageView imageView = this.f58329iF;
        if (imageView != null) {
            imageView.setImageResource(i);
        }
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // com.kwad.sdk.widget.KSFrameLayout, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        float fMin = Math.min(getWidth(), getHeight()) / 2.0f;
        setBgCirclePaint(this.mPaint);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, fMin, this.mPaint);
        setOuterCirclePaint(this.mPaint);
        canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, fMin, this.mPaint);
        if (this.f58319LL == 2) {
            setInnerCirclePaint(this.mPaint);
            canvas.drawCircle(getWidth() / 2.0f, getHeight() / 2.0f, fMin - this.f58325LR, this.mPaint);
        }
        super.dispatchDraw(canvas);
    }

    private void setBgCirclePaint(Paint paint) {
        paint.reset();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(this.f58322LO);
        paint.setAntiAlias(true);
    }

    private void setOuterCirclePaint(Paint paint) {
        paint.reset();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.f58320LM);
        paint.setColor(this.f58321LN);
        paint.setAntiAlias(true);
    }

    private void setInnerCirclePaint(Paint paint) {
        paint.reset();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(this.f58324LQ);
        paint.setColor(this.f58323LP);
        paint.setAntiAlias(true);
    }

    /* JADX INFO: renamed from: a */
    private Animator m62869a(View view, long j, float f) {
        Interpolator interpolatorCreate;
        if (view == null) {
            return null;
        }
        if (this.f58319LL == 1) {
            interpolatorCreate = PathInterpolatorCompat.create(0.22f, 0.59f, 0.36f, 1.0f);
            view.setPivotX(view.getWidth());
            view.setPivotY(view.getHeight());
        } else {
            interpolatorCreate = PathInterpolatorCompat.create(0.33f, 0.0f, 0.36f, 1.0f);
            view.setPivotX(view.getWidth() / 2.0f);
            view.setPivotY(view.getHeight() / 2.0f);
        }
        return C13981x.m64764a(view, interpolatorCreate, 100L, 16.0f);
    }

    /* JADX INFO: renamed from: b */
    private static Animator m62872b(View view, long j, float f) {
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.33f, 0.0f, 0.36f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "translationY", f).setDuration(100L);
        duration.setInterpolator(interpolatorCreate);
        float f2 = -f;
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "translationY", f2).setDuration(200L);
        duration2.setInterpolator(interpolatorCreate);
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(view, "translationY", f).setDuration(200L);
        duration3.setInterpolator(interpolatorCreate);
        ObjectAnimator duration4 = ObjectAnimator.ofFloat(view, "translationY", f2).setDuration(200L);
        duration4.setInterpolator(interpolatorCreate);
        animatorSet.playSequentially(duration, duration2, duration3, duration4, ObjectAnimator.ofFloat(view, "translationY", f).setDuration(100L), ObjectAnimator.ofFloat(view, "alpha", 1.0f, 1.0f).setDuration(100L));
        return animatorSet;
    }
}
