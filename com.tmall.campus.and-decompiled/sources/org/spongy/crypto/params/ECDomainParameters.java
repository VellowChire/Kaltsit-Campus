package org.spongy.crypto.params;

import java.math.BigInteger;
import org.spongy.math.p1606ec.ECConstants;
import org.spongy.math.p1606ec.ECCurve;
import org.spongy.math.p1606ec.ECPoint;
import org.spongy.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public class ECDomainParameters implements ECConstants {

    /* JADX INFO: renamed from: G */
    public ECPoint f78811G;
    public ECCurve curve;

    /* JADX INFO: renamed from: h */
    public BigInteger f78812h;

    /* JADX INFO: renamed from: n */
    public BigInteger f78813n;
    public byte[] seed;

    public ECDomainParameters(ECCurve eCCurve, ECPoint eCPoint, BigInteger bigInteger) {
        this(eCCurve, eCPoint, bigInteger, ECConstants.ONE, null);
    }

    public ECDomainParameters(ECCurve eCCurve, ECPoint eCPoint, BigInteger bigInteger, BigInteger bigInteger2) {
        this(eCCurve, eCPoint, bigInteger, bigInteger2, null);
    }

    public ECDomainParameters(ECCurve eCCurve, ECPoint eCPoint, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this.curve = eCCurve;
        this.f78811G = eCPoint.normalize();
        this.f78813n = bigInteger;
        this.f78812h = bigInteger2;
        this.seed = bArr;
    }

    public ECCurve getCurve() {
        return this.curve;
    }

    public ECPoint getG() {
        return this.f78811G;
    }

    public BigInteger getN() {
        return this.f78813n;
    }

    public BigInteger getH() {
        return this.f78812h;
    }

    public byte[] getSeed() {
        return Arrays.clone(this.seed);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECDomainParameters)) {
            return false;
        }
        ECDomainParameters eCDomainParameters = (ECDomainParameters) obj;
        return this.curve.equals(eCDomainParameters.curve) && this.f78811G.equals(eCDomainParameters.f78811G) && this.f78813n.equals(eCDomainParameters.f78813n) && this.f78812h.equals(eCDomainParameters.f78812h);
    }

    public int hashCode() {
        return (((((this.curve.hashCode() * 37) ^ this.f78811G.hashCode()) * 37) ^ this.f78813n.hashCode()) * 37) ^ this.f78812h.hashCode();
    }
}
