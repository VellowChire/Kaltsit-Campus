package org.spongy.math.p1606ec.custom.sec;

import java.math.BigInteger;
import org.spongy.math.p1606ec.ECFieldElement;
import org.spongy.math.raw.Mod;
import org.spongy.math.raw.Nat192;
import org.spongy.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public class SecP192R1FieldElement extends ECFieldElement {

    /* JADX INFO: renamed from: Q */
    public static final BigInteger f78898Q = SecP192R1Curve.f78896q;

    /* JADX INFO: renamed from: x */
    public int[] f78899x;

    public SecP192R1FieldElement(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f78898Q) >= 0) {
            throw new IllegalArgumentException("x value invalid for SecP192R1FieldElement");
        }
        this.f78899x = SecP192R1Field.fromBigInteger(bigInteger);
    }

    public SecP192R1FieldElement() {
        this.f78899x = Nat192.create();
    }

    public SecP192R1FieldElement(int[] iArr) {
        this.f78899x = iArr;
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public boolean isZero() {
        return Nat192.isZero(this.f78899x);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public boolean isOne() {
        return Nat192.isOne(this.f78899x);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public boolean testBitZero() {
        return Nat192.getBit(this.f78899x, 0) == 1;
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public BigInteger toBigInteger() {
        return Nat192.toBigInteger(this.f78899x);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public int getFieldSize() {
        return f78898Q.bitLength();
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement add(ECFieldElement eCFieldElement) {
        int[] iArrCreate = Nat192.create();
        SecP192R1Field.add(this.f78899x, ((SecP192R1FieldElement) eCFieldElement).f78899x, iArrCreate);
        return new SecP192R1FieldElement(iArrCreate);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement addOne() {
        int[] iArrCreate = Nat192.create();
        SecP192R1Field.addOne(this.f78899x, iArrCreate);
        return new SecP192R1FieldElement(iArrCreate);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement subtract(ECFieldElement eCFieldElement) {
        int[] iArrCreate = Nat192.create();
        SecP192R1Field.subtract(this.f78899x, ((SecP192R1FieldElement) eCFieldElement).f78899x, iArrCreate);
        return new SecP192R1FieldElement(iArrCreate);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement multiply(ECFieldElement eCFieldElement) {
        int[] iArrCreate = Nat192.create();
        SecP192R1Field.multiply(this.f78899x, ((SecP192R1FieldElement) eCFieldElement).f78899x, iArrCreate);
        return new SecP192R1FieldElement(iArrCreate);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement divide(ECFieldElement eCFieldElement) {
        int[] iArrCreate = Nat192.create();
        Mod.invert(SecP192R1Field.f78897P, ((SecP192R1FieldElement) eCFieldElement).f78899x, iArrCreate);
        SecP192R1Field.multiply(iArrCreate, this.f78899x, iArrCreate);
        return new SecP192R1FieldElement(iArrCreate);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement negate() {
        int[] iArrCreate = Nat192.create();
        SecP192R1Field.negate(this.f78899x, iArrCreate);
        return new SecP192R1FieldElement(iArrCreate);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement square() {
        int[] iArrCreate = Nat192.create();
        SecP192R1Field.square(this.f78899x, iArrCreate);
        return new SecP192R1FieldElement(iArrCreate);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement invert() {
        int[] iArrCreate = Nat192.create();
        Mod.invert(SecP192R1Field.f78897P, this.f78899x, iArrCreate);
        return new SecP192R1FieldElement(iArrCreate);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement sqrt() {
        int[] iArr = this.f78899x;
        if (Nat192.isZero(iArr) || Nat192.isOne(iArr)) {
            return this;
        }
        int[] iArrCreate = Nat192.create();
        int[] iArrCreate2 = Nat192.create();
        SecP192R1Field.square(iArr, iArrCreate);
        SecP192R1Field.multiply(iArrCreate, iArr, iArrCreate);
        SecP192R1Field.squareN(iArrCreate, 2, iArrCreate2);
        SecP192R1Field.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        SecP192R1Field.squareN(iArrCreate2, 4, iArrCreate);
        SecP192R1Field.multiply(iArrCreate, iArrCreate2, iArrCreate);
        SecP192R1Field.squareN(iArrCreate, 8, iArrCreate2);
        SecP192R1Field.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        SecP192R1Field.squareN(iArrCreate2, 16, iArrCreate);
        SecP192R1Field.multiply(iArrCreate, iArrCreate2, iArrCreate);
        SecP192R1Field.squareN(iArrCreate, 32, iArrCreate2);
        SecP192R1Field.multiply(iArrCreate2, iArrCreate, iArrCreate2);
        SecP192R1Field.squareN(iArrCreate2, 64, iArrCreate);
        SecP192R1Field.multiply(iArrCreate, iArrCreate2, iArrCreate);
        SecP192R1Field.squareN(iArrCreate, 62, iArrCreate);
        SecP192R1Field.square(iArrCreate, iArrCreate2);
        if (Nat192.m86776eq(iArr, iArrCreate2)) {
            return new SecP192R1FieldElement(iArrCreate);
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SecP192R1FieldElement) {
            return Nat192.m86776eq(this.f78899x, ((SecP192R1FieldElement) obj).f78899x);
        }
        return false;
    }

    public int hashCode() {
        return f78898Q.hashCode() ^ Arrays.hashCode(this.f78899x, 0, 6);
    }
}
