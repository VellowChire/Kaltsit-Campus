package org.spongy.math.p1606ec.custom.sec;

import org.spongy.math.p1606ec.ECConstants;
import org.spongy.math.p1606ec.ECCurve;
import org.spongy.math.p1606ec.ECFieldElement;
import org.spongy.math.p1606ec.ECPoint;
import org.spongy.math.raw.Nat576;

/* JADX INFO: loaded from: classes9.dex */
public class SecT571K1Point extends ECPoint.AbstractF2m {
    public SecT571K1Point(ECCurve eCCurve, ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        this(eCCurve, eCFieldElement, eCFieldElement2, false);
    }

    public SecT571K1Point(ECCurve eCCurve, ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, boolean z) {
        super(eCCurve, eCFieldElement, eCFieldElement2);
        if ((eCFieldElement == null) != (eCFieldElement2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.withCompression = z;
    }

    public SecT571K1Point(ECCurve eCCurve, ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement[] eCFieldElementArr, boolean z) {
        super(eCCurve, eCFieldElement, eCFieldElement2, eCFieldElementArr);
        this.withCompression = z;
    }

    @Override // org.spongy.math.p1606ec.ECPoint
    public ECPoint detach() {
        return new SecT571K1Point(null, getAffineXCoord(), getAffineYCoord());
    }

    @Override // org.spongy.math.p1606ec.ECPoint
    public ECFieldElement getYCoord() {
        ECFieldElement eCFieldElement = this.f78866x;
        ECFieldElement eCFieldElement2 = this.f78867y;
        if (isInfinity() || eCFieldElement.isZero()) {
            return eCFieldElement2;
        }
        ECFieldElement eCFieldElementMultiply = eCFieldElement2.add(eCFieldElement).multiply(eCFieldElement);
        ECFieldElement eCFieldElement3 = this.f78868zs[0];
        return !eCFieldElement3.isOne() ? eCFieldElementMultiply.divide(eCFieldElement3) : eCFieldElementMultiply;
    }

    @Override // org.spongy.math.p1606ec.ECPoint
    public boolean getCompressionYTilde() {
        ECFieldElement rawXCoord = getRawXCoord();
        return (rawXCoord.isZero() || getRawYCoord().testBitZero() == rawXCoord.testBitZero()) ? false : true;
    }

    @Override // org.spongy.math.p1606ec.ECPoint
    public ECPoint add(ECPoint eCPoint) {
        long[] jArr;
        long[] jArr2;
        long[] jArr3;
        long[] jArr4;
        SecT571FieldElement secT571FieldElement;
        SecT571FieldElement secT571FieldElement2;
        SecT571FieldElement secT571FieldElement3;
        if (isInfinity()) {
            return eCPoint;
        }
        if (eCPoint.isInfinity()) {
            return this;
        }
        ECCurve curve = getCurve();
        SecT571FieldElement secT571FieldElement4 = (SecT571FieldElement) this.f78866x;
        SecT571FieldElement secT571FieldElement5 = (SecT571FieldElement) eCPoint.getRawXCoord();
        if (secT571FieldElement4.isZero()) {
            if (secT571FieldElement5.isZero()) {
                return curve.getInfinity();
            }
            return eCPoint.add(this);
        }
        SecT571FieldElement secT571FieldElement6 = (SecT571FieldElement) this.f78867y;
        SecT571FieldElement secT571FieldElement7 = (SecT571FieldElement) this.f78868zs[0];
        SecT571FieldElement secT571FieldElement8 = (SecT571FieldElement) eCPoint.getRawYCoord();
        SecT571FieldElement secT571FieldElement9 = (SecT571FieldElement) eCPoint.getZCoord(0);
        long[] jArrCreate64 = Nat576.create64();
        long[] jArrCreate642 = Nat576.create64();
        long[] jArrCreate643 = Nat576.create64();
        long[] jArrCreate644 = Nat576.create64();
        long[] jArrPrecompMultiplicand = secT571FieldElement7.isOne() ? null : SecT571Field.precompMultiplicand(secT571FieldElement7.f78932x);
        if (jArrPrecompMultiplicand == null) {
            jArr = secT571FieldElement5.f78932x;
            jArr2 = secT571FieldElement8.f78932x;
        } else {
            SecT571Field.multiplyPrecomp(secT571FieldElement5.f78932x, jArrPrecompMultiplicand, jArrCreate642);
            SecT571Field.multiplyPrecomp(secT571FieldElement8.f78932x, jArrPrecompMultiplicand, jArrCreate644);
            jArr = jArrCreate642;
            jArr2 = jArrCreate644;
        }
        long[] jArrPrecompMultiplicand2 = secT571FieldElement9.isOne() ? null : SecT571Field.precompMultiplicand(secT571FieldElement9.f78932x);
        if (jArrPrecompMultiplicand2 == null) {
            jArr3 = secT571FieldElement4.f78932x;
            jArr4 = secT571FieldElement6.f78932x;
        } else {
            SecT571Field.multiplyPrecomp(secT571FieldElement4.f78932x, jArrPrecompMultiplicand2, jArrCreate64);
            SecT571Field.multiplyPrecomp(secT571FieldElement6.f78932x, jArrPrecompMultiplicand2, jArrCreate643);
            jArr3 = jArrCreate64;
            jArr4 = jArrCreate643;
        }
        SecT571Field.add(jArr4, jArr2, jArrCreate643);
        SecT571Field.add(jArr3, jArr, jArrCreate644);
        if (Nat576.isZero64(jArrCreate644)) {
            if (Nat576.isZero64(jArrCreate643)) {
                return twice();
            }
            return curve.getInfinity();
        }
        if (secT571FieldElement5.isZero()) {
            ECPoint eCPointNormalize = normalize();
            SecT571FieldElement secT571FieldElement10 = (SecT571FieldElement) eCPointNormalize.getXCoord();
            ECFieldElement yCoord = eCPointNormalize.getYCoord();
            ECFieldElement eCFieldElementDivide = yCoord.add(secT571FieldElement8).divide(secT571FieldElement10);
            SecT571FieldElement secT571FieldElement11 = (SecT571FieldElement) eCFieldElementDivide.square().add(eCFieldElementDivide).add(secT571FieldElement10);
            if (secT571FieldElement11.isZero()) {
                return new SecT571K1Point(curve, secT571FieldElement11, curve.getB(), this.withCompression);
            }
            SecT571FieldElement secT571FieldElement12 = (SecT571FieldElement) eCFieldElementDivide.multiply(secT571FieldElement10.add(secT571FieldElement11)).add(secT571FieldElement11).add(yCoord).divide(secT571FieldElement11).add(secT571FieldElement11);
            secT571FieldElement3 = (SecT571FieldElement) curve.fromBigInteger(ECConstants.ONE);
            secT571FieldElement = secT571FieldElement12;
            secT571FieldElement2 = secT571FieldElement11;
        } else {
            SecT571Field.square(jArrCreate644, jArrCreate644);
            long[] jArrPrecompMultiplicand3 = SecT571Field.precompMultiplicand(jArrCreate643);
            SecT571Field.multiplyPrecomp(jArr3, jArrPrecompMultiplicand3, jArrCreate64);
            SecT571Field.multiplyPrecomp(jArr, jArrPrecompMultiplicand3, jArrCreate642);
            SecT571FieldElement secT571FieldElement13 = new SecT571FieldElement(jArrCreate64);
            SecT571Field.multiply(jArrCreate64, jArrCreate642, secT571FieldElement13.f78932x);
            if (secT571FieldElement13.isZero()) {
                return new SecT571K1Point(curve, secT571FieldElement13, curve.getB(), this.withCompression);
            }
            SecT571FieldElement secT571FieldElement14 = new SecT571FieldElement(jArrCreate643);
            SecT571Field.multiplyPrecomp(jArrCreate644, jArrPrecompMultiplicand3, secT571FieldElement14.f78932x);
            if (jArrPrecompMultiplicand2 != null) {
                long[] jArr5 = secT571FieldElement14.f78932x;
                SecT571Field.multiplyPrecomp(jArr5, jArrPrecompMultiplicand2, jArr5);
            }
            long[] jArrCreateExt64 = Nat576.createExt64();
            SecT571Field.add(jArrCreate642, jArrCreate644, jArrCreate644);
            SecT571Field.squareAddToExt(jArrCreate644, jArrCreateExt64);
            SecT571Field.add(secT571FieldElement6.f78932x, secT571FieldElement7.f78932x, jArrCreate644);
            SecT571Field.multiplyAddToExt(jArrCreate644, secT571FieldElement14.f78932x, jArrCreateExt64);
            SecT571FieldElement secT571FieldElement15 = new SecT571FieldElement(jArrCreate644);
            SecT571Field.reduce(jArrCreateExt64, secT571FieldElement15.f78932x);
            if (jArrPrecompMultiplicand != null) {
                long[] jArr6 = secT571FieldElement14.f78932x;
                SecT571Field.multiplyPrecomp(jArr6, jArrPrecompMultiplicand, jArr6);
            }
            secT571FieldElement = secT571FieldElement15;
            secT571FieldElement2 = secT571FieldElement13;
            secT571FieldElement3 = secT571FieldElement14;
        }
        return new SecT571K1Point(curve, secT571FieldElement2, secT571FieldElement, new ECFieldElement[]{secT571FieldElement3}, this.withCompression);
    }

    @Override // org.spongy.math.p1606ec.ECPoint
    public ECPoint twice() {
        ECFieldElement eCFieldElementMultiply;
        if (isInfinity()) {
            return this;
        }
        ECCurve curve = getCurve();
        ECFieldElement eCFieldElement = this.f78866x;
        if (eCFieldElement.isZero()) {
            return curve.getInfinity();
        }
        ECFieldElement eCFieldElement2 = this.f78867y;
        ECFieldElement eCFieldElementSquare = this.f78868zs[0];
        boolean zIsOne = eCFieldElementSquare.isOne();
        ECFieldElement eCFieldElementSquare2 = zIsOne ? eCFieldElementSquare : eCFieldElementSquare.square();
        if (zIsOne) {
            eCFieldElementMultiply = eCFieldElement2.square().add(eCFieldElement2);
        } else {
            eCFieldElementMultiply = eCFieldElement2.add(eCFieldElementSquare).multiply(eCFieldElement2);
        }
        if (eCFieldElementMultiply.isZero()) {
            return new SecT571K1Point(curve, eCFieldElementMultiply, curve.getB(), this.withCompression);
        }
        ECFieldElement eCFieldElementSquare3 = eCFieldElementMultiply.square();
        ECFieldElement eCFieldElementMultiply2 = zIsOne ? eCFieldElementMultiply : eCFieldElementMultiply.multiply(eCFieldElementSquare2);
        ECFieldElement eCFieldElementSquare4 = eCFieldElement2.add(eCFieldElement).square();
        if (!zIsOne) {
            eCFieldElementSquare = eCFieldElementSquare2.square();
        }
        return new SecT571K1Point(curve, eCFieldElementSquare3, eCFieldElementSquare4.add(eCFieldElementMultiply).add(eCFieldElementSquare2).multiply(eCFieldElementSquare4).add(eCFieldElementSquare).add(eCFieldElementSquare3).add(eCFieldElementMultiply2), new ECFieldElement[]{eCFieldElementMultiply2}, this.withCompression);
    }

    @Override // org.spongy.math.p1606ec.ECPoint
    public ECPoint twicePlus(ECPoint eCPoint) {
        if (isInfinity()) {
            return eCPoint;
        }
        if (eCPoint.isInfinity()) {
            return twice();
        }
        ECCurve curve = getCurve();
        ECFieldElement eCFieldElement = this.f78866x;
        if (eCFieldElement.isZero()) {
            return eCPoint;
        }
        ECFieldElement rawXCoord = eCPoint.getRawXCoord();
        ECFieldElement zCoord = eCPoint.getZCoord(0);
        if (rawXCoord.isZero() || !zCoord.isOne()) {
            return twice().add(eCPoint);
        }
        ECFieldElement eCFieldElement2 = this.f78867y;
        ECFieldElement eCFieldElement3 = this.f78868zs[0];
        ECFieldElement rawYCoord = eCPoint.getRawYCoord();
        ECFieldElement eCFieldElementSquare = eCFieldElement.square();
        ECFieldElement eCFieldElementSquare2 = eCFieldElement2.square();
        ECFieldElement eCFieldElementSquare3 = eCFieldElement3.square();
        ECFieldElement eCFieldElementAdd = eCFieldElementSquare2.add(eCFieldElement2.multiply(eCFieldElement3));
        ECFieldElement eCFieldElementAddOne = rawYCoord.addOne();
        ECFieldElement eCFieldElementMultiplyPlusProduct = eCFieldElementAddOne.multiply(eCFieldElementSquare3).add(eCFieldElementSquare2).multiplyPlusProduct(eCFieldElementAdd, eCFieldElementSquare, eCFieldElementSquare3);
        ECFieldElement eCFieldElementMultiply = rawXCoord.multiply(eCFieldElementSquare3);
        ECFieldElement eCFieldElementSquare4 = eCFieldElementMultiply.add(eCFieldElementAdd).square();
        if (eCFieldElementSquare4.isZero()) {
            if (eCFieldElementMultiplyPlusProduct.isZero()) {
                return eCPoint.twice();
            }
            return curve.getInfinity();
        }
        if (eCFieldElementMultiplyPlusProduct.isZero()) {
            return new SecT571K1Point(curve, eCFieldElementMultiplyPlusProduct, curve.getB(), this.withCompression);
        }
        ECFieldElement eCFieldElementMultiply2 = eCFieldElementMultiplyPlusProduct.square().multiply(eCFieldElementMultiply);
        ECFieldElement eCFieldElementMultiply3 = eCFieldElementMultiplyPlusProduct.multiply(eCFieldElementSquare4).multiply(eCFieldElementSquare3);
        return new SecT571K1Point(curve, eCFieldElementMultiply2, eCFieldElementMultiplyPlusProduct.add(eCFieldElementSquare4).square().multiplyPlusProduct(eCFieldElementAdd, eCFieldElementAddOne, eCFieldElementMultiply3), new ECFieldElement[]{eCFieldElementMultiply3}, this.withCompression);
    }

    @Override // org.spongy.math.p1606ec.ECPoint
    public ECPoint negate() {
        if (isInfinity()) {
            return this;
        }
        ECFieldElement eCFieldElement = this.f78866x;
        if (eCFieldElement.isZero()) {
            return this;
        }
        ECFieldElement eCFieldElement2 = this.f78867y;
        ECFieldElement eCFieldElement3 = this.f78868zs[0];
        return new SecT571K1Point(this.curve, eCFieldElement, eCFieldElement2.add(eCFieldElement3), new ECFieldElement[]{eCFieldElement3}, this.withCompression);
    }
}
