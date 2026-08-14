package org.spongy.crypto.params;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes7.dex */
public class DHPublicKeyParameters extends DHKeyParameters {
    public static final BigInteger ONE = BigInteger.valueOf(1);
    public static final BigInteger TWO = BigInteger.valueOf(2);

    /* JADX INFO: renamed from: y */
    public BigInteger f78806y;

    public DHPublicKeyParameters(BigInteger bigInteger, DHParameters dHParameters) {
        super(false, dHParameters);
        this.f78806y = validate(bigInteger, dHParameters);
    }

    public final BigInteger validate(BigInteger bigInteger, DHParameters dHParameters) {
        if (bigInteger == null) {
            throw new NullPointerException("y value cannot be null");
        }
        BigInteger bigInteger2 = TWO;
        if (bigInteger.compareTo(bigInteger2) < 0 || bigInteger.compareTo(dHParameters.getP().subtract(bigInteger2)) > 0) {
            throw new IllegalArgumentException("invalid DH public key");
        }
        if (dHParameters.getQ() == null || ONE.equals(bigInteger.modPow(dHParameters.getQ(), dHParameters.getP()))) {
            return bigInteger;
        }
        throw new IllegalArgumentException("Y value does not appear to be in correct group");
    }

    public BigInteger getY() {
        return this.f78806y;
    }

    @Override // org.spongy.crypto.params.DHKeyParameters
    public int hashCode() {
        return this.f78806y.hashCode() ^ super.hashCode();
    }

    @Override // org.spongy.crypto.params.DHKeyParameters
    public boolean equals(Object obj) {
        return (obj instanceof DHPublicKeyParameters) && ((DHPublicKeyParameters) obj).getY().equals(this.f78806y) && super.equals(obj);
    }
}
