package org.spongy.asn1.p1601x9;

import java.math.BigInteger;
import org.spongy.asn1.ASN1Object;
import org.spongy.asn1.ASN1OctetString;
import org.spongy.asn1.ASN1Primitive;
import org.spongy.asn1.DEROctetString;
import org.spongy.math.p1606ec.ECFieldElement;

/* JADX INFO: loaded from: classes8.dex */
public class X9FieldElement extends ASN1Object {
    public static X9IntegerConverter converter = new X9IntegerConverter();

    /* JADX INFO: renamed from: f */
    public ECFieldElement f78745f;

    public X9FieldElement(ECFieldElement eCFieldElement) {
        this.f78745f = eCFieldElement;
    }

    public X9FieldElement(BigInteger bigInteger, ASN1OctetString aSN1OctetString) {
        this(new ECFieldElement.C25829Fp(bigInteger, new BigInteger(1, aSN1OctetString.getOctets())));
    }

    public X9FieldElement(int i, int i2, int i3, int i4, ASN1OctetString aSN1OctetString) {
        this(new ECFieldElement.F2m(i, i2, i3, i4, new BigInteger(1, aSN1OctetString.getOctets())));
    }

    public ECFieldElement getValue() {
        return this.f78745f;
    }

    @Override // org.spongy.asn1.ASN1Object, org.spongy.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        return new DEROctetString(converter.integerToBytes(this.f78745f.toBigInteger(), converter.getByteLength(this.f78745f)));
    }
}
