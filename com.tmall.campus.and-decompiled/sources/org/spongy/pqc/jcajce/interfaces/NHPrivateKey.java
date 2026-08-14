package org.spongy.pqc.jcajce.interfaces;

import java.security.PrivateKey;

/* JADX INFO: loaded from: classes9.dex */
public interface NHPrivateKey extends NHKey, PrivateKey {
    short[] getSecretData();
}
