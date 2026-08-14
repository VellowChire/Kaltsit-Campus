package com.smartdigimkt.p1420v0;

import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.smartdigimkt.v0.l */
/* JADX INFO: loaded from: classes6.dex */
public final class C19092l {

    /* JADX INFO: renamed from: a */
    public byte[] f70348a;

    /* JADX INFO: renamed from: b */
    public int f70349b;

    /* JADX INFO: renamed from: c */
    public int f70350c;

    public C19092l() {
    }

    /* JADX INFO: renamed from: a */
    public final void m78010a(byte[] bArr, int i, int i2) {
        System.arraycopy(this.f70348a, this.f70349b, bArr, i, i2);
        this.f70349b += i2;
    }

    /* JADX INFO: renamed from: b */
    public final void m78012b(int i) {
        byte[] bArr = this.f70348a;
        if ((bArr == null ? 0 : bArr.length) < i) {
            bArr = new byte[i];
        }
        this.f70348a = bArr;
        this.f70350c = i;
        this.f70349b = 0;
    }

    /* JADX INFO: renamed from: c */
    public final String m78013c() {
        int i = this.f70350c;
        int i2 = this.f70349b;
        if (i - i2 == 0) {
            return null;
        }
        while (i2 < this.f70350c && this.f70348a[i2] != 0) {
            i2++;
        }
        byte[] bArr = this.f70348a;
        int i3 = this.f70349b;
        String strM78039a = AbstractC19100t.m78039a(bArr, i3, i2 - i3);
        this.f70349b = i2;
        if (i2 < this.f70350c) {
            this.f70349b = i2 + 1;
        }
        return strM78039a;
    }

    /* JADX INFO: renamed from: d */
    public final String m78015d() {
        String str = new String(this.f70348a, this.f70349b, 4, Charset.forName("UTF-8"));
        this.f70349b += 4;
        return str;
    }

    /* JADX INFO: renamed from: e */
    public final int m78016e() {
        byte[] bArr = this.f70348a;
        int i = this.f70349b;
        this.f70349b = i + 1;
        return bArr[i] & 255;
    }

    /* JADX INFO: renamed from: f */
    public final long m78017f() {
        byte[] bArr = this.f70348a;
        int i = this.f70349b;
        int i2 = i + 3;
        long j = ((((long) bArr[i]) & 255) << 24) | ((((long) bArr[i + 1]) & 255) << 16) | ((((long) bArr[i + 2]) & 255) << 8);
        this.f70349b = i + 4;
        return (((long) bArr[i2]) & 255) | j;
    }

    /* JADX INFO: renamed from: g */
    public final int m78018g() {
        byte[] bArr = this.f70348a;
        int i = this.f70349b;
        int i2 = i + 2;
        int i3 = ((bArr[i + 1] & 255) << 8) | ((bArr[i] & 255) << 16);
        this.f70349b = i + 3;
        return (bArr[i2] & 255) | i3;
    }

    /* JADX INFO: renamed from: h */
    public final int m78019h() {
        int iM78008a = m78008a();
        if (iM78008a >= 0) {
            return iM78008a;
        }
        throw new IllegalStateException("Top bit not zero: " + iM78008a);
    }

    /* JADX INFO: renamed from: i */
    public final long m78020i() {
        long jM78011b = m78011b();
        if (jM78011b >= 0) {
            return jM78011b;
        }
        throw new IllegalStateException("Top bit not zero: " + jM78011b);
    }

    /* JADX INFO: renamed from: j */
    public final int m78021j() {
        byte[] bArr = this.f70348a;
        int i = this.f70349b;
        int i2 = i + 1;
        int i3 = (bArr[i] & 255) << 8;
        this.f70349b = i + 2;
        return (bArr[i2] & 255) | i3;
    }

    public C19092l(int i) {
        this.f70348a = new byte[i];
        this.f70350c = i;
    }

    /* JADX INFO: renamed from: a */
    public final int m78008a() {
        byte[] bArr = this.f70348a;
        int i = this.f70349b;
        int i2 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24);
        int i3 = i + 3;
        int i4 = i2 | ((bArr[i + 2] & 255) << 8);
        this.f70349b = i + 4;
        return (bArr[i3] & 255) | i4;
    }

    /* JADX INFO: renamed from: a */
    public final String m78009a(int i) {
        if (i == 0) {
            return "";
        }
        int i2 = this.f70349b;
        int i3 = (i2 + i) - 1;
        String strM78039a = AbstractC19100t.m78039a(this.f70348a, i2, (i3 >= this.f70350c || this.f70348a[i3] != 0) ? i : i - 1);
        this.f70349b += i;
        return strM78039a;
    }

    public C19092l(byte[] bArr) {
        this.f70348a = bArr;
        this.f70350c = bArr.length;
    }

    /* JADX INFO: renamed from: b */
    public final long m78011b() {
        byte[] bArr = this.f70348a;
        int i = this.f70349b;
        int i2 = i + 7;
        long j = ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i + 1]) & 255) << 48) | ((((long) bArr[i + 2]) & 255) << 40) | ((((long) bArr[i + 3]) & 255) << 32) | ((((long) bArr[i + 4]) & 255) << 24) | ((((long) bArr[i + 5]) & 255) << 16) | ((((long) bArr[i + 6]) & 255) << 8);
        this.f70349b = i + 8;
        return (((long) bArr[i2]) & 255) | j;
    }

    public C19092l(int i, byte[] bArr) {
        this.f70348a = bArr;
        this.f70350c = i;
    }

    /* JADX INFO: renamed from: c */
    public final void m78014c(int i) {
        if (i >= 0 && i <= this.f70350c) {
            this.f70349b = i;
            return;
        }
        throw new IllegalArgumentException();
    }
}
