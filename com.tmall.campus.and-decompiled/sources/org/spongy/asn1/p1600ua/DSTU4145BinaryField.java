package org.spongy.asn1.p1600ua;

import org.spongy.asn1.ASN1EncodableVector;
import org.spongy.asn1.ASN1Integer;
import org.spongy.asn1.ASN1Object;
import org.spongy.asn1.ASN1Primitive;
import org.spongy.asn1.ASN1Sequence;
import org.spongy.asn1.DERSequence;

/* JADX INFO: loaded from: classes8.dex */
public class DSTU4145BinaryField extends ASN1Object {

    /* JADX INFO: renamed from: j */
    public int f78691j;

    /* JADX INFO: renamed from: k */
    public int f78692k;

    /* JADX INFO: renamed from: l */
    public int f78693l;

    /* JADX INFO: renamed from: m */
    public int f78694m;

    public DSTU4145BinaryField(ASN1Sequence aSN1Sequence) {
        this.f78694m = ASN1Integer.getInstance(aSN1Sequence.getObjectAt(0)).getPositiveValue().intValue();
        if (aSN1Sequence.getObjectAt(1) instanceof ASN1Integer) {
            this.f78692k = ((ASN1Integer) aSN1Sequence.getObjectAt(1)).getPositiveValue().intValue();
        } else {
            if (aSN1Sequence.getObjectAt(1) instanceof ASN1Sequence) {
                ASN1Sequence aSN1Sequence2 = ASN1Sequence.getInstance(aSN1Sequence.getObjectAt(1));
                this.f78692k = ASN1Integer.getInstance(aSN1Sequence2.getObjectAt(0)).getPositiveValue().intValue();
                this.f78691j = ASN1Integer.getInstance(aSN1Sequence2.getObjectAt(1)).getPositiveValue().intValue();
                this.f78693l = ASN1Integer.getInstance(aSN1Sequence2.getObjectAt(2)).getPositiveValue().intValue();
                return;
            }
            throw new IllegalArgumentException("object parse error");
        }
    }

    public static DSTU4145BinaryField getInstance(Object obj) {
        if (obj instanceof DSTU4145BinaryField) {
            return (DSTU4145BinaryField) obj;
        }
        if (obj != null) {
            return new DSTU4145BinaryField(ASN1Sequence.getInstance(obj));
        }
        return null;
    }

    public int getM() {
        return this.f78694m;
    }

    public int getK1() {
        return this.f78692k;
    }

    public int getK2() {
        return this.f78691j;
    }

    public int getK3() {
        return this.f78693l;
    }

    @Override // org.spongy.asn1.ASN1Object, org.spongy.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        aSN1EncodableVector.add(new ASN1Integer(this.f78694m));
        if (this.f78691j == 0) {
            aSN1EncodableVector.add(new ASN1Integer(this.f78692k));
        } else {
            ASN1EncodableVector aSN1EncodableVector2 = new ASN1EncodableVector();
            aSN1EncodableVector2.add(new ASN1Integer(this.f78692k));
            aSN1EncodableVector2.add(new ASN1Integer(this.f78691j));
            aSN1EncodableVector2.add(new ASN1Integer(this.f78693l));
            aSN1EncodableVector.add(new DERSequence(aSN1EncodableVector2));
        }
        return new DERSequence(aSN1EncodableVector);
    }
}
