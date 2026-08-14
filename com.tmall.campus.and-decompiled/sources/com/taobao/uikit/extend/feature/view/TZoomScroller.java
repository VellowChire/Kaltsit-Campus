package com.taobao.uikit.extend.feature.view;

import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes7.dex */
public class TZoomScroller {
    public float mCurrX;
    public float mCurrY;
    public float mCurrZ;
    public float mDeltaX;
    public float mDeltaY;
    public float mDeltaZ;
    public int mDuration;
    public float mDurationReciprocal;
    public float mFinalX;
    public float mFinalY;
    public float mFinalZ;
    public boolean mFinished = true;
    public Interpolator mInterPolator;
    public long mStartTime;
    public float mStartX;
    public float mStartY;
    public float mStartZ;

    public TZoomScroller(Interpolator interpolator) {
        this.mInterPolator = interpolator;
        if (interpolator == null) {
            this.mInterPolator = new AccelerateDecelerateInterpolator();
        }
    }

    public void startScroll(float f, float f2, float f3, float f4, float f5, float f6, int i) {
        this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
        this.mDuration = i;
        this.mDurationReciprocal = 1.0f / i;
        this.mFinished = false;
        this.mStartX = f;
        this.mStartY = f2;
        this.mStartZ = f3;
        this.mFinalX = f + f4;
        this.mFinalY = f2 + f5;
        this.mFinalZ = f3 + f6;
        this.mDeltaX = f4;
        this.mDeltaY = f5;
        this.mDeltaZ = f6;
    }

    public boolean computeScrollOffset() {
        if (this.mFinished) {
            return false;
        }
        int iCurrentAnimationTimeMillis = (int) (AnimationUtils.currentAnimationTimeMillis() - this.mStartTime);
        if (iCurrentAnimationTimeMillis < this.mDuration) {
            float interpolation = this.mInterPolator.getInterpolation(iCurrentAnimationTimeMillis * this.mDurationReciprocal);
            this.mCurrX = this.mStartX + (this.mDeltaX * interpolation);
            this.mCurrY = this.mStartY + (this.mDeltaY * interpolation);
            this.mCurrZ = this.mStartZ + (interpolation * this.mDeltaZ);
        } else {
            this.mCurrX = this.mFinalX;
            this.mCurrY = this.mFinalY;
            this.mCurrZ = this.mFinalZ;
            this.mFinished = true;
        }
        return true;
    }

    public float getCurrX() {
        return this.mCurrX;
    }

    public float getCurrY() {
        return this.mCurrY;
    }

    public float getCurrZ() {
        return this.mCurrZ;
    }
}
