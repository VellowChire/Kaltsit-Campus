package org.spongy.jce.interfaces;

import java.math.BigInteger;
import java.security.PrivateKey;

/* JADX INFO: loaded from: classes9.dex */
public interface GOST3410PrivateKey extends PrivateKey {
    /* synthetic */ GOST3410Params getParameters();

    BigInteger getX();
}
