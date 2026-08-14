package org.spongy.jce.interfaces;

import java.math.BigInteger;
import javax.crypto.interfaces.DHKey;
import javax.crypto.interfaces.DHPublicKey;
import org.spongy.jce.spec.ElGamalParameterSpec;

/* JADX INFO: loaded from: classes9.dex */
public interface ElGamalPublicKey extends DHKey, DHPublicKey {
    /* synthetic */ ElGamalParameterSpec getParameters();

    BigInteger getY();
}
