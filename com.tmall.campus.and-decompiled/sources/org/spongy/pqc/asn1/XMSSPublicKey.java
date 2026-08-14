package org.spongy.pqc.asn1;

import java.math.BigInteger;
import org.spongy.asn1.ASN1EncodableVector;
import org.spongy.asn1.ASN1Integer;
import org.spongy.asn1.ASN1Object;
import org.spongy.asn1.ASN1OctetString;
import org.spongy.asn1.ASN1Primitive;
import org.spongy.asn1.ASN1Sequence;
import org.spongy.asn1.DEROctetString;
import org.spongy.asn1.DERSequence;
import org.spongy.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public class XMSSPublicKey extends ASN1Object {
    public final byte[] publicSeed;
    public final byte[] root;

    public XMSSPublicKey(byte[] bArr, byte[] bArr2) {
        this.publicSeed = Arrays.clone(bArr);
        this.root = Arrays.clone(bArr2);
    }

    public XMSSPublicKey(ASN1Sequence aSN1Sequence) {
        if (!ASN1Integer.getInstance(aSN1Sequence.getObjectAt(0)).getValue().equals(BigInteger.valueOf(0L))) {
            throw new IllegalArgumentException("unknown version of sequence");
        }
        this.publicSeed = Arrays.clone(ASN1OctetString.getInstance(aSN1Sequence.getObjectAt(1)).getOctets());
        this.root = Arrays.clone(ASN1OctetString.getInstance(aSN1Sequence.getObjectAt(2)).getOctets());
    }

    public static XMSSPublicKey getInstance(Object obj) {
        if (obj instanceof XMSSPublicKey) {
            return (XMSSPublicKey) obj;
        }
        if (obj != null) {
            return new XMSSPublicKey(ASN1Sequence.getInstance(obj));
        }
        return null;
    }

    public byte[] getPublicSeed() {
        return Arrays.clone(this.publicSeed);
    }

    public byte[] getRoot() {
        return Arrays.clone(this.root);
    }

    @Override // org.spongy.asn1.ASN1Object, org.spongy.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        aSN1EncodableVector.add(new ASN1Integer(0L));
        aSN1EncodableVector.add(new DEROctetString(this.publicSeed));
        aSN1EncodableVector.add(new DEROctetString(this.root));
        return new DERSequence(aSN1EncodableVector);
    }
}
