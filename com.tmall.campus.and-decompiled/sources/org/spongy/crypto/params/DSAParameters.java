package org.spongy.crypto.params;

import java.math.BigInteger;
import org.spongy.crypto.CipherParameters;

/* JADX INFO: loaded from: classes7.dex */
public class DSAParameters implements CipherParameters {

    /* JADX INFO: renamed from: g */
    public BigInteger f78807g;

    /* JADX INFO: renamed from: p */
    public BigInteger f78808p;

    /* JADX INFO: renamed from: q */
    public BigInteger f78809q;

    public DSAParameters(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f78807g = bigInteger3;
        this.f78808p = bigInteger;
        this.f78809q = bigInteger2;
    }

    public BigInteger getP() {
        return this.f78808p;
    }

    public BigInteger getQ() {
        return this.f78809q;
    }

    public BigInteger getG() {
        return this.f78807g;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof DSAParameters)) {
            return false;
        }
        DSAParameters dSAParameters = (DSAParameters) obj;
        return dSAParameters.getP().equals(this.f78808p) && dSAParameters.getQ().equals(this.f78809q) && dSAParameters.getG().equals(this.f78807g);
    }

    public int hashCode() {
        return (getP().hashCode() ^ getQ().hashCode()) ^ getG().hashCode();
    }
}
