package org.spongy.jce.spec;

import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;
import org.spongy.math.p1606ec.ECCurve;
import org.spongy.math.p1606ec.ECPoint;

/* JADX INFO: loaded from: classes9.dex */
public class ECParameterSpec implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: G */
    public ECPoint f78842G;
    public ECCurve curve;

    /* JADX INFO: renamed from: h */
    public BigInteger f78843h;

    /* JADX INFO: renamed from: n */
    public BigInteger f78844n;
    public byte[] seed;

    public ECParameterSpec(ECCurve eCCurve, ECPoint eCPoint, BigInteger bigInteger) {
        this.curve = eCCurve;
        this.f78842G = eCPoint.normalize();
        this.f78844n = bigInteger;
        this.f78843h = BigInteger.valueOf(1L);
        this.seed = null;
    }

    public ECParameterSpec(ECCurve eCCurve, ECPoint eCPoint, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this.curve = eCCurve;
        this.f78842G = eCPoint.normalize();
        this.f78844n = bigInteger;
        this.f78843h = bigInteger2;
        this.seed = bArr;
    }

    public ECCurve getCurve() {
        return this.curve;
    }

    public ECPoint getG() {
        return this.f78842G;
    }

    public BigInteger getN() {
        return this.f78844n;
    }

    public BigInteger getH() {
        return this.f78843h;
    }

    public byte[] getSeed() {
        return this.seed;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ECParameterSpec)) {
            return false;
        }
        ECParameterSpec eCParameterSpec = (ECParameterSpec) obj;
        return getCurve().equals(eCParameterSpec.getCurve()) && getG().equals(eCParameterSpec.getG());
    }

    public int hashCode() {
        return getCurve().hashCode() ^ getG().hashCode();
    }
}
