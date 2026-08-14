package com.huawei.agconnect.config.p841a;

/* JADX INFO: renamed from: com.huawei.agconnect.config.a.e */
/* JADX INFO: loaded from: classes4.dex */
public class C12438e {

    /* JADX INFO: renamed from: a */
    private static final char[] f52777a = "0123456789ABCDEF".toCharArray();

    /* JADX INFO: renamed from: a */
    public static String m56080a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b : bArr) {
            char[] cArr = f52777a;
            sb.append(cArr[(b >> 4) & 15]);
            sb.append(cArr[b & 15]);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m56081a(String str) {
        return m56082a(str.toCharArray());
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m56082a(char[] cArr) {
        if ((cArr.length & 1) != 0) {
            throw new IllegalArgumentException("Odd number of characters.");
        }
        byte[] bArr = new byte[cArr.length >> 1];
        int i = 0;
        int i2 = 0;
        while (i < cArr.length) {
            int iDigit = Character.digit(cArr[i], 16);
            if (iDigit == -1) {
                throw new IllegalArgumentException("Illegal hexadecimal character at index " + i);
            }
            int i3 = i + 1;
            int iDigit2 = Character.digit(cArr[i3], 16);
            if (iDigit2 == -1) {
                throw new IllegalArgumentException("Illegal hexadecimal character at index " + i3);
            }
            i += 2;
            bArr[i2] = (byte) (((iDigit << 4) | iDigit2) & 255);
            i2++;
        }
        return bArr;
    }
}
