package org.spongy.jcajce.provider.asymmetric.rsa;

import java.math.BigInteger;
import org.spongy.asn1.ASN1ObjectIdentifier;
import org.spongy.asn1.pkcs.PKCSObjectIdentifiers;
import org.spongy.asn1.x509.X509ObjectIdentifiers;
import org.spongy.util.Arrays;
import org.spongy.util.Fingerprint;

/* JADX INFO: loaded from: classes9.dex */
public class RSAUtil {
    public static final ASN1ObjectIdentifier[] rsaOids = {PKCSObjectIdentifiers.rsaEncryption, X509ObjectIdentifiers.id_ea_rsa, PKCSObjectIdentifiers.id_RSAES_OAEP, PKCSObjectIdentifiers.id_RSASSA_PSS};

    public static String generateKeyFingerprint(BigInteger bigInteger, BigInteger bigInteger2) {
        return new Fingerprint(Arrays.concatenate(bigInteger.toByteArray(), bigInteger2.toByteArray())).toString();
    }
}
