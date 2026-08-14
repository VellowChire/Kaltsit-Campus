package org.spongy.asn1.oiw;

import java.math.BigInteger;
import java.util.Enumeration;
import org.spongy.asn1.ASN1EncodableVector;
import org.spongy.asn1.ASN1Integer;
import org.spongy.asn1.ASN1Object;
import org.spongy.asn1.ASN1Primitive;
import org.spongy.asn1.ASN1Sequence;
import org.spongy.asn1.DERSequence;

/* JADX INFO: loaded from: classes8.dex */
public class ElGamalParameter extends ASN1Object {

    /* JADX INFO: renamed from: g */
    public ASN1Integer f78686g;

    /* JADX INFO: renamed from: p */
    public ASN1Integer f78687p;

    public ElGamalParameter(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f78687p = new ASN1Integer(bigInteger);
        this.f78686g = new ASN1Integer(bigInteger2);
    }

    public ElGamalParameter(ASN1Sequence aSN1Sequence) {
        Enumeration objects = aSN1Sequence.getObjects();
        this.f78687p = (ASN1Integer) objects.nextElement();
        this.f78686g = (ASN1Integer) objects.nextElement();
    }

    public static ElGamalParameter getInstance(Object obj) {
        if (obj instanceof ElGamalParameter) {
            return (ElGamalParameter) obj;
        }
        if (obj != null) {
            return new ElGamalParameter(ASN1Sequence.getInstance(obj));
        }
        return null;
    }

    public BigInteger getP() {
        return this.f78687p.getPositiveValue();
    }

    public BigInteger getG() {
        return this.f78686g.getPositiveValue();
    }

    @Override // org.spongy.asn1.ASN1Object, org.spongy.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        aSN1EncodableVector.add(this.f78687p);
        aSN1EncodableVector.add(this.f78686g);
        return new DERSequence(aSN1EncodableVector);
    }
}
