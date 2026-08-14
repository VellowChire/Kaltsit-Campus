package org.spongy.jce.interfaces;

import org.spongy.jce.spec.GOST3410PublicKeyParameterSetSpec;

/* JADX INFO: loaded from: classes9.dex */
public interface GOST3410Params {
    String getDigestParamSetOID();

    String getEncryptionParamSetOID();

    String getPublicKeyParamSetOID();

    GOST3410PublicKeyParameterSetSpec getPublicKeyParameters();
}
