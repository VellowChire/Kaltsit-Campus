package org.spongy.pqc.asn1;

import org.spongy.asn1.ASN1EncodableVector;
import org.spongy.asn1.ASN1Integer;
import org.spongy.asn1.ASN1Object;
import org.spongy.asn1.ASN1OctetString;
import org.spongy.asn1.ASN1Primitive;
import org.spongy.asn1.ASN1Sequence;
import org.spongy.asn1.DEROctetString;
import org.spongy.asn1.DERSequence;
import org.spongy.pqc.math.linearalgebra.GF2Matrix;

/* JADX INFO: loaded from: classes9.dex */
public class McEliecePublicKey extends ASN1Object {

    /* JADX INFO: renamed from: g */
    public final GF2Matrix f78942g;

    /* JADX INFO: renamed from: n */
    public final int f78943n;

    /* JADX INFO: renamed from: t */
    public final int f78944t;

    public McEliecePublicKey(int i, int i2, GF2Matrix gF2Matrix) {
        this.f78943n = i;
        this.f78944t = i2;
        this.f78942g = new GF2Matrix(gF2Matrix);
    }

    public McEliecePublicKey(ASN1Sequence aSN1Sequence) {
        this.f78943n = ((ASN1Integer) aSN1Sequence.getObjectAt(0)).getValue().intValue();
        this.f78944t = ((ASN1Integer) aSN1Sequence.getObjectAt(1)).getValue().intValue();
        this.f78942g = new GF2Matrix(((ASN1OctetString) aSN1Sequence.getObjectAt(2)).getOctets());
    }

    public int getN() {
        return this.f78943n;
    }

    public int getT() {
        return this.f78944t;
    }

    public GF2Matrix getG() {
        return new GF2Matrix(this.f78942g);
    }

    @Override // org.spongy.asn1.ASN1Object, org.spongy.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        aSN1EncodableVector.add(new ASN1Integer(this.f78943n));
        aSN1EncodableVector.add(new ASN1Integer(this.f78944t));
        aSN1EncodableVector.add(new DEROctetString(this.f78942g.getEncoded()));
        return new DERSequence(aSN1EncodableVector);
    }

    public static McEliecePublicKey getInstance(Object obj) {
        if (obj instanceof McEliecePublicKey) {
            return (McEliecePublicKey) obj;
        }
        if (obj != null) {
            return new McEliecePublicKey(ASN1Sequence.getInstance(obj));
        }
        return null;
    }
}
