package org.spongy.crypto.digests;

import org.spongy.util.Memoable;
import org.spongy.util.Pack;

/* JADX INFO: loaded from: classes4.dex */
public class SHA384Digest extends LongDigest {
    @Override // org.spongy.crypto.Digest
    public int getDigestSize() {
        return 48;
    }

    public SHA384Digest() {
    }

    public SHA384Digest(SHA384Digest sHA384Digest) {
        super(sHA384Digest);
    }

    @Override // org.spongy.crypto.Digest
    public String getAlgorithmName() {
        return "SHA-384";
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
        reset();
        return 48;
    }

    @Override // org.spongy.crypto.digests.LongDigest, org.spongy.crypto.Digest
    public void reset() {
        super.reset();
        this.f78748H1 = -3766243637369397544L;
        this.f78749H2 = 7105036623409894663L;
        this.f78750H3 = -7973340178411365097L;
        this.f78751H4 = 1526699215303891257L;
        this.f78752H5 = 7436329637833083697L;
        this.f78753H6 = -8163818279084223215L;
        this.f78754H7 = -2662702644619276377L;
        this.f78755H8 = 5167115440072839076L;
    }

    @Override // org.spongy.util.Memoable
    public Memoable copy() {
        return new SHA384Digest(this);
    }

    @Override // org.spongy.util.Memoable
    public void reset(Memoable memoable) {
        super.copyIn((SHA384Digest) memoable);
    }
}
