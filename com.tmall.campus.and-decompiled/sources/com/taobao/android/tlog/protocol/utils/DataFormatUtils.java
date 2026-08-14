package com.taobao.android.tlog.protocol.utils;

/* JADX INFO: loaded from: classes6.dex */
public class DataFormatUtils {
    public static final byte BYTES_COUNT_INT = 4;

    public static byte[] int2Bytes(int i) {
        return new byte[]{(byte) i, (byte) (i >> 8), (byte) (i >> 16), (byte) (i >> 24)};
    }

    public static byte[] merge(byte[]... bArr) {
        int length = 0;
        for (byte[] bArr2 : bArr) {
            length += bArr2.length;
        }
        byte[] bArr3 = new byte[length];
        int length2 = 0;
        for (int i = 0; i < bArr.length; i++) {
            byte[] bArr4 = bArr[i];
            System.arraycopy(bArr4, 0, bArr3, length2, bArr4.length);
            length2 += bArr[i].length;
        }
        return bArr3;
    }
}
