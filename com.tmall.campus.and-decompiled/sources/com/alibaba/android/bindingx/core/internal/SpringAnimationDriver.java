package com.alibaba.android.bindingx.core.internal;

import androidx.annotation.NonNull;
import com.taobao.android.dinamicx_v4.animation.util.DXAnimationSpecFactory;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class SpringAnimationDriver extends PhysicsAnimationDriver {
    public final PhysicsState mCurrentState = new PhysicsState();
    public double mDisplacementFromRestThreshold;
    public double mEndValue;
    public double mInitialVelocity;
    public long mLastTime;
    public boolean mOvershootClampingEnabled;
    public double mRestSpeedThreshold;
    public double mSpringDamping;
    public double mSpringMass;
    public boolean mSpringStarted;
    public double mSpringStiffness;
    public double mStartValue;
    public double mTimeAccumulator;

    public static class PhysicsState {
        public double position;
        public double velocity;

        public PhysicsState() {
        }
    }

    @Override // com.alibaba.android.bindingx.core.internal.PhysicsAnimationDriver
    public void onAnimationStart(@NonNull Map<String, Object> map) {
        PhysicsState physicsState = this.mCurrentState;
        double doubleValue = Utils.getDoubleValue(map, "initialVelocity", 0.0d);
        physicsState.velocity = doubleValue;
        this.mVelocity = doubleValue;
        this.mSpringStiffness = Utils.getDoubleValue(map, DXAnimationSpecFactory.STIFFNESS, 100.0d);
        this.mSpringDamping = Utils.getDoubleValue(map, "damping", 10.0d);
        this.mSpringMass = Utils.getDoubleValue(map, "mass", 1.0d);
        this.mInitialVelocity = this.mCurrentState.velocity;
        this.mValue = Utils.getDoubleValue(map, "fromValue", 0.0d);
        this.mEndValue = Utils.getDoubleValue(map, "toValue", 1.0d);
        this.mRestSpeedThreshold = Utils.getDoubleValue(map, "restSpeedThreshold", 0.001d);
        this.mDisplacementFromRestThreshold = Utils.getDoubleValue(map, "restDisplacementThreshold", 0.001d);
        this.mOvershootClampingEnabled = Utils.getBooleanValue(map, "overshootClamping", false);
        this.mHasFinished = false;
        this.mTimeAccumulator = 0.0d;
        this.mSpringStarted = false;
    }

    @Override // com.alibaba.android.bindingx.core.internal.PhysicsAnimationDriver
    public void runAnimationStep(long j) {
        if (!this.mSpringStarted) {
            PhysicsState physicsState = this.mCurrentState;
            double d = this.mValue;
            physicsState.position = d;
            this.mStartValue = d;
            this.mLastTime = j;
            this.mTimeAccumulator = 0.0d;
            this.mSpringStarted = true;
        }
        advance((j - this.mLastTime) / 1000.0d);
        this.mLastTime = j;
        PhysicsState physicsState2 = this.mCurrentState;
        this.mValue = physicsState2.position;
        this.mVelocity = physicsState2.velocity;
        if (isAtRest()) {
            this.mHasFinished = true;
        }
    }

    public boolean isAtRest() {
        return Math.abs(this.mCurrentState.velocity) <= this.mRestSpeedThreshold && (getDisplacementDistanceForState(this.mCurrentState) <= this.mDisplacementFromRestThreshold || this.mSpringStiffness == 0.0d);
    }

    public final double getDisplacementDistanceForState(PhysicsState physicsState) {
        return Math.abs(this.mEndValue - physicsState.position);
    }

    public final boolean isOvershooting() {
        if (this.mSpringStiffness > 0.0d) {
            double d = this.mStartValue;
            double d2 = this.mEndValue;
            if ((d < d2 && this.mCurrentState.position > d2) || (d > d2 && this.mCurrentState.position < d2)) {
                return true;
            }
        }
        return false;
    }

    public final void advance(double d) {
        double dSin;
        double dSin2;
        if (isAtRest()) {
            return;
        }
        this.mTimeAccumulator += d <= 0.064d ? d : 0.064d;
        double d2 = this.mSpringDamping;
        double d3 = this.mSpringMass;
        double d4 = this.mSpringStiffness;
        double d5 = -this.mInitialVelocity;
        double dSqrt = d2 / (Math.sqrt(d4 * d3) * 2.0d);
        double dSqrt2 = Math.sqrt(d4 / d3);
        double dSqrt3 = Math.sqrt(1.0d - (dSqrt * dSqrt)) * dSqrt2;
        double d6 = this.mEndValue - this.mStartValue;
        double d7 = this.mTimeAccumulator;
        if (dSqrt < 1.0d) {
            double dExp = Math.exp((-dSqrt) * dSqrt2 * d7);
            double d8 = dSqrt * dSqrt2;
            double d9 = d5 + (d8 * d6);
            double d10 = d7 * dSqrt3;
            dSin2 = this.mEndValue - ((((d9 / dSqrt3) * Math.sin(d10)) + (Math.cos(d10) * d6)) * dExp);
            dSin = ((d8 * dExp) * (((Math.sin(d10) * d9) / dSqrt3) + (Math.cos(d10) * d6))) - (((Math.cos(d10) * d9) - ((dSqrt3 * d6) * Math.sin(d10))) * dExp);
        } else {
            double dExp2 = Math.exp((-dSqrt2) * d7);
            double d11 = this.mEndValue - (((((dSqrt2 * d6) + d5) * d7) + d6) * dExp2);
            dSin = dExp2 * ((d5 * ((d7 * dSqrt2) - 1.0d)) + (d7 * d6 * dSqrt2 * dSqrt2));
            dSin2 = d11;
        }
        PhysicsState physicsState = this.mCurrentState;
        physicsState.position = dSin2;
        physicsState.velocity = dSin;
        if (isAtRest() || (this.mOvershootClampingEnabled && isOvershooting())) {
            if (this.mSpringStiffness > 0.0d) {
                double d12 = this.mEndValue;
                this.mStartValue = d12;
                this.mCurrentState.position = d12;
            } else {
                double d13 = this.mCurrentState.position;
                this.mEndValue = d13;
                this.mStartValue = d13;
            }
            this.mCurrentState.velocity = 0.0d;
        }
    }
}
