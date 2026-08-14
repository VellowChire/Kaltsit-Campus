package com.smartdigimkt.p1420v0;

/* JADX INFO: renamed from: com.smartdigimkt.v0.k */
/* JADX INFO: loaded from: classes6.dex */
public final class C19091k {

    /* JADX INFO: renamed from: a */
    public byte[] f70344a;

    /* JADX INFO: renamed from: b */
    public int f70345b;

    /* JADX INFO: renamed from: c */
    public int f70346c;

    /* JADX INFO: renamed from: d */
    public int f70347d;

    public C19091k() {
    }

    /* JADX INFO: renamed from: a */
    public final int m78007a(int i) {
        int i2;
        int i3;
        if (i == 0) {
            return 0;
        }
        this.f70346c += i;
        int i4 = 0;
        while (true) {
            i2 = this.f70346c;
            if (i2 <= 8) {
                break;
            }
            int i5 = i2 - 8;
            this.f70346c = i5;
            byte[] bArr = this.f70344a;
            int i6 = this.f70345b;
            this.f70345b = i6 + 1;
            i4 |= (bArr[i6] & 255) << i5;
        }
        byte[] bArr2 = this.f70344a;
        int i7 = this.f70345b;
        int i8 = ((-1) >>> (32 - i)) & (i4 | ((bArr2[i7] & 255) >> (8 - i2)));
        if (i2 == 8) {
            this.f70346c = 0;
            this.f70345b = i7 + 1;
        }
        int i9 = this.f70345b;
        if (i9 < 0 || (i9 >= (i3 = this.f70347d) && !(i9 == i3 && this.f70346c == 0))) {
            throw new IllegalStateException();
        }
        return i8;
    }

    public C19091k(byte[] bArr) {
        int length = bArr.length;
        this.f70344a = bArr;
        this.f70347d = length;
    }
}
