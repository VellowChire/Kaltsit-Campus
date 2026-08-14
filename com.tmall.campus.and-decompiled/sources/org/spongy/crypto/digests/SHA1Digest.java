package org.spongy.crypto.digests;

import org.spongy.util.Memoable;
import org.spongy.util.Pack;

/* JADX INFO: loaded from: classes4.dex */
public class SHA1Digest extends GeneralDigest {

    /* JADX INFO: renamed from: H1 */
    public int f78757H1;

    /* JADX INFO: renamed from: H2 */
    public int f78758H2;

    /* JADX INFO: renamed from: H3 */
    public int f78759H3;

    /* JADX INFO: renamed from: H4 */
    public int f78760H4;

    /* JADX INFO: renamed from: H5 */
    public int f78761H5;

    /* JADX INFO: renamed from: X */
    public int[] f78762X;
    public int xOff;

    /* JADX INFO: renamed from: f */
    public final int m86765f(int i, int i2, int i3) {
        return ((~i) & i3) | (i2 & i);
    }

    /* JADX INFO: renamed from: g */
    public final int m86766g(int i, int i2, int i3) {
        return (i & i3) | (i & i2) | (i2 & i3);
    }

    @Override // org.spongy.crypto.Digest
    public int getDigestSize() {
        return 20;
    }

    /* JADX INFO: renamed from: h */
    public final int m86767h(int i, int i2, int i3) {
        return (i ^ i2) ^ i3;
    }

    public SHA1Digest() {
        this.f78762X = new int[80];
        reset();
    }

    public SHA1Digest(SHA1Digest sHA1Digest) {
        super(sHA1Digest);
        this.f78762X = new int[80];
        copyIn(sHA1Digest);
    }

    public final void copyIn(SHA1Digest sHA1Digest) {
        this.f78757H1 = sHA1Digest.f78757H1;
        this.f78758H2 = sHA1Digest.f78758H2;
        this.f78759H3 = sHA1Digest.f78759H3;
        this.f78760H4 = sHA1Digest.f78760H4;
        this.f78761H5 = sHA1Digest.f78761H5;
        int[] iArr = sHA1Digest.f78762X;
        System.arraycopy(iArr, 0, this.f78762X, 0, iArr.length);
        this.xOff = sHA1Digest.xOff;
    }

    @Override // org.spongy.crypto.Digest
    public String getAlgorithmName() {
        return "SHA-1";
    }

    @Override // org.spongy.crypto.digests.GeneralDigest
    public void processWord(byte[] bArr, int i) {
        int i2 = (bArr[i + 3] & 255) | (bArr[i] << 24) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
        int[] iArr = this.f78762X;
        int i3 = this.xOff;
        iArr[i3] = i2;
        int i4 = i3 + 1;
        this.xOff = i4;
        if (i4 == 16) {
            processBlock();
        }
    }

    @Override // org.spongy.crypto.digests.GeneralDigest
    public void processLength(long j) {
        if (this.xOff > 14) {
            processBlock();
        }
        int[] iArr = this.f78762X;
        iArr[14] = (int) (j >>> 32);
        iArr[15] = (int) j;
    }

    @Override // org.spongy.crypto.Digest
    public int doFinal(byte[] bArr, int i) {
        finish();
        Pack.intToBigEndian(this.f78757H1, bArr, i);
        Pack.intToBigEndian(this.f78758H2, bArr, i + 4);
        Pack.intToBigEndian(this.f78759H3, bArr, i + 8);
        Pack.intToBigEndian(this.f78760H4, bArr, i + 12);
        Pack.intToBigEndian(this.f78761H5, bArr, i + 16);
        reset();
        return 20;
    }

    @Override // org.spongy.crypto.digests.GeneralDigest, org.spongy.crypto.Digest
    public void reset() {
        super.reset();
        this.f78757H1 = 1732584193;
        this.f78758H2 = -271733879;
        this.f78759H3 = -1732584194;
        this.f78760H4 = 271733878;
        this.f78761H5 = -1009589776;
        this.xOff = 0;
        int i = 0;
        while (true) {
            int[] iArr = this.f78762X;
            if (i == iArr.length) {
                return;
            }
            iArr[i] = 0;
            i++;
        }
    }

    @Override // org.spongy.crypto.digests.GeneralDigest
    public void processBlock() {
        for (int i = 16; i < 80; i++) {
            int[] iArr = this.f78762X;
            int i2 = ((iArr[i - 3] ^ iArr[i - 8]) ^ iArr[i - 14]) ^ iArr[i - 16];
            iArr[i] = (i2 >>> 31) | (i2 << 1);
        }
        int iM86767h = this.f78757H1;
        int iM86767h2 = this.f78758H2;
        int i3 = this.f78759H3;
        int i4 = this.f78760H4;
        int i5 = this.f78761H5;
        int i6 = 0;
        for (int i7 = 0; i7 < 4; i7++) {
            int iM86765f = i5 + ((iM86767h << 5) | (iM86767h >>> 27)) + m86765f(iM86767h2, i3, i4) + this.f78762X[i6] + 1518500249;
            int i8 = (iM86767h2 >>> 2) | (iM86767h2 << 30);
            int iM86765f2 = i4 + ((iM86765f << 5) | (iM86765f >>> 27)) + m86765f(iM86767h, i8, i3) + this.f78762X[i6 + 1] + 1518500249;
            int i9 = (iM86767h >>> 2) | (iM86767h << 30);
            int iM86765f3 = i3 + ((iM86765f2 << 5) | (iM86765f2 >>> 27)) + m86765f(iM86765f, i9, i8) + this.f78762X[i6 + 2] + 1518500249;
            i5 = (iM86765f >>> 2) | (iM86765f << 30);
            int i10 = i6 + 4;
            iM86767h2 = i8 + ((iM86765f3 << 5) | (iM86765f3 >>> 27)) + m86765f(iM86765f2, i5, i9) + this.f78762X[i6 + 3] + 1518500249;
            i4 = (iM86765f2 >>> 2) | (iM86765f2 << 30);
            i6 += 5;
            iM86767h = i9 + ((iM86767h2 << 5) | (iM86767h2 >>> 27)) + m86765f(iM86765f3, i4, i5) + this.f78762X[i10] + 1518500249;
            i3 = (iM86765f3 >>> 2) | (iM86765f3 << 30);
        }
        for (int i11 = 0; i11 < 4; i11++) {
            int iM86767h3 = i5 + ((iM86767h << 5) | (iM86767h >>> 27)) + m86767h(iM86767h2, i3, i4) + this.f78762X[i6] + 1859775393;
            int i12 = (iM86767h2 >>> 2) | (iM86767h2 << 30);
            int iM86767h4 = i4 + ((iM86767h3 << 5) | (iM86767h3 >>> 27)) + m86767h(iM86767h, i12, i3) + this.f78762X[i6 + 1] + 1859775393;
            int i13 = (iM86767h >>> 2) | (iM86767h << 30);
            int iM86767h5 = i3 + ((iM86767h4 << 5) | (iM86767h4 >>> 27)) + m86767h(iM86767h3, i13, i12) + this.f78762X[i6 + 2] + 1859775393;
            i5 = (iM86767h3 >>> 2) | (iM86767h3 << 30);
            int i14 = i6 + 4;
            iM86767h2 = i12 + ((iM86767h5 << 5) | (iM86767h5 >>> 27)) + m86767h(iM86767h4, i5, i13) + this.f78762X[i6 + 3] + 1859775393;
            i4 = (iM86767h4 >>> 2) | (iM86767h4 << 30);
            i6 += 5;
            iM86767h = i13 + ((iM86767h2 << 5) | (iM86767h2 >>> 27)) + m86767h(iM86767h5, i4, i5) + this.f78762X[i14] + 1859775393;
            i3 = (iM86767h5 >>> 2) | (iM86767h5 << 30);
        }
        for (int i15 = 0; i15 < 4; i15++) {
            int iM86766g = i5 + (((((iM86767h << 5) | (iM86767h >>> 27)) + m86766g(iM86767h2, i3, i4)) + this.f78762X[i6]) - 1894007588);
            int iM86766g2 = i4 + (((((iM86766g << 5) | (iM86766g >>> 27)) + m86766g(iM86767h, r2, i3)) + this.f78762X[i6 + 1]) - 1894007588);
            int iM86766g3 = i3 + (((((iM86766g2 << 5) | (iM86766g2 >>> 27)) + m86766g(iM86766g, r1, r2)) + this.f78762X[i6 + 2]) - 1894007588);
            i5 = (iM86766g >>> 2) | (iM86766g << 30);
            int i16 = i6 + 4;
            iM86767h2 = ((iM86767h2 >>> 2) | (iM86767h2 << 30)) + (((((iM86766g3 << 5) | (iM86766g3 >>> 27)) + m86766g(iM86766g2, i5, r1)) + this.f78762X[i6 + 3]) - 1894007588);
            i4 = (iM86766g2 >>> 2) | (iM86766g2 << 30);
            i6 += 5;
            iM86767h = ((iM86767h >>> 2) | (iM86767h << 30)) + (((((iM86767h2 << 5) | (iM86767h2 >>> 27)) + m86766g(iM86766g3, i4, i5)) + this.f78762X[i16]) - 1894007588);
            i3 = (iM86766g3 >>> 2) | (iM86766g3 << 30);
        }
        for (int i17 = 0; i17 <= 3; i17++) {
            int iM86767h6 = i5 + (((((iM86767h << 5) | (iM86767h >>> 27)) + m86767h(iM86767h2, i3, i4)) + this.f78762X[i6]) - 899497514);
            int iM86767h7 = i4 + (((((iM86767h6 << 5) | (iM86767h6 >>> 27)) + m86767h(iM86767h, r2, i3)) + this.f78762X[i6 + 1]) - 899497514);
            int iM86767h8 = i3 + (((((iM86767h7 << 5) | (iM86767h7 >>> 27)) + m86767h(iM86767h6, r1, r2)) + this.f78762X[i6 + 2]) - 899497514);
            i5 = (iM86767h6 >>> 2) | (iM86767h6 << 30);
            int i18 = i6 + 4;
            iM86767h2 = ((iM86767h2 >>> 2) | (iM86767h2 << 30)) + (((((iM86767h8 << 5) | (iM86767h8 >>> 27)) + m86767h(iM86767h7, i5, r1)) + this.f78762X[i6 + 3]) - 899497514);
            i4 = (iM86767h7 >>> 2) | (iM86767h7 << 30);
            i6 += 5;
            iM86767h = ((iM86767h >>> 2) | (iM86767h << 30)) + (((((iM86767h2 << 5) | (iM86767h2 >>> 27)) + m86767h(iM86767h8, i4, i5)) + this.f78762X[i18]) - 899497514);
            i3 = (iM86767h8 >>> 2) | (iM86767h8 << 30);
        }
        this.f78757H1 += iM86767h;
        this.f78758H2 += iM86767h2;
        this.f78759H3 += i3;
        this.f78760H4 += i4;
        this.f78761H5 += i5;
        this.xOff = 0;
        for (int i19 = 0; i19 < 16; i19++) {
            this.f78762X[i19] = 0;
        }
    }

    @Override // org.spongy.util.Memoable
    public Memoable copy() {
        return new SHA1Digest(this);
    }

    @Override // org.spongy.util.Memoable
    public void reset(Memoable memoable) {
        SHA1Digest sHA1Digest = (SHA1Digest) memoable;
        super.copyIn((GeneralDigest) sHA1Digest);
        copyIn(sHA1Digest);
    }
}
