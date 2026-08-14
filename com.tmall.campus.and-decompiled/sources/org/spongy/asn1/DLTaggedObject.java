package org.spongy.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class DLTaggedObject extends ASN1TaggedObject {
    public static final byte[] ZERO_BYTES = new byte[0];

    public DLTaggedObject(boolean z, int i, ASN1Encodable aSN1Encodable) {
        super(z, i, aSN1Encodable);
    }

    @Override // org.spongy.asn1.ASN1Primitive
    public boolean isConstructed() {
        if (this.empty || this.explicit) {
            return true;
        }
        return this.obj.toASN1Primitive().toDLObject().isConstructed();
    }

    @Override // org.spongy.asn1.ASN1Primitive
    public int encodedLength() throws IOException {
        int iCalculateTagLength;
        if (!this.empty) {
            int iEncodedLength = this.obj.toASN1Primitive().toDLObject().encodedLength();
            if (this.explicit) {
                iCalculateTagLength = StreamUtil.calculateTagLength(this.tagNo) + StreamUtil.calculateBodyLength(iEncodedLength);
            } else {
                iEncodedLength--;
                iCalculateTagLength = StreamUtil.calculateTagLength(this.tagNo);
            }
            return iCalculateTagLength + iEncodedLength;
        }
        return StreamUtil.calculateTagLength(this.tagNo) + 1;
    }

    @Override // org.spongy.asn1.ASN1Primitive
    public void encode(ASN1OutputStream aSN1OutputStream) throws IOException {
        if (!this.empty) {
            ASN1Primitive dLObject = this.obj.toASN1Primitive().toDLObject();
            if (this.explicit) {
                aSN1OutputStream.writeTag(160, this.tagNo);
                aSN1OutputStream.writeLength(dLObject.encodedLength());
                aSN1OutputStream.writeObject(dLObject);
                return;
            } else {
                aSN1OutputStream.writeTag(dLObject.isConstructed() ? 160 : 128, this.tagNo);
                aSN1OutputStream.writeImplicitObject(dLObject);
                return;
            }
        }
        aSN1OutputStream.writeEncoded(160, this.tagNo, ZERO_BYTES);
    }
}
