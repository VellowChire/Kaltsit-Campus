package org.spongy.jce.spec;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes9.dex */
public class GOST3410PublicKeyParameterSetSpec {

    /* JADX INFO: renamed from: a */
    public BigInteger f78848a;

    /* JADX INFO: renamed from: p */
    public BigInteger f78849p;

    /* JADX INFO: renamed from: q */
    public BigInteger f78850q;

    public GOST3410PublicKeyParameterSetSpec(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f78849p = bigInteger;
        this.f78850q = bigInteger2;
        this.f78848a = bigInteger3;
    }

    public BigInteger getP() {
        return this.f78849p;
    }

    public BigInteger getQ() {
        return this.f78850q;
    }

    public BigInteger getA() {
        return this.f78848a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof GOST3410PublicKeyParameterSetSpec)) {
            return false;
        }
        GOST3410PublicKeyParameterSetSpec gOST3410PublicKeyParameterSetSpec = (GOST3410PublicKeyParameterSetSpec) obj;
        return this.f78848a.equals(gOST3410PublicKeyParameterSetSpec.f78848a) && this.f78849p.equals(gOST3410PublicKeyParameterSetSpec.f78849p) && this.f78850q.equals(gOST3410PublicKeyParameterSetSpec.f78850q);
    }

    public int hashCode() {
        return (this.f78848a.hashCode() ^ this.f78849p.hashCode()) ^ this.f78850q.hashCode();
    }
}
