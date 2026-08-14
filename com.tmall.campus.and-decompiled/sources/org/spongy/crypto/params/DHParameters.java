package org.spongy.crypto.params;

import java.math.BigInteger;
import org.spongy.crypto.CipherParameters;

/* JADX INFO: loaded from: classes7.dex */
public class DHParameters implements CipherParameters {

    /* JADX INFO: renamed from: g */
    public BigInteger f78800g;

    /* JADX INFO: renamed from: j */
    public BigInteger f78801j;

    /* JADX INFO: renamed from: l */
    public int f78802l;

    /* JADX INFO: renamed from: m */
    public int f78803m;

    /* JADX INFO: renamed from: p */
    public BigInteger f78804p;

    /* JADX INFO: renamed from: q */
    public BigInteger f78805q;
    public DHValidationParameters validation;

    public static int getDefaultMParam(int i) {
        if (i != 0 && i < 160) {
            return i;
        }
        return 160;
    }

    public DHParameters(BigInteger bigInteger, BigInteger bigInteger2) {
        this(bigInteger, bigInteger2, null, 0);
    }

    public DHParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i) {
        this(bigInteger, bigInteger2, bigInteger3, getDefaultMParam(i), i, null, null);
    }

    public DHParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, DHValidationParameters dHValidationParameters) {
        this(bigInteger, bigInteger2, bigInteger3, 160, 0, bigInteger4, dHValidationParameters);
    }

    public DHParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i, int i2, BigInteger bigInteger4, DHValidationParameters dHValidationParameters) {
        if (i2 != 0) {
            if (i2 > bigInteger.bitLength()) {
                throw new IllegalArgumentException("when l value specified, it must satisfy 2^(l-1) <= p");
            }
            if (i2 < i) {
                throw new IllegalArgumentException("when l value specified, it may not be less than m value");
            }
        }
        this.f78800g = bigInteger2;
        this.f78804p = bigInteger;
        this.f78805q = bigInteger3;
        this.f78803m = i;
        this.f78802l = i2;
        this.f78801j = bigInteger4;
        this.validation = dHValidationParameters;
    }

    public BigInteger getP() {
        return this.f78804p;
    }

    public BigInteger getG() {
        return this.f78800g;
    }

    public BigInteger getQ() {
        return this.f78805q;
    }

    public int getL() {
        return this.f78802l;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DHParameters)) {
            return false;
        }
        DHParameters dHParameters = (DHParameters) obj;
        if (getQ() != null) {
            if (!getQ().equals(dHParameters.getQ())) {
                return false;
            }
        } else if (dHParameters.getQ() != null) {
            return false;
        }
        return dHParameters.getP().equals(this.f78804p) && dHParameters.getG().equals(this.f78800g);
    }

    public int hashCode() {
        return (getP().hashCode() ^ getG().hashCode()) ^ (getQ() != null ? getQ().hashCode() : 0);
    }
}
