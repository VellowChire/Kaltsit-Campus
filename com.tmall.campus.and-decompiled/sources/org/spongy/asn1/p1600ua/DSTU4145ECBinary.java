package org.spongy.asn1.p1600ua;

import java.math.BigInteger;
import org.spongy.asn1.ASN1EncodableVector;
import org.spongy.asn1.ASN1Integer;
import org.spongy.asn1.ASN1Object;
import org.spongy.asn1.ASN1OctetString;
import org.spongy.asn1.ASN1Primitive;
import org.spongy.asn1.ASN1Sequence;
import org.spongy.asn1.ASN1TaggedObject;
import org.spongy.asn1.DERSequence;
import org.spongy.asn1.DERTaggedObject;
import org.spongy.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public class DSTU4145ECBinary extends ASN1Object {

    /* JADX INFO: renamed from: a */
    public ASN1Integer f78695a;

    /* JADX INFO: renamed from: b */
    public ASN1OctetString f78696b;

    /* JADX INFO: renamed from: bp */
    public ASN1OctetString f78697bp;

    /* JADX INFO: renamed from: f */
    public DSTU4145BinaryField f78698f;

    /* JADX INFO: renamed from: n */
    public ASN1Integer f78699n;
    public BigInteger version;

    public DSTU4145ECBinary(ASN1Sequence aSN1Sequence) {
        this.version = BigInteger.valueOf(0L);
        int i = 0;
        if (aSN1Sequence.getObjectAt(0) instanceof ASN1TaggedObject) {
            ASN1TaggedObject aSN1TaggedObject = (ASN1TaggedObject) aSN1Sequence.getObjectAt(0);
            if (aSN1TaggedObject.isExplicit() && aSN1TaggedObject.getTagNo() == 0) {
                this.version = ASN1Integer.getInstance(aSN1TaggedObject.getLoadedObject()).getValue();
                i = 1;
            } else {
                throw new IllegalArgumentException("object parse error");
            }
        }
        this.f78698f = DSTU4145BinaryField.getInstance(aSN1Sequence.getObjectAt(i));
        this.f78695a = ASN1Integer.getInstance(aSN1Sequence.getObjectAt(i + 1));
        this.f78696b = ASN1OctetString.getInstance(aSN1Sequence.getObjectAt(i + 2));
        this.f78699n = ASN1Integer.getInstance(aSN1Sequence.getObjectAt(i + 3));
        this.f78697bp = ASN1OctetString.getInstance(aSN1Sequence.getObjectAt(i + 4));
    }

    public static DSTU4145ECBinary getInstance(Object obj) {
        if (obj instanceof DSTU4145ECBinary) {
            return (DSTU4145ECBinary) obj;
        }
        if (obj != null) {
            return new DSTU4145ECBinary(ASN1Sequence.getInstance(obj));
        }
        return null;
    }

    public DSTU4145BinaryField getField() {
        return this.f78698f;
    }

    public BigInteger getA() {
        return this.f78695a.getValue();
    }

    public byte[] getB() {
        return Arrays.clone(this.f78696b.getOctets());
    }

    public BigInteger getN() {
        return this.f78699n.getValue();
    }

    public byte[] getG() {
        return Arrays.clone(this.f78697bp.getOctets());
    }

    @Override // org.spongy.asn1.ASN1Object, org.spongy.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        if (this.version.compareTo(BigInteger.valueOf(0L)) != 0) {
            aSN1EncodableVector.add(new DERTaggedObject(true, 0, new ASN1Integer(this.version)));
        }
        aSN1EncodableVector.add(this.f78698f);
        aSN1EncodableVector.add(this.f78695a);
        aSN1EncodableVector.add(this.f78696b);
        aSN1EncodableVector.add(this.f78699n);
        aSN1EncodableVector.add(this.f78697bp);
        return new DERSequence(aSN1EncodableVector);
    }
}
