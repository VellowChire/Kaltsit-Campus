package org.spongy.math.p1606ec.custom.sec;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.math.BigInteger;
import org.spongy.math.p1606ec.ECCurve;
import org.spongy.math.p1606ec.ECFieldElement;
import org.spongy.math.p1606ec.ECPoint;
import org.spongy.util.encoders.Hex;

/* JADX INFO: loaded from: classes9.dex */
public class SecT409R1Curve extends ECCurve.AbstractF2m {
    public SecT409R1Point infinity;

    @Override // org.spongy.math.p1606ec.ECCurve
    public int getFieldSize() {
        return TTAdConstant.IMAGE_LIST_CODE;
    }

    @Override // org.spongy.math.ec.ECCurve.AbstractF2m
    public boolean isKoblitz() {
        return false;
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public boolean supportsCoordinateSystem(int i) {
        return i == 6;
    }

    public SecT409R1Curve() {
        super(TTAdConstant.IMAGE_LIST_CODE, 87, 0, 0);
        this.infinity = new SecT409R1Point(this, null, null);
        this.f78851a = fromBigInteger(BigInteger.valueOf(1L));
        this.f78852b = fromBigInteger(new BigInteger(1, Hex.decode("0021A5C2C8EE9FEB5C4B9A753B7B476B7FD6422EF1F3DD674761FA99D6AC27C8A9A197B272822F6CD57A55AA4F50AE317B13545F")));
        this.order = new BigInteger(1, Hex.decode("010000000000000000000000000000000000000000000000000001E2AAD6A612F33307BE5FA47C3C9E052F838164CD37D9A21173"));
        this.cofactor = BigInteger.valueOf(2L);
        this.coord = 6;
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public ECCurve cloneCurve() {
        return new SecT409R1Curve();
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public ECFieldElement fromBigInteger(BigInteger bigInteger) {
        return new SecT409FieldElement(bigInteger);
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public ECPoint createRawPoint(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, boolean z) {
        return new SecT409R1Point(this, eCFieldElement, eCFieldElement2, z);
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public ECPoint createRawPoint(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement[] eCFieldElementArr, boolean z) {
        return new SecT409R1Point(this, eCFieldElement, eCFieldElement2, eCFieldElementArr, z);
    }

    @Override // org.spongy.math.p1606ec.ECCurve
    public ECPoint getInfinity() {
        return this.infinity;
    }
}
