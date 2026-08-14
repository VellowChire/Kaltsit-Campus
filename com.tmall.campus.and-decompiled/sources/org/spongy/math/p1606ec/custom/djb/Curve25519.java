package org.spongy.math.p1606ec.custom.djb;

import java.math.BigInteger;
import org.spongy.math.p1606ec.ECCurve;
import org.spongy.math.p1606ec.ECFieldElement;
import org.spongy.math.p1606ec.ECPoint;
import org.spongy.math.raw.Nat256;
import org.spongy.util.encoders.Hex;

/* JADX INFO: loaded from: classes9.dex */
public class Curve25519 extends ECCurve.AbstractFp {

    /* JADX INFO: renamed from: q */
    public static final BigInteger f78871q = Nat256.toBigInteger(Curve25519Field.f78872P);
    public Curve25519Point infinity;

    @Override // org.spongy.math.p1606ec.ECCurve
    public boolean supportsCoordinateSystem(int i) {
        return i == 4;
    }

    public Curve25519() {
        super(f78871q);
        this.infinity = new Curve25519Point(this, null, null);
        this.f78851a = fromBigInteger(new BigInteger(1, Hex.decode("2AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA984914A144")));
        this.f78852b = fromBigInteger(new BigInteger(1, Hex.decode("7B425ED097B425ED097B425ED097B425ED097B425ED097B4260B5E9C7710C864")));
        this.order = new BigInteger(1, Hex.decode("1000000000000000000000000000000014DEF9DEA2F79CD65812631A5CF5D3ED"));
        this.cofactor = BigInteger.valueOf(8L);
        this.coord = 4;
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public ECCurve cloneCurve() {
        return new Curve25519();
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public int getFieldSize() {
        return f78871q.bitLength();
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public ECFieldElement fromBigInteger(BigInteger bigInteger) {
        return new Curve25519FieldElement(bigInteger);
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public ECPoint createRawPoint(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, boolean z) {
        return new Curve25519Point(this, eCFieldElement, eCFieldElement2, z);
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public ECPoint createRawPoint(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement[] eCFieldElementArr, boolean z) {
        return new Curve25519Point(this, eCFieldElement, eCFieldElement2, eCFieldElementArr, z);
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public ECPoint getInfinity() {
        return this.infinity;
    }
}
