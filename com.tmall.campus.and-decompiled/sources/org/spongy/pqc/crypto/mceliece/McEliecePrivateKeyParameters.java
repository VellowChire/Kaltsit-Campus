package org.spongy.pqc.crypto.mceliece;

import org.spongy.pqc.math.linearalgebra.GF2Matrix;
import org.spongy.pqc.math.linearalgebra.GF2mField;
import org.spongy.pqc.math.linearalgebra.GoppaCode;
import org.spongy.pqc.math.linearalgebra.Permutation;
import org.spongy.pqc.math.linearalgebra.PolynomialGF2mSmallM;
import org.spongy.pqc.math.linearalgebra.PolynomialRingGF2m;

/* JADX INFO: loaded from: classes9.dex */
public class McEliecePrivateKeyParameters extends McElieceKeyParameters {
    public GF2mField field;
    public PolynomialGF2mSmallM goppaPoly;

    /* JADX INFO: renamed from: h */
    public GF2Matrix f78958h;

    /* JADX INFO: renamed from: k */
    public int f78959k;

    /* JADX INFO: renamed from: n */
    public int f78960n;

    /* JADX INFO: renamed from: p1 */
    public Permutation f78961p1;

    /* JADX INFO: renamed from: p2 */
    public Permutation f78962p2;
    public PolynomialGF2mSmallM[] qInv;
    public GF2Matrix sInv;

    public McEliecePrivateKeyParameters(int i, int i2, GF2mField gF2mField, PolynomialGF2mSmallM polynomialGF2mSmallM, Permutation permutation, Permutation permutation2, GF2Matrix gF2Matrix) {
        super(true, null);
        this.f78959k = i2;
        this.f78960n = i;
        this.field = gF2mField;
        this.goppaPoly = polynomialGF2mSmallM;
        this.sInv = gF2Matrix;
        this.f78961p1 = permutation;
        this.f78962p2 = permutation2;
        this.f78958h = GoppaCode.createCanonicalCheckMatrix(gF2mField, polynomialGF2mSmallM);
        this.qInv = new PolynomialRingGF2m(gF2mField, polynomialGF2mSmallM).getSquareRootMatrix();
    }

    public int getN() {
        return this.f78960n;
    }

    public int getK() {
        return this.f78959k;
    }

    public GF2mField getField() {
        return this.field;
    }

    public PolynomialGF2mSmallM getGoppaPoly() {
        return this.goppaPoly;
    }

    public GF2Matrix getSInv() {
        return this.sInv;
    }

    public Permutation getP1() {
        return this.f78961p1;
    }

    public Permutation getP2() {
        return this.f78962p2;
    }

    public GF2Matrix getH() {
        return this.f78958h;
    }

    public PolynomialGF2mSmallM[] getQInv() {
        return this.qInv;
    }
}
