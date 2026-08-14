package org.spongy.crypto.params;

import org.spongy.crypto.CipherParameters;

/* JADX INFO: loaded from: classes7.dex */
public class AsymmetricKeyParameter implements CipherParameters {
    public boolean privateKey;

    public AsymmetricKeyParameter(boolean z) {
        this.privateKey = z;
    }

    public boolean isPrivate() {
        return this.privateKey;
    }
}
