package org.spongy.pqc.crypto.sphincs;

import org.spongy.crypto.params.AsymmetricKeyParameter;
import org.spongy.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public class SPHINCSPublicKeyParameters extends AsymmetricKeyParameter {
    public final byte[] keyData;

    public SPHINCSPublicKeyParameters(byte[] bArr) {
        super(false);
        this.keyData = Arrays.clone(bArr);
    }

    public byte[] getKeyData() {
        return Arrays.clone(this.keyData);
    }
}
