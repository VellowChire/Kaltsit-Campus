package org.spongy.math.p1606ec.custom.sec;

import java.math.BigInteger;
import org.spongy.math.p1606ec.ECCurve;
import org.spongy.math.p1606ec.ECFieldElement;
import org.spongy.math.p1606ec.ECPoint;
import org.spongy.util.encoders.Hex;

/* JADX INFO: loaded from: classes9.dex */
public class SecT113R1Curve extends ECCurve.AbstractF2m {
    public SecT113R1Point infinity;

    @Override // org.spongy.math.p1606ec.ECCurve
    public int getFieldSize() {
        return 113;
    }

    @Override // org.spongy.math.ec.ECCurve.AbstractF2m
    public boolean isKoblitz() {
        return false;
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public boolean supportsCoordinateSystem(int i) {
        return i == 6;
    }

    public SecT113R1Curve() {
        super(113, 9, 0, 0);
        this.infinity = new SecT113R1Point(this, null, null);
        this.f78851a = fromBigInteger(new BigInteger(1, Hex.decode("003088250CA6E7C7FE649CE85820F7")));
        this.f78852b = fromBigInteger(new BigInteger(1, Hex.decode("00E8BEE4D3E2260744188BE0E9C723")));
        this.order = new BigInteger(1, Hex.decode("0100000000000000D9CCEC8A39E56F"));
        this.cofactor = BigInteger.valueOf(2L);
        this.coord = 6;
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public ECCurve cloneCurve() {
        return new SecT113R1Curve();
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public ECFieldElement fromBigInteger(BigInteger bigInteger) {
        return new SecT113FieldElement(bigInteger);
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public ECPoint createRawPoint(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, boolean z) {
        return new SecT113R1Point(this, eCFieldElement, eCFieldElement2, z);
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public ECPoint createRawPoint(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement[] eCFieldElementArr, boolean z) {
        return new SecT113R1Point(this, eCFieldElement, eCFieldElement2, eCFieldElementArr, z);
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public ECPoint getInfinity() {
        return this.infinity;
    }
}
