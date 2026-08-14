package org.spongy.pqc.crypto.newhope;

import org.spongy.crypto.params.AsymmetricKeyParameter;
import org.spongy.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public class NHPublicKeyParameters extends AsymmetricKeyParameter {
    public final byte[] pubData;

    public NHPublicKeyParameters(byte[] bArr) {
        super(false);
        this.pubData = Arrays.clone(bArr);
    }

    public byte[] getPubData() {
        return Arrays.clone(this.pubData);
    }
}
