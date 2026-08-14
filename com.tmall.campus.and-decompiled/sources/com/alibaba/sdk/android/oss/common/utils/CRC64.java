package com.alibaba.sdk.android.oss.common.utils;

import java.lang.reflect.Array;
import java.util.zip.Checksum;

/* JADX INFO: loaded from: classes2.dex */
public class CRC64 implements Checksum {
    public static final long[][] table = (long[][]) Array.newInstance((Class<?>) Long.TYPE, 8, 256);
    public long value = 0;

    static {
        for (int i = 0; i < 256; i++) {
            long j = i;
            for (int i2 = 0; i2 < 8; i2++) {
                j = (j & 1) == 1 ? (j >>> 1) ^ (-3932672073523589310L) : j >>> 1;
            }
            table[0][i] = j;
        }
        for (int i3 = 0; i3 < 256; i3++) {
            long j2 = table[0][i3];
            for (int i4 = 1; i4 < 8; i4++) {
                long[][] jArr = table;
                j2 = (j2 >>> 8) ^ jArr[0][(int) (255 & j2)];
                jArr[i4][i3] = j2;
            }
        }
    }

    @Override // java.util.zip.Checksum
    public long getValue() {
        return this.value;
    }

    @Override // java.util.zip.Checksum
    public void reset() {
        this.value = 0L;
    }

    @Override // java.util.zip.Checksum
    public void update(int i) {
        update(new byte[]{(byte) (i & 255)}, 1);
    }

    public void update(byte[] bArr, int i) {
        update(bArr, 0, i);
    }

    @Override // java.util.zip.Checksum
    public void update(byte[] bArr, int i, int i2) {
        this.value = ~this.value;
        int i3 = i;
        int i4 = i2;
        while (i4 >= 8) {
            long[][] jArr = table;
            long[] jArr2 = jArr[7];
            long j = this.value;
            this.value = ((((((jArr[6][(int) (((long) (bArr[i3 + 1] & 255)) ^ ((j >>> 8) & 255))] ^ jArr2[(int) ((j & 255) ^ ((long) (bArr[i3] & 255)))]) ^ jArr[5][(int) (((j >>> 16) & 255) ^ ((long) (bArr[i3 + 2] & 255)))]) ^ jArr[4][(int) (((j >>> 24) & 255) ^ ((long) (bArr[i3 + 3] & 255)))]) ^ jArr[3][(int) (((j >>> 32) & 255) ^ ((long) (bArr[i3 + 4] & 255)))]) ^ jArr[2][(int) (((j >>> 40) & 255) ^ ((long) (bArr[i3 + 5] & 255)))]) ^ jArr[1][(int) ((255 & (j >>> 48)) ^ ((long) (bArr[i3 + 6] & 255)))]) ^ jArr[0][(int) ((j >>> 56) ^ ((long) (bArr[i3 + 7] & 255)))];
            i3 += 8;
            i4 -= 8;
        }
        while (i4 > 0) {
            long[] jArr3 = table[0];
            long j2 = this.value;
            this.value = (j2 >>> 8) ^ jArr3[(int) ((((long) bArr[i3]) ^ j2) & 255)];
            i3++;
            i4--;
        }
        this.value = ~this.value;
    }
}
