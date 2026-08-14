package org.spongy.crypto.digests;

import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import org.spongy.util.Memoable;
import org.spongy.util.MemoableResetException;

/* JADX INFO: loaded from: classes4.dex */
public class SHA512tDigest extends LongDigest {
    public long H1t;
    public long H2t;
    public long H3t;
    public long H4t;
    public long H5t;
    public long H6t;
    public long H7t;
    public long H8t;
    public int digestLength;

    public SHA512tDigest(int i) {
        if (i >= 512) {
            throw new IllegalArgumentException("bitLength cannot be >= 512");
        }
        if (i % 8 != 0) {
            throw new IllegalArgumentException("bitLength needs to be a multiple of 8");
        }
        if (i == 384) {
            throw new IllegalArgumentException("bitLength cannot be 384 use SHA384 instead");
        }
        int i2 = i / 8;
        this.digestLength = i2;
        tIvGenerate(i2 * 8);
        reset();
    }

    public SHA512tDigest(SHA512tDigest sHA512tDigest) {
        super(sHA512tDigest);
        this.digestLength = sHA512tDigest.digestLength;
        reset(sHA512tDigest);
    }

    @Override // org.spongy.crypto.Digest
    public String getAlgorithmName() {
        return "SHA-512/" + Integer.toString(this.digestLength * 8);
    }

    @Override // org.spongy.crypto.Digest
    public int getDigestSize() {
        return this.digestLength;
    }

    @Override // org.spongy.crypto.Digest
    public int doFinal(byte[] bArr, int i) {
        finish();
        longToBigEndian(this.f78748H1, bArr, i, this.digestLength);
        longToBigEndian(this.f78749H2, bArr, i + 8, this.digestLength - 8);
        longToBigEndian(this.f78750H3, bArr, i + 16, this.digestLength - 16);
        longToBigEndian(this.f78751H4, bArr, i + 24, this.digestLength - 24);
        longToBigEndian(this.f78752H5, bArr, i + 32, this.digestLength - 32);
        longToBigEndian(this.f78753H6, bArr, i + 40, this.digestLength - 40);
        longToBigEndian(this.f78754H7, bArr, i + 48, this.digestLength - 48);
        longToBigEndian(this.f78755H8, bArr, i + 56, this.digestLength - 56);
        reset();
        return this.digestLength;
    }

    @Override // org.spongy.crypto.digests.LongDigest, org.spongy.crypto.Digest
    public void reset() {
        super.reset();
        this.f78748H1 = this.H1t;
        this.f78749H2 = this.H2t;
        this.f78750H3 = this.H3t;
        this.f78751H4 = this.H4t;
        this.f78752H5 = this.H5t;
        this.f78753H6 = this.H6t;
        this.f78754H7 = this.H7t;
        this.f78755H8 = this.H8t;
    }

    public final void tIvGenerate(int i) {
        this.f78748H1 = -3482333909917012819L;
        this.f78749H2 = 2216346199247487646L;
        this.f78750H3 = -7364697282686394994L;
        this.f78751H4 = 65953792586715988L;
        this.f78752H5 = -816286391624063116L;
        this.f78753H6 = 4512832404995164602L;
        this.f78754H7 = -5033199132376557362L;
        this.f78755H8 = -124578254951840548L;
        update((byte) 83);
        update((byte) 72);
        update((byte) 65);
        update((byte) 45);
        update((byte) 53);
        update(DXNanoExpressionOPCode.OP_LOAD);
        update(DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK);
        update((byte) 47);
        if (i > 100) {
            update((byte) ((i / 100) + 48));
            int i2 = i % 100;
            update((byte) ((i2 / 10) + 48));
            update((byte) ((i2 % 10) + 48));
        } else if (i > 10) {
            update((byte) ((i / 10) + 48));
            update((byte) ((i % 10) + 48));
        } else {
            update((byte) (i + 48));
        }
        finish();
        this.H1t = this.f78748H1;
        this.H2t = this.f78749H2;
        this.H3t = this.f78750H3;
        this.H4t = this.f78751H4;
        this.H5t = this.f78752H5;
        this.H6t = this.f78753H6;
        this.H7t = this.f78754H7;
        this.H8t = this.f78755H8;
    }

    public static void longToBigEndian(long j, byte[] bArr, int i, int i2) {
        if (i2 > 0) {
            intToBigEndian((int) (j >>> 32), bArr, i, i2);
            if (i2 > 4) {
                intToBigEndian((int) (j & 4294967295L), bArr, i + 4, i2 - 4);
            }
        }
    }

    public static void intToBigEndian(int i, byte[] bArr, int i2, int i3) {
        int iMin = Math.min(4, i3);
        while (true) {
            iMin--;
            if (iMin < 0) {
                return;
            } else {
                bArr[i2 + iMin] = (byte) (i >>> ((3 - iMin) * 8));
            }
        }
    }

    @Override // org.spongy.util.Memoable
    public Memoable copy() {
        return new SHA512tDigest(this);
    }

    @Override // org.spongy.util.Memoable
    public void reset(Memoable memoable) {
        SHA512tDigest sHA512tDigest = (SHA512tDigest) memoable;
        if (this.digestLength != sHA512tDigest.digestLength) {
            throw new MemoableResetException("digestLength inappropriate in other");
        }
        super.copyIn(sHA512tDigest);
        this.H1t = sHA512tDigest.H1t;
        this.H2t = sHA512tDigest.H2t;
        this.H3t = sHA512tDigest.H3t;
        this.H4t = sHA512tDigest.H4t;
        this.H5t = sHA512tDigest.H5t;
        this.H6t = sHA512tDigest.H6t;
        this.H7t = sHA512tDigest.H7t;
        this.H8t = sHA512tDigest.H8t;
    }
}
