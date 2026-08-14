package com.alipay.sdk.p048m.p072l0;

/* JADX INFO: renamed from: com.alipay.sdk.m.l0.e */
/* JADX INFO: loaded from: classes2.dex */
public class C3728e {

    /* JADX INFO: renamed from: com.alipay.sdk.m.l0.e$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public int[] f5254a;

        /* JADX INFO: renamed from: b */
        public int f5255b;

        /* JADX INFO: renamed from: c */
        public int f5256c;

        public b() {
            this.f5254a = new int[256];
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m2670a(byte[] bArr) {
        b bVarM2669a;
        if (bArr == null || (bVarM2669a = m2669a("QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn3j5JELI8H6wtACbUnZ5cc3aYTsTRbmkAkRJeYbtx92LPBWm7nBO9UIl7y5i5MQNmUZNf5QENurR5tGyo7yJ2G0MBjWvy6iAtlAbacKP0SwOUeUWx5dsBdyhxa7Id1APtybSdDgicBDuNjI0mlZFUzZSS9dmN8lBD0WTVOMz0pRZbR3cysomRXOO1ghqjJdTcyDIxzpNAEszN8RMGjrzyU7Hjbmwi6YNK")) == null) {
            return null;
        }
        return m2671a(bArr, bVarM2669a);
    }

    /* JADX INFO: renamed from: a */
    public static b m2669a(String str) {
        if (str == null) {
            return null;
        }
        b bVar = new b();
        for (int i = 0; i < 256; i++) {
            bVar.f5254a[i] = i;
        }
        bVar.f5255b = 0;
        bVar.f5256c = 0;
        int length = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 256; i3++) {
            try {
                char cCharAt = str.charAt(length);
                int[] iArr = bVar.f5254a;
                int i4 = iArr[i3];
                i2 = ((cCharAt + i4) + i2) % 256;
                iArr[i3] = iArr[i2];
                iArr[i2] = i4;
                length = (length + 1) % str.length();
            } catch (Exception unused) {
                return null;
            }
        }
        return bVar;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m2671a(byte[] bArr, b bVar) {
        if (bArr == null || bVar == null) {
            return null;
        }
        int i = bVar.f5255b;
        int i2 = bVar.f5256c;
        for (int i3 = 0; i3 < bArr.length; i3++) {
            i = (i + 1) % 256;
            int[] iArr = bVar.f5254a;
            int i4 = iArr[i];
            i2 = (i2 + i4) % 256;
            iArr[i] = iArr[i2];
            iArr[i2] = i4;
            int i5 = (iArr[i] + i4) % 256;
            bArr[i3] = (byte) (iArr[i5] ^ bArr[i3]);
        }
        bVar.f5255b = i;
        bVar.f5256c = i2;
        return bArr;
    }
}
