package org.spongy.jce.interfaces;

import java.math.BigInteger;
import java.security.PublicKey;

/* JADX INFO: loaded from: classes9.dex */
public interface GOST3410PublicKey extends PublicKey {
    /* synthetic */ GOST3410Params getParameters();

    BigInteger getY();
}
