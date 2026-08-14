package org.spongy.pqc.crypto.newhope;

import org.spongy.crypto.params.AsymmetricKeyParameter;
import org.spongy.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public class NHPrivateKeyParameters extends AsymmetricKeyParameter {
    public final short[] secData;

    public NHPrivateKeyParameters(short[] sArr) {
        super(true);
        this.secData = Arrays.clone(sArr);
    }

    public short[] getSecData() {
        return Arrays.clone(this.secData);
    }
}
