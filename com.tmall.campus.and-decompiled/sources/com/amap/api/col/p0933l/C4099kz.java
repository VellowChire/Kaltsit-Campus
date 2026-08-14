package com.amap.api.col.p0933l;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.util.Arrays;

/* JADX INFO: renamed from: com.amap.api.col.3l.kz */
/* JADX INFO: compiled from: FlatBufferBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
public class C4099kz {

    /* JADX INFO: renamed from: c */
    public static final Charset f7671c = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: p */
    public static final /* synthetic */ boolean f7672p = true;

    /* JADX INFO: renamed from: a */
    public ByteBuffer f7673a;

    /* JADX INFO: renamed from: b */
    public int f7674b;

    /* JADX INFO: renamed from: i */
    public int f7680i;

    /* JADX INFO: renamed from: o */
    public ByteBuffer f7686o;

    /* JADX INFO: renamed from: d */
    public int f7675d = 1;

    /* JADX INFO: renamed from: e */
    public int[] f7676e = null;

    /* JADX INFO: renamed from: f */
    public int f7677f = 0;

    /* JADX INFO: renamed from: g */
    public boolean f7678g = false;

    /* JADX INFO: renamed from: h */
    public boolean f7679h = false;

    /* JADX INFO: renamed from: j */
    public int[] f7681j = new int[16];

    /* JADX INFO: renamed from: k */
    public int f7682k = 0;

    /* JADX INFO: renamed from: l */
    public int f7683l = 0;

    /* JADX INFO: renamed from: m */
    public boolean f7684m = false;

    /* JADX INFO: renamed from: n */
    public CharsetEncoder f7685n = f7671c.newEncoder();

    public C4099kz(ByteBuffer byteBuffer) {
        m5441a(byteBuffer);
    }

    /* JADX INFO: renamed from: a */
    public final C4099kz m5441a(ByteBuffer byteBuffer) {
        this.f7673a = byteBuffer;
        byteBuffer.clear();
        this.f7673a.order(ByteOrder.LITTLE_ENDIAN);
        this.f7675d = 1;
        this.f7674b = this.f7673a.capacity();
        this.f7677f = 0;
        this.f7678g = false;
        this.f7679h = false;
        this.f7680i = 0;
        this.f7682k = 0;
        this.f7683l = 0;
        return this;
    }

    /* JADX INFO: renamed from: d */
    public static ByteBuffer m5439d(int i) {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        return byteBufferAllocate;
    }

    /* JADX INFO: renamed from: b */
    public static ByteBuffer m5438b(ByteBuffer byteBuffer) {
        int iCapacity = byteBuffer.capacity();
        if (((-1073741824) & iCapacity) != 0) {
            throw new AssertionError("FlatBuffers: cannot grow buffer beyond 2 gigabytes.");
        }
        int i = iCapacity << 1;
        byteBuffer.position(0);
        ByteBuffer byteBufferM5439d = m5439d(i);
        byteBufferM5439d.position(i - iCapacity);
        byteBufferM5439d.put(byteBuffer);
        return byteBufferM5439d;
    }

    /* JADX INFO: renamed from: d */
    public final int m5464d() {
        return this.f7673a.capacity() - this.f7674b;
    }

    /* JADX INFO: renamed from: e */
    public final void m5467e(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            ByteBuffer byteBuffer = this.f7673a;
            int i3 = this.f7674b - 1;
            this.f7674b = i3;
            byteBuffer.put(i3, (byte) 0);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m5461c(int i, int i2) {
        if (i > this.f7675d) {
            this.f7675d = i;
        }
        int i3 = ((~((this.f7673a.capacity() - this.f7674b) + i2)) + 1) & (i - 1);
        while (this.f7674b < i3 + i + i2) {
            int iCapacity = this.f7673a.capacity();
            ByteBuffer byteBufferM5438b = m5438b(this.f7673a);
            this.f7673a = byteBufferM5438b;
            this.f7674b += byteBufferM5438b.capacity() - iCapacity;
        }
        m5467e(i3);
    }

    /* JADX INFO: renamed from: b */
    public final void m5458b(boolean z) {
        ByteBuffer byteBuffer = this.f7673a;
        int i = this.f7674b - 1;
        this.f7674b = i;
        byteBuffer.put(i, z ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: b */
    public final void m5453b(byte b) {
        ByteBuffer byteBuffer = this.f7673a;
        int i = this.f7674b - 1;
        this.f7674b = i;
        byteBuffer.put(i, b);
    }

    /* JADX INFO: renamed from: a */
    public final void m5450a(short s) {
        ByteBuffer byteBuffer = this.f7673a;
        int i = this.f7674b - 2;
        this.f7674b = i;
        byteBuffer.putShort(i, s);
    }

    /* JADX INFO: renamed from: f */
    public final void m5469f(int i) {
        ByteBuffer byteBuffer = this.f7673a;
        int i2 = this.f7674b - 4;
        this.f7674b = i2;
        byteBuffer.putInt(i2, i);
    }

    /* JADX INFO: renamed from: a */
    public final void m5449a(long j) {
        ByteBuffer byteBuffer = this.f7673a;
        int i = this.f7674b - 8;
        this.f7674b = i;
        byteBuffer.putLong(i, j);
    }

    /* JADX INFO: renamed from: c */
    public final void m5462c(boolean z) {
        m5461c(1, 0);
        m5458b(z);
    }

    /* JADX INFO: renamed from: a */
    public final void m5442a(byte b) {
        m5461c(1, 0);
        m5453b(b);
    }

    /* JADX INFO: renamed from: b */
    public final void m5457b(short s) {
        m5461c(2, 0);
        m5450a(s);
    }

    /* JADX INFO: renamed from: g */
    public final void m5470g(int i) {
        m5461c(4, 0);
        m5469f(i);
    }

    /* JADX INFO: renamed from: b */
    public final void m5456b(long j) {
        m5461c(8, 0);
        m5449a(j);
    }

    /* JADX INFO: renamed from: a */
    public final void m5443a(int i) {
        m5461c(4, 0);
        if (!f7672p && i > m5464d()) {
            throw new AssertionError();
        }
        m5469f((m5464d() - i) + 4);
    }

    /* JADX INFO: renamed from: a */
    public final void m5446a(int i, int i2, int i3) {
        m5468f();
        this.f7683l = i2;
        int i4 = i * i2;
        m5461c(4, i4);
        m5461c(i3, i4);
        this.f7678g = true;
    }

    /* JADX INFO: renamed from: a */
    public final int m5440a() {
        if (!this.f7678g) {
            throw new AssertionError("FlatBuffers: endVector called without startVector");
        }
        this.f7678g = false;
        m5469f(this.f7683l);
        return m5464d();
    }

    /* JADX INFO: renamed from: a */
    public int mo5169a(CharSequence charSequence) {
        int length = (int) (charSequence.length() * this.f7685n.maxBytesPerChar());
        ByteBuffer byteBuffer = this.f7686o;
        if (byteBuffer == null || byteBuffer.capacity() < length) {
            this.f7686o = ByteBuffer.allocate(Math.max(128, length));
        }
        this.f7686o.clear();
        CoderResult coderResultEncode = this.f7685n.encode(charSequence instanceof CharBuffer ? (CharBuffer) charSequence : CharBuffer.wrap(charSequence), this.f7686o, true);
        if (coderResultEncode.isError()) {
            try {
                coderResultEncode.throwException();
            } catch (CharacterCodingException e) {
                throw new Error(e);
            }
        }
        this.f7686o.flip();
        return m5459c(this.f7686o);
    }

    /* JADX INFO: renamed from: c */
    public final int m5459c(ByteBuffer byteBuffer) {
        int iRemaining = byteBuffer.remaining();
        m5442a((byte) 0);
        m5446a(1, iRemaining, 1);
        ByteBuffer byteBuffer2 = this.f7673a;
        int i = this.f7674b - iRemaining;
        this.f7674b = i;
        byteBuffer2.position(i);
        this.f7673a.put(byteBuffer);
        return m5440a();
    }

    /* JADX INFO: renamed from: e */
    public final void m5466e() {
        if (!this.f7679h) {
            throw new AssertionError("FlatBuffers: you can only access the serialized buffer after it has been finished by FlatBufferBuilder.finish().");
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m5468f() {
        if (this.f7678g) {
            throw new AssertionError("FlatBuffers: object serialization must not be nested.");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5454b(int i) {
        m5468f();
        int[] iArr = this.f7676e;
        if (iArr == null || iArr.length < i) {
            this.f7676e = new int[i];
        }
        this.f7677f = i;
        Arrays.fill(this.f7676e, 0, i, 0);
        this.f7678g = true;
        this.f7680i = m5464d();
    }

    /* JADX INFO: renamed from: a */
    public final void m5451a(boolean z) {
        if (this.f7684m || z) {
            m5462c(z);
            m5471h(0);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5444a(int i, byte b) {
        if (this.f7684m || b != 0) {
            m5442a(b);
            m5471h(i);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5448a(int i, short s) {
        if (this.f7684m || s != 0) {
            m5457b(s);
            m5471h(i);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5445a(int i, int i2) {
        if (this.f7684m || i2 != 0) {
            m5470g(i2);
            m5471h(i);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m5447a(int i, long j) {
        if (this.f7684m || j != 0) {
            m5456b(j);
            m5471h(i);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m5455b(int i, int i2) {
        if (this.f7684m || i2 != 0) {
            m5443a(i2);
            m5471h(i);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m5471h(int i) {
        this.f7676e[i] = m5464d();
    }

    /* JADX INFO: renamed from: b */
    public final int m5452b() {
        int i;
        int i2;
        if (this.f7676e == null || !this.f7678g) {
            throw new AssertionError("FlatBuffers: endObject called without startObject");
        }
        m5470g(0);
        int iM5464d = m5464d();
        for (int i3 = this.f7677f - 1; i3 >= 0; i3--) {
            int i4 = this.f7676e[i3];
            m5457b((short) (i4 != 0 ? iM5464d - i4 : 0));
        }
        m5457b((short) (iM5464d - this.f7680i));
        m5457b((short) ((this.f7677f + 2) * 2));
        int i5 = 0;
        loop1: while (true) {
            if (i5 >= this.f7682k) {
                i = 0;
                break;
            }
            int iCapacity = this.f7673a.capacity() - this.f7681j[i5];
            int i6 = this.f7674b;
            short s = this.f7673a.getShort(iCapacity);
            if (s == this.f7673a.getShort(i6)) {
                for (2; i2 < s; i2 + 2) {
                    i2 = this.f7673a.getShort(iCapacity + i2) == this.f7673a.getShort(i6 + i2) ? i2 + 2 : 2;
                }
                i = this.f7681j[i5];
                break loop1;
            }
            i5++;
        }
        if (i != 0) {
            int iCapacity2 = this.f7673a.capacity() - iM5464d;
            this.f7674b = iCapacity2;
            this.f7673a.putInt(iCapacity2, i - iM5464d);
        } else {
            int i7 = this.f7682k;
            int[] iArr = this.f7681j;
            if (i7 == iArr.length) {
                this.f7681j = Arrays.copyOf(iArr, i7 * 2);
            }
            int[] iArr2 = this.f7681j;
            int i8 = this.f7682k;
            this.f7682k = i8 + 1;
            iArr2[i8] = m5464d();
            ByteBuffer byteBuffer = this.f7673a;
            byteBuffer.putInt(byteBuffer.capacity() - iM5464d, m5464d() - iM5464d);
        }
        this.f7678g = false;
        return iM5464d;
    }

    /* JADX INFO: renamed from: c */
    public final void m5460c(int i) {
        m5461c(this.f7675d, 4);
        m5443a(i);
        this.f7673a.position(this.f7674b);
        this.f7679h = true;
    }

    /* JADX INFO: renamed from: d */
    public final byte[] m5465d(int i, int i2) {
        m5466e();
        byte[] bArr = new byte[i2];
        this.f7673a.position(i);
        this.f7673a.get(bArr);
        return bArr;
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m5463c() {
        return m5465d(this.f7674b, this.f7673a.capacity() - this.f7674b);
    }
}
