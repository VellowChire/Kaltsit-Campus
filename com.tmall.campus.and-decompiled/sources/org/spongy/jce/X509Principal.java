package org.spongy.jce;

import java.io.IOException;
import java.security.Principal;
import org.spongy.asn1.x509.X509Name;

/* JADX INFO: loaded from: classes9.dex */
public class X509Principal extends X509Name implements Principal {
    @Override // java.security.Principal
    public String getName() {
        return toString();
    }

    @Override // org.spongy.asn1.ASN1Object
    public byte[] getEncoded() {
        try {
            return getEncoded("DER");
        } catch (IOException e) {
            throw new RuntimeException(e.toString());
        }
    }
}
