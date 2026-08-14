package org.spongy.asn1.p1601x9;

import java.math.BigInteger;
import java.util.Enumeration;
import org.spongy.asn1.ASN1Encodable;
import org.spongy.asn1.ASN1EncodableVector;
import org.spongy.asn1.ASN1Integer;
import org.spongy.asn1.ASN1Object;
import org.spongy.asn1.ASN1Primitive;
import org.spongy.asn1.ASN1Sequence;
import org.spongy.asn1.DERSequence;

/* JADX INFO: loaded from: classes8.dex */
public class DomainParameters extends ASN1Object {

    /* JADX INFO: renamed from: g */
    public final ASN1Integer f78736g;

    /* JADX INFO: renamed from: j */
    public final ASN1Integer f78737j;

    /* JADX INFO: renamed from: p */
    public final ASN1Integer f78738p;

    /* JADX INFO: renamed from: q */
    public final ASN1Integer f78739q;
    public final ValidationParams validationParams;

    public static DomainParameters getInstance(Object obj) {
        if (obj instanceof DomainParameters) {
            return (DomainParameters) obj;
        }
        if (obj != null) {
            return new DomainParameters(ASN1Sequence.getInstance(obj));
        }
        return null;
    }

    public DomainParameters(ASN1Sequence aSN1Sequence) {
        if (aSN1Sequence.size() < 3 || aSN1Sequence.size() > 5) {
            throw new IllegalArgumentException("Bad sequence size: " + aSN1Sequence.size());
        }
        Enumeration objects = aSN1Sequence.getObjects();
        this.f78738p = ASN1Integer.getInstance(objects.nextElement());
        this.f78736g = ASN1Integer.getInstance(objects.nextElement());
        this.f78739q = ASN1Integer.getInstance(objects.nextElement());
        ASN1Encodable next = getNext(objects);
        if (next != null && (next instanceof ASN1Integer)) {
            this.f78737j = ASN1Integer.getInstance(next);
            next = getNext(objects);
        } else {
            this.f78737j = null;
        }
        if (next != null) {
            this.validationParams = ValidationParams.getInstance(next.toASN1Primitive());
        } else {
            this.validationParams = null;
        }
    }

    private static ASN1Encodable getNext(Enumeration enumeration) {
        if (enumeration.hasMoreElements()) {
            return (ASN1Encodable) enumeration.nextElement();
        }
        return null;
    }

    public BigInteger getP() {
        return this.f78738p.getPositiveValue();
    }

    public BigInteger getG() {
        return this.f78736g.getPositiveValue();
    }

    public BigInteger getQ() {
        return this.f78739q.getPositiveValue();
    }

    public BigInteger getJ() {
        ASN1Integer aSN1Integer = this.f78737j;
        if (aSN1Integer == null) {
            return null;
        }
        return aSN1Integer.getPositiveValue();
    }

    public ValidationParams getValidationParams() {
        return this.validationParams;
    }

    @Override // org.spongy.asn1.ASN1Object, org.spongy.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        aSN1EncodableVector.add(this.f78738p);
        aSN1EncodableVector.add(this.f78736g);
        aSN1EncodableVector.add(this.f78739q);
        ASN1Integer aSN1Integer = this.f78737j;
        if (aSN1Integer != null) {
            aSN1EncodableVector.add(aSN1Integer);
        }
        ValidationParams validationParams = this.validationParams;
        if (validationParams != null) {
            aSN1EncodableVector.add(validationParams);
        }
        return new DERSequence(aSN1EncodableVector);
    }
}
