package org.spongy.pqc.crypto.mceliece;

import org.spongy.pqc.math.linearalgebra.GF2Matrix;
import org.spongy.pqc.math.linearalgebra.GF2mField;
import org.spongy.pqc.math.linearalgebra.GoppaCode;
import org.spongy.pqc.math.linearalgebra.Permutation;
import org.spongy.pqc.math.linearalgebra.PolynomialGF2mSmallM;
import org.spongy.pqc.math.linearalgebra.PolynomialRingGF2m;

/* JADX INFO: loaded from: classes9.dex */
public class McElieceCCA2PrivateKeyParameters extends McElieceCCA2KeyParameters {
    public GF2mField field;
    public PolynomialGF2mSmallM goppaPoly;

    /* JADX INFO: renamed from: h */
    public GF2Matrix f78952h;

    /* JADX INFO: renamed from: k */
    public int f78953k;

    /* JADX INFO: renamed from: n */
    public int f78954n;

    /* JADX INFO: renamed from: p */
    public Permutation f78955p;
    public PolynomialGF2mSmallM[] qInv;

    public McElieceCCA2PrivateKeyParameters(int i, int i2, GF2mField gF2mField, PolynomialGF2mSmallM polynomialGF2mSmallM, Permutation permutation, String str) {
        this(i, i2, gF2mField, polynomialGF2mSmallM, GoppaCode.createCanonicalCheckMatrix(gF2mField, polynomialGF2mSmallM), permutation, str);
    }

    public McElieceCCA2PrivateKeyParameters(int i, int i2, GF2mField gF2mField, PolynomialGF2mSmallM polynomialGF2mSmallM, GF2Matrix gF2Matrix, Permutation permutation, String str) {
        super(true, str);
        this.f78954n = i;
        this.f78953k = i2;
        this.field = gF2mField;
        this.goppaPoly = polynomialGF2mSmallM;
        this.f78952h = gF2Matrix;
        this.f78955p = permutation;
        this.qInv = new PolynomialRingGF2m(gF2mField, polynomialGF2mSmallM).getSquareRootMatrix();
    }

    public int getN() {
        return this.f78954n;
    }

    public int getK() {
        return this.f78953k;
    }

    public GF2mField getField() {
        return this.field;
    }

    public PolynomialGF2mSmallM getGoppaPoly() {
        return this.goppaPoly;
    }

    public Permutation getP() {
        return this.f78955p;
    }

    public GF2Matrix getH() {
        return this.f78952h;
    }

    public PolynomialGF2mSmallM[] getQInv() {
        return this.qInv;
    }
}
