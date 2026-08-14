package org.spongy.crypto.digests;

import org.spongy.crypto.ExtendedDigest;
import org.spongy.util.Memoable;
import org.spongy.util.Pack;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LongDigest implements ExtendedDigest, Memoable {

    /* JADX INFO: renamed from: K */
    public static final long[] f78747K = {4794697086780616226L, 8158064640168781261L, -5349999486874862801L, -1606136188198331460L, 4131703408338449720L, 6480981068601479193L, -7908458776815382629L, -6116909921290321640L, -2880145864133508542L, 1334009975649890238L, 2608012711638119052L, 6128411473006802146L, 8268148722764581231L, -9160688886553864527L, -7215885187991268811L, -4495734319001033068L, -1973867731355612462L, -1171420211273849373L, 1135362057144423861L, 2597628984639134821L, 3308224258029322869L, 5365058923640841347L, 6679025012923562964L, 8573033837759648693L, -7476448914759557205L, -6327057829258317296L, -5763719355590565569L, -4658551843659510044L, -4116276920077217854L, -3051310485924567259L, 489312712824947311L, 1452737877330783856L, 2861767655752347644L, 3322285676063803686L, 5560940570517711597L, 5996557281743188959L, 7280758554555802590L, 8532644243296465576L, -9096487096722542874L, -7894198246740708037L, -6719396339535248540L, -6333637450476146687L, -4446306890439682159L, -4076793802049405392L, -3345356375505022440L, -2983346525034927856L, -860691631967231958L, 1182934255886127544L, 1847814050463011016L, 2177327727835720531L, 2830643537854262169L, 3796741975233480872L, 4115178125766777443L, 5681478168544905931L, 6601373596472566643L, 7507060721942968483L, 8399075790359081724L, 8693463985226723168L, -8878714635349349518L, -8302665154208450068L, -8016688836872298968L, -6606660893046293015L, -4685533653050689259L, -4147400797238176981L, -3880063495543823972L, -3348786107499101689L, -1523767162380948706L, -757361751448694408L, 500013540394364858L, 748580250866718886L, 1242879168328830382L, 1977374033974150939L, 2944078676154940804L, 3659926193048069267L, 4368137639120453308L, 4836135668995329356L, 5532061633213252278L, 6448918945643986474L, 6902733635092675308L, 7801388544844847127L};

    /* JADX INFO: renamed from: H1 */
    public long f78748H1;

    /* JADX INFO: renamed from: H2 */
    public long f78749H2;

    /* JADX INFO: renamed from: H3 */
    public long f78750H3;

    /* JADX INFO: renamed from: H4 */
    public long f78751H4;

    /* JADX INFO: renamed from: H5 */
    public long f78752H5;

    /* JADX INFO: renamed from: H6 */
    public long f78753H6;

    /* JADX INFO: renamed from: H7 */
    public long f78754H7;

    /* JADX INFO: renamed from: H8 */
    public long f78755H8;

    /* JADX INFO: renamed from: W */
    public long[] f78756W;
    public long byteCount1;
    public long byteCount2;
    public int wOff;
    public byte[] xBuf;
    public int xBufOff;

    /* JADX INFO: renamed from: Ch */
    public final long m86764Ch(long j, long j2, long j3) {
        return ((~j) & j3) ^ (j2 & j);
    }

    public final long Maj(long j, long j2, long j3) {
        return ((j & j3) ^ (j & j2)) ^ (j2 & j3);
    }

    public final long Sigma0(long j) {
        return (j >>> 7) ^ (((j << 63) | (j >>> 1)) ^ ((j << 56) | (j >>> 8)));
    }

    public final long Sigma1(long j) {
        return (j >>> 6) ^ (((j << 45) | (j >>> 19)) ^ ((j << 3) | (j >>> 61)));
    }

    public final long Sum0(long j) {
        return ((j >>> 39) | (j << 25)) ^ (((j << 36) | (j >>> 28)) ^ ((j << 30) | (j >>> 34)));
    }

    public final long Sum1(long j) {
        return ((j >>> 41) | (j << 23)) ^ (((j << 50) | (j >>> 14)) ^ ((j << 46) | (j >>> 18)));
    }

    @Override // org.spongy.crypto.ExtendedDigest
    public int getByteLength() {
        return 128;
    }

    public LongDigest() {
        this.xBuf = new byte[8];
        this.f78756W = new long[80];
        this.xBufOff = 0;
        reset();
    }

    public LongDigest(LongDigest longDigest) {
        this.xBuf = new byte[8];
        this.f78756W = new long[80];
        copyIn(longDigest);
    }

    public void copyIn(LongDigest longDigest) {
        byte[] bArr = longDigest.xBuf;
        System.arraycopy(bArr, 0, this.xBuf, 0, bArr.length);
        this.xBufOff = longDigest.xBufOff;
        this.byteCount1 = longDigest.byteCount1;
        this.byteCount2 = longDigest.byteCount2;
        this.f78748H1 = longDigest.f78748H1;
        this.f78749H2 = longDigest.f78749H2;
        this.f78750H3 = longDigest.f78750H3;
        this.f78751H4 = longDigest.f78751H4;
        this.f78752H5 = longDigest.f78752H5;
        this.f78753H6 = longDigest.f78753H6;
        this.f78754H7 = longDigest.f78754H7;
        this.f78755H8 = longDigest.f78755H8;
        long[] jArr = longDigest.f78756W;
        System.arraycopy(jArr, 0, this.f78756W, 0, jArr.length);
        this.wOff = longDigest.wOff;
    }

    @Override // org.spongy.crypto.Digest
    public void update(byte b) {
        byte[] bArr = this.xBuf;
        int i = this.xBufOff;
        int i2 = i + 1;
        this.xBufOff = i2;
        bArr[i] = b;
        if (i2 == bArr.length) {
            processWord(bArr, 0);
            this.xBufOff = 0;
        }
        this.byteCount1++;
    }

    @Override // org.spongy.crypto.Digest
    public void update(byte[] bArr, int i, int i2) {
        while (this.xBufOff != 0 && i2 > 0) {
            update(bArr[i]);
            i++;
            i2--;
        }
        while (i2 > this.xBuf.length) {
            processWord(bArr, i);
            byte[] bArr2 = this.xBuf;
            i += bArr2.length;
            i2 -= bArr2.length;
            this.byteCount1 += (long) bArr2.length;
        }
        while (i2 > 0) {
            update(bArr[i]);
            i++;
            i2--;
        }
    }

    public void finish() {
        adjustByteCounts();
        long j = this.byteCount1 << 3;
        long j2 = this.byteCount2;
        update((byte) -128);
        while (this.xBufOff != 0) {
            update((byte) 0);
        }
        processLength(j, j2);
        processBlock();
    }

    @Override // org.spongy.crypto.Digest
    public void reset() {
        this.byteCount1 = 0L;
        this.byteCount2 = 0L;
        int i = 0;
        this.xBufOff = 0;
        int i2 = 0;
        while (true) {
            byte[] bArr = this.xBuf;
            if (i2 >= bArr.length) {
                break;
            }
            bArr[i2] = 0;
            i2++;
        }
        this.wOff = 0;
        while (true) {
            long[] jArr = this.f78756W;
            if (i == jArr.length) {
                return;
            }
            jArr[i] = 0;
            i++;
        }
    }

    public void processWord(byte[] bArr, int i) {
        this.f78756W[this.wOff] = Pack.bigEndianToLong(bArr, i);
        int i2 = this.wOff + 1;
        this.wOff = i2;
        if (i2 == 16) {
            processBlock();
        }
    }

    public final void adjustByteCounts() {
        long j = this.byteCount1;
        if (j > 2305843009213693951L) {
            this.byteCount2 += j >>> 61;
            this.byteCount1 = j & 2305843009213693951L;
        }
    }

    public void processLength(long j, long j2) {
        if (this.wOff > 14) {
            processBlock();
        }
        long[] jArr = this.f78756W;
        jArr[14] = j2;
        jArr[15] = j;
    }

    public void processBlock() {
        adjustByteCounts();
        for (int i = 16; i <= 79; i++) {
            long[] jArr = this.f78756W;
            long jSigma1 = Sigma1(jArr[i - 2]);
            long[] jArr2 = this.f78756W;
            jArr[i] = jSigma1 + jArr2[i - 7] + Sigma0(jArr2[i - 15]) + this.f78756W[i - 16];
        }
        long j = this.f78748H1;
        long j2 = this.f78749H2;
        long j3 = this.f78750H3;
        long j4 = this.f78751H4;
        long j5 = this.f78752H5;
        long j6 = this.f78753H6;
        long j7 = this.f78754H7;
        long j8 = j6;
        long j9 = j4;
        int i2 = 0;
        long jSum0 = j2;
        long j10 = j3;
        long j11 = j5;
        int i3 = 0;
        long j12 = this.f78755H8;
        long j13 = j;
        long j14 = j7;
        while (i3 < 10) {
            long j15 = j11;
            long jSum1 = Sum1(j11) + m86764Ch(j11, j8, j14);
            long[] jArr3 = f78747K;
            int i4 = i2 + 1;
            long j16 = j12 + jSum1 + jArr3[i2] + this.f78756W[i2];
            long j17 = j9 + j16;
            long jSum02 = j16 + Sum0(j13) + Maj(j13, jSum0, j10);
            int i5 = i2 + 2;
            long jSum12 = j14 + Sum1(j17) + m86764Ch(j17, j15, j8) + jArr3[i4] + this.f78756W[i4];
            long j18 = j10 + jSum12;
            long jSum03 = jSum12 + Sum0(jSum02) + Maj(jSum02, j13, jSum0);
            int i6 = i2 + 3;
            long jSum13 = j8 + Sum1(j18) + m86764Ch(j18, j17, j15) + jArr3[i5] + this.f78756W[i5];
            long j19 = jSum0 + jSum13;
            long jSum04 = jSum13 + Sum0(jSum03) + Maj(jSum03, jSum02, j13);
            int i7 = i2 + 4;
            long jSum14 = j15 + Sum1(j19) + m86764Ch(j19, j18, j17) + jArr3[i6] + this.f78756W[i6];
            long j20 = j13 + jSum14;
            long jSum05 = jSum14 + Sum0(jSum04) + Maj(jSum04, jSum03, jSum02);
            int i8 = i2 + 5;
            long jSum15 = j17 + Sum1(j20) + m86764Ch(j20, j19, j18) + jArr3[i7] + this.f78756W[i7];
            long j21 = jSum02 + jSum15;
            long jSum06 = jSum15 + Sum0(jSum05) + Maj(jSum05, jSum04, jSum03);
            int i9 = i2 + 6;
            long jSum16 = j18 + Sum1(j21) + m86764Ch(j21, j20, j19) + jArr3[i8] + this.f78756W[i8];
            long j22 = jSum03 + jSum16;
            long jSum07 = jSum16 + Sum0(jSum06) + Maj(jSum06, jSum05, jSum04);
            j14 = j22;
            int i10 = i2 + 7;
            long jSum17 = j19 + Sum1(j22) + m86764Ch(j22, j21, j20) + jArr3[i9] + this.f78756W[i9];
            long j23 = jSum04 + jSum17;
            j8 = j23;
            jSum0 = jSum17 + Sum0(jSum07) + Maj(jSum07, jSum06, jSum05);
            i2 += 8;
            long jSum18 = j20 + Sum1(j23) + m86764Ch(j23, j14, j21) + jArr3[i10] + this.f78756W[i10];
            long jSum08 = jSum18 + Sum0(jSum0) + Maj(jSum0, jSum07, jSum06);
            i3++;
            j11 = jSum05 + jSum18;
            j10 = jSum07;
            j12 = j21;
            j9 = jSum06;
            j13 = jSum08;
        }
        this.f78748H1 += j13;
        this.f78749H2 += jSum0;
        this.f78750H3 += j10;
        this.f78751H4 += j9;
        this.f78752H5 += j11;
        this.f78753H6 += j8;
        this.f78754H7 += j14;
        this.f78755H8 += j12;
        this.wOff = 0;
        for (int i11 = 0; i11 < 16; i11++) {
            this.f78756W[i11] = 0;
        }
    }
}
