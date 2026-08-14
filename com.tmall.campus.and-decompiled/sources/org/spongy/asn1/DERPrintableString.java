package org.spongy.asn1;

import java.io.IOException;
import org.spongy.util.Arrays;
import org.spongy.util.Strings;

/* JADX INFO: loaded from: classes8.dex */
public class DERPrintableString extends ASN1Primitive implements ASN1String {
    public final byte[] string;

    @Override // org.spongy.asn1.ASN1Primitive
    public boolean isConstructed() {
        return false;
    }

    public DERPrintableString(byte[] bArr) {
        this.string = bArr;
    }

    @Override // org.spongy.asn1.ASN1String
    public String getString() {
        return Strings.fromByteArray(this.string);
    }

    @Override // org.spongy.asn1.ASN1Primitive
    public int encodedLength() {
        return StreamUtil.calculateBodyLength(this.string.length) + 1 + this.string.length;
    }

    @Override // org.spongy.asn1.ASN1Primitive
    public void encode(ASN1OutputStream aSN1OutputStream) throws IOException {
        aSN1OutputStream.writeEncoded(19, this.string);
    }

    @Override // org.spongy.asn1.ASN1Primitive, org.spongy.asn1.ASN1Object
    public int hashCode() {
        return Arrays.hashCode(this.string);
    }

    @Override // org.spongy.asn1.ASN1Primitive
    public boolean asn1Equals(ASN1Primitive aSN1Primitive) {
        if (aSN1Primitive instanceof DERPrintableString) {
            return Arrays.areEqual(this.string, ((DERPrintableString) aSN1Primitive).string);
        }
        return false;
    }

    public String toString() {
        return getString();
    }
}
