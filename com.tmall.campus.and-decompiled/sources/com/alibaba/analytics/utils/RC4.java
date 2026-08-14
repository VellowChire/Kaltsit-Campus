package com.alibaba.analytics.utils;

/* JADX INFO: loaded from: classes2.dex */
public class RC4 {

    public static class RC4Key {
        public int[] state;

        /* JADX INFO: renamed from: x */
        public int f4338x;

        /* JADX INFO: renamed from: y */
        public int f4339y;

        public RC4Key() {
            this.state = new int[256];
        }
    }

    public static byte[] rc4(byte[] bArr) {
        return rc4(bArr, "QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn3j5JELI8H6wtACbUnZ5cc3aYTsTRbmkAkRJeYbtx92LPBWm7nBO9UIl7y5i5MQNmUZNf5QENurR5tGyo7yJ2G0MBjWvy6iAtlAbacKP0SwOUeUWx5dsBdyhxa7Id1APtybSdDgicBDuNjI0mlZFUzZSS9dmN8lBD0WTVOMz0pRZbR3cysomRXOO1ghqjJdTcyDIxzpNAEszN8RMGjrzyU7Hjbmwi6YNK");
    }

    public static byte[] rc4(byte[] bArr, String str) {
        RC4Key rC4KeyPrepareKey;
        if (bArr == null || str == null || (rC4KeyPrepareKey = prepareKey(str)) == null) {
            return null;
        }
        return doRc4(bArr, rC4KeyPrepareKey);
    }

    public static RC4Key prepareKey(String str) {
        if (str == null) {
            return null;
        }
        RC4Key rC4Key = new RC4Key();
        for (int i = 0; i < 256; i++) {
            rC4Key.state[i] = i;
        }
        rC4Key.f4338x = 0;
        rC4Key.f4339y = 0;
        int length = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 256; i3++) {
            try {
                char cCharAt = str.charAt(length);
                int[] iArr = rC4Key.state;
                int i4 = iArr[i3];
                i2 = ((cCharAt + i4) + i2) % 256;
                iArr[i3] = iArr[i2];
                iArr[i2] = i4;
                length = (length + 1) % str.length();
            } catch (Exception unused) {
                return null;
            }
        }
        return rC4Key;
    }

    public static byte[] doRc4(byte[] bArr, RC4Key rC4Key) {
        if (bArr == null || rC4Key == null) {
            return null;
        }
        int i = rC4Key.f4338x;
        int i2 = rC4Key.f4339y;
        for (int i3 = 0; i3 < bArr.length; i3++) {
            i = (i + 1) % 256;
            int[] iArr = rC4Key.state;
            int i4 = iArr[i];
            i2 = (i2 + i4) % 256;
            iArr[i] = iArr[i2];
            iArr[i2] = i4;
            int i5 = (iArr[i] + i4) % 256;
            bArr[i3] = (byte) (iArr[i5] ^ bArr[i3]);
        }
        rC4Key.f4338x = i;
        rC4Key.f4339y = i2;
        return bArr;
    }
}
