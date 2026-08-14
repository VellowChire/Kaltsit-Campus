package com.alibaba.android.bindingx.core.internal;

import androidx.annotation.Nullable;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes2.dex */
public class Quaternion {

    /* JADX INFO: renamed from: w */
    public double f4349w;

    /* JADX INFO: renamed from: x */
    public double f4350x;

    /* JADX INFO: renamed from: y */
    public double f4351y;

    /* JADX INFO: renamed from: z */
    public double f4352z;

    public Quaternion() {
    }

    public Quaternion(double d, double d2, double d3, double d4) {
        this.f4350x = d;
        this.f4351y = d2;
        this.f4352z = d3;
        this.f4349w = d4;
    }

    @Nullable
    public Quaternion setFromEuler(Euler euler) {
        if (euler == null || !euler.isEuler) {
            return null;
        }
        double dCos = Math.cos(euler.f4344x / 2.0d);
        double dCos2 = Math.cos(euler.f4345y / 2.0d);
        double dCos3 = Math.cos(euler.f4346z / 2.0d);
        double dSin = Math.sin(euler.f4344x / 2.0d);
        double dSin2 = Math.sin(euler.f4345y / 2.0d);
        double dSin3 = Math.sin(euler.f4346z / 2.0d);
        String str = euler.order;
        if ("XYZ".equals(str)) {
            double d = dSin * dCos2;
            double d2 = dCos * dSin2;
            this.f4350x = (d * dCos3) + (d2 * dSin3);
            this.f4351y = (d2 * dCos3) - (d * dSin3);
            double d3 = dCos * dCos2;
            double d4 = dSin * dSin2;
            this.f4352z = (d3 * dSin3) + (d4 * dCos3);
            this.f4349w = (d3 * dCos3) - (d4 * dSin3);
        } else if ("YXZ".equals(str)) {
            double d5 = dSin * dCos2;
            double d6 = dCos * dSin2;
            this.f4350x = (d5 * dCos3) + (d6 * dSin3);
            this.f4351y = (d6 * dCos3) - (d5 * dSin3);
            double d7 = dCos * dCos2;
            double d8 = dSin * dSin2;
            this.f4352z = (d7 * dSin3) - (d8 * dCos3);
            this.f4349w = (d7 * dCos3) + (d8 * dSin3);
        } else if ("ZXY".equals(str)) {
            double d9 = dSin * dCos2;
            double d10 = dCos * dSin2;
            this.f4350x = (d9 * dCos3) - (d10 * dSin3);
            this.f4351y = (d10 * dCos3) + (d9 * dSin3);
            double d11 = dCos * dCos2;
            double d12 = dSin * dSin2;
            this.f4352z = (d11 * dSin3) + (d12 * dCos3);
            this.f4349w = (d11 * dCos3) - (d12 * dSin3);
        } else if ("ZYX".equals(str)) {
            double d13 = dSin * dCos2;
            double d14 = dCos * dSin2;
            this.f4350x = (d13 * dCos3) - (d14 * dSin3);
            this.f4351y = (d14 * dCos3) + (d13 * dSin3);
            double d15 = dCos * dCos2;
            double d16 = dSin * dSin2;
            this.f4352z = (d15 * dSin3) - (d16 * dCos3);
            this.f4349w = (d15 * dCos3) + (d16 * dSin3);
        } else if ("YZX".equals(str)) {
            double d17 = dSin * dCos2;
            double d18 = dCos * dSin2;
            this.f4350x = (d17 * dCos3) + (d18 * dSin3);
            this.f4351y = (d18 * dCos3) + (d17 * dSin3);
            double d19 = dCos * dCos2;
            double d20 = dSin * dSin2;
            this.f4352z = (d19 * dSin3) - (d20 * dCos3);
            this.f4349w = (d19 * dCos3) - (d20 * dSin3);
        } else if ("XZY".equals(str)) {
            double d21 = dSin * dCos2;
            double d22 = dCos * dSin2;
            this.f4350x = (d21 * dCos3) - (d22 * dSin3);
            this.f4351y = (d22 * dCos3) - (d21 * dSin3);
            double d23 = dCos * dCos2;
            double d24 = dSin * dSin2;
            this.f4352z = (d23 * dSin3) + (d24 * dCos3);
            this.f4349w = (d23 * dCos3) + (d24 * dSin3);
        }
        return this;
    }

    public Quaternion setFromAxisAngle(Vector3 vector3, double d) {
        double d2 = d / 2.0d;
        double dSin = Math.sin(d2);
        this.f4350x = vector3.f4357x * dSin;
        this.f4351y = vector3.f4358y * dSin;
        this.f4352z = vector3.f4359z * dSin;
        this.f4349w = Math.cos(d2);
        return this;
    }

    public Quaternion multiply(Quaternion quaternion) {
        return multiplyQuaternions(this, quaternion);
    }

    public Quaternion multiplyQuaternions(Quaternion quaternion, Quaternion quaternion2) {
        double d = quaternion.f4350x;
        double d2 = quaternion.f4351y;
        double d3 = quaternion.f4352z;
        double d4 = quaternion.f4349w;
        double d5 = quaternion2.f4350x;
        double d6 = quaternion2.f4351y;
        double d7 = quaternion2.f4352z;
        double d8 = quaternion2.f4349w;
        this.f4350x = (((d * d8) + (d4 * d5)) + (d2 * d7)) - (d3 * d6);
        this.f4351y = (((d2 * d8) + (d4 * d6)) + (d3 * d5)) - (d * d7);
        this.f4352z = (((d3 * d8) + (d4 * d7)) + (d * d6)) - (d2 * d5);
        this.f4349w = (((d4 * d8) - (d * d5)) - (d2 * d6)) - (d3 * d7);
        return this;
    }

    public String toString() {
        return "Quaternion{x=" + this.f4350x + ", y=" + this.f4351y + ", z=" + this.f4352z + ", w=" + this.f4349w + DinamicTokenizer.TokenRBR;
    }
}
