package org.spongy.pqc.crypto.rainbow;

import org.spongy.pqc.crypto.rainbow.util.RainbowUtil;
import org.spongy.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public class Layer {
    public short[][][] coeff_alpha;
    public short[][][] coeff_beta;
    public short[] coeff_eta;
    public short[][] coeff_gamma;

    /* JADX INFO: renamed from: oi */
    public int f78966oi;

    /* JADX INFO: renamed from: vi */
    public int f78967vi;
    public int viNext;

    public Layer(byte b, byte b2, short[][][] sArr, short[][][] sArr2, short[][] sArr3, short[] sArr4) {
        int i = b & 255;
        this.f78967vi = i;
        int i2 = b2 & 255;
        this.viNext = i2;
        this.f78966oi = i2 - i;
        this.coeff_alpha = sArr;
        this.coeff_beta = sArr2;
        this.coeff_gamma = sArr3;
        this.coeff_eta = sArr4;
    }

    public int getVi() {
        return this.f78967vi;
    }

    public int getViNext() {
        return this.viNext;
    }

    public int getOi() {
        return this.f78966oi;
    }

    public short[][][] getCoeffAlpha() {
        return this.coeff_alpha;
    }

    public short[][][] getCoeffBeta() {
        return this.coeff_beta;
    }

    public short[][] getCoeffGamma() {
        return this.coeff_gamma;
    }

    public short[] getCoeffEta() {
        return this.coeff_eta;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof Layer)) {
            return false;
        }
        Layer layer = (Layer) obj;
        return this.f78967vi == layer.getVi() && this.viNext == layer.getViNext() && this.f78966oi == layer.getOi() && RainbowUtil.equals(this.coeff_alpha, layer.getCoeffAlpha()) && RainbowUtil.equals(this.coeff_beta, layer.getCoeffBeta()) && RainbowUtil.equals(this.coeff_gamma, layer.getCoeffGamma()) && RainbowUtil.equals(this.coeff_eta, layer.getCoeffEta());
    }

    public int hashCode() {
        return (((((((((((this.f78967vi * 37) + this.viNext) * 37) + this.f78966oi) * 37) + Arrays.hashCode(this.coeff_alpha)) * 37) + Arrays.hashCode(this.coeff_beta)) * 37) + Arrays.hashCode(this.coeff_gamma)) * 37) + Arrays.hashCode(this.coeff_eta);
    }
}
