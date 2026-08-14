package org.spongy.pqc.crypto.xmss;

import org.spongy.crypto.Digest;
import org.spongy.crypto.Xof;

/* JADX INFO: loaded from: classes9.dex */
public final class KeyedHashFunctions {
    public final Digest digest;
    public final int digestSize;

    public KeyedHashFunctions(Digest digest, int i) {
        if (digest == null) {
            throw new NullPointerException("digest == null");
        }
        this.digest = digest;
        this.digestSize = i;
    }

    public final byte[] coreDigest(int i, byte[] bArr, byte[] bArr2) {
        byte[] bytesBigEndian = XMSSUtil.toBytesBigEndian(i, this.digestSize);
        this.digest.update(bytesBigEndian, 0, bytesBigEndian.length);
        this.digest.update(bArr, 0, bArr.length);
        this.digest.update(bArr2, 0, bArr2.length);
        int i2 = this.digestSize;
        byte[] bArr3 = new byte[i2];
        Digest digest = this.digest;
        if (digest instanceof Xof) {
            ((Xof) digest).doFinal(bArr3, 0, i2);
        } else {
            digest.doFinal(bArr3, 0);
        }
        return bArr3;
    }

    /* JADX INFO: renamed from: F */
    public byte[] m86779F(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i = this.digestSize;
        if (length != i) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (bArr2.length != i) {
            throw new IllegalArgumentException("wrong in length");
        }
        return coreDigest(0, bArr, bArr2);
    }

    /* JADX INFO: renamed from: H */
    public byte[] m86780H(byte[] bArr, byte[] bArr2) {
        int length = bArr.length;
        int i = this.digestSize;
        if (length != i) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (bArr2.length != i * 2) {
            throw new IllegalArgumentException("wrong in length");
        }
        return coreDigest(1, bArr, bArr2);
    }

    public byte[] PRF(byte[] bArr, byte[] bArr2) {
        if (bArr.length != this.digestSize) {
            throw new IllegalArgumentException("wrong key length");
        }
        if (bArr2.length != 32) {
            throw new IllegalArgumentException("wrong address length");
        }
        return coreDigest(3, bArr, bArr2);
    }
}
