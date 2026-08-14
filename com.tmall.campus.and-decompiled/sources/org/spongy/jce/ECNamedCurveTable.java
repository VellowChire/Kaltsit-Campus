package org.spongy.jce;

import org.spongy.asn1.ASN1ObjectIdentifier;
import org.spongy.asn1.p1601x9.X9ECParameters;
import org.spongy.crypto.p1602ec.CustomNamedCurves;
import org.spongy.jce.spec.ECNamedCurveParameterSpec;

/* JADX INFO: loaded from: classes9.dex */
public class ECNamedCurveTable {
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0011, code lost:
    
        r0 = org.spongy.asn1.p1601x9.ECNamedCurveTable.getByName(r8);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ECNamedCurveParameterSpec getParameterSpec(String str) {
        X9ECParameters byName = CustomNamedCurves.getByName(str);
        if (byName == null) {
            try {
                byName = CustomNamedCurves.getByOID(new ASN1ObjectIdentifier(str));
            } catch (IllegalArgumentException unused) {
            }
            if (byName == null && byName == null) {
                try {
                    byName = org.spongy.asn1.p1601x9.ECNamedCurveTable.getByOID(new ASN1ObjectIdentifier(str));
                } catch (IllegalArgumentException unused2) {
                }
            }
        }
        if (byName == null) {
            return null;
        }
        return new ECNamedCurveParameterSpec(str, byName.getCurve(), byName.getG(), byName.getN(), byName.getH(), byName.getSeed());
    }
}
