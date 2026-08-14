package org.spongy.jce.spec;

import java.math.BigInteger;
import java.security.spec.AlgorithmParameterSpec;

/* JADX INFO: loaded from: classes9.dex */
public class ElGamalParameterSpec implements AlgorithmParameterSpec {

    /* JADX INFO: renamed from: g */
    public BigInteger f78846g;

    /* JADX INFO: renamed from: p */
    public BigInteger f78847p;

    public ElGamalParameterSpec(BigInteger bigInteger, BigInteger bigInteger2) {
        this.f78847p = bigInteger;
        this.f78846g = bigInteger2;
    }

    public BigInteger getP() {
        return this.f78847p;
    }

    public BigInteger getG() {
        return this.f78846g;
    }
}
