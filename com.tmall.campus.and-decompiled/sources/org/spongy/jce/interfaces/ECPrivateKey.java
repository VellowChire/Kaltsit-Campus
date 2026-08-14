package org.spongy.jce.interfaces;

import java.math.BigInteger;
import java.security.PrivateKey;
import org.spongy.jce.spec.ECParameterSpec;

/* JADX INFO: loaded from: classes9.dex */
public interface ECPrivateKey extends PrivateKey {
    BigInteger getD();

    /* synthetic */ ECParameterSpec getParameters();
}
