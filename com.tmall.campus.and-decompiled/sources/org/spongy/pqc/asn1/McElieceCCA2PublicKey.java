package org.spongy.pqc.asn1;

import org.spongy.asn1.ASN1EncodableVector;
import org.spongy.asn1.ASN1Integer;
import org.spongy.asn1.ASN1Object;
import org.spongy.asn1.ASN1OctetString;
import org.spongy.asn1.ASN1Primitive;
import org.spongy.asn1.ASN1Sequence;
import org.spongy.asn1.DEROctetString;
import org.spongy.asn1.DERSequence;
import org.spongy.asn1.x509.AlgorithmIdentifier;
import org.spongy.pqc.math.linearalgebra.GF2Matrix;

/* JADX INFO: loaded from: classes9.dex */
public class McElieceCCA2PublicKey extends ASN1Object {
    public final AlgorithmIdentifier digest;

    /* JADX INFO: renamed from: g */
    public final GF2Matrix f78937g;

    /* JADX INFO: renamed from: n */
    public final int f78938n;

    /* JADX INFO: renamed from: t */
    public final int f78939t;

    public McElieceCCA2PublicKey(int i, int i2, GF2Matrix gF2Matrix, AlgorithmIdentifier algorithmIdentifier) {
        this.f78938n = i;
        this.f78939t = i2;
        this.f78937g = new GF2Matrix(gF2Matrix.getEncoded());
        this.digest = algorithmIdentifier;
    }

    public McElieceCCA2PublicKey(ASN1Sequence aSN1Sequence) {
        this.f78938n = ((ASN1Integer) aSN1Sequence.getObjectAt(0)).getValue().intValue();
        this.f78939t = ((ASN1Integer) aSN1Sequence.getObjectAt(1)).getValue().intValue();
        this.f78937g = new GF2Matrix(((ASN1OctetString) aSN1Sequence.getObjectAt(2)).getOctets());
        this.digest = AlgorithmIdentifier.getInstance(aSN1Sequence.getObjectAt(3));
    }

    public int getN() {
        return this.f78938n;
    }

    public int getT() {
        return this.f78939t;
    }

    public GF2Matrix getG() {
        return this.f78937g;
    }

    public AlgorithmIdentifier getDigest() {
        return this.digest;
    }

    @Override // org.spongy.asn1.ASN1Object, org.spongy.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        aSN1EncodableVector.add(new ASN1Integer(this.f78938n));
        aSN1EncodableVector.add(new ASN1Integer(this.f78939t));
        aSN1EncodableVector.add(new DEROctetString(this.f78937g.getEncoded()));
        aSN1EncodableVector.add(this.digest);
        return new DERSequence(aSN1EncodableVector);
    }

    public static McElieceCCA2PublicKey getInstance(Object obj) {
        if (obj instanceof McElieceCCA2PublicKey) {
            return (McElieceCCA2PublicKey) obj;
        }
        if (obj != null) {
            return new McElieceCCA2PublicKey(ASN1Sequence.getInstance(obj));
        }
        return null;
    }
}
