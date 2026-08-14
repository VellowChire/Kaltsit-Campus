package org.spongy.pqc.jcajce.provider.gmss;

import java.security.PublicKey;
import org.spongy.asn1.ASN1ObjectIdentifier;
import org.spongy.crypto.CipherParameters;
import org.spongy.pqc.asn1.PQCObjectIdentifiers;
import org.spongy.pqc.crypto.gmss.GMSSParameters;
import org.spongy.pqc.crypto.gmss.GMSSPublicKeyParameters;
import org.spongy.util.encoders.Hex;

/* JADX INFO: loaded from: classes9.dex */
public class BCGMSSPublicKey implements CipherParameters, PublicKey {
    private static final long serialVersionUID = 1;
    private GMSSParameters gmssParameterSet;
    private GMSSParameters gmssParams;
    private byte[] publicKeyBytes;

    public GMSSParameters getParameterSet() {
        return null;
    }

    public BCGMSSPublicKey(byte[] bArr, GMSSParameters gMSSParameters) {
        this.publicKeyBytes = bArr;
    }

    public BCGMSSPublicKey(GMSSPublicKeyParameters gMSSPublicKeyParameters) {
        throw null;
    }

    @Override // java.security.Key
    public String getAlgorithm() {
        return "GMSS";
    }

    public byte[] getPublicKeyBytes() {
        return this.publicKeyBytes;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("GMSS public key : ");
        sb.append(new String(Hex.encode(this.publicKeyBytes)));
        sb.append("\nHeight of Trees: \n");
        throw null;
    }

    @Override // java.security.Key
    public byte[] getEncoded() {
        ASN1ObjectIdentifier aSN1ObjectIdentifier = PQCObjectIdentifiers.rainbow;
        throw null;
    }

    @Override // java.security.Key
    public String getFormat() {
        return "X.509";
    }
}
