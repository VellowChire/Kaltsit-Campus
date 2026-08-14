package org.spongy.jce.interfaces;

import java.math.BigInteger;
import javax.crypto.interfaces.DHKey;
import javax.crypto.interfaces.DHPrivateKey;
import org.spongy.jce.spec.ElGamalParameterSpec;

/* JADX INFO: loaded from: classes9.dex */
public interface ElGamalPrivateKey extends DHKey, DHPrivateKey {
    /* synthetic */ ElGamalParameterSpec getParameters();

    BigInteger getX();
}
