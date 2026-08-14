package com.xiaomi.push;

/* JADX INFO: renamed from: com.xiaomi.push.ad */
/* JADX INFO: loaded from: classes8.dex */
public class C24167ad {
    /* JADX INFO: renamed from: a */
    public static int m84019a(byte[] bArr) {
        if (bArr.length != 4) {
            throw new IllegalArgumentException("the length of bytes must be 4");
        }
        return (bArr[3] & 255) | ((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m84020a(int i) {
        return new byte[]{(byte) (i >> 24), (byte) (i >> 16), (byte) (i >> 8), (byte) i};
    }
}
