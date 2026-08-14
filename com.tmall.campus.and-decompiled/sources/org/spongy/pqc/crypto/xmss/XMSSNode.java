package org.spongy.pqc.crypto.xmss;

import java.io.Serializable;

/* JADX INFO: loaded from: classes9.dex */
public final class XMSSNode implements Serializable {
    private static final long serialVersionUID = 1;
    private final int height;
    private final byte[] value;

    public XMSSNode(int i, byte[] bArr) {
        this.height = i;
        this.value = bArr;
    }

    public int getHeight() {
        return this.height;
    }

    public byte[] getValue() {
        return XMSSUtil.cloneArray(this.value);
    }

    public XMSSNode clone() {
        return new XMSSNode(getHeight(), getValue());
    }
}
