package org.spongy.pqc.crypto.sphincs;

import org.spongy.crypto.params.AsymmetricKeyParameter;
import org.spongy.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public class SPHINCSPrivateKeyParameters extends AsymmetricKeyParameter {
    public final byte[] keyData;

    public SPHINCSPrivateKeyParameters(byte[] bArr) {
        super(true);
        this.keyData = Arrays.clone(bArr);
    }

    public byte[] getKeyData() {
        return Arrays.clone(this.keyData);
    }
}
