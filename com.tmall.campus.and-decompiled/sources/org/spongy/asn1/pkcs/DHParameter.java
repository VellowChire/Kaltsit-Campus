package org.spongy.asn1.pkcs;

import java.math.BigInteger;
import java.util.Enumeration;
import org.spongy.asn1.ASN1EncodableVector;
import org.spongy.asn1.ASN1Integer;
import org.spongy.asn1.ASN1Object;
import org.spongy.asn1.ASN1Primitive;
import org.spongy.asn1.ASN1Sequence;
import org.spongy.asn1.DERSequence;

/* JADX INFO: loaded from: classes8.dex */
public class DHParameter extends ASN1Object {

    /* JADX INFO: renamed from: g */
    public ASN1Integer f78688g;

    /* JADX INFO: renamed from: l */
    public ASN1Integer f78689l;

    /* JADX INFO: renamed from: p */
    public ASN1Integer f78690p;

    public DHParameter(BigInteger bigInteger, BigInteger bigInteger2, int i) {
        this.f78690p = new ASN1Integer(bigInteger);
        this.f78688g = new ASN1Integer(bigInteger2);
        if (i != 0) {
            this.f78689l = new ASN1Integer(i);
        } else {
            this.f78689l = null;
        }
    }

    public static DHParameter getInstance(Object obj) {
        if (obj instanceof DHParameter) {
            return (DHParameter) obj;
        }
        if (obj != null) {
            return new DHParameter(ASN1Sequence.getInstance(obj));
        }
        return null;
    }

    public DHParameter(ASN1Sequence aSN1Sequence) {
        Enumeration objects = aSN1Sequence.getObjects();
        this.f78690p = ASN1Integer.getInstance(objects.nextElement());
        this.f78688g = ASN1Integer.getInstance(objects.nextElement());
        if (objects.hasMoreElements()) {
            this.f78689l = (ASN1Integer) objects.nextElement();
        } else {
            this.f78689l = null;
        }
    }

    public BigInteger getP() {
        return this.f78690p.getPositiveValue();
    }

    public BigInteger getG() {
        return this.f78688g.getPositiveValue();
    }

    public BigInteger getL() {
        ASN1Integer aSN1Integer = this.f78689l;
        if (aSN1Integer == null) {
            return null;
        }
        return aSN1Integer.getPositiveValue();
    }

    @Override // org.spongy.asn1.ASN1Object, org.spongy.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        aSN1EncodableVector.add(this.f78690p);
        aSN1EncodableVector.add(this.f78688g);
        if (getL() != null) {
            aSN1EncodableVector.add(this.f78689l);
        }
        return new DERSequence(aSN1EncodableVector);
    }
}
