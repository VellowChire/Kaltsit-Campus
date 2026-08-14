package org.spongy.math.p1606ec.custom.sec;

import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.math.BigInteger;
import org.spongy.math.p1606ec.ECFieldElement;
import org.spongy.math.raw.Nat;
import org.spongy.math.raw.Nat320;
import org.spongy.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public class SecT283FieldElement extends ECFieldElement {

    /* JADX INFO: renamed from: x */
    public long[] f78930x;

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public int getFieldSize() {
        return MediaPlayer.MEDIA_PLAYER_OPTION_GET_CUR_UI_FPS;
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement negate() {
        return this;
    }

    public SecT283FieldElement(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.bitLength() > 283) {
            throw new IllegalArgumentException("x value invalid for SecT283FieldElement");
        }
        this.f78930x = SecT283Field.fromBigInteger(bigInteger);
    }

    public SecT283FieldElement() {
        this.f78930x = Nat320.create64();
    }

    public SecT283FieldElement(long[] jArr) {
        this.f78930x = jArr;
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public boolean isOne() {
        return Nat320.isOne64(this.f78930x);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public boolean isZero() {
        return Nat320.isZero64(this.f78930x);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public boolean testBitZero() {
        return (this.f78930x[0] & 1) != 0;
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public BigInteger toBigInteger() {
        return Nat320.toBigInteger64(this.f78930x);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement add(ECFieldElement eCFieldElement) {
        long[] jArrCreate64 = Nat320.create64();
        SecT283Field.add(this.f78930x, ((SecT283FieldElement) eCFieldElement).f78930x, jArrCreate64);
        return new SecT283FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement addOne() {
        long[] jArrCreate64 = Nat320.create64();
        SecT283Field.addOne(this.f78930x, jArrCreate64);
        return new SecT283FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement subtract(ECFieldElement eCFieldElement) {
        return add(eCFieldElement);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement multiply(ECFieldElement eCFieldElement) {
        long[] jArrCreate64 = Nat320.create64();
        SecT283Field.multiply(this.f78930x, ((SecT283FieldElement) eCFieldElement).f78930x, jArrCreate64);
        return new SecT283FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement multiplyMinusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
        return multiplyPlusProduct(eCFieldElement, eCFieldElement2, eCFieldElement3);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement multiplyPlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2, ECFieldElement eCFieldElement3) {
        long[] jArr = this.f78930x;
        long[] jArr2 = ((SecT283FieldElement) eCFieldElement).f78930x;
        long[] jArr3 = ((SecT283FieldElement) eCFieldElement2).f78930x;
        long[] jArr4 = ((SecT283FieldElement) eCFieldElement3).f78930x;
        long[] jArrCreate64 = Nat.create64(9);
        SecT283Field.multiplyAddToExt(jArr, jArr2, jArrCreate64);
        SecT283Field.multiplyAddToExt(jArr3, jArr4, jArrCreate64);
        long[] jArrCreate642 = Nat320.create64();
        SecT283Field.reduce(jArrCreate64, jArrCreate642);
        return new SecT283FieldElement(jArrCreate642);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement divide(ECFieldElement eCFieldElement) {
        return multiply(eCFieldElement.invert());
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement square() {
        long[] jArrCreate64 = Nat320.create64();
        SecT283Field.square(this.f78930x, jArrCreate64);
        return new SecT283FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement squarePlusProduct(ECFieldElement eCFieldElement, ECFieldElement eCFieldElement2) {
        long[] jArr = this.f78930x;
        long[] jArr2 = ((SecT283FieldElement) eCFieldElement).f78930x;
        long[] jArr3 = ((SecT283FieldElement) eCFieldElement2).f78930x;
        long[] jArrCreate64 = Nat.create64(9);
        SecT283Field.squareAddToExt(jArr, jArrCreate64);
        SecT283Field.multiplyAddToExt(jArr2, jArr3, jArrCreate64);
        long[] jArrCreate642 = Nat320.create64();
        SecT283Field.reduce(jArrCreate64, jArrCreate642);
        return new SecT283FieldElement(jArrCreate642);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement squarePow(int i) {
        if (i < 1) {
            return this;
        }
        long[] jArrCreate64 = Nat320.create64();
        SecT283Field.squareN(this.f78930x, i, jArrCreate64);
        return new SecT283FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement invert() {
        long[] jArrCreate64 = Nat320.create64();
        SecT283Field.invert(this.f78930x, jArrCreate64);
        return new SecT283FieldElement(jArrCreate64);
    }

    @Override // org.spongy.math.p1606ec.ECFieldElement
    public ECFieldElement sqrt() {
        long[] jArrCreate64 = Nat320.create64();
        SecT283Field.sqrt(this.f78930x, jArrCreate64);
        return new SecT283FieldElement(jArrCreate64);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof SecT283FieldElement) {
            return Nat320.eq64(this.f78930x, ((SecT283FieldElement) obj).f78930x);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f78930x, 0, 5) ^ 2831275;
    }
}
