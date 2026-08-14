package com.google.zxing;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes4.dex */
public class ResultPoint {

    /* JADX INFO: renamed from: x */
    public final float f52570x;

    /* JADX INFO: renamed from: y */
    public final float f52571y;

    public final boolean equals(Object obj) {
        if (obj instanceof ResultPoint) {
            ResultPoint resultPoint = (ResultPoint) obj;
            if (this.f52570x == resultPoint.f52570x && this.f52571y == resultPoint.f52571y) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f52570x) * 31) + Float.floatToIntBits(this.f52571y);
    }

    public final String toString() {
        return "(" + this.f52570x + DinamicTokenizer.TokenCMA + this.f52571y + DinamicTokenizer.TokenRPR;
    }
}
