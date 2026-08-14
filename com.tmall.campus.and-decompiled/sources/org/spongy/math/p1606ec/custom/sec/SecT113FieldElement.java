package org.spongy.math.p1606ec.custom.sec;

import java.math.BigInteger;
import org.spongy.math.p1606ec.ECFieldElement;
import org.spongy.math.raw.Nat128;
import org.spongy.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public class SecT113FieldElement extends ECFieldElement {

    /* JADX INFO: renamed from: x */
    public long[] f78924x;

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public int getFieldSize() {
        return 113;
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement negate() {
        return this;
    }

    public SecT113FieldElement(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 113) {
            throw new IllegalArgumentException("x value invalid for SecT113FieldElement");
        }
        this.f78924x = SecT113Field.fromBigInteger(bigInteger);
    }

    public SecT113FieldElement() {
        this.f78924x = Nat128.create64();
    }

    public SecT113FieldElement(long[] jArr) {
        this.f78924x = jArr;
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public boolean isOne() {
        return Nat128.isOne64(this.f78924x);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public boolean isZero() {
        return Nat128.isZero64(this.f78924x);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public boolean testBitZero() {
        return (this.f78924x[0] & 1) != 0;
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public BigInteger toBigInteger() {
        return Nat128.toBigInteger64(this.f78924x);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement add(ECFieldElement eCFieldElement) {
        long[] jArrCreate64 = Nat128.create64();
        SecT113Field.add(this.f78924x, ((SecT113FieldElement) eCFieldElement).f78924x, jArrCreate64);
        return new SecT113FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement addOne() {
        long[] jArrCreate64 = Nat128.create64();
        SecT113Field.addOne(this.f78924x, jArrCreate64);
        return new SecT113FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement subtract(ECFieldElement eCFieldElement) {
        return add(eCFieldElement);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement multiply(ECFieldElement eCFieldElement) {
        long[] jArrCreate64 = Nat128.create64();
        SecT113Field.multiply(this.f78924x, ((SecT113FieldElement) eCFieldElement).f78924x, jArrCreate64);
        return new SecT113FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement multiplyMinusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
        return multiplyPlusProduct(eCFieldElement, eCFieldElement2, eCFieldElement3);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement multiplyPlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
        long[] jArr = this.f78924x;
        long[] jArr2 = ((SecT113FieldElement) eCFieldElement).f78924x;
        long[] jArr3 = ((SecT113FieldElement) eCFieldElement2).f78924x;
        long[] jArr4 = ((SecT113FieldElement) eCFieldElement3).f78924x;
        long[] jArrCreateExt64 = Nat128.createExt64();
        SecT113Field.multiplyAddToExt(jArr, jArr2, jArrCreateExt64);
        SecT113Field.multiplyAddToExt(jArr3, jArr4, jArrCreateExt64);
        long[] jArrCreate64 = Nat128.create64();
        SecT113Field.reduce(jArrCreateExt64, jArrCreate64);
        return new SecT113FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement divide(ECFieldElement eCFieldElement) {
        return multiply(eCFieldElement.invert());
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement square() {
        long[] jArrCreate64 = Nat128.create64();
        SecT113Field.square(this.f78924x, jArrCreate64);
        return new SecT113FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement squarePlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        long[] jArr = this.f78924x;
        long[] jArr2 = ((SecT113FieldElement) eCFieldElement).f78924x;
        long[] jArr3 = ((SecT113FieldElement) eCFieldElement2).f78924x;
        long[] jArrCreateExt64 = Nat128.createExt64();
        SecT113Field.squareAddToExt(jArr, jArrCreateExt64);
        SecT113Field.multiplyAddToExt(jArr2, jArr3, jArrCreateExt64);
        long[] jArrCreate64 = Nat128.create64();
        SecT113Field.reduce(jArrCreateExt64, jArrCreate64);
        return new SecT113FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement squarePow(int i) {
        if (i < 1) {
            return this;
        }
        long[] jArrCreate64 = Nat128.create64();
        SecT113Field.squareN(this.f78924x, i, jArrCreate64);
        return new SecT113FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement invert() {
        long[] jArrCreate64 = Nat128.create64();
        SecT113Field.invert(this.f78924x, jArrCreate64);
        return new SecT113FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement sqrt() {
        long[] jArrCreate64 = Nat128.create64();
        SecT113Field.sqrt(this.f78924x, jArrCreate64);
        return new SecT113FieldElement(jArrCreate64);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SecT113FieldElement) {
            return Nat128.eq64(this.f78924x, ((SecT113FieldElement) obj).f78924x);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f78924x, 0, 2) ^ 113009;
    }
}
