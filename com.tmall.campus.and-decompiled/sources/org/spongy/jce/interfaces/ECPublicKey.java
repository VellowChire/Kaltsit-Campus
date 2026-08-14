package org.spongy.jce.interfaces;

import java.security.PublicKey;
import org.spongy.jce.spec.ECParameterSpec;
import org.spongy.math.p1606ec.ECPoint;

/* JADX INFO: loaded from: classes9.dex */
public interface ECPublicKey extends PublicKey {
    /* synthetic */ ECParameterSpec getParameters();

    ECPoint getQ();
}
