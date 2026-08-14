package com.xiaomi.push;

/* JADX INFO: renamed from: com.xiaomi.push.a */
/* JADX INFO: loaded from: classes8.dex */
public final class C24163a {

    /* JADX INFO: renamed from: a */
    public static final C24163a f76036a = new C24163a(new byte[0]);

    /* JADX INFO: renamed from: a */
    public volatile int f76037a = 0;

    /* JADX INFO: renamed from: a */
    public final byte[] f76038a;

    public C24163a(byte[] bArr) {
        this.f76038a = bArr;
    }

    /* JADX INFO: renamed from: a */
    public static C24163a m84006a(byte[] bArr) {
        return m84007a(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: a */
    public static C24163a m84007a(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return new C24163a(bArr2);
    }

    /* JADX INFO: renamed from: a */
    public int m84008a() {
        return this.f76038a.length;
    }

    /* JADX INFO: renamed from: a */
    public byte[] m84009a() {
        byte[] bArr = this.f76038a;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C24163a)) {
            return false;
        }
        byte[] bArr = this.f76038a;
        int length = bArr.length;
        byte[] bArr2 = ((C24163a) obj).f76038a;
        if (length != bArr2.length) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        int i = this.f76037a;
        if (i == 0) {
            byte[] bArr = this.f76038a;
            int length = bArr.length;
            for (byte b : bArr) {
                length = (length * 31) + b;
            }
            i = length == 0 ? 1 : length;
            this.f76037a = i;
        }
        return i;
    }
}
