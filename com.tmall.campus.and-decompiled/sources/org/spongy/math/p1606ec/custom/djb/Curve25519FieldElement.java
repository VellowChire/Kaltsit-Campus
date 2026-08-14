package org.spongy.math.p1606ec.custom.djb;

import java.math.BigInteger;
import org.spongy.math.p1606ec.ECFieldElement;
import org.spongy.math.raw.Mod;
import org.spongy.math.raw.Nat256;
import org.spongy.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public class Curve25519FieldElement extends ECFieldElement {

    /* JADX INFO: renamed from: x */
    public int[] f78874x;

    /* JADX INFO: renamed from: Q */
    public static final BigInteger f78873Q = Curve25519.f78871q;
    public static final int[] PRECOMP_POW2 = {1242472624, -991028441, -1389370248, 792926214, 1039914919, 726466713, 1338105611, 730014848};

    public Curve25519FieldElement(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(f78873Q) >= 0) {
            throw new IllegalArgumentException("x value invalid for Curve25519FieldElement");
        }
        this.f78874x = Curve25519Field.fromBigInteger(bigInteger);
    }

    public Curve25519FieldElement() {
        this.f78874x = Nat256.create();
    }

    public Curve25519FieldElement(int[] iArr) {
        this.f78874x = iArr;
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public boolean isZero() {
        return Nat256.isZero(this.f78874x);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public boolean isOne() {
        return Nat256.isOne(this.f78874x);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public boolean testBitZero() {
        return Nat256.getBit(this.f78874x, 0) == 1;
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public BigInteger toBigInteger() {
        return Nat256.toBigInteger(this.f78874x);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public int getFieldSize() {
        return f78873Q.bitLength();
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement add(ECFieldElement eCFieldElement) {
        int[] iArrCreate = Nat256.create();
        Curve25519Field.add(this.f78874x, ((Curve25519FieldElement) eCFieldElement).f78874x, iArrCreate);
        return new Curve25519FieldElement(iArrCreate);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement addOne() {
        int[] iArrCreate = Nat256.create();
        Curve25519Field.addOne(this.f78874x, iArrCreate);
        return new Curve25519FieldElement(iArrCreate);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement subtract(ECFieldElement eCFieldElement) {
        int[] iArrCreate = Nat256.create();
        Curve25519Field.subtract(this.f78874x, ((Curve25519FieldElement) eCFieldElement).f78874x, iArrCreate);
        return new Curve25519FieldElement(iArrCreate);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement multiply(ECFieldElement eCFieldElement) {
        int[] iArrCreate = Nat256.create();
        Curve25519Field.multiply(this.f78874x, ((Curve25519FieldElement) eCFieldElement).f78874x, iArrCreate);
        return new Curve25519FieldElement(iArrCreate);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement divide(ECFieldElement eCFieldElement) {
        int[] iArrCreate = Nat256.create();
        Mod.invert(Curve25519Field.f78872P, ((Curve25519FieldElement) eCFieldElement).f78874x, iArrCreate);
        Curve25519Field.multiply(iArrCreate, this.f78874x, iArrCreate);
        return new Curve25519FieldElement(iArrCreate);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement negate() {
        int[] iArrCreate = Nat256.create();
        Curve25519Field.negate(this.f78874x, iArrCreate);
        return new Curve25519FieldElement(iArrCreate);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement square() {
        int[] iArrCreate = Nat256.create();
        Curve25519Field.square(this.f78874x, iArrCreate);
        return new Curve25519FieldElement(iArrCreate);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement invert() {
        int[] iArrCreate = Nat256.create();
        Mod.invert(Curve25519Field.f78872P, this.f78874x, iArrCreate);
        return new Curve25519FieldElement(iArrCreate);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement sqrt() {
        int[] iArr = this.f78874x;
        if (Nat256.isZero(iArr) || Nat256.isOne(iArr)) {
            return this;
        }
        int[] iArrCreate = Nat256.create();
        Curve25519Field.square(iArr, iArrCreate);
        Curve25519Field.multiply(iArrCreate, iArr, iArrCreate);
        Curve25519Field.square(iArrCreate, iArrCreate);
        Curve25519Field.multiply(iArrCreate, iArr, iArrCreate);
        int[] iArrCreate2 = Nat256.create();
        Curve25519Field.square(iArrCreate, iArrCreate2);
        Curve25519Field.multiply(iArrCreate2, iArr, iArrCreate2);
        int[] iArrCreate3 = Nat256.create();
        Curve25519Field.squareN(iArrCreate2, 3, iArrCreate3);
        Curve25519Field.multiply(iArrCreate3, iArrCreate, iArrCreate3);
        Curve25519Field.squareN(iArrCreate3, 4, iArrCreate);
        Curve25519Field.multiply(iArrCreate, iArrCreate2, iArrCreate);
        Curve25519Field.squareN(iArrCreate, 4, iArrCreate3);
        Curve25519Field.multiply(iArrCreate3, iArrCreate2, iArrCreate3);
        Curve25519Field.squareN(iArrCreate3, 15, iArrCreate2);
        Curve25519Field.multiply(iArrCreate2, iArrCreate3, iArrCreate2);
        Curve25519Field.squareN(iArrCreate2, 30, iArrCreate3);
        Curve25519Field.multiply(iArrCreate3, iArrCreate2, iArrCreate3);
        Curve25519Field.squareN(iArrCreate3, 60, iArrCreate2);
        Curve25519Field.multiply(iArrCreate2, iArrCreate3, iArrCreate2);
        Curve25519Field.squareN(iArrCreate2, 11, iArrCreate3);
        Curve25519Field.multiply(iArrCreate3, iArrCreate, iArrCreate3);
        Curve25519Field.squareN(iArrCreate3, 120, iArrCreate);
        Curve25519Field.multiply(iArrCreate, iArrCreate2, iArrCreate);
        Curve25519Field.square(iArrCreate, iArrCreate);
        Curve25519Field.square(iArrCreate, iArrCreate2);
        if (Nat256.m86778eq(iArr, iArrCreate2)) {
            return new Curve25519FieldElement(iArrCreate);
        }
        Curve25519Field.multiply(iArrCreate, PRECOMP_POW2, iArrCreate);
        Curve25519Field.square(iArrCreate, iArrCreate2);
        if (Nat256.m86778eq(iArr, iArrCreate2)) {
            return new Curve25519FieldElement(iArrCreate);
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Curve25519FieldElement) {
            return Nat256.m86778eq(this.f78874x, ((Curve25519FieldElement) obj).f78874x);
        }
        return false;
    }

    public int hashCode() {
        return f78873Q.hashCode() ^ Arrays.hashCode(this.f78874x, 0, 8);
    }
}
