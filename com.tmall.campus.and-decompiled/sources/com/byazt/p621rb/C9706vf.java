package com.byazt.p621rb;

import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import java.io.EOFException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.byazt.rb.vf */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1921, 16})
public final class C9706vf implements InterfaceC9699a, InterfaceC9705t, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: t */
    public static final byte[] f43594t = {48, DXNanoExpressionOPCode.OP_LOAD, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, DXNanoExpressionOPCode.MAX_COUNT, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* JADX INFO: renamed from: a */
    public long f43595a;

    /* JADX INFO: renamed from: vf */
    public C9707w f43596vf;

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
    }

    @Override // java.io.Flushable
    public void flush() {
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m46556vf() {
        return this.f43595a == 0;
    }

    /* JADX INFO: renamed from: a */
    public byte m46540a() {
        long j = this.f43595a;
        if (j == 0) {
            throw new IllegalStateException("size == 0");
        }
        C9707w c9707w = this.f43596vf;
        int i = c9707w.f43597a;
        int i2 = c9707w.f43601t;
        int i3 = i + 1;
        byte b = c9707w.f43602vf[i];
        this.f43595a = j - 1;
        if (i3 == i2) {
            this.f43596vf = c9707w.m46558a();
            C9704mj.m46539vf(c9707w);
        } else {
            c9707w.f43597a = i3;
        }
        return b;
    }

    /* JADX INFO: renamed from: t */
    public String m46548t() {
        try {
            return m46554vf(this.f43595a, C9701fo.f43590vf);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public String m46554vf(long j, Charset charset) throws EOFException {
        C9701fo.m46535vf(this.f43595a, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
        }
        if (j == 0) {
            return "";
        }
        C9707w c9707w = this.f43596vf;
        int i = c9707w.f43597a;
        if (((long) i) + j > c9707w.f43601t) {
            return new String(m46557vf(j), charset);
        }
        String str = new String(c9707w.f43602vf, i, (int) j, charset);
        int i2 = (int) (((long) c9707w.f43597a) + j);
        c9707w.f43597a = i2;
        this.f43595a -= j;
        if (i2 == c9707w.f43601t) {
            this.f43596vf = c9707w.m46558a();
            C9704mj.m46539vf(c9707w);
        }
        return str;
    }

    /* JADX INFO: renamed from: vf */
    public byte[] m46557vf(long j) throws EOFException {
        C9701fo.m46535vf(this.f43595a, 0L, j);
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
        }
        byte[] bArr = new byte[(int) j];
        m46555vf(bArr);
        return bArr;
    }

    /* JADX INFO: renamed from: vf */
    public void m46555vf(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int iM46549vf = m46549vf(bArr, i, bArr.length - i);
            if (iM46549vf == -1) {
                throw new EOFException();
            }
            i += iM46549vf;
        }
    }

    /* JADX INFO: renamed from: vf */
    public int m46549vf(byte[] bArr, int i, int i2) {
        C9701fo.m46535vf(bArr.length, i, i2);
        C9707w c9707w = this.f43596vf;
        if (c9707w == null) {
            return -1;
        }
        int iMin = Math.min(i2, c9707w.f43601t - c9707w.f43597a);
        System.arraycopy(c9707w.f43602vf, c9707w.f43597a, bArr, i, iMin);
        int i3 = c9707w.f43597a + iMin;
        c9707w.f43597a = i3;
        this.f43595a -= (long) iMin;
        if (i3 == c9707w.f43601t) {
            this.f43596vf = c9707w.m46558a();
            C9704mj.m46539vf(c9707w);
        }
        return iMin;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        C9707w c9707w = this.f43596vf;
        if (c9707w == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), c9707w.f43601t - c9707w.f43597a);
        byteBuffer.put(c9707w.f43602vf, c9707w.f43597a, iMin);
        int i = c9707w.f43597a + iMin;
        c9707w.f43597a = i;
        this.f43595a -= (long) iMin;
        if (i == c9707w.f43601t) {
            this.f43596vf = c9707w.m46558a();
            C9704mj.m46539vf(c9707w);
        }
        return iMin;
    }

    /* JADX INFO: renamed from: vf */
    public C9706vf m46551vf(String str) {
        return m46552vf(str, 0, str.length());
    }

    /* JADX INFO: renamed from: vf */
    public C9706vf m46552vf(String str, int i, int i2) {
        char cCharAt;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0: ".concat(String.valueOf(i)));
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        }
        while (i < i2) {
            char cCharAt2 = str.charAt(i);
            if (cCharAt2 < 128) {
                C9707w c9707wM46547t = m46547t(1);
                byte[] bArr = c9707wM46547t.f43602vf;
                int i3 = c9707wM46547t.f43601t - i;
                int iMin = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) cCharAt2;
                while (true) {
                    i = i4;
                    if (i >= iMin || (cCharAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) cCharAt;
                }
                int i5 = c9707wM46547t.f43601t;
                int i6 = (i3 + i) - i5;
                c9707wM46547t.f43601t = i5 + i6;
                this.f43595a += (long) i6;
            } else {
                if (cCharAt2 < 2048) {
                    m46541a((cCharAt2 >> 6) | 192);
                    m46541a((cCharAt2 & '?') | 128);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    m46541a((cCharAt2 >> '\f') | 224);
                    m46541a(((cCharAt2 >> 6) & 63) | 128);
                    m46541a((cCharAt2 & '?') | 128);
                } else {
                    int i7 = i + 1;
                    char cCharAt3 = i7 < i2 ? str.charAt(i7) : (char) 0;
                    if (cCharAt2 > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                        m46541a(63);
                        i = i7;
                    } else {
                        int i8 = (((cCharAt2 & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                        m46541a((i8 >> 18) | 240);
                        m46541a(((i8 >> 12) & 63) | 128);
                        m46541a(((i8 >> 6) & 63) | 128);
                        m46541a((i8 & 63) | 128);
                        i += 2;
                    }
                }
                i++;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C9706vf m46550vf(int i) {
        if (i < 128) {
            m46541a(i);
        } else if (i < 2048) {
            m46541a((i >> 6) | 192);
            m46541a((i & 63) | 128);
        } else if (i < 65536) {
            if (i >= 55296 && i <= 57343) {
                m46541a(63);
            } else {
                m46541a((i >> 12) | 224);
                m46541a(((i >> 6) & 63) | 128);
                m46541a((i & 63) | 128);
            }
        } else if (i <= 1114111) {
            m46541a((i >> 18) | 240);
            m46541a(((i >> 12) & 63) | 128);
            m46541a(((i >> 6) & 63) | 128);
            m46541a((i & 63) | 128);
        } else {
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
        }
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C9706vf m46553vf(String str, int i, int i2, Charset charset) {
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalAccessError("beginIndex < 0: ".concat(String.valueOf(i)));
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        }
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (charset.equals(C9701fo.f43590vf)) {
            return m46552vf(str, i, i2);
        }
        byte[] bytes = str.substring(i, i2).getBytes(charset);
        return m46543a(bytes, 0, bytes.length);
    }

    /* JADX INFO: renamed from: a */
    public C9706vf m46543a(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = i2;
        C9701fo.m46535vf(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            C9707w c9707wM46547t = m46547t(1);
            int iMin = Math.min(i3 - i, 8192 - c9707wM46547t.f43601t);
            System.arraycopy(bArr, i, c9707wM46547t.f43602vf, c9707wM46547t.f43601t, iMin);
            i += iMin;
            c9707wM46547t.f43601t += iMin;
        }
        this.f43595a += j;
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            C9707w c9707wM46547t = m46547t(1);
            int iMin = Math.min(i, 8192 - c9707wM46547t.f43601t);
            byteBuffer.get(c9707wM46547t.f43602vf, c9707wM46547t.f43601t, iMin);
            i -= iMin;
            c9707wM46547t.f43601t += iMin;
        }
        this.f43595a += (long) iRemaining;
        return iRemaining;
    }

    /* JADX INFO: renamed from: a */
    public C9706vf m46541a(int i) {
        C9707w c9707wM46547t = m46547t(1);
        byte[] bArr = c9707wM46547t.f43602vf;
        int i2 = c9707wM46547t.f43601t;
        c9707wM46547t.f43601t = i2 + 1;
        bArr[i2] = (byte) i;
        this.f43595a++;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C9706vf m46542a(long j) {
        if (j == 0) {
            return m46541a(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        C9707w c9707wM46547t = m46547t(iNumberOfTrailingZeros);
        byte[] bArr = c9707wM46547t.f43602vf;
        int i = c9707wM46547t.f43601t;
        for (int i2 = (i + iNumberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = f43594t[(int) (15 & j)];
            j >>>= 4;
        }
        c9707wM46547t.f43601t += iNumberOfTrailingZeros;
        this.f43595a += (long) iNumberOfTrailingZeros;
        return this;
    }

    /* JADX INFO: renamed from: t */
    public C9707w m46547t(int i) {
        if (i <= 0 || i > 8192) {
            throw new IllegalArgumentException();
        }
        C9707w c9707w = this.f43596vf;
        if (c9707w == null) {
            C9707w c9707wM46538vf = C9704mj.m46538vf();
            this.f43596vf = c9707wM46538vf;
            c9707wM46538vf.f43600mj = c9707wM46538vf;
            c9707wM46538vf.f43603w = c9707wM46538vf;
            return c9707wM46538vf;
        }
        C9707w c9707w2 = c9707w.f43600mj;
        return (c9707w2.f43601t + i > 8192 || !c9707w2.f43599i) ? c9707w2.m46560vf(C9704mj.m46538vf()) : c9707w2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C9706vf)) {
            return false;
        }
        C9706vf c9706vf = (C9706vf) obj;
        long j = this.f43595a;
        if (j != c9706vf.f43595a) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        C9707w c9707w = this.f43596vf;
        C9707w c9707w2 = c9706vf.f43596vf;
        int i = c9707w.f43597a;
        int i2 = c9707w2.f43597a;
        while (j2 < this.f43595a) {
            long jMin = Math.min(c9707w.f43601t - i, c9707w2.f43601t - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (c9707w.f43602vf[i] != c9707w2.f43602vf[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == c9707w.f43601t) {
                c9707w = c9707w.f43603w;
                i = c9707w.f43597a;
            }
            if (i2 == c9707w2.f43601t) {
                c9707w2 = c9707w2.f43603w;
                i2 = c9707w2.f43597a;
            }
            j2 += jMin;
        }
        return true;
    }

    public int hashCode() {
        C9707w c9707w = this.f43596vf;
        if (c9707w == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = c9707w.f43601t;
            for (int i3 = c9707w.f43597a; i3 < i2; i3++) {
                i = (i * 31) + c9707w.f43602vf[i3];
            }
            c9707w = c9707w.f43603w;
        } while (c9707w != this.f43596vf);
        return i;
    }

    public String toString() {
        return m46546i().toString();
    }

    /* JADX INFO: renamed from: dt, reason: merged with bridge method [inline-methods] */
    public C9706vf clone() {
        C9706vf c9706vf = new C9706vf();
        if (this.f43595a == 0) {
            return c9706vf;
        }
        C9707w c9707wM46559vf = this.f43596vf.m46559vf();
        c9706vf.f43596vf = c9707wM46559vf;
        c9707wM46559vf.f43600mj = c9707wM46559vf;
        c9707wM46559vf.f43603w = c9707wM46559vf;
        C9707w c9707w = this.f43596vf;
        while (true) {
            c9707w = c9707w.f43603w;
            if (c9707w != this.f43596vf) {
                c9706vf.f43596vf.f43600mj.m46560vf(c9707w.m46559vf());
            } else {
                c9706vf.f43595a = this.f43595a;
                return c9706vf;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final C9700dt m46546i() {
        long j = this.f43595a;
        if (j > 2147483647L) {
            throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.f43595a);
        }
        return m46544dt((int) j);
    }

    /* JADX INFO: renamed from: dt */
    public final C9700dt m46544dt(int i) {
        if (i == 0) {
            return C9700dt.f43585t;
        }
        return new C9708y(this, i);
    }
}
