package org.spongy.asn1.pkcs;

import org.spongy.asn1.ASN1Encodable;
import org.spongy.asn1.ASN1EncodableVector;
import org.spongy.asn1.ASN1Object;
import org.spongy.asn1.ASN1ObjectIdentifier;
import org.spongy.asn1.ASN1Primitive;
import org.spongy.asn1.BERSequence;
import org.spongy.asn1.BERTaggedObject;
import org.spongy.asn1.DLSequence;

/* JADX INFO: loaded from: classes8.dex */
public class ContentInfo extends ASN1Object implements PKCSObjectIdentifiers {
    public ASN1Encodable content;
    public ASN1ObjectIdentifier contentType;
    public boolean isBer = true;

    public ContentInfo(ASN1ObjectIdentifier aSN1ObjectIdentifier, ASN1Encodable aSN1Encodable) {
        this.contentType = aSN1ObjectIdentifier;
        this.content = aSN1Encodable;
    }

    @Override // org.spongy.asn1.ASN1Object, org.spongy.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        ASN1EncodableVector aSN1EncodableVector = new ASN1EncodableVector();
        aSN1EncodableVector.add(this.contentType);
        ASN1Encodable aSN1Encodable = this.content;
        if (aSN1Encodable != null) {
            aSN1EncodableVector.add(new BERTaggedObject(true, 0, aSN1Encodable));
        }
        if (this.isBer) {
            return new BERSequence(aSN1EncodableVector);
        }
        return new DLSequence(aSN1EncodableVector);
    }
}
