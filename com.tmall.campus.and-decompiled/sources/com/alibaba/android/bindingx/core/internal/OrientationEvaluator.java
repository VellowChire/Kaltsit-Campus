package com.alibaba.android.bindingx.core.internal;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class OrientationEvaluator {
    public Double constraintAlpha;
    public Double constraintBeta;
    public Double constraintGamma;
    public Quaternion quaternion = new Quaternion(0.0d, 0.0d, 0.0d, 1.0d);
    public double constraintAlphaOffset = 0.0d;
    public double constraintBetaOffset = 0.0d;
    public double constraintGammaOffset = 0.0d;
    public final Vector3 ZEE = new Vector3(0.0d, 0.0d, 1.0d);
    public final Euler EULER = new Euler();

    /* JADX INFO: renamed from: Q0 */
    public final Quaternion f4347Q0 = new Quaternion();

    /* JADX INFO: renamed from: Q1 */
    public final Quaternion f4348Q1 = new Quaternion(-Math.sqrt(0.5d), 0.0d, 0.0d, Math.sqrt(0.5d));

    public OrientationEvaluator(@Nullable Double d, @Nullable Double d2, @Nullable Double d3) {
        this.constraintAlpha = null;
        this.constraintBeta = null;
        this.constraintGamma = null;
        this.constraintAlpha = d;
        this.constraintBeta = d2;
        this.constraintGamma = d3;
    }

    public Quaternion calculate(double d, double d2, double d3, double d4) {
        Double d5 = this.constraintAlpha;
        double radians = Math.toRadians(d5 != null ? d5.doubleValue() : d4 + this.constraintAlphaOffset);
        Double d6 = this.constraintBeta;
        double radians2 = Math.toRadians(d6 != null ? d6.doubleValue() : this.constraintBetaOffset + d2);
        Double d7 = this.constraintGamma;
        setObjectQuaternion(this.quaternion, radians, radians2, Math.toRadians(d7 != null ? d7.doubleValue() : d3 + this.constraintGammaOffset), 0.0d);
        return this.quaternion;
    }

    public final void setObjectQuaternion(Quaternion quaternion, double d, double d2, double d3, double d4) {
        this.EULER.setValue(d2, d, -d3, "YXZ");
        quaternion.setFromEuler(this.EULER);
        quaternion.multiply(this.f4348Q1);
        quaternion.multiply(this.f4347Q0.setFromAxisAngle(this.ZEE, -d4));
    }
}
