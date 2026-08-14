package org.spongy.crypto.digests;

import org.spongy.util.Memoable;
import org.spongy.util.Pack;

/* JADX INFO: loaded from: classes4.dex */
public class SHA512Digest extends LongDigest {
    @Override // org.spongy.crypto.Digest
    public int getDigestSize() {
        return 64;
    }

    public SHA512Digest() {
    }

    public SHA512Digest(SHA512Digest sHA512Digest) {
        super(sHA512Digest);
    }

    @Override // org.spongy.crypto.Digest
    public String getAlgorithmName() {
        return "SHA-512";
    }

    @Override // org.spongy.crypto.Digest
    public int doFinal(byte[] bArr, int i) {
        finish();
        Pack.longToBigEndian(this.f78748H1, bArr, i);
        Pack.longToBigEndian(this.f78749H2, bArr, i + 8);
        Pack.longToBigEndian(this.f78750H3, bArr, i + 16);
        Pack.longToBigEndian(this.f78751H4, bArr, i + 24);
        Pack.longToBigEndian(this.f78752H5, bArr, i + 32);
        Pack.longToBigEndian(this.f78753H6, bArr, i + 40);
        Pack.longToBigEndian(this.f78754H7, bArr, i + 48);
        Pack.longToBigEndian(this.f78755H8, bArr, i + 56);
        reset();
        return 64;
    }

    @Override // org.spongy.crypto.digests.LongDigest, org.spongy.crypto.Digest
    public void reset() {
        super.reset();
        this.f78748H1 = 7640891576956012808L;
        this.f78749H2 = -4942790177534073029L;
        this.f78750H3 = 4354685564936845355L;
        this.f78751H4 = -6534734903238641935L;
        this.f78752H5 = 5840696475078001361L;
        this.f78753H6 = -7276294671716946913L;
        this.f78754H7 = 2270897969802886507L;
        this.f78755H8 = 6620516959819538809L;
    }

    @Override // org.spongy.util.Memoable
    public Memoable copy() {
        return new SHA512Digest(this);
    }

    @Override // org.spongy.util.Memoable
    public void reset(Memoable memoable) {
        copyIn((SHA512Digest) memoable);
    }
}
