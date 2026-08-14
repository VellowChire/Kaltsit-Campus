package org.spongy.crypto.params;

import java.math.BigInteger;
import org.spongy.asn1.ASN1ObjectIdentifier;
import org.spongy.math.p1606ec.ECCurve;
import org.spongy.math.p1606ec.ECPoint;

/* JADX INFO: loaded from: classes7.dex */
public class ECNamedDomainParameters extends ECDomainParameters {
    public ASN1ObjectIdentifier name;

    public ECNamedDomainParameters(ASN1ObjectIdentifier aSN1ObjectIdentifier, ECCurve eCCurve, ECPoint eCPoint, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        super(eCCurve, eCPoint, bigInteger, bigInteger2, bArr);
        this.name = aSN1ObjectIdentifier;
    }
}
