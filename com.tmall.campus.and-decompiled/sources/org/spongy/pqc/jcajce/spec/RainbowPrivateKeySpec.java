package org.spongy.pqc.jcajce.spec;

import java.security.spec.KeySpec;
import org.spongy.pqc.crypto.rainbow.Layer;

/* JADX INFO: loaded from: classes9.dex */
public class RainbowPrivateKeySpec implements KeySpec {
    public short[][] A1inv;
    public short[][] A2inv;

    /* JADX INFO: renamed from: b1 */
    public short[] f78973b1;

    /* JADX INFO: renamed from: b2 */
    public short[] f78974b2;
    public Layer[] layers;

    /* JADX INFO: renamed from: vi */
    public int[] f78975vi;

    public RainbowPrivateKeySpec(short[][] sArr, short[] sArr2, short[][] sArr3, short[] sArr4, int[] iArr, Layer[] layerArr) {
        this.A1inv = sArr;
        this.f78973b1 = sArr2;
        this.A2inv = sArr3;
        this.f78974b2 = sArr4;
        this.f78975vi = iArr;
        this.layers = layerArr;
    }

    public short[] getB1() {
        return this.f78973b1;
    }

    public short[][] getInvA1() {
        return this.A1inv;
    }

    public short[] getB2() {
        return this.f78974b2;
    }

    public short[][] getInvA2() {
        return this.A2inv;
    }

    public Layer[] getLayers() {
        return this.layers;
    }

    public int[] getVi() {
        return this.f78975vi;
    }
}
