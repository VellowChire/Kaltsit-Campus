package org.spongy.asn1;

import java.io.IOException;
import org.spongy.util.Arrays;
import org.spongy.util.Strings;

/* JADX INFO: loaded from: classes8.dex */
public class DERUTF8String extends ASN1Primitive implements ASN1String {
    public final byte[] string;

    @Override // org.spongy.asn1.ASN1Primitive
    public boolean isConstructed() {
        return false;
    }

    public DERUTF8String(byte[] bArr) {
        this.string = bArr;
    }

    @Override // org.spongy.asn1.ASN1String
    public String getString() {
        return Strings.fromUTF8ByteArray(this.string);
    }

    public String toString() {
        return getString();
    }

    @Override // org.spongy.asn1.ASN1Primitive, org.spongy.asn1.ASN1Object
    public int hashCode() {
        return Arrays.hashCode(this.string);
    }

    @Override // org.spongy.asn1.ASN1Primitive
    public boolean asn1Equals(ASN1Primitive aSN1Primitive) {
        if (aSN1Primitive instanceof DERUTF8String) {
            return Arrays.areEqual(this.string, ((DERUTF8String) aSN1Primitive).string);
        }
        return false;
    }

    @Override // org.spongy.asn1.ASN1Primitive
    public int encodedLength() throws IOException {
        return StreamUtil.calculateBodyLength(this.string.length) + 1 + this.string.length;
    }

    @Override // org.spongy.asn1.ASN1Primitive
    public void encode(ASN1OutputStream aSN1OutputStream) throws IOException {
        aSN1OutputStream.writeEncoded(12, this.string);
    }
}
