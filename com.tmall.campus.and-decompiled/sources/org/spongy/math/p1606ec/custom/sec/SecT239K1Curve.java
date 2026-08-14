package org.spongy.math.p1606ec.custom.sec;

import java.math.BigInteger;
import org.spongy.math.p1606ec.ECCurve;
import org.spongy.math.p1606ec.ECFieldElement;
import org.spongy.math.p1606ec.ECMultiplier;
import org.spongy.math.p1606ec.ECPoint;
import org.spongy.math.p1606ec.WTauNafMultiplier;
import org.spongy.util.encoders.Hex;

/* JADX INFO: loaded from: classes9.dex */
public class SecT239K1Curve extends ECCurve.AbstractF2m {
    public SecT239K1Point infinity;

    @Override // org.spongy.math.p1606ec.ECCurve
    public int getFieldSize() {
        return 239;
    }

    @Override // org.spongy.math.ec.ECCurve.AbstractF2m
    public boolean isKoblitz() {
        return true;
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public boolean supportsCoordinateSystem(int i) {
        return i == 6;
    }

    public SecT239K1Curve() {
        super(239, 158, 0, 0);
        this.infinity = new SecT239K1Point(this, null, null);
        this.f78851a = fromBigInteger(BigInteger.valueOf(0L));
        this.f78852b = fromBigInteger(BigInteger.valueOf(1L));
        this.order = new BigInteger(1, Hex.decode("2000000000000000000000000000005A79FEC67CB6E91F1C1DA800E478A5"));
        this.cofactor = BigInteger.valueOf(4L);
        this.coord = 6;
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public ECCurve cloneCurve() {
        return new SecT239K1Curve();
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public ECMultiplier createDefaultMultiplier() {
        return new WTauNafMultiplier();
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public ECFieldElement fromBigInteger(BigInteger bigInteger) {
        return new SecT239FieldElement(bigInteger);
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public ECPoint createRawPoint(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, boolean z) {
        return new SecT239K1Point(this, eCFieldElement, eCFieldElement2, z);
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public ECPoint createRawPoint(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement[] eCFieldElementArr, boolean z) {
        return new SecT239K1Point(this, eCFieldElement, eCFieldElement2, eCFieldElementArr, z);
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public ECPoint getInfinity() {
        return this.infinity;
    }
}
