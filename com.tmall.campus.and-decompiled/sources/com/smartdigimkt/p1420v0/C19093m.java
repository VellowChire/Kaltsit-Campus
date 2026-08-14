package com.smartdigimkt.p1420v0;

/* JADX INFO: renamed from: com.smartdigimkt.v0.m */
/* JADX INFO: loaded from: classes6.dex */
public final class C19093m {

    /* JADX INFO: renamed from: a */
    public final byte[] f70351a;

    /* JADX INFO: renamed from: b */
    public final int f70352b;

    /* JADX INFO: renamed from: c */
    public int f70353c;

    /* JADX INFO: renamed from: d */
    public int f70354d = 0;

    public C19093m(byte[] bArr, int i, int i2) {
        this.f70351a = bArr;
        this.f70353c = i;
        this.f70352b = i2;
        m78023a();
    }

    /* JADX INFO: renamed from: a */
    public final int m78022a(int i) {
        int i2;
        this.f70354d += i;
        int i3 = 0;
        while (true) {
            i2 = this.f70354d;
            if (i2 <= 8) {
                break;
            }
            int i4 = i2 - 8;
            this.f70354d = i4;
            byte[] bArr = this.f70351a;
            int i5 = this.f70353c;
            i3 |= (bArr[i5] & 255) << i4;
            if (!m78025b(i5 + 1)) {
                i = 1;
            }
            this.f70353c = i5 + i;
        }
        byte[] bArr2 = this.f70351a;
        int i6 = this.f70353c;
        int i7 = ((-1) >>> (32 - i)) & (i3 | ((bArr2[i6] & 255) >> (8 - i2)));
        if (i2 == 8) {
            this.f70354d = 0;
            this.f70353c = i6 + (m78025b(i6 + 1) ? 2 : 1);
        }
        m78023a();
        return i7;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m78024b() {
        boolean z = (this.f70351a[this.f70353c] & (128 >> this.f70354d)) != 0;
        m78028d();
        return z;
    }

    /* JADX INFO: renamed from: c */
    public final void m78027c(int i) {
        int i2 = this.f70353c;
        int i3 = i / 8;
        int i4 = i2 + i3;
        this.f70353c = i4;
        int i5 = (i - (i3 * 8)) + this.f70354d;
        this.f70354d = i5;
        if (i5 > 7) {
            this.f70353c = i4 + 1;
            this.f70354d = i5 - 8;
        }
        while (true) {
            int i6 = i2 + 1;
            if (i6 > this.f70353c) {
                m78023a();
                return;
            } else if (m78025b(i6)) {
                this.f70353c++;
                i2 += 3;
            } else {
                i2 = i6;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m78028d() {
        int i = this.f70354d + 1;
        this.f70354d = i;
        if (i == 8) {
            this.f70354d = 0;
            int i2 = this.f70353c;
            this.f70353c = i2 + (m78025b(i2 + 1) ? 2 : 1);
        }
        m78023a();
    }

    /* JADX INFO: renamed from: b */
    public final boolean m78025b(int i) {
        if (2 <= i && i < this.f70352b) {
            byte[] bArr = this.f70351a;
            if (bArr[i] == 3 && bArr[i - 2] == 0 && bArr[i - 1] == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final void m78023a() {
        int i = this.f70353c;
        if (i >= 0) {
            int i2 = this.f70352b;
            if (i < i2) {
                return;
            }
            if (i == i2 && this.f70354d == 0) {
                return;
            }
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: c */
    public final int m78026c() {
        int i = 0;
        while (!m78024b()) {
            i++;
        }
        return ((1 << i) - 1) + (i > 0 ? m78022a(i) : 0);
    }
}
