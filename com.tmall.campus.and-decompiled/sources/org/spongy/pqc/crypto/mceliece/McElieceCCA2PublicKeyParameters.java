package org.spongy.pqc.crypto.mceliece;

import org.spongy.pqc.math.linearalgebra.GF2Matrix;

/* JADX INFO: loaded from: classes9.dex */
public class McElieceCCA2PublicKeyParameters extends McElieceCCA2KeyParameters {
    public GF2Matrix matrixG;

    /* JADX INFO: renamed from: n */
    public int f78956n;

    /* JADX INFO: renamed from: t */
    public int f78957t;

    public McElieceCCA2PublicKeyParameters(int i, int i2, GF2Matrix gF2Matrix, String str) {
        super(false, str);
        this.f78956n = i;
        this.f78957t = i2;
        this.matrixG = new GF2Matrix(gF2Matrix);
    }

    public int getN() {
        return this.f78956n;
    }

    public int getT() {
        return this.f78957t;
    }

    public GF2Matrix getG() {
        return this.matrixG;
    }

    public int getK() {
        return this.matrixG.getNumRows();
    }
}
