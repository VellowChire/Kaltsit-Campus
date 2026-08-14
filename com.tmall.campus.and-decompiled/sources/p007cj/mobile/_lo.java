package p007cj.mobile;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class _lo extends InputStream {

    /* JADX INFO: renamed from: _a */
    public volatile InputStream f1804_a;

    /* JADX INFO: renamed from: _c */
    public int f1806_c;

    /* JADX INFO: renamed from: _d */
    public int f1807_d;

    /* JADX INFO: renamed from: _f */
    public int f1809_f;

    /* JADX INFO: renamed from: _e */
    public int f1808_e = -1;

    /* JADX INFO: renamed from: _b */
    public volatile byte[] f1805_b = _ay.m428_a();

    public _lo(InputStream inputStream) {
        this.f1804_a = inputStream;
    }

    /* JADX INFO: renamed from: _c */
    public final void m896_c() throws IOException {
        byte[] bArr = this.f1805_b;
        int i = this.f1808_e;
        if (i >= 0) {
            int i2 = this.f1807_d;
            if (i2 >= bArr.length) {
                if (i > 0) {
                    int i3 = i2 - i;
                    System.arraycopy(bArr, i, bArr, 0, i3);
                    this.f1807_d = i3;
                    this.f1808_e = 0;
                } else {
                    int length = bArr.length;
                    int i4 = this.f1809_f;
                    if (length >= i4) {
                        this.f1808_e = -1;
                        this.f1807_d = 0;
                    } else {
                        if (bArr.length >= 2147483639) {
                            throw new OutOfMemoryError("Required array size too large");
                        }
                        int i5 = i2 <= 2147483639 - i2 ? i2 * 2 : 2147483639;
                        if (i5 <= i4) {
                            i4 = i5;
                        }
                        byte[] bArrM429_a = _ay.m429_a(i4);
                        System.arraycopy(bArr, 0, bArrM429_a, 0, this.f1807_d);
                        _ay.m427_a(bArr);
                        this.f1805_b = bArrM429_a;
                        bArr = bArrM429_a;
                    }
                }
            }
        } else {
            this.f1807_d = 0;
        }
        this.f1806_c = this.f1807_d;
        InputStream inputStream = this.f1804_a;
        int i6 = this.f1807_d;
        int i7 = inputStream.read(bArr, i6, bArr.length - i6);
        if (i7 > 0) {
            this.f1806_c = i7 + this.f1807_d;
        }
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        int i = this.f1806_c - this.f1807_d;
        int iAvailable = this.f1804_a.available();
        if (i > Integer.MAX_VALUE - iAvailable) {
            return Integer.MAX_VALUE;
        }
        return i + iAvailable;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f1804_a != null) {
            this.f1804_a.close();
            this.f1804_a = null;
        }
        if (this.f1805_b != null) {
            _ay.m427_a(this.f1805_b);
            this.f1805_b = null;
        }
    }

    @Override // java.io.InputStream
    public final void mark(int i) {
        this.f1809_f = i;
        this.f1808_e = this.f1807_d;
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return true;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (this.f1807_d >= this.f1806_c) {
            m896_c();
            if (this.f1807_d >= this.f1806_c) {
                return -1;
            }
        }
        byte[] bArr = this.f1805_b;
        int i = this.f1807_d;
        this.f1807_d = i + 1;
        return bArr[i] & 255;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035 A[PHI: r3
  0x0035: PHI (r3v2 int) = (r3v1 int), (r3v7 int) binds: [B:8:0x0017, B:15:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // java.io.InputStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        int i4 = i + i2;
        if ((i | i2 | i4 | (bArr.length - i4)) < 0) {
            throw new IndexOutOfBoundsException();
        }
        int i5 = 0;
        if (i2 == 0) {
            return 0;
        }
        while (true) {
            int i6 = i + i5;
            int i7 = i2 - i5;
            int i8 = this.f1806_c - this.f1807_d;
            if (i8 > 0) {
                int iMin = Math.min(i8, i7);
                System.arraycopy(this.f1805_b, this.f1807_d, bArr, i6, iMin);
                this.f1807_d += iMin;
                i3 = iMin;
            } else if (i7 < this.f1805_b.length || this.f1808_e >= 0) {
                m896_c();
                i8 = this.f1806_c - this.f1807_d;
                if (i8 <= 0) {
                    i3 = -1;
                }
            } else {
                i3 = this.f1804_a.read(bArr, i6, i7);
            }
            if (i3 <= 0) {
                return i5 == 0 ? i3 : i5;
            }
            i5 += i3;
            if (i5 >= i2) {
                return i5;
            }
            InputStream inputStream = this.f1804_a;
            if (inputStream != null && inputStream.available() <= 0) {
                return i5;
            }
        }
    }

    @Override // java.io.InputStream
    public final void reset() throws IOException {
        int i = this.f1808_e;
        if (i < 0) {
            throw new IOException("Resetting to invalid mark");
        }
        this.f1807_d = i;
    }

    @Override // java.io.InputStream
    public final long skip(long j) throws IOException {
        if (j <= 0) {
            return 0L;
        }
        long j2 = this.f1806_c - this.f1807_d;
        if (j2 <= 0) {
            if (this.f1808_e < 0) {
                return this.f1804_a.skip(j);
            }
            m896_c();
            j2 = this.f1806_c - this.f1807_d;
            if (j2 <= 0) {
                return 0L;
            }
        }
        long jMin = Math.min(j2, j);
        this.f1807_d = (int) (((long) this.f1807_d) + jMin);
        return jMin;
    }
}
