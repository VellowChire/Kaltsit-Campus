package com.meizu.cloud.pushsdk.p1186c.p1193g;

import androidx.annotation.NonNull;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.g.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C16609b implements InterfaceC16610c, InterfaceC16611d, Cloneable {

    /* JADX INFO: renamed from: c */
    public static final byte[] f61830c = {48, DXNanoExpressionOPCode.OP_LOAD, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, DXNanoExpressionOPCode.MAX_COUNT, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* JADX INFO: renamed from: a */
    public C16617j f61831a;

    /* JADX INFO: renamed from: b */
    public long f61832b;

    /* JADX INFO: renamed from: a */
    public int m72704a(byte[] bArr, int i, int i2) {
        C16622o.m72768a(bArr.length, i, i2);
        C16617j c16617j = this.f61831a;
        if (c16617j == null) {
            return -1;
        }
        int iMin = Math.min(i2, c16617j.f61854c - c16617j.f61853b);
        System.arraycopy(c16617j.f61852a, c16617j.f61853b, bArr, i, iMin);
        int i3 = c16617j.f61853b + iMin;
        c16617j.f61853b = i3;
        this.f61832b -= (long) iMin;
        if (i3 == c16617j.f61854c) {
            this.f61831a = c16617j.m72760a();
            C16618k.m72766a(c16617j);
        }
        return iMin;
    }

    /* JADX INFO: renamed from: a */
    public long m72705a() {
        return this.f61832b;
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16610c
    /* JADX INFO: renamed from: a */
    public long mo72706a(InterfaceC16620m interfaceC16620m) throws IOException {
        if (interfaceC16620m == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long jMo72714b = interfaceC16620m.mo72714b(this, 2048L);
            if (jMo72714b == -1) {
                return j;
            }
            j += jMo72714b;
        }
    }

    /* JADX INFO: renamed from: a */
    public C16609b m72707a(int i) {
        int i2;
        int i3;
        if (i >= 128) {
            if (i < 2048) {
                i3 = (i >> 6) | 192;
            } else {
                if (i < 65536) {
                    if (i >= 55296 && i <= 57343) {
                        throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
                    }
                    i2 = (i >> 12) | 224;
                } else {
                    if (i > 1114111) {
                        throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
                    }
                    m72716b((i >> 18) | 240);
                    i2 = ((i >> 12) & 63) | 128;
                }
                m72716b(i2);
                i3 = ((i >> 6) & 63) | 128;
            }
            m72716b(i3);
            i = (i & 63) | 128;
        }
        m72716b(i);
        return this;
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16610c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C16609b mo72719b(C16612e c16612e) {
        if (c16612e == null) {
            throw new IllegalArgumentException("byteString == null");
        }
        c16612e.m72744a(this);
        return this;
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16610c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C16609b mo72720b(String str) {
        return m72710a(str, 0, str.length());
    }

    /* JADX INFO: renamed from: a */
    public C16609b m72710a(String str, int i, int i2) {
        int i3;
        if (str == null) {
            throw new IllegalArgumentException("string == null");
        }
        if (i < 0) {
            throw new IllegalAccessError("beginIndex < 0: " + i);
        }
        if (i2 < i) {
            throw new IllegalArgumentException("endIndex < beginIndex: " + i2 + " < " + i);
        }
        if (i2 > str.length()) {
            throw new IllegalArgumentException("endIndex > string.length: " + i2 + " > " + str.length());
        }
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (cCharAt < 128) {
                C16617j c16617jM72725c = m72725c(1);
                byte[] bArr = c16617jM72725c.f61852a;
                int i4 = c16617jM72725c.f61854c - i;
                int iMin = Math.min(i2, 2048 - i4);
                int i5 = i + 1;
                bArr[i + i4] = (byte) cCharAt;
                while (i5 < iMin) {
                    char cCharAt2 = str.charAt(i5);
                    if (cCharAt2 >= 128) {
                        break;
                    }
                    bArr[i5 + i4] = (byte) cCharAt2;
                    i5++;
                }
                int i6 = c16617jM72725c.f61854c;
                int i7 = (i4 + i5) - i6;
                c16617jM72725c.f61854c = i6 + i7;
                this.f61832b += (long) i7;
                i = i5;
            } else {
                if (cCharAt < 2048) {
                    i3 = (cCharAt >> 6) | 192;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    m72716b((cCharAt >> '\f') | 224);
                    i3 = ((cCharAt >> 6) & 63) | 128;
                } else {
                    int i8 = i + 1;
                    char cCharAt3 = i8 < i2 ? str.charAt(i8) : (char) 0;
                    if (cCharAt > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                        m72716b(63);
                        i = i8;
                    } else {
                        int i9 = (((cCharAt & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                        m72716b((i9 >> 18) | 240);
                        m72716b(((i9 >> 12) & 63) | 128);
                        m72716b(((i9 >> 6) & 63) | 128);
                        m72716b((i9 & 63) | 128);
                        i += 2;
                    }
                }
                m72716b(i3);
                m72716b((cCharAt & '?') | 128);
                i++;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public String m72711a(long j, Charset charset) throws EOFException {
        C16622o.m72768a(this.f61832b, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
        }
        if (j == 0) {
            return "";
        }
        C16617j c16617j = this.f61831a;
        int i = c16617j.f61853b;
        if (((long) i) + j > c16617j.f61854c) {
            return new String(m72713a(j), charset);
        }
        String str = new String(c16617j.f61852a, i, (int) j, charset);
        int i2 = (int) (((long) c16617j.f61853b) + j);
        c16617j.f61853b = i2;
        this.f61832b -= j;
        if (i2 == c16617j.f61854c) {
            this.f61831a = c16617j.m72760a();
            C16618k.m72766a(c16617j);
        }
        return str;
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16619l
    /* JADX INFO: renamed from: a */
    public void mo72698a(C16609b c16609b, long j) {
        if (c16609b == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (c16609b == this) {
            throw new IllegalArgumentException("source == this");
        }
        C16622o.m72768a(c16609b.f61832b, 0L, j);
        while (j > 0) {
            C16617j c16617j = c16609b.f61831a;
            if (j < c16617j.f61854c - c16617j.f61853b) {
                C16617j c16617j2 = this.f61831a;
                C16617j c16617j3 = c16617j2 != null ? c16617j2.f61858g : null;
                if (c16617j3 != null && c16617j3.f61856e) {
                    if ((((long) c16617j3.f61854c) + j) - ((long) (c16617j3.f61855d ? 0 : c16617j3.f61853b)) <= 2048) {
                        c16617j.m72763a(c16617j3, (int) j);
                        c16609b.f61832b -= j;
                        this.f61832b += j;
                        return;
                    }
                }
                c16609b.f61831a = c16617j.m72761a((int) j);
            }
            C16617j c16617j4 = c16609b.f61831a;
            long j2 = c16617j4.f61854c - c16617j4.f61853b;
            c16609b.f61831a = c16617j4.m72760a();
            C16617j c16617j5 = this.f61831a;
            if (c16617j5 == null) {
                this.f61831a = c16617j4;
                c16617j4.f61858g = c16617j4;
                c16617j4.f61857f = c16617j4;
            } else {
                c16617j5.f61858g.m72762a(c16617j4).m72764b();
            }
            c16609b.f61832b -= j2;
            this.f61832b += j2;
            j -= j2;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m72712a(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int iM72704a = m72704a(bArr, i, bArr.length - i);
            if (iM72704a == -1) {
                throw new EOFException();
            }
            i += iM72704a;
        }
    }

    /* JADX INFO: renamed from: a */
    public byte[] m72713a(long j) throws EOFException {
        C16622o.m72768a(this.f61832b, 0L, j);
        if (j <= 2147483647L) {
            byte[] bArr = new byte[(int) j];
            m72712a(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: " + j);
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16620m
    /* JADX INFO: renamed from: b */
    public long mo72714b(C16609b c16609b, long j) {
        if (c16609b == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: " + j);
        }
        long j2 = this.f61832b;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        c16609b.mo72698a(this, j);
        return j;
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16610c
    /* JADX INFO: renamed from: b */
    public C16609b mo72715b() {
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C16609b m72716b(int i) {
        C16617j c16617jM72725c = m72725c(1);
        byte[] bArr = c16617jM72725c.f61852a;
        int i2 = c16617jM72725c.f61854c;
        c16617jM72725c.f61854c = i2 + 1;
        bArr[i2] = (byte) i;
        this.f61832b++;
        return this;
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16610c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C16609b mo72723c(byte[] bArr) {
        if (bArr != null) {
            return mo72724c(bArr, 0, bArr.length);
        }
        throw new IllegalArgumentException("source == null");
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16610c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C16609b mo72724c(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = i2;
        C16622o.m72768a(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            C16617j c16617jM72725c = m72725c(1);
            int iMin = Math.min(i3 - i, 2048 - c16617jM72725c.f61854c);
            System.arraycopy(bArr, i, c16617jM72725c.f61852a, c16617jM72725c.f61854c, iMin);
            i += iMin;
            c16617jM72725c.f61854c += iMin;
        }
        this.f61832b += j;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public void m72721b(long j) throws EOFException {
        while (j > 0) {
            if (this.f61831a == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, r0.f61854c - r0.f61853b);
            long j2 = iMin;
            this.f61832b -= j2;
            j -= j2;
            C16617j c16617j = this.f61831a;
            int i = c16617j.f61853b + iMin;
            c16617j.f61853b = i;
            if (i == c16617j.f61854c) {
                this.f61831a = c16617j.m72760a();
                C16618k.m72766a(c16617j);
            }
        }
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16610c
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C16609b mo72730e(long j) {
        boolean z;
        if (j == 0) {
            return m72716b(48);
        }
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                return mo72720b("-9223372036854775808");
            }
            z = true;
        } else {
            z = false;
        }
        if (j >= 100000000) {
            i = j < 1000000000000L ? j < 10000000000L ? j < C11367C.NANOS_PER_SECOND ? 9 : 10 : j < 100000000000L ? 11 : 12 : j < 1000000000000000L ? j < 10000000000000L ? 13 : j < 100000000000000L ? 14 : 15 : j < 100000000000000000L ? j < 10000000000000000L ? 16 : 17 : j < 1000000000000000000L ? 18 : 19;
        } else if (j >= 10000) {
            i = j < C11367C.MICROS_PER_SECOND ? j < 100000 ? 5 : 6 : j < 10000000 ? 7 : 8;
        } else if (j >= 100) {
            i = j < 1000 ? 3 : 4;
        } else if (j >= 10) {
            i = 2;
        }
        if (z) {
            i++;
        }
        C16617j c16617jM72725c = m72725c(i);
        byte[] bArr = c16617jM72725c.f61852a;
        int i2 = c16617jM72725c.f61854c + i;
        while (j != 0) {
            i2--;
            bArr[i2] = f61830c[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        c16617jM72725c.f61854c += i;
        this.f61832b += (long) i;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public C16617j m72725c(int i) {
        if (i < 1 || i > 2048) {
            throw new IllegalArgumentException();
        }
        C16617j c16617j = this.f61831a;
        if (c16617j != null) {
            C16617j c16617j2 = c16617j.f61858g;
            return (c16617j2.f61854c + i > 2048 || !c16617j2.f61856e) ? c16617j2.m72762a(C16618k.m72765a()) : c16617j2;
        }
        C16617j c16617jM72765a = C16618k.m72765a();
        this.f61831a = c16617jM72765a;
        c16617jM72765a.f61858g = c16617jM72765a;
        c16617jM72765a.f61857f = c16617jM72765a;
        return c16617jM72765a;
    }

    /* JADX INFO: renamed from: c */
    public boolean m72726c() {
        return this.f61832b == 0;
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16619l, java.io.Closeable, java.lang.AutoCloseable, com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16620m
    public void close() {
    }

    /* JADX INFO: renamed from: d */
    public C16609b m72727d(long j) {
        if (j == 0) {
            return m72716b(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        C16617j c16617jM72725c = m72725c(iNumberOfTrailingZeros);
        byte[] bArr = c16617jM72725c.f61852a;
        int i = c16617jM72725c.f61854c;
        for (int i2 = (i + iNumberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = f61830c[(int) (15 & j)];
            j >>>= 4;
        }
        c16617jM72725c.f61854c += iNumberOfTrailingZeros;
        this.f61832b += (long) iNumberOfTrailingZeros;
        return this;
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16611d
    /* JADX INFO: renamed from: d */
    public InputStream mo72728d() {
        return new InputStream() { // from class: com.meizu.cloud.pushsdk.c.g.b.1
            @Override // java.io.InputStream
            public int available() {
                return (int) Math.min(C16609b.this.f61832b, 2147483647L);
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // java.io.InputStream
            public int read() {
                C16609b c16609b = C16609b.this;
                if (c16609b.f61832b > 0) {
                    return c16609b.m72731f() & 255;
                }
                return -1;
            }

            @Override // java.io.InputStream
            public int read(@NonNull byte[] bArr, int i, int i2) {
                return C16609b.this.m72704a(bArr, i, i2);
            }

            public String toString() {
                return C16609b.this + ".inputStream()";
            }
        };
    }

    /* JADX INFO: renamed from: e */
    public long m72729e() {
        long j = this.f61832b;
        if (j == 0) {
            return 0L;
        }
        C16617j c16617j = this.f61831a.f61858g;
        int i = c16617j.f61854c;
        return (i >= 2048 || !c16617j.f61856e) ? j : j - ((long) (i - c16617j.f61853b));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16609b)) {
            return false;
        }
        C16609b c16609b = (C16609b) obj;
        long j = this.f61832b;
        if (j != c16609b.f61832b) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        C16617j c16617j = this.f61831a;
        C16617j c16617j2 = c16609b.f61831a;
        int i = c16617j.f61853b;
        int i2 = c16617j2.f61853b;
        while (j2 < this.f61832b) {
            long jMin = Math.min(c16617j.f61854c - i, c16617j2.f61854c - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (c16617j.f61852a[i] != c16617j2.f61852a[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == c16617j.f61854c) {
                c16617j = c16617j.f61857f;
                i = c16617j.f61853b;
            }
            if (i2 == c16617j2.f61854c) {
                c16617j2 = c16617j2.f61857f;
                i2 = c16617j2.f61853b;
            }
            j2 += jMin;
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    public byte m72731f() {
        long j = this.f61832b;
        if (j == 0) {
            throw new IllegalStateException("size == 0");
        }
        C16617j c16617j = this.f61831a;
        int i = c16617j.f61853b;
        int i2 = c16617j.f61854c;
        int i3 = i + 1;
        byte b = c16617j.f61852a[i];
        this.f61832b = j - 1;
        if (i3 == i2) {
            this.f61831a = c16617j.m72760a();
            C16618k.m72766a(c16617j);
        } else {
            c16617j.f61853b = i3;
        }
        return b;
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16619l, java.io.Flushable
    public void flush() {
    }

    /* JADX INFO: renamed from: g */
    public C16612e m72732g() {
        return new C16612e(mo72734i());
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16611d
    /* JADX INFO: renamed from: h */
    public String mo72733h() {
        try {
            return m72711a(this.f61832b, C16622o.f61864a);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    public int hashCode() {
        C16617j c16617j = this.f61831a;
        if (c16617j == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = c16617j.f61854c;
            for (int i3 = c16617j.f61853b; i3 < i2; i3++) {
                i = (i * 31) + c16617j.f61852a[i3];
            }
            c16617j = c16617j.f61857f;
        } while (c16617j != this.f61831a);
        return i;
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16611d
    /* JADX INFO: renamed from: i */
    public byte[] mo72734i() {
        try {
            return m72713a(this.f61832b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    /* JADX INFO: renamed from: j */
    public void m72735j() {
        try {
            m72721b(this.f61832b);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public C16609b clone() {
        C16609b c16609b = new C16609b();
        if (this.f61832b == 0) {
            return c16609b;
        }
        C16617j c16617j = new C16617j(this.f61831a);
        c16609b.f61831a = c16617j;
        c16617j.f61858g = c16617j;
        c16617j.f61857f = c16617j;
        C16617j c16617j2 = this.f61831a;
        while (true) {
            c16617j2 = c16617j2.f61857f;
            if (c16617j2 == this.f61831a) {
                c16609b.f61832b = this.f61832b;
                return c16609b;
            }
            c16609b.f61831a.f61858g.m72762a(new C16617j(c16617j2));
        }
    }

    public String toString() {
        long j = this.f61832b;
        if (j == 0) {
            return "Buffer[size=0]";
        }
        if (j <= 16) {
            return String.format("Buffer[size=%s data=%s]", Long.valueOf(this.f61832b), clone().m72732g().m72747c());
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            C16617j c16617j = this.f61831a;
            byte[] bArr = c16617j.f61852a;
            int i = c16617j.f61853b;
            messageDigest.update(bArr, i, c16617j.f61854c - i);
            C16617j c16617j2 = this.f61831a;
            while (true) {
                c16617j2 = c16617j2.f61857f;
                if (c16617j2 == this.f61831a) {
                    return String.format("Buffer[size=%s md5=%s]", Long.valueOf(this.f61832b), C16612e.m72739a(messageDigest.digest()).m72747c());
                }
                byte[] bArr2 = c16617j2.f61852a;
                int i2 = c16617j2.f61853b;
                messageDigest.update(bArr2, i2, c16617j2.f61854c - i2);
            }
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }
}
