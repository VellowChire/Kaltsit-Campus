package org.spongy.math.p1606ec;

import java.math.BigInteger;
import java.util.Random;
import org.spongy.math.raw.Mod;
import org.spongy.math.raw.Nat;
import org.spongy.util.Arrays;
import org.spongy.util.BigIntegers;

/* JADX INFO: loaded from: classes9.dex */
public abstract class ECFieldElement implements ECConstants {
    public abstract ECFieldElement add(ECFieldElement eCFieldElement);

    public abstract ECFieldElement addOne();

    public abstract ECFieldElement divide(ECFieldElement eCFieldElement);

    public abstract int getFieldSize();

    public abstract ECFieldElement invert();

    public abstract ECFieldElement multiply(ECFieldElement eCFieldElement);

    public abstract ECFieldElement negate();

    public abstract ECFieldElement sqrt();

    public abstract ECFieldElement square();

    public abstract ECFieldElement subtract(ECFieldElement eCFieldElement);

    public abstract BigInteger toBigInteger();

    public int bitLength() {
        return toBigInteger().bitLength();
    }

    public boolean isOne() {
        return bitLength() == 1;
    }

    public boolean isZero() {
        return toBigInteger().signum() == 0;
    }

    public ECFieldElement multiplyMinusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
        return multiply(eCFieldElement).subtract(eCFieldElement2.multiply(eCFieldElement3));
    }

    public ECFieldElement multiplyPlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
        return multiply(eCFieldElement).add(eCFieldElement2.multiply(eCFieldElement3));
    }

    public ECFieldElement squarePlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        return square().add(eCFieldElement.multiply(eCFieldElement2));
    }

    public ECFieldElement squarePow(int i) {
        ECFieldElement eCFieldElementSquare = this;
        for (int i2 = 0; i2 < i; i2++) {
            eCFieldElementSquare = eCFieldElementSquare.square();
        }
        return eCFieldElementSquare;
    }

    public boolean testBitZero() {
        return toBigInteger().testBit(0);
    }

    public String toString() {
        return toBigInteger().toString(16);
    }

    public byte[] getEncoded() {
        return BigIntegers.asUnsignedByteArray((getFieldSize() + 7) / 8, toBigInteger());
    }

    /* JADX INFO: renamed from: org.spongy.math.ec.ECFieldElement$Fp */
    public static class C25829Fp extends ECFieldElement {

        /* JADX INFO: renamed from: q */
        public BigInteger f78863q;

        /* JADX INFO: renamed from: r */
        public BigInteger f78864r;

        /* JADX INFO: renamed from: x */
        public BigInteger f78865x;

        public static BigInteger calculateResidue(BigInteger bigInteger) {
            int iBitLength = bigInteger.bitLength();
            if (iBitLength < 96 || bigInteger.shiftRight(iBitLength - 64).longValue() != -1) {
                return null;
            }
            return ECConstants.ONE.shiftLeft(iBitLength).subtract(bigInteger);
        }

        public C25829Fp(BigInteger bigInteger, BigInteger bigInteger2) {
            this(bigInteger, calculateResidue(bigInteger), bigInteger2);
        }

        public C25829Fp(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
            if (bigInteger3 == null || bigInteger3.signum() < 0 || bigInteger3.compareTo(bigInteger) >= 0) {
                throw new IllegalArgumentException("x value invalid in Fp field element");
            }
            this.f78863q = bigInteger;
            this.f78864r = bigInteger2;
            this.f78865x = bigInteger3;
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public BigInteger toBigInteger() {
            return this.f78865x;
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public int getFieldSize() {
            return this.f78863q.bitLength();
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public ECFieldElement add(ECFieldElement eCFieldElement) {
            return new C25829Fp(this.f78863q, this.f78864r, modAdd(this.f78865x, eCFieldElement.toBigInteger()));
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public ECFieldElement addOne() {
            BigInteger bigIntegerAdd = this.f78865x.add(ECConstants.ONE);
            if (bigIntegerAdd.compareTo(this.f78863q) == 0) {
                bigIntegerAdd = ECConstants.ZERO;
            }
            return new C25829Fp(this.f78863q, this.f78864r, bigIntegerAdd);
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public ECFieldElement subtract(ECFieldElement eCFieldElement) {
            return new C25829Fp(this.f78863q, this.f78864r, modSubtract(this.f78865x, eCFieldElement.toBigInteger()));
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public ECFieldElement multiply(ECFieldElement eCFieldElement) {
            return new C25829Fp(this.f78863q, this.f78864r, modMult(this.f78865x, eCFieldElement.toBigInteger()));
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public ECFieldElement multiplyMinusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
            BigInteger bigInteger = this.f78865x;
            BigInteger bigInteger2 = eCFieldElement.toBigInteger();
            BigInteger bigInteger3 = eCFieldElement2.toBigInteger();
            BigInteger bigInteger4 = eCFieldElement3.toBigInteger();
            return new C25829Fp(this.f78863q, this.f78864r, modReduce(bigInteger.multiply(bigInteger2).subtract(bigInteger3.multiply(bigInteger4))));
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public ECFieldElement multiplyPlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
            BigInteger bigInteger = this.f78865x;
            BigInteger bigInteger2 = eCFieldElement.toBigInteger();
            BigInteger bigInteger3 = eCFieldElement2.toBigInteger();
            BigInteger bigInteger4 = eCFieldElement3.toBigInteger();
            return new C25829Fp(this.f78863q, this.f78864r, modReduce(bigInteger.multiply(bigInteger2).add(bigInteger3.multiply(bigInteger4))));
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public ECFieldElement divide(ECFieldElement eCFieldElement) {
            return new C25829Fp(this.f78863q, this.f78864r, modMult(this.f78865x, modInverse(eCFieldElement.toBigInteger())));
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public ECFieldElement negate() {
            if (this.f78865x.signum() == 0) {
                return this;
            }
            BigInteger bigInteger = this.f78863q;
            return new C25829Fp(bigInteger, this.f78864r, bigInteger.subtract(this.f78865x));
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public ECFieldElement square() {
            BigInteger bigInteger = this.f78863q;
            BigInteger bigInteger2 = this.f78864r;
            BigInteger bigInteger3 = this.f78865x;
            return new C25829Fp(bigInteger, bigInteger2, modMult(bigInteger3, bigInteger3));
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public ECFieldElement squarePlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
            BigInteger bigInteger = this.f78865x;
            BigInteger bigInteger2 = eCFieldElement.toBigInteger();
            BigInteger bigInteger3 = eCFieldElement2.toBigInteger();
            return new C25829Fp(this.f78863q, this.f78864r, modReduce(bigInteger.multiply(bigInteger).add(bigInteger2.multiply(bigInteger3))));
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public ECFieldElement invert() {
            return new C25829Fp(this.f78863q, this.f78864r, modInverse(this.f78865x));
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public ECFieldElement sqrt() {
            if (isZero() || isOne()) {
                return this;
            }
            if (!this.f78863q.testBit(0)) {
                throw new RuntimeException("not done yet");
            }
            if (this.f78863q.testBit(1)) {
                BigInteger bigIntegerAdd = this.f78863q.shiftRight(2).add(ECConstants.ONE);
                BigInteger bigInteger = this.f78863q;
                return checkSqrt(new C25829Fp(bigInteger, this.f78864r, this.f78865x.modPow(bigIntegerAdd, bigInteger)));
            }
            if (this.f78863q.testBit(2)) {
                BigInteger bigIntegerModPow = this.f78865x.modPow(this.f78863q.shiftRight(3), this.f78863q);
                BigInteger bigIntegerModMult = modMult(bigIntegerModPow, this.f78865x);
                if (modMult(bigIntegerModMult, bigIntegerModPow).equals(ECConstants.ONE)) {
                    return checkSqrt(new C25829Fp(this.f78863q, this.f78864r, bigIntegerModMult));
                }
                return checkSqrt(new C25829Fp(this.f78863q, this.f78864r, modMult(bigIntegerModMult, ECConstants.TWO.modPow(this.f78863q.shiftRight(2), this.f78863q))));
            }
            BigInteger bigIntegerShiftRight = this.f78863q.shiftRight(1);
            BigInteger bigIntegerModPow2 = this.f78865x.modPow(bigIntegerShiftRight, this.f78863q);
            BigInteger bigInteger2 = ECConstants.ONE;
            if (!bigIntegerModPow2.equals(bigInteger2)) {
                return null;
            }
            BigInteger bigInteger3 = this.f78865x;
            BigInteger bigIntegerModDouble = modDouble(modDouble(bigInteger3));
            BigInteger bigIntegerAdd2 = bigIntegerShiftRight.add(bigInteger2);
            BigInteger bigIntegerSubtract = this.f78863q.subtract(bigInteger2);
            Random random = new Random();
            while (true) {
                BigInteger bigInteger4 = new BigInteger(this.f78863q.bitLength(), random);
                if (bigInteger4.compareTo(this.f78863q) < 0 && modReduce(bigInteger4.multiply(bigInteger4).subtract(bigIntegerModDouble)).modPow(bigIntegerShiftRight, this.f78863q).equals(bigIntegerSubtract)) {
                    BigInteger[] bigIntegerArrLucasSequence = lucasSequence(bigInteger4, bigInteger3, bigIntegerAdd2);
                    BigInteger bigInteger5 = bigIntegerArrLucasSequence[0];
                    BigInteger bigInteger6 = bigIntegerArrLucasSequence[1];
                    if (modMult(bigInteger6, bigInteger6).equals(bigIntegerModDouble)) {
                        return new C25829Fp(this.f78863q, this.f78864r, modHalfAbs(bigInteger6));
                    }
                    if (!bigInteger5.equals(ECConstants.ONE) && !bigInteger5.equals(bigIntegerSubtract)) {
                        return null;
                    }
                }
            }
        }

        public final ECFieldElement checkSqrt(ECFieldElement eCFieldElement) {
            if (eCFieldElement.square().equals(this)) {
                return eCFieldElement;
            }
            return null;
        }

        public final BigInteger[] lucasSequence(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
            int iBitLength = bigInteger3.bitLength();
            int lowestSetBit = bigInteger3.getLowestSetBit();
            BigInteger bigIntegerModMult = ECConstants.ONE;
            BigInteger bigIntegerModReduce = bigInteger;
            BigInteger bigIntegerModMult2 = bigIntegerModMult;
            BigInteger bigIntegerModReduce2 = ECConstants.TWO;
            BigInteger bigIntegerModMult3 = bigIntegerModMult2;
            for (int i = iBitLength - 1; i >= lowestSetBit + 1; i--) {
                bigIntegerModMult = modMult(bigIntegerModMult, bigIntegerModMult3);
                if (bigInteger3.testBit(i)) {
                    bigIntegerModMult3 = modMult(bigIntegerModMult, bigInteger2);
                    bigIntegerModMult2 = modMult(bigIntegerModMult2, bigIntegerModReduce);
                    bigIntegerModReduce2 = modReduce(bigIntegerModReduce.multiply(bigIntegerModReduce2).subtract(bigInteger.multiply(bigIntegerModMult)));
                    bigIntegerModReduce = modReduce(bigIntegerModReduce.multiply(bigIntegerModReduce).subtract(bigIntegerModMult3.shiftLeft(1)));
                } else {
                    BigInteger bigIntegerModReduce3 = modReduce(bigIntegerModMult2.multiply(bigIntegerModReduce2).subtract(bigIntegerModMult));
                    BigInteger bigIntegerModReduce4 = modReduce(bigIntegerModReduce.multiply(bigIntegerModReduce2).subtract(bigInteger.multiply(bigIntegerModMult)));
                    bigIntegerModReduce2 = modReduce(bigIntegerModReduce2.multiply(bigIntegerModReduce2).subtract(bigIntegerModMult.shiftLeft(1)));
                    bigIntegerModReduce = bigIntegerModReduce4;
                    bigIntegerModMult2 = bigIntegerModReduce3;
                    bigIntegerModMult3 = bigIntegerModMult;
                }
            }
            BigInteger bigIntegerModMult4 = modMult(bigIntegerModMult, bigIntegerModMult3);
            BigInteger bigIntegerModMult5 = modMult(bigIntegerModMult4, bigInteger2);
            BigInteger bigIntegerModReduce5 = modReduce(bigIntegerModMult2.multiply(bigIntegerModReduce2).subtract(bigIntegerModMult4));
            BigInteger bigIntegerModReduce6 = modReduce(bigIntegerModReduce.multiply(bigIntegerModReduce2).subtract(bigInteger.multiply(bigIntegerModMult4)));
            BigInteger bigIntegerModMult6 = modMult(bigIntegerModMult4, bigIntegerModMult5);
            for (int i2 = 1; i2 <= lowestSetBit; i2++) {
                bigIntegerModReduce5 = modMult(bigIntegerModReduce5, bigIntegerModReduce6);
                bigIntegerModReduce6 = modReduce(bigIntegerModReduce6.multiply(bigIntegerModReduce6).subtract(bigIntegerModMult6.shiftLeft(1)));
                bigIntegerModMult6 = modMult(bigIntegerModMult6, bigIntegerModMult6);
            }
            return new BigInteger[]{bigIntegerModReduce5, bigIntegerModReduce6};
        }

        public BigInteger modAdd(BigInteger bigInteger, BigInteger bigInteger2) {
            BigInteger bigIntegerAdd = bigInteger.add(bigInteger2);
            return bigIntegerAdd.compareTo(this.f78863q) >= 0 ? bigIntegerAdd.subtract(this.f78863q) : bigIntegerAdd;
        }

        public BigInteger modDouble(BigInteger bigInteger) {
            BigInteger bigIntegerShiftLeft = bigInteger.shiftLeft(1);
            return bigIntegerShiftLeft.compareTo(this.f78863q) >= 0 ? bigIntegerShiftLeft.subtract(this.f78863q) : bigIntegerShiftLeft;
        }

        public BigInteger modHalfAbs(BigInteger bigInteger) {
            if (bigInteger.testBit(0)) {
                bigInteger = this.f78863q.subtract(bigInteger);
            }
            return bigInteger.shiftRight(1);
        }

        public BigInteger modInverse(BigInteger bigInteger) {
            int fieldSize = getFieldSize();
            int i = (fieldSize + 31) >> 5;
            int[] iArrFromBigInteger = Nat.fromBigInteger(fieldSize, this.f78863q);
            int[] iArrFromBigInteger2 = Nat.fromBigInteger(fieldSize, bigInteger);
            int[] iArrCreate = Nat.create(i);
            Mod.invert(iArrFromBigInteger, iArrFromBigInteger2, iArrCreate);
            return Nat.toBigInteger(i, iArrCreate);
        }

        public BigInteger modMult(BigInteger bigInteger, BigInteger bigInteger2) {
            return modReduce(bigInteger.multiply(bigInteger2));
        }

        public BigInteger modReduce(BigInteger bigInteger) {
            if (this.f78864r != null) {
                boolean z = bigInteger.signum() < 0;
                if (z) {
                    bigInteger = bigInteger.abs();
                }
                int iBitLength = this.f78863q.bitLength();
                boolean zEquals = this.f78864r.equals(ECConstants.ONE);
                while (bigInteger.bitLength() > iBitLength + 1) {
                    BigInteger bigIntegerShiftRight = bigInteger.shiftRight(iBitLength);
                    BigInteger bigIntegerSubtract = bigInteger.subtract(bigIntegerShiftRight.shiftLeft(iBitLength));
                    if (!zEquals) {
                        bigIntegerShiftRight = bigIntegerShiftRight.multiply(this.f78864r);
                    }
                    bigInteger = bigIntegerShiftRight.add(bigIntegerSubtract);
                }
                while (bigInteger.compareTo(this.f78863q) >= 0) {
                    bigInteger = bigInteger.subtract(this.f78863q);
                }
                return (!z || bigInteger.signum() == 0) ? bigInteger : this.f78863q.subtract(bigInteger);
            }
            return bigInteger.mod(this.f78863q);
        }

        public BigInteger modSubtract(BigInteger bigInteger, BigInteger bigInteger2) {
            BigInteger bigIntegerSubtract = bigInteger.subtract(bigInteger2);
            return bigIntegerSubtract.signum() < 0 ? bigIntegerSubtract.add(this.f78863q) : bigIntegerSubtract;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof C25829Fp)) {
                return false;
            }
            C25829Fp c25829Fp = (C25829Fp) obj;
            return this.f78863q.equals(c25829Fp.f78863q) && this.f78865x.equals(c25829Fp.f78865x);
        }

        public int hashCode() {
            return this.f78863q.hashCode() ^ this.f78865x.hashCode();
        }
    }

    public static class F2m extends ECFieldElement {

        /* JADX INFO: renamed from: ks */
        public int[] f78860ks;

        /* JADX INFO: renamed from: m */
        public int f78861m;
        public int representation;

        /* JADX INFO: renamed from: x */
        public LongArray f78862x;

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public ECFieldElement negate() {
            return this;
        }

        public F2m(int i, int i2, int i3, int i4, BigInteger bigInteger) {
            if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > i) {
                throw new IllegalArgumentException("x value invalid in F2m field element");
            }
            if (i3 == 0 && i4 == 0) {
                this.representation = 2;
                this.f78860ks = new int[]{i2};
            } else {
                if (i3 >= i4) {
                    throw new IllegalArgumentException("k2 must be smaller than k3");
                }
                if (i3 <= 0) {
                    throw new IllegalArgumentException("k2 must be larger than 0");
                }
                this.representation = 3;
                this.f78860ks = new int[]{i2, i3, i4};
            }
            this.f78861m = i;
            this.f78862x = new LongArray(bigInteger);
        }

        public F2m(int i, int[] iArr, LongArray longArray) {
            this.f78861m = i;
            this.representation = iArr.length == 1 ? 2 : 3;
            this.f78860ks = iArr;
            this.f78862x = longArray;
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public int bitLength() {
            return this.f78862x.degree();
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public boolean isOne() {
            return this.f78862x.isOne();
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public boolean isZero() {
            return this.f78862x.isZero();
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public boolean testBitZero() {
            return this.f78862x.testBitZero();
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public BigInteger toBigInteger() {
            return this.f78862x.toBigInteger();
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public int getFieldSize() {
            return this.f78861m;
        }

        public static void checkFieldElements(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
            if (!(eCFieldElement instanceof F2m) || !(eCFieldElement2 instanceof F2m)) {
                throw new IllegalArgumentException("Field elements are not both instances of ECFieldElement.F2m");
            }
            F2m f2m = (F2m) eCFieldElement;
            F2m f2m2 = (F2m) eCFieldElement2;
            if (f2m.representation != f2m2.representation) {
                throw new IllegalArgumentException("One of the F2m field elements has incorrect representation");
            }
            if (f2m.f78861m != f2m2.f78861m || !Arrays.areEqual(f2m.f78860ks, f2m2.f78860ks)) {
                throw new IllegalArgumentException("Field elements are not elements of the same field F2m");
            }
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public ECFieldElement add(ECFieldElement eCFieldElement) {
            LongArray longArray = (LongArray) this.f78862x.clone();
            longArray.addShiftedByWords(((F2m) eCFieldElement).f78862x, 0);
            return new F2m(this.f78861m, this.f78860ks, longArray);
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public ECFieldElement addOne() {
            return new F2m(this.f78861m, this.f78860ks, this.f78862x.addOne());
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public ECFieldElement subtract(ECFieldElement eCFieldElement) {
            return add(eCFieldElement);
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public ECFieldElement multiply(ECFieldElement eCFieldElement) {
            int i = this.f78861m;
            int[] iArr = this.f78860ks;
            return new F2m(i, iArr, this.f78862x.modMultiply(((F2m) eCFieldElement).f78862x, i, iArr));
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public ECFieldElement multiplyMinusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
            return multiplyPlusProduct(eCFieldElement, eCFieldElement2, eCFieldElement3);
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public ECFieldElement multiplyPlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
            LongArray longArray = this.f78862x;
            LongArray longArray2 = ((F2m) eCFieldElement).f78862x;
            LongArray longArray3 = ((F2m) eCFieldElement2).f78862x;
            LongArray longArray4 = ((F2m) eCFieldElement3).f78862x;
            LongArray longArrayMultiply = longArray.multiply(longArray2, this.f78861m, this.f78860ks);
            LongArray longArrayMultiply2 = longArray3.multiply(longArray4, this.f78861m, this.f78860ks);
            if (longArrayMultiply == longArray || longArrayMultiply == longArray2) {
                longArrayMultiply = (LongArray) longArrayMultiply.clone();
            }
            longArrayMultiply.addShiftedByWords(longArrayMultiply2, 0);
            longArrayMultiply.reduce(this.f78861m, this.f78860ks);
            return new F2m(this.f78861m, this.f78860ks, longArrayMultiply);
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public ECFieldElement divide(ECFieldElement eCFieldElement) {
            return multiply(eCFieldElement.invert());
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public ECFieldElement square() {
            int i = this.f78861m;
            int[] iArr = this.f78860ks;
            return new F2m(i, iArr, this.f78862x.modSquare(i, iArr));
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public ECFieldElement squarePlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
            LongArray longArray = this.f78862x;
            LongArray longArray2 = ((F2m) eCFieldElement).f78862x;
            LongArray longArray3 = ((F2m) eCFieldElement2).f78862x;
            LongArray longArraySquare = longArray.square(this.f78861m, this.f78860ks);
            LongArray longArrayMultiply = longArray2.multiply(longArray3, this.f78861m, this.f78860ks);
            if (longArraySquare == longArray) {
                longArraySquare = (LongArray) longArraySquare.clone();
            }
            longArraySquare.addShiftedByWords(longArrayMultiply, 0);
            longArraySquare.reduce(this.f78861m, this.f78860ks);
            return new F2m(this.f78861m, this.f78860ks, longArraySquare);
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public ECFieldElement squarePow(int i) {
            if (i < 1) {
                return this;
            }
            int i2 = this.f78861m;
            int[] iArr = this.f78860ks;
            return new F2m(i2, iArr, this.f78862x.modSquareN(i, i2, iArr));
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public ECFieldElement invert() {
            int i = this.f78861m;
            int[] iArr = this.f78860ks;
            return new F2m(i, iArr, this.f78862x.modInverse(i, iArr));
        }

        @Override // org.spongy.math.p1606ec.ECFieldElement
        public ECFieldElement sqrt() {
            return (this.f78862x.isZero() || this.f78862x.isOne()) ? this : squarePow(this.f78861m - 1);
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof F2m)) {
                return false;
            }
            F2m f2m = (F2m) obj;
            return this.f78861m == f2m.f78861m && this.representation == f2m.representation && Arrays.areEqual(this.f78860ks, f2m.f78860ks) && this.f78862x.equals(f2m.f78862x);
        }

        public int hashCode() {
            return (this.f78862x.hashCode() ^ this.f78861m) ^ Arrays.hashCode(this.f78860ks);
        }
    }
}
