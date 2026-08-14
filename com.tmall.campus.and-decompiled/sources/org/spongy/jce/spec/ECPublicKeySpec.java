package org.spongy.jce.spec;

import org.spongy.math.p1606ec.ECPoint;

/* JADX INFO: loaded from: classes9.dex */
public class ECPublicKeySpec extends ECKeySpec {

    /* JADX INFO: renamed from: q */
    public ECPoint f78845q;

    public ECPublicKeySpec(ECPoint eCPoint, ECParameterSpec eCParameterSpec) {
        super(eCParameterSpec);
        if (eCPoint.getCurve() != null) {
            this.f78845q = eCPoint.normalize();
        } else {
            this.f78845q = eCPoint;
        }
    }

    public ECPoint getQ() {
        return this.f78845q;
    }
}
