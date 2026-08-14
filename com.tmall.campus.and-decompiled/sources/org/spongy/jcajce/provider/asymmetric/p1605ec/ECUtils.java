package org.spongy.jcajce.provider.asymmetric.p1605ec;

import java.math.BigInteger;
import java.security.spec.ECParameterSpec;
import org.spongy.asn1.ASN1Null;
import org.spongy.asn1.ASN1ObjectIdentifier;
import org.spongy.asn1.DERNull;
import org.spongy.asn1.p1601x9.X962Parameters;
import org.spongy.asn1.p1601x9.X9ECParameters;
import org.spongy.jcajce.provider.asymmetric.util.EC5Util;
import org.spongy.jcajce.provider.asymmetric.util.ECUtil;
import org.spongy.jce.spec.ECNamedCurveSpec;
import org.spongy.math.p1606ec.ECCurve;

/* JADX INFO: loaded from: classes9.dex */
public class ECUtils {
    public static X962Parameters getDomainParametersFromName(ECParameterSpec eCParameterSpec, boolean z) {
        if (!(eCParameterSpec instanceof ECNamedCurveSpec)) {
            if (eCParameterSpec == null) {
                return new X962Parameters((ASN1Null) DERNull.INSTANCE);
            }
            ECCurve eCCurveConvertCurve = EC5Util.convertCurve(eCParameterSpec.getCurve());
            return new X962Parameters(new X9ECParameters(eCCurveConvertCurve, EC5Util.convertPoint(eCCurveConvertCurve, eCParameterSpec.getGenerator(), z), eCParameterSpec.getOrder(), BigInteger.valueOf(eCParameterSpec.getCofactor()), eCParameterSpec.getCurve().getSeed()));
        }
        ECNamedCurveSpec eCNamedCurveSpec = (ECNamedCurveSpec) eCParameterSpec;
        ASN1ObjectIdentifier namedCurveOid = ECUtil.getNamedCurveOid(eCNamedCurveSpec.getName());
        if (namedCurveOid == null) {
            namedCurveOid = new ASN1ObjectIdentifier(eCNamedCurveSpec.getName());
        }
        return new X962Parameters(namedCurveOid);
    }
}
