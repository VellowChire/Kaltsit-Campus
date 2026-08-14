package org.spongy.jce.interfaces;

import java.security.PublicKey;

/* JADX INFO: loaded from: classes9.dex */
public interface MQVPublicKey extends PublicKey {
    PublicKey getEphemeralKey();

    PublicKey getStaticKey();
}
