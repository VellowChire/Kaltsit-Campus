package org.spongy.pqc.crypto.mceliece;

import org.spongy.crypto.params.AsymmetricKeyParameter;

/* JADX INFO: loaded from: classes9.dex */
public class McElieceCCA2KeyParameters extends AsymmetricKeyParameter {
    public String params;

    public McElieceCCA2KeyParameters(boolean z, String str) {
        super(z);
        this.params = str;
    }

    public String getDigest() {
        return this.params;
    }
}
