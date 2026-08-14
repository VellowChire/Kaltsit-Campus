package org.spongy.jcajce.provider.asymmetric.dsa;

import java.math.BigInteger;
import java.security.interfaces.DSAParams;
import org.spongy.asn1.ASN1ObjectIdentifier;
import org.spongy.asn1.oiw.OIWObjectIdentifiers;
import org.spongy.asn1.p1601x9.X9ObjectIdentifiers;
import org.spongy.crypto.params.DSAParameters;
import org.spongy.util.Arrays;
import org.spongy.util.Fingerprint;

/* JADX INFO: loaded from: classes9.dex */
public class DSAUtil {
    public static final ASN1ObjectIdentifier[] dsaOids = {X9ObjectIdentifiers.id_dsa, OIWObjectIdentifiers.dsaWithSHA1};

    public static DSAParameters toDSAParameters(DSAParams dSAParams) {
        if (dSAParams != null) {
            return new DSAParameters(dSAParams.getP(), dSAParams.getQ(), dSAParams.getG());
        }
        return null;
    }

    public static String generateKeyFingerprint(BigInteger bigInteger, DSAParams dSAParams) {
        return new Fingerprint(Arrays.concatenate(bigInteger.toByteArray(), dSAParams.getP().toByteArray(), dSAParams.getQ().toByteArray(), dSAParams.getG().toByteArray())).toString();
    }
}
