package org.spongy.math.p1606ec;

import org.spongy.math.p1606ec.ECPoint;

/* JADX INFO: loaded from: classes9.dex */
public class WTauNafPreCompInfo implements PreCompInfo {
    public ECPoint.AbstractF2m[] preComp = null;

    public ECPoint.AbstractF2m[] getPreComp() {
        return this.preComp;
    }

    public void setPreComp(ECPoint.AbstractF2m[] abstractF2mArr) {
        this.preComp = abstractF2mArr;
    }
}
