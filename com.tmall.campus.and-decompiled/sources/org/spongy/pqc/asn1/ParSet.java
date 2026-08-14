package org.spongy.pqc.asn1;

import java.math.BigInteger;
import org.spongy.asn1.ASN1EncodableVector;
import org.spongy.asn1.ASN1Integer;
import org.spongy.asn1.ASN1Object;
import org.spongy.asn1.ASN1Primitive;
import org.spongy.asn1.DERSequence;

/* JADX INFO: loaded from: classes9.dex */
public class ParSet extends ASN1Object {
    public static final BigInteger ZERO = BigInteger.valueOf(0);

    /* JADX INFO: renamed from: h */
    public int[] f78945h;

    /* JADX INFO: renamed from: k */
    public int[] f78946k;

    /* JADX INFO: renamed from: t */
    public int f78947t;

    /* JADX INFO: renamed from: w */
    public int[] f78948w;

    @Override // org.spongy.asn1.ASN1Object, org.spongy.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        ASN1EncodableVector aSN1EncodableVector2 = new ASN1EncodableVector();
        ASN1EncodableVector aSN1EncodableVector3 = new ASN1EncodableVector();
        int i = 0;
        while (true) {
            if (i < this.f78945h.length) {
                aSN1EncodableVector.add(new ASN1Integer(r4[i]));
                aSN1EncodableVector2.add(new ASN1Integer(this.f78948w[i]));
                aSN1EncodableVector3.add(new ASN1Integer(this.f78946k[i]));
                i++;
            } else {
                ASN1EncodableVector aSN1EncodableVector4 = new ASN1EncodableVector();
                aSN1EncodableVector4.add(new ASN1Integer(this.f78947t));
                aSN1EncodableVector4.add(new DERSequence(aSN1EncodableVector));
                aSN1EncodableVector4.add(new DERSequence(aSN1EncodableVector2));
                aSN1EncodableVector4.add(new DERSequence(aSN1EncodableVector3));
                return new DERSequence(aSN1EncodableVector4);
            }
        }
    }
}
