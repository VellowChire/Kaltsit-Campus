package com.smartdigimkt.p1395r0;

import com.smartdigimkt.p1315e0.C17775s;
import com.smartdigimkt.p1346j0.C18102m;

/* JADX INFO: renamed from: com.smartdigimkt.r0.b0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C18537b0 {

    /* JADX INFO: renamed from: i */
    public int f68393i;

    /* JADX INFO: renamed from: j */
    public int f68394j;

    /* JADX INFO: renamed from: k */
    public int f68395k;

    /* JADX INFO: renamed from: l */
    public int f68396l;

    /* JADX INFO: renamed from: q */
    public C17775s f68401q;

    /* JADX INFO: renamed from: a */
    public int f68385a = 1000;

    /* JADX INFO: renamed from: b */
    public int[] f68386b = new int[1000];

    /* JADX INFO: renamed from: c */
    public long[] f68387c = new long[1000];

    /* JADX INFO: renamed from: f */
    public long[] f68390f = new long[1000];

    /* JADX INFO: renamed from: e */
    public int[] f68389e = new int[1000];

    /* JADX INFO: renamed from: d */
    public int[] f68388d = new int[1000];

    /* JADX INFO: renamed from: g */
    public C18102m[] f68391g = new C18102m[1000];

    /* JADX INFO: renamed from: h */
    public C17775s[] f68392h = new C17775s[1000];

    /* JADX INFO: renamed from: m */
    public long f68397m = Long.MIN_VALUE;

    /* JADX INFO: renamed from: n */
    public long f68398n = Long.MIN_VALUE;

    /* JADX INFO: renamed from: p */
    public boolean f68400p = true;

    /* JADX INFO: renamed from: o */
    public boolean f68399o = true;

    /* JADX INFO: renamed from: a */
    public final synchronized boolean m77518a() {
        return this.f68396l != this.f68393i;
    }

    /* JADX INFO: renamed from: b */
    public final long m77519b(int i) {
        long jMax = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int iM77520c = m77520c(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            jMax = Math.max(jMax, this.f68390f[iM77520c]);
            if ((this.f68389e[iM77520c] & 1) != 0) {
                break;
            }
            iM77520c--;
            if (iM77520c == -1) {
                iM77520c = this.f68385a - 1;
            }
        }
        return jMax;
    }

    /* JADX INFO: renamed from: c */
    public final int m77520c(int i) {
        int i2 = this.f68395k + i;
        int i3 = this.f68385a;
        return i2 < i3 ? i2 : i2 - i3;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m77517a(long j, int i, long j2, int i2, C18102m c18102m) {
        try {
            if (this.f68399o) {
                if ((i & 1) == 0) {
                    return;
                } else {
                    this.f68399o = false;
                }
            }
            if (!(!this.f68400p)) {
                throw new IllegalStateException();
            }
            m77516a(j);
            int iM77520c = m77520c(this.f68393i);
            this.f68390f[iM77520c] = j;
            long[] jArr = this.f68387c;
            jArr[iM77520c] = j2;
            this.f68388d[iM77520c] = i2;
            this.f68389e[iM77520c] = i;
            this.f68391g[iM77520c] = c18102m;
            this.f68392h[iM77520c] = this.f68401q;
            this.f68386b[iM77520c] = 0;
            int i3 = this.f68393i + 1;
            this.f68393i = i3;
            int i4 = this.f68385a;
            if (i3 == i4) {
                int i5 = i4 + 1000;
                int[] iArr = new int[i5];
                long[] jArr2 = new long[i5];
                long[] jArr3 = new long[i5];
                int[] iArr2 = new int[i5];
                int[] iArr3 = new int[i5];
                C18102m[] c18102mArr = new C18102m[i5];
                C17775s[] c17775sArr = new C17775s[i5];
                int i6 = this.f68395k;
                int i7 = i4 - i6;
                System.arraycopy(jArr, i6, jArr2, 0, i7);
                System.arraycopy(this.f68390f, this.f68395k, jArr3, 0, i7);
                System.arraycopy(this.f68389e, this.f68395k, iArr2, 0, i7);
                System.arraycopy(this.f68388d, this.f68395k, iArr3, 0, i7);
                System.arraycopy(this.f68391g, this.f68395k, c18102mArr, 0, i7);
                System.arraycopy(this.f68392h, this.f68395k, c17775sArr, 0, i7);
                System.arraycopy(this.f68386b, this.f68395k, iArr, 0, i7);
                int i8 = this.f68395k;
                System.arraycopy(this.f68387c, 0, jArr2, i7, i8);
                System.arraycopy(this.f68390f, 0, jArr3, i7, i8);
                System.arraycopy(this.f68389e, 0, iArr2, i7, i8);
                System.arraycopy(this.f68388d, 0, iArr3, i7, i8);
                System.arraycopy(this.f68391g, 0, c18102mArr, i7, i8);
                System.arraycopy(this.f68392h, 0, c17775sArr, i7, i8);
                System.arraycopy(this.f68386b, 0, iArr, i7, i8);
                this.f68387c = jArr2;
                this.f68390f = jArr3;
                this.f68389e = iArr2;
                this.f68388d = iArr3;
                this.f68391g = c18102mArr;
                this.f68392h = c17775sArr;
                this.f68386b = iArr;
                this.f68395k = 0;
                this.f68393i = this.f68385a;
                this.f68385a = i5;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m77516a(long j) {
        this.f68398n = Math.max(this.f68398n, j);
    }

    /* JADX INFO: renamed from: a */
    public final int m77514a(int i, int i2, long j, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2 && this.f68390f[i] <= j; i4++) {
            if (!z || (this.f68389e[i] & 1) != 0) {
                i3 = i4;
            }
            i++;
            if (i == this.f68385a) {
                i = 0;
            }
        }
        return i3;
    }

    /* JADX INFO: renamed from: a */
    public final long m77515a(int i) {
        this.f68397m = Math.max(this.f68397m, m77519b(i));
        int i2 = this.f68393i - i;
        this.f68393i = i2;
        this.f68394j += i;
        int i3 = this.f68395k + i;
        this.f68395k = i3;
        int i4 = this.f68385a;
        if (i3 >= i4) {
            this.f68395k = i3 - i4;
        }
        int i5 = this.f68396l - i;
        this.f68396l = i5;
        if (i5 < 0) {
            this.f68396l = 0;
        }
        if (i2 == 0) {
            int i6 = this.f68395k;
            if (i6 != 0) {
                i4 = i6;
            }
            int i7 = i4 - 1;
            return this.f68387c[i7] + ((long) this.f68388d[i7]);
        }
        return this.f68387c[this.f68395k];
    }
}
