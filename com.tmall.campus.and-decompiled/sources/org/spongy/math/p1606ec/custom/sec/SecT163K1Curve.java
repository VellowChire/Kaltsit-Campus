package org.spongy.math.p1606ec.custom.sec;

import java.math.BigInteger;
import org.spongy.math.p1606ec.ECCurve;
import org.spongy.math.p1606ec.ECFieldElement;
import org.spongy.math.p1606ec.ECMultiplier;
import org.spongy.math.p1606ec.ECPoint;
import org.spongy.math.p1606ec.WTauNafMultiplier;
import org.spongy.util.encoders.Hex;

/* JADX INFO: loaded from: classes9.dex */
public class SecT163K1Curve extends ECCurve.AbstractF2m {
    public SecT163K1Point infinity;

    @Override // org.spongy.math.p1606ec.ECCurve
    public int getFieldSize() {
        return 163;
    }

    @Override // org.spongy.math.ec.ECCurve.AbstractF2m
    public boolean isKoblitz() {
        return true;
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public boolean supportsCoordinateSystem(int i) {
        return i == 6;
    }

    public SecT163K1Curve() {
        super(163, 3, 6, 7);
        this.infinity = new SecT163K1Point(this, null, null);
        ECFieldElement eCFieldElementFromBigInteger = fromBigInteger(BigInteger.valueOf(1L));
        this.f78851a = eCFieldElementFromBigInteger;
        this.f78852b = eCFieldElementFromBigInteger;
        this.order = new BigInteger(1, Hex.decode("04000000000000000000020108A2E0CC0D99F8A5EF"));
        this.cofactor = BigInteger.valueOf(2L);
        this.coord = 6;
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public ECCurve cloneCurve() {
        return new SecT163K1Curve();
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public ECMultiplier createDefaultMultiplier() {
        return new WTauNafMultiplier();
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public ECFieldElement fromBigInteger(BigInteger bigInteger) {
        return new SecT163FieldElement(bigInteger);
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public ECPoint createRawPoint(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, boolean z) {
        return new SecT163K1Point(this, eCFieldElement, eCFieldElement2, z);
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public ECPoint createRawPoint(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement[] eCFieldElementArr, boolean z) {
        return new SecT163K1Point(this, eCFieldElement, eCFieldElement2, eCFieldElementArr, z);
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public ECPoint getInfinity() {
        return this.infinity;
    }
}
