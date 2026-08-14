package com.p1450ta.utdid2.android.utils;

/* JADX INFO: loaded from: classes6.dex */
public class IntUtils {
    public static byte[] getBytes(int i) {
        return new byte[]{(byte) ((i >> 24) % 256), (byte) ((i >> 16) % 256), (byte) ((i >> 8) % 256), (byte) (i % 256)};
    }

    public static byte[] getBytes(byte[] bArr, int i) {
        if (bArr.length != 4) {
            return null;
        }
        bArr[3] = (byte) (i % 256);
        bArr[2] = (byte) ((i >> 8) % 256);
        bArr[1] = (byte) ((i >> 16) % 256);
        bArr[0] = (byte) ((i >> 24) % 256);
        return bArr;
    }
}
