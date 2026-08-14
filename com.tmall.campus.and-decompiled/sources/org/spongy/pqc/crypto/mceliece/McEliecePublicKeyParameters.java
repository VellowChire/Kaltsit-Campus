package org.spongy.pqc.crypto.mceliece;

import org.spongy.pqc.math.linearalgebra.GF2Matrix;

/* JADX INFO: loaded from: classes9.dex */
public class McEliecePublicKeyParameters extends McElieceKeyParameters {

    /* JADX INFO: renamed from: g */
    public GF2Matrix f78963g;

    /* JADX INFO: renamed from: n */
    public int f78964n;

    /* JADX INFO: renamed from: t */
    public int f78965t;

    public McEliecePublicKeyParameters(int i, int i2, GF2Matrix gF2Matrix) {
        super(false, null);
        this.f78964n = i;
        this.f78965t = i2;
        this.f78963g = new GF2Matrix(gF2Matrix);
    }

    public int getN() {
        return this.f78964n;
    }

    public int getT() {
        return this.f78965t;
    }

    public GF2Matrix getG() {
        return this.f78963g;
    }

    public int getK() {
        return this.f78963g.getNumRows();
    }
}
