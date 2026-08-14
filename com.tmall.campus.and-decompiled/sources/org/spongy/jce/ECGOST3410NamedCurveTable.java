package org.spongy.jce;

import org.spongy.asn1.ASN1ObjectIdentifier;
import org.spongy.asn1.cryptopro.ECGOST3410NamedCurves;
import org.spongy.crypto.params.ECDomainParameters;
import org.spongy.jce.spec.ECNamedCurveParameterSpec;

/* JADX INFO: loaded from: classes9.dex */
public class ECGOST3410NamedCurveTable {
    public static ECNamedCurveParameterSpec getParameterSpec(String str) {
        ECDomainParameters byName = ECGOST3410NamedCurves.getByName(str);
        if (byName == null) {
            try {
                byName = ECGOST3410NamedCurves.getByOID(new ASN1ObjectIdentifier(str));
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
        if (byName == null) {
            return null;
        }
        return new ECNamedCurveParameterSpec(str, byName.getCurve(), byName.getG(), byName.getN(), byName.getH(), byName.getSeed());
    }
}
