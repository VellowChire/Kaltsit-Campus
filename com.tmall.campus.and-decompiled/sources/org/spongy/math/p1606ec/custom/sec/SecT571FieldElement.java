package org.spongy.math.p1606ec.custom.sec;

import java.math.BigInteger;
import org.spongy.math.p1606ec.ECFieldElement;
import org.spongy.math.raw.Nat576;
import org.spongy.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public class SecT571FieldElement extends ECFieldElement {

    /* JADX INFO: renamed from: x */
    public long[] f78932x;

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public int getFieldSize() {
        return 571;
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement negate() {
        return this;
    }

    public SecT571FieldElement(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 571) {
            throw new IllegalArgumentException("x value invalid for SecT571FieldElement");
        }
        this.f78932x = SecT571Field.fromBigInteger(bigInteger);
    }

    public SecT571FieldElement() {
        this.f78932x = Nat576.create64();
    }

    public SecT571FieldElement(long[] jArr) {
        this.f78932x = jArr;
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public boolean isOne() {
        return Nat576.isOne64(this.f78932x);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public boolean isZero() {
        return Nat576.isZero64(this.f78932x);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public boolean testBitZero() {
        return (this.f78932x[0] & 1) != 0;
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public BigInteger toBigInteger() {
        return Nat576.toBigInteger64(this.f78932x);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement add(ECFieldElement eCFieldElement) {
        long[] jArrCreate64 = Nat576.create64();
        SecT571Field.add(this.f78932x, ((SecT571FieldElement) eCFieldElement).f78932x, jArrCreate64);
        return new SecT571FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement addOne() {
        long[] jArrCreate64 = Nat576.create64();
        SecT571Field.addOne(this.f78932x, jArrCreate64);
        return new SecT571FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement subtract(ECFieldElement eCFieldElement) {
        return add(eCFieldElement);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement multiply(ECFieldElement eCFieldElement) {
        long[] jArrCreate64 = Nat576.create64();
        SecT571Field.multiply(this.f78932x, ((SecT571FieldElement) eCFieldElement).f78932x, jArrCreate64);
        return new SecT571FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement multiplyMinusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
        return multiplyPlusProduct(eCFieldElement, eCFieldElement2, eCFieldElement3);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement multiplyPlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
        long[] jArr = this.f78932x;
        long[] jArr2 = ((SecT571FieldElement) eCFieldElement).f78932x;
        long[] jArr3 = ((SecT571FieldElement) eCFieldElement2).f78932x;
        long[] jArr4 = ((SecT571FieldElement) eCFieldElement3).f78932x;
        long[] jArrCreateExt64 = Nat576.createExt64();
        SecT571Field.multiplyAddToExt(jArr, jArr2, jArrCreateExt64);
        SecT571Field.multiplyAddToExt(jArr3, jArr4, jArrCreateExt64);
        long[] jArrCreate64 = Nat576.create64();
        SecT571Field.reduce(jArrCreateExt64, jArrCreate64);
        return new SecT571FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement divide(ECFieldElement eCFieldElement) {
        return multiply(eCFieldElement.invert());
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement square() {
        long[] jArrCreate64 = Nat576.create64();
        SecT571Field.square(this.f78932x, jArrCreate64);
        return new SecT571FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement squarePlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        long[] jArr = this.f78932x;
        long[] jArr2 = ((SecT571FieldElement) eCFieldElement).f78932x;
        long[] jArr3 = ((SecT571FieldElement) eCFieldElement2).f78932x;
        long[] jArrCreateExt64 = Nat576.createExt64();
        SecT571Field.squareAddToExt(jArr, jArrCreateExt64);
        SecT571Field.multiplyAddToExt(jArr2, jArr3, jArrCreateExt64);
        long[] jArrCreate64 = Nat576.create64();
        SecT571Field.reduce(jArrCreateExt64, jArrCreate64);
        return new SecT571FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement squarePow(int i) {
        if (i < 1) {
            return this;
        }
        long[] jArrCreate64 = Nat576.create64();
        SecT571Field.squareN(this.f78932x, i, jArrCreate64);
        return new SecT571FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement invert() {
        long[] jArrCreate64 = Nat576.create64();
        SecT571Field.invert(this.f78932x, jArrCreate64);
        return new SecT571FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement sqrt() {
        long[] jArrCreate64 = Nat576.create64();
        SecT571Field.sqrt(this.f78932x, jArrCreate64);
        return new SecT571FieldElement(jArrCreate64);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SecT571FieldElement) {
            return Nat576.eq64(this.f78932x, ((SecT571FieldElement) obj).f78932x);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f78932x, 0, 9) ^ 5711052;
    }
}
