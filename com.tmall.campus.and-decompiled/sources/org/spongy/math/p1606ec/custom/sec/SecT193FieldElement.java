package org.spongy.math.p1606ec.custom.sec;

import java.math.BigInteger;
import org.spongy.math.p1606ec.ECFieldElement;
import org.spongy.math.raw.Nat256;
import org.spongy.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public class SecT193FieldElement extends ECFieldElement {

    /* JADX INFO: renamed from: x */
    public long[] f78927x;

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public int getFieldSize() {
        return 193;
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement negate() {
        return this;
    }

    public SecT193FieldElement(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 193) {
            throw new IllegalArgumentException("x value invalid for SecT193FieldElement");
        }
        this.f78927x = SecT193Field.fromBigInteger(bigInteger);
    }

    public SecT193FieldElement() {
        this.f78927x = Nat256.create64();
    }

    public SecT193FieldElement(long[] jArr) {
        this.f78927x = jArr;
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public boolean isOne() {
        return Nat256.isOne64(this.f78927x);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public boolean isZero() {
        return Nat256.isZero64(this.f78927x);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public boolean testBitZero() {
        return (this.f78927x[0] & 1) != 0;
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public BigInteger toBigInteger() {
        return Nat256.toBigInteger64(this.f78927x);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement add(ECFieldElement eCFieldElement) {
        long[] jArrCreate64 = Nat256.create64();
        SecT193Field.add(this.f78927x, ((SecT193FieldElement) eCFieldElement).f78927x, jArrCreate64);
        return new SecT193FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement addOne() {
        long[] jArrCreate64 = Nat256.create64();
        SecT193Field.addOne(this.f78927x, jArrCreate64);
        return new SecT193FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement subtract(ECFieldElement eCFieldElement) {
        return add(eCFieldElement);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement multiply(ECFieldElement eCFieldElement) {
        long[] jArrCreate64 = Nat256.create64();
        SecT193Field.multiply(this.f78927x, ((SecT193FieldElement) eCFieldElement).f78927x, jArrCreate64);
        return new SecT193FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement multiplyMinusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
        return multiplyPlusProduct(eCFieldElement, eCFieldElement2, eCFieldElement3);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement multiplyPlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
        long[] jArr = this.f78927x;
        long[] jArr2 = ((SecT193FieldElement) eCFieldElement).f78927x;
        long[] jArr3 = ((SecT193FieldElement) eCFieldElement2).f78927x;
        long[] jArr4 = ((SecT193FieldElement) eCFieldElement3).f78927x;
        long[] jArrCreateExt64 = Nat256.createExt64();
        SecT193Field.multiplyAddToExt(jArr, jArr2, jArrCreateExt64);
        SecT193Field.multiplyAddToExt(jArr3, jArr4, jArrCreateExt64);
        long[] jArrCreate64 = Nat256.create64();
        SecT193Field.reduce(jArrCreateExt64, jArrCreate64);
        return new SecT193FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement divide(ECFieldElement eCFieldElement) {
        return multiply(eCFieldElement.invert());
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement square() {
        long[] jArrCreate64 = Nat256.create64();
        SecT193Field.square(this.f78927x, jArrCreate64);
        return new SecT193FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement squarePlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        long[] jArr = this.f78927x;
        long[] jArr2 = ((SecT193FieldElement) eCFieldElement).f78927x;
        long[] jArr3 = ((SecT193FieldElement) eCFieldElement2).f78927x;
        long[] jArrCreateExt64 = Nat256.createExt64();
        SecT193Field.squareAddToExt(jArr, jArrCreateExt64);
        SecT193Field.multiplyAddToExt(jArr2, jArr3, jArrCreateExt64);
        long[] jArrCreate64 = Nat256.create64();
        SecT193Field.reduce(jArrCreateExt64, jArrCreate64);
        return new SecT193FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement squarePow(int i) {
        if (i < 1) {
            return this;
        }
        long[] jArrCreate64 = Nat256.create64();
        SecT193Field.squareN(this.f78927x, i, jArrCreate64);
        return new SecT193FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement invert() {
        long[] jArrCreate64 = Nat256.create64();
        SecT193Field.invert(this.f78927x, jArrCreate64);
        return new SecT193FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement sqrt() {
        long[] jArrCreate64 = Nat256.create64();
        SecT193Field.sqrt(this.f78927x, jArrCreate64);
        return new SecT193FieldElement(jArrCreate64);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SecT193FieldElement) {
            return Nat256.eq64(this.f78927x, ((SecT193FieldElement) obj).f78927x);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f78927x, 0, 4) ^ 1930015;
    }
}
