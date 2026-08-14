package org.spongy.asn1.cryptopro;

import java.math.BigInteger;
import org.spongy.asn1.ASN1EncodableVector;
import org.spongy.asn1.ASN1Integer;
import org.spongy.asn1.ASN1Object;
import org.spongy.asn1.ASN1Primitive;
import org.spongy.asn1.DERSequence;

/* JADX INFO: loaded from: classes8.dex */
public class GOST3410ParamSetParameters extends ASN1Object {

    /* JADX INFO: renamed from: a */
    public ASN1Integer f78683a;
    public int keySize;

    /* JADX INFO: renamed from: p */
    public ASN1Integer f78684p;

    /* JADX INFO: renamed from: q */
    public ASN1Integer f78685q;

    public GOST3410ParamSetParameters(int i, BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.keySize = i;
        this.f78684p = new ASN1Integer(bigInteger);
        this.f78685q = new ASN1Integer(bigInteger2);
        this.f78683a = new ASN1Integer(bigInteger3);
    }

    public BigInteger getP() {
        return this.f78684p.getPositiveValue();
    }

    public BigInteger getQ() {
        return this.f78685q.getPositiveValue();
    }

    public BigInteger getA() {
        return this.f78683a.getPositiveValue();
    }

    @Override // org.spongy.asn1.ASN1Object, org.spongy.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        aSN1EncodableVector.add(new ASN1Integer(this.keySize));
        aSN1EncodableVector.add(this.f78684p);
        aSN1EncodableVector.add(this.f78685q);
        aSN1EncodableVector.add(this.f78683a);
        return new DERSequence(aSN1EncodableVector);
    }
}
