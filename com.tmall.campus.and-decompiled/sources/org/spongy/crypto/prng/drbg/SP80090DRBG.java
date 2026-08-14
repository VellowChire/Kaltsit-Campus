package org.spongy.crypto.prng.drbg;

/* JADX INFO: loaded from: classes8.dex */
public interface SP80090DRBG {
    int generate(byte[] bArr, byte[] bArr2, boolean z);

    void reseed(byte[] bArr);
}
