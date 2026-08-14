package org.spongy.asn1.p1601x9;

import java.util.Enumeration;
import org.spongy.asn1.ASN1Encodable;
import org.spongy.asn1.ASN1EncodableVector;
import org.spongy.asn1.ASN1Integer;
import org.spongy.asn1.ASN1Object;
import org.spongy.asn1.ASN1Primitive;
import org.spongy.asn1.ASN1Sequence;
import org.spongy.asn1.DERSequence;

/* JADX INFO: loaded from: classes8.dex */
public class DHDomainParameters extends ASN1Object {

    /* JADX INFO: renamed from: g */
    public ASN1Integer f78732g;

    /* JADX INFO: renamed from: j */
    public ASN1Integer f78733j;

    /* JADX INFO: renamed from: p */
    public ASN1Integer f78734p;

    /* JADX INFO: renamed from: q */
    public ASN1Integer f78735q;
    public DHValidationParms validationParms;

    public static DHDomainParameters getInstance(Object obj) {
        if (obj == null || (obj instanceof DHDomainParameters)) {
            return (DHDomainParameters) obj;
        }
        if (obj instanceof ASN1Sequence) {
            return new DHDomainParameters((ASN1Sequence) obj);
        }
        throw new IllegalArgumentException("Invalid DHDomainParameters: " + obj.getClass().getName());
    }

    public DHDomainParameters(ASN1Sequence aSN1Sequence) {
        if (aSN1Sequence.size() < 3 || aSN1Sequence.size() > 5) {
            throw new IllegalArgumentException("Bad sequence size: " + aSN1Sequence.size());
        }
        Enumeration objects = aSN1Sequence.getObjects();
        this.f78734p = ASN1Integer.getInstance(objects.nextElement());
        this.f78732g = ASN1Integer.getInstance(objects.nextElement());
        this.f78735q = ASN1Integer.getInstance(objects.nextElement());
        ASN1Encodable next = getNext(objects);
        if (next != null && (next instanceof ASN1Integer)) {
            this.f78733j = ASN1Integer.getInstance(next);
            next = getNext(objects);
        }
        if (next != null) {
            this.validationParms = DHValidationParms.getInstance(next.toASN1Primitive());
        }
    }

    private static ASN1Encodable getNext(Enumeration enumeration) {
        if (enumeration.hasMoreElements()) {
            return (ASN1Encodable) enumeration.nextElement();
        }
        return null;
    }

    public ASN1Integer getP() {
        return this.f78734p;
    }

    public ASN1Integer getG() {
        return this.f78732g;
    }

    @Override // org.spongy.asn1.ASN1Object, org.spongy.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        aSN1EncodableVector.add(this.f78734p);
        aSN1EncodableVector.add(this.f78732g);
        aSN1EncodableVector.add(this.f78735q);
        ASN1Integer aSN1Integer = this.f78733j;
        if (aSN1Integer != null) {
            aSN1EncodableVector.add(aSN1Integer);
        }
        DHValidationParms dHValidationParms = this.validationParms;
        if (dHValidationParms != null) {
            aSN1EncodableVector.add(dHValidationParms);
        }
        return new DERSequence(aSN1EncodableVector);
    }
}
