package com.alibaba.android.bindingx.core.internal;

import android.view.animation.AnimationUtils;
import androidx.annotation.NonNull;
import com.alibaba.android.bindingx.core.internal.AnimationFrame;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class PhysicsAnimationDriver implements AnimationFrame.Callback {
    public OnAnimationEndListener mAnimationEndListener;
    public AnimationFrame mAnimationFrame;
    public OnAnimationUpdateListener mAnimationUpdateListener;
    public boolean mHasFinished;
    public double mValue;
    public double mVelocity;

    public interface OnAnimationEndListener {
        void onAnimationEnd(@NonNull PhysicsAnimationDriver physicsAnimationDriver, double d, double d2);
    }

    public interface OnAnimationUpdateListener {
        void onAnimationUpdate(@NonNull PhysicsAnimationDriver physicsAnimationDriver, double d, double d2);
    }

    public abstract void onAnimationStart(@NonNull Map<String, Object> map);

    public abstract void runAnimationStep(long j);

    public void setOnAnimationUpdateListener(OnAnimationUpdateListener onAnimationUpdateListener) {
        this.mAnimationUpdateListener = onAnimationUpdateListener;
    }

    public void setOnAnimationEndListener(OnAnimationEndListener onAnimationEndListener) {
        this.mAnimationEndListener = onAnimationEndListener;
    }

    public void start(@NonNull Map<String, Object> map) {
        onAnimationStart(map);
        if (this.mAnimationFrame == null) {
            this.mAnimationFrame = AnimationFrame.newInstance();
        }
        this.mAnimationFrame.requestAnimationFrame(this);
    }

    public void cancel() {
        AnimationFrame animationFrame = this.mAnimationFrame;
        if (animationFrame != null) {
            animationFrame.clear();
        }
        this.mHasFinished = false;
    }

    public boolean hasFinished() {
        return this.mHasFinished;
    }

    public double getCurrentValue() {
        return this.mValue;
    }

    public double getCurrentVelocity() {
        return this.mVelocity;
    }

    @Override // com.alibaba.android.bindingx.core.internal.AnimationFrame.Callback
    public void doFrame() {
        runAnimationStep(AnimationUtils.currentAnimationTimeMillis());
        OnAnimationUpdateListener onAnimationUpdateListener = this.mAnimationUpdateListener;
        if (onAnimationUpdateListener != null) {
            onAnimationUpdateListener.onAnimationUpdate(this, this.mValue, this.mVelocity);
        }
        if (hasFinished()) {
            OnAnimationEndListener onAnimationEndListener = this.mAnimationEndListener;
            if (onAnimationEndListener != null) {
                onAnimationEndListener.onAnimationEnd(this, this.mValue, this.mVelocity);
            }
            AnimationFrame animationFrame = this.mAnimationFrame;
            if (animationFrame != null) {
                animationFrame.clear();
            }
        }
    }
}
