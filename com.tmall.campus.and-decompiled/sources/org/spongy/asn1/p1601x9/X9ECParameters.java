package org.spongy.asn1.p1601x9;

import java.math.BigInteger;
import org.spongy.asn1.ASN1Encodable;
import org.spongy.asn1.ASN1EncodableVector;
import org.spongy.asn1.ASN1Integer;
import org.spongy.asn1.ASN1Object;
import org.spongy.asn1.ASN1OctetString;
import org.spongy.asn1.ASN1Primitive;
import org.spongy.asn1.ASN1Sequence;
import org.spongy.asn1.DERSequence;
import org.spongy.math.field.PolynomialExtensionField;
import org.spongy.math.p1606ec.ECAlgorithms;
import org.spongy.math.p1606ec.ECCurve;
import org.spongy.math.p1606ec.ECPoint;

/* JADX INFO: loaded from: classes8.dex */
public class X9ECParameters extends ASN1Object implements X9ObjectIdentifiers {
    public static final BigInteger ONE = BigInteger.valueOf(1);
    public ECCurve curve;
    public X9FieldID fieldID;

    /* JADX INFO: renamed from: g */
    public X9ECPoint f78740g;

    /* JADX INFO: renamed from: h */
    public BigInteger f78741h;

    /* JADX INFO: renamed from: n */
    public BigInteger f78742n;
    public byte[] seed;

    public X9ECParameters(ASN1Sequence aSN1Sequence) {
        if (!(aSN1Sequence.getObjectAt(0) instanceof ASN1Integer) || !((ASN1Integer) aSN1Sequence.getObjectAt(0)).getValue().equals(ONE)) {
            throw new IllegalArgumentException("bad version in X9ECParameters");
        }
        X9Curve x9Curve = new X9Curve(X9FieldID.getInstance(aSN1Sequence.getObjectAt(1)), ASN1Sequence.getInstance(aSN1Sequence.getObjectAt(2)));
        this.curve = x9Curve.getCurve();
        ASN1Encodable objectAt = aSN1Sequence.getObjectAt(3);
        if (objectAt instanceof X9ECPoint) {
            this.f78740g = (X9ECPoint) objectAt;
        } else {
            this.f78740g = new X9ECPoint(this.curve, (ASN1OctetString) objectAt);
        }
        this.f78742n = ((ASN1Integer) aSN1Sequence.getObjectAt(4)).getValue();
        this.seed = x9Curve.getSeed();
        if (aSN1Sequence.size() == 6) {
            this.f78741h = ((ASN1Integer) aSN1Sequence.getObjectAt(5)).getValue();
        }
    }

    public static X9ECParameters getInstance(Object obj) {
        if (obj instanceof X9ECParameters) {
            return (X9ECParameters) obj;
        }
        if (obj != null) {
            return new X9ECParameters(ASN1Sequence.getInstance(obj));
        }
        return null;
    }

    public X9ECParameters(ECCurve eCCurve, X9ECPoint x9ECPoint, BigInteger bigInteger, BigInteger bigInteger2) {
        this(eCCurve, x9ECPoint, bigInteger, bigInteger2, (byte[]) null);
    }

    public X9ECParameters(ECCurve eCCurve, ECPoint eCPoint, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this(eCCurve, new X9ECPoint(eCPoint), bigInteger, bigInteger2, bArr);
    }

    public X9ECParameters(ECCurve eCCurve, X9ECPoint x9ECPoint, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this.curve = eCCurve;
        this.f78740g = x9ECPoint;
        this.f78742n = bigInteger;
        this.f78741h = bigInteger2;
        this.seed = bArr;
        if (ECAlgorithms.isFpCurve(eCCurve)) {
            this.fieldID = new X9FieldID(eCCurve.getField().getCharacteristic());
            return;
        }
        if (ECAlgorithms.isF2mCurve(eCCurve)) {
            int[] exponentsPresent = ((PolynomialExtensionField) eCCurve.getField()).getMinimalPolynomial().getExponentsPresent();
            if (exponentsPresent.length == 3) {
                this.fieldID = new X9FieldID(exponentsPresent[2], exponentsPresent[1]);
                return;
            } else {
                if (exponentsPresent.length == 5) {
                    this.fieldID = new X9FieldID(exponentsPresent[4], exponentsPresent[1], exponentsPresent[2], exponentsPresent[3]);
                    return;
                }
                throw new IllegalArgumentException("Only trinomial and pentomial curves are supported");
            }
        }
        throw new IllegalArgumentException("'curve' is of an unsupported type");
    }

    public ECCurve getCurve() {
        return this.curve;
    }

    public ECPoint getG() {
        return this.f78740g.getPoint();
    }

    public BigInteger getN() {
        return this.f78742n;
    }

    public BigInteger getH() {
        return this.f78741h;
    }

    public byte[] getSeed() {
        return this.seed;
    }

    @Override // org.spongy.asn1.ASN1Object, org.spongy.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        aSN1EncodableVector.add(new ASN1Integer(ONE));
        aSN1EncodableVector.add(this.fieldID);
        aSN1EncodableVector.add(new X9Curve(this.curve, this.seed));
        aSN1EncodableVector.add(this.f78740g);
        aSN1EncodableVector.add(new ASN1Integer(this.f78742n));
        BigInteger bigInteger = this.f78741h;
        if (bigInteger != null) {
            aSN1EncodableVector.add(new ASN1Integer(bigInteger));
        }
        return new DERSequence(aSN1EncodableVector);
    }
}
