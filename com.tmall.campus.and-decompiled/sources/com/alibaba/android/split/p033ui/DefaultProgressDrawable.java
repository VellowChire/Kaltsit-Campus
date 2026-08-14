package com.alibaba.android.split.p033ui;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.util.Property;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes2.dex */
public class DefaultProgressDrawable extends Drawable implements Animatable {
    public static final Interpolator ANGLE_INTERPOLATOR = new LinearInterpolator();
    public static final Interpolator SWEEP_INTERPOLATOR = new DecelerateInterpolator();
    public final RectF fBounds = new RectF();
    public Property<DefaultProgressDrawable, Float> mAngleProperty;
    public float mBorderWidth;
    public float mCurrentGlobalAngle;
    public float mCurrentGlobalAngleOffset;
    public float mCurrentSweepAngle;
    public boolean mModeAppearing;
    public ObjectAnimator mObjectAnimatorAngle;
    public ObjectAnimator mObjectAnimatorSweep;
    public Paint mPaint;
    public boolean mRunning;
    public Property<DefaultProgressDrawable, Float> mSweepProperty;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -2;
    }

    public DefaultProgressDrawable(int i, float f) {
        Class<Float> cls = Float.class;
        this.mAngleProperty = new Property<DefaultProgressDrawable, Float>(cls, "angle") { // from class: com.alibaba.android.split.ui.DefaultProgressDrawable.1
            @Override // android.util.Property
            public Float get(DefaultProgressDrawable defaultProgressDrawable) {
                return Float.valueOf(defaultProgressDrawable.getCurrentGlobalAngle());
            }

            @Override // android.util.Property
            public void set(DefaultProgressDrawable defaultProgressDrawable, Float f2) {
                defaultProgressDrawable.setCurrentGlobalAngle(f2.floatValue());
            }
        };
        this.mSweepProperty = new Property<DefaultProgressDrawable, Float>(cls, "arc") { // from class: com.alibaba.android.split.ui.DefaultProgressDrawable.2
            @Override // android.util.Property
            public Float get(DefaultProgressDrawable defaultProgressDrawable) {
                return Float.valueOf(defaultProgressDrawable.getCurrentSweepAngle());
            }

            @Override // android.util.Property
            public void set(DefaultProgressDrawable defaultProgressDrawable, Float f2) {
                defaultProgressDrawable.setCurrentSweepAngle(f2.floatValue());
            }
        };
        this.mBorderWidth = f;
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeWidth(f);
        this.mPaint.setColor(i);
        setupAnimations();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float f;
        float f2 = this.mCurrentGlobalAngle - this.mCurrentGlobalAngleOffset;
        float f3 = this.mCurrentSweepAngle;
        if (this.mModeAppearing) {
            f = f3 + 30.0f;
        } else {
            f2 += f3;
            f = (360.0f - f3) - 30.0f;
        }
        canvas.drawArc(this.fBounds, f2, f, false, this.mPaint);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.mPaint.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.mPaint.setColorFilter(colorFilter);
    }

    public final void toggleAppearingMode() {
        boolean z = !this.mModeAppearing;
        this.mModeAppearing = z;
        if (z) {
            this.mCurrentGlobalAngleOffset = (this.mCurrentGlobalAngleOffset + 60.0f) % 360.0f;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        RectF rectF = this.fBounds;
        float f = rect.left;
        float f2 = this.mBorderWidth;
        rectF.left = f + (f2 / 2.0f) + 0.5f;
        rectF.right = (rect.right - (f2 / 2.0f)) - 0.5f;
        rectF.top = rect.top + (f2 / 2.0f) + 0.5f;
        rectF.bottom = (rect.bottom - (f2 / 2.0f)) - 0.5f;
    }

    public final void setupAnimations() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, this.mAngleProperty, 360.0f);
        this.mObjectAnimatorAngle = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setInterpolator(ANGLE_INTERPOLATOR);
        this.mObjectAnimatorAngle.setDuration(2000L);
        this.mObjectAnimatorAngle.setRepeatMode(1);
        this.mObjectAnimatorAngle.setRepeatCount(-1);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, this.mSweepProperty, 300.0f);
        this.mObjectAnimatorSweep = objectAnimatorOfFloat2;
        objectAnimatorOfFloat2.setInterpolator(SWEEP_INTERPOLATOR);
        this.mObjectAnimatorSweep.setDuration(600L);
        this.mObjectAnimatorSweep.setRepeatMode(1);
        this.mObjectAnimatorSweep.setRepeatCount(-1);
        this.mObjectAnimatorSweep.addListener(new Animator.AnimatorListener() { // from class: com.alibaba.android.split.ui.DefaultProgressDrawable.3
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                DefaultProgressDrawable.this.toggleAppearingMode();
            }
        });
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        if (isRunning()) {
            return;
        }
        this.mRunning = true;
        this.mObjectAnimatorAngle.start();
        this.mObjectAnimatorSweep.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        if (isRunning()) {
            this.mRunning = false;
            this.mObjectAnimatorAngle.cancel();
            this.mObjectAnimatorSweep.cancel();
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.mRunning;
    }

    public void setCurrentGlobalAngle(float f) {
        this.mCurrentGlobalAngle = f;
        invalidateSelf();
    }

    public float getCurrentGlobalAngle() {
        return this.mCurrentGlobalAngle;
    }

    public void setCurrentSweepAngle(float f) {
        this.mCurrentSweepAngle = f;
        invalidateSelf();
    }

    public float getCurrentSweepAngle() {
        return this.mCurrentSweepAngle;
    }

    public void setRingColor(int i) {
        this.mPaint.setColor(i);
        invalidateSelf();
    }

    public void setRingWidth(float f) {
        this.mPaint.setStrokeWidth(f);
        invalidateSelf();
    }
}
