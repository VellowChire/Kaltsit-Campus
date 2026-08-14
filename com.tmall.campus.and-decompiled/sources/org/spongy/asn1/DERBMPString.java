package org.spongy.asn1;

import java.io.IOException;
import org.spongy.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public class DERBMPString extends ASN1Primitive implements ASN1String {
    public final char[] string;

    @Override // org.spongy.asn1.ASN1Primitive
    public boolean isConstructed() {
        return false;
    }

    public DERBMPString(char[] cArr) {
        this.string = cArr;
    }

    @Override // org.spongy.asn1.ASN1String
    public String getString() {
        return new String(this.string);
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
        if (aSN1Primitive instanceof DERBMPString) {
            return Arrays.areEqual(this.string, ((DERBMPString) aSN1Primitive).string);
        }
        return false;
    }

    @Override // org.spongy.asn1.ASN1Primitive
    public int encodedLength() {
        return StreamUtil.calculateBodyLength(this.string.length * 2) + 1 + (this.string.length * 2);
    }

    @Override // org.spongy.asn1.ASN1Primitive
    public void encode(ASN1OutputStream aSN1OutputStream) throws IOException {
        aSN1OutputStream.write(30);
        aSN1OutputStream.writeLength(this.string.length * 2);
        int i = 0;
        while (true) {
            char[] cArr = this.string;
            if (i == cArr.length) {
                return;
            }
            char c = cArr[i];
            aSN1OutputStream.write((byte) (c >> '\b'));
            aSN1OutputStream.write((byte) c);
            i++;
        }
    }
}
