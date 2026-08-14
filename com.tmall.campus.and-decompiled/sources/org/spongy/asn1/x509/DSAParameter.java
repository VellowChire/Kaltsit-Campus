package org.spongy.asn1.x509;

import java.math.BigInteger;
import java.util.Enumeration;
import org.spongy.asn1.ASN1EncodableVector;
import org.spongy.asn1.ASN1Integer;
import org.spongy.asn1.ASN1Object;
import org.spongy.asn1.ASN1Primitive;
import org.spongy.asn1.ASN1Sequence;
import org.spongy.asn1.DERSequence;

/* JADX INFO: loaded from: classes8.dex */
public class DSAParameter extends ASN1Object {

    /* JADX INFO: renamed from: g */
    public ASN1Integer f78719g;

    /* JADX INFO: renamed from: p */
    public ASN1Integer f78720p;

    /* JADX INFO: renamed from: q */
    public ASN1Integer f78721q;

    public static DSAParameter getInstance(Object obj) {
        if (obj instanceof DSAParameter) {
            return (DSAParameter) obj;
        }
        if (obj != null) {
            return new DSAParameter(ASN1Sequence.getInstance(obj));
        }
        return null;
    }

    public DSAParameter(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f78720p = new ASN1Integer(bigInteger);
        this.f78721q = new ASN1Integer(bigInteger2);
        this.f78719g = new ASN1Integer(bigInteger3);
    }

    public DSAParameter(ASN1Sequence aSN1Sequence) {
        if (aSN1Sequence.size() != 3) {
            throw new IllegalArgumentException("Bad sequence size: " + aSN1Sequence.size());
        }
        Enumeration objects = aSN1Sequence.getObjects();
        this.f78720p = ASN1Integer.getInstance(objects.nextElement());
        this.f78721q = ASN1Integer.getInstance(objects.nextElement());
        this.f78719g = ASN1Integer.getInstance(objects.nextElement());
    }

    public BigInteger getP() {
        return this.f78720p.getPositiveValue();
    }

    public BigInteger getQ() {
        return this.f78721q.getPositiveValue();
    }

    public BigInteger getG() {
        return this.f78719g.getPositiveValue();
    }

    @Override // org.spongy.asn1.ASN1Object, org.spongy.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        aSN1EncodableVector.add(this.f78720p);
        aSN1EncodableVector.add(this.f78721q);
        aSN1EncodableVector.add(this.f78719g);
        return new DERSequence(aSN1EncodableVector);
    }
}
