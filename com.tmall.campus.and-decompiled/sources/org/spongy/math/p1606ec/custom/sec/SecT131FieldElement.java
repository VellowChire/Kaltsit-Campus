package org.spongy.math.p1606ec.custom.sec;

import java.math.BigInteger;
import org.spongy.math.p1606ec.ECFieldElement;
import org.spongy.math.raw.Nat;
import org.spongy.math.raw.Nat192;
import org.spongy.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public class SecT131FieldElement extends ECFieldElement {

    /* JADX INFO: renamed from: x */
    public long[] f78925x;

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public int getFieldSize() {
        return 131;
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement negate() {
        return this;
    }

    public SecT131FieldElement(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 131) {
            throw new IllegalArgumentException("x value invalid for SecT131FieldElement");
        }
        this.f78925x = SecT131Field.fromBigInteger(bigInteger);
    }

    public SecT131FieldElement() {
        this.f78925x = Nat192.create64();
    }

    public SecT131FieldElement(long[] jArr) {
        this.f78925x = jArr;
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public boolean isOne() {
        return Nat192.isOne64(this.f78925x);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public boolean isZero() {
        return Nat192.isZero64(this.f78925x);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public boolean testBitZero() {
        return (this.f78925x[0] & 1) != 0;
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public BigInteger toBigInteger() {
        return Nat192.toBigInteger64(this.f78925x);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement add(ECFieldElement eCFieldElement) {
        long[] jArrCreate64 = Nat192.create64();
        SecT131Field.add(this.f78925x, ((SecT131FieldElement) eCFieldElement).f78925x, jArrCreate64);
        return new SecT131FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement addOne() {
        long[] jArrCreate64 = Nat192.create64();
        SecT131Field.addOne(this.f78925x, jArrCreate64);
        return new SecT131FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement subtract(ECFieldElement eCFieldElement) {
        return add(eCFieldElement);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement multiply(ECFieldElement eCFieldElement) {
        long[] jArrCreate64 = Nat192.create64();
        SecT131Field.multiply(this.f78925x, ((SecT131FieldElement) eCFieldElement).f78925x, jArrCreate64);
        return new SecT131FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement multiplyMinusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
        return multiplyPlusProduct(eCFieldElement, eCFieldElement2, eCFieldElement3);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement multiplyPlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
        long[] jArr = this.f78925x;
        long[] jArr2 = ((SecT131FieldElement) eCFieldElement).f78925x;
        long[] jArr3 = ((SecT131FieldElement) eCFieldElement2).f78925x;
        long[] jArr4 = ((SecT131FieldElement) eCFieldElement3).f78925x;
        long[] jArrCreate64 = Nat.create64(5);
        SecT131Field.multiplyAddToExt(jArr, jArr2, jArrCreate64);
        SecT131Field.multiplyAddToExt(jArr3, jArr4, jArrCreate64);
        long[] jArrCreate642 = Nat192.create64();
        SecT131Field.reduce(jArrCreate64, jArrCreate642);
        return new SecT131FieldElement(jArrCreate642);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement divide(ECFieldElement eCFieldElement) {
        return multiply(eCFieldElement.invert());
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement square() {
        long[] jArrCreate64 = Nat192.create64();
        SecT131Field.square(this.f78925x, jArrCreate64);
        return new SecT131FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement squarePlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        long[] jArr = this.f78925x;
        long[] jArr2 = ((SecT131FieldElement) eCFieldElement).f78925x;
        long[] jArr3 = ((SecT131FieldElement) eCFieldElement2).f78925x;
        long[] jArrCreate64 = Nat.create64(5);
        SecT131Field.squareAddToExt(jArr, jArrCreate64);
        SecT131Field.multiplyAddToExt(jArr2, jArr3, jArrCreate64);
        long[] jArrCreate642 = Nat192.create64();
        SecT131Field.reduce(jArrCreate64, jArrCreate642);
        return new SecT131FieldElement(jArrCreate642);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement squarePow(int i) {
        if (i < 1) {
            return this;
        }
        long[] jArrCreate64 = Nat192.create64();
        SecT131Field.squareN(this.f78925x, i, jArrCreate64);
        return new SecT131FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement invert() {
        long[] jArrCreate64 = Nat192.create64();
        SecT131Field.invert(this.f78925x, jArrCreate64);
        return new SecT131FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement sqrt() {
        long[] jArrCreate64 = Nat192.create64();
        SecT131Field.sqrt(this.f78925x, jArrCreate64);
        return new SecT131FieldElement(jArrCreate64);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SecT131FieldElement) {
            return Nat192.eq64(this.f78925x, ((SecT131FieldElement) obj).f78925x);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f78925x, 0, 3) ^ 131832;
    }
}
