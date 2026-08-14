package com.amap.api.col.p0933l;

/* JADX INFO: renamed from: com.amap.api.col.3l.kx */
/* JADX INFO: compiled from: DataTypeUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4097kx {
    /* JADX INFO: renamed from: a */
    public static byte[] m5436a(long j) {
        byte[] bArr = new byte[6];
        for (int i = 0; i < 6; i++) {
            bArr[i] = (byte) ((j >> ((5 - i) * 8)) & 255);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: a */
    public static String m5435a(byte[] bArr, String str) {
        StringBuilder sb = new StringBuilder();
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        for (int i = 0; i < bArr.length; i++) {
            String hexString = Integer.toHexString(bArr[i] & 255);
            if (hexString.length() < 2) {
                sb.append("0");
            }
            sb.append(hexString);
            if (str.length() > 0 && i < bArr.length - 1) {
                sb.append(str);
            }
        }
        return sb.toString();
    }
}
