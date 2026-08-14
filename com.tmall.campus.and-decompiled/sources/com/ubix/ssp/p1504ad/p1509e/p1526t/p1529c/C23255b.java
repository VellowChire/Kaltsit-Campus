package com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c;

import com.alipay.sdk.p048m.p075n.C3734a;
import com.mxchip.nordicscanner.ScanResult;
import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ReadOnlyBufferException;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.c.b */
/* JADX INFO: loaded from: classes7.dex */
public final class C23255b {

    /* JADX INFO: renamed from: a */
    private final ByteBuffer f72577a;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.c.b$a */
    public static class a extends IOException {
        public a(int i, int i2) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space (pos " + i + " limit " + i2 + ").");
        }
    }

    private C23255b(ByteBuffer byteBuffer) {
        this.f72577a = byteBuffer;
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
    }

    private C23255b(byte[] bArr, int i, int i2) {
        this(ByteBuffer.wrap(bArr, i, i2));
    }

    /* JADX INFO: renamed from: a */
    public static int m79690a(double d) {
        return 8;
    }

    /* JADX INFO: renamed from: a */
    public static int m79691a(float f) {
        return 4;
    }

    /* JADX INFO: renamed from: a */
    public static int m79692a(int i) {
        return m79723d(i);
    }

    /* JADX INFO: renamed from: a */
    public static int m79693a(int i, double d) {
        return m79734g(i) + m79690a(d);
    }

    /* JADX INFO: renamed from: a */
    public static int m79694a(int i, float f) {
        return m79734g(i) + m79691a(f);
    }

    /* JADX INFO: renamed from: a */
    public static int m79695a(int i, int i2) {
        return m79734g(i) + m79692a(i2);
    }

    /* JADX INFO: renamed from: a */
    public static int m79696a(int i, int i2, Object obj) {
        switch (i2) {
            case 1:
                return m79693a(i, ((Double) obj).doubleValue());
            case 2:
                return m79694a(i, ((Float) obj).floatValue());
            case 3:
                return m79714b(i, ((Long) obj).longValue());
            case 4:
                return m79729e(i, ((Long) obj).longValue());
            case 5:
                return m79720c(i, ((Integer) obj).intValue());
            case 6:
                return m79697a(i, ((Long) obj).longValue());
            case 7:
                return m79713b(i, ((Integer) obj).intValue());
            case 8:
                return m79700a(i, ((Boolean) obj).booleanValue());
            case 9:
                return m79699a(i, (String) obj);
            case 10:
                return m79698a(i, (AbstractC23259f) obj);
            case 11:
                return m79715b(i, (AbstractC23259f) obj);
            case 12:
                return m79701a(i, (byte[]) obj);
            case 13:
                return m79732f(i, ((Integer) obj).intValue());
            case 14:
                return m79695a(i, ((Integer) obj).intValue());
            case 15:
                return m79724d(i, ((Integer) obj).intValue());
            case 16:
                return m79721c(i, ((Long) obj).longValue());
            case 17:
                return m79728e(i, ((Integer) obj).intValue());
            case 18:
                return m79725d(i, ((Long) obj).longValue());
            default:
                throw new IllegalArgumentException("Unknown type: " + i2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m79697a(int i, long j) {
        return m79734g(i) + m79702a(j);
    }

    /* JADX INFO: renamed from: a */
    public static int m79698a(int i, AbstractC23259f abstractC23259f) {
        return (m79734g(i) * 2) + m79703a(abstractC23259f);
    }

    /* JADX INFO: renamed from: a */
    public static int m79699a(int i, String str) {
        return m79734g(i) + m79707a(str);
    }

    /* JADX INFO: renamed from: a */
    public static int m79700a(int i, boolean z) {
        return m79734g(i) + m79708a(z);
    }

    /* JADX INFO: renamed from: a */
    public static int m79701a(int i, byte[] bArr) {
        return m79734g(i) + m79709a(bArr);
    }

    /* JADX INFO: renamed from: a */
    public static int m79702a(long j) {
        return 8;
    }

    /* JADX INFO: renamed from: a */
    public static int m79703a(AbstractC23259f abstractC23259f) {
        return abstractC23259f.getSerializedSize();
    }

    /* JADX INFO: renamed from: a */
    private static int m79704a(CharSequence charSequence) {
        int length = charSequence.length();
        int i = 0;
        while (i < length && charSequence.charAt(i) < 128) {
            i++;
        }
        int iM79705a = length;
        while (true) {
            if (i < length) {
                char cCharAt = charSequence.charAt(i);
                if (cCharAt >= 2048) {
                    iM79705a += m79705a(charSequence, i);
                    break;
                }
                iM79705a += (127 - cCharAt) >>> 31;
                i++;
            } else {
                break;
            }
        }
        if (iM79705a >= length) {
            return iM79705a;
        }
        throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (((long) iM79705a) + 4294967296L));
    }

    /* JADX INFO: renamed from: a */
    private static int m79705a(CharSequence charSequence, int i) {
        int length = charSequence.length();
        int i2 = 0;
        while (i < length) {
            char cCharAt = charSequence.charAt(i);
            if (cCharAt < 2048) {
                i2 += (127 - cCharAt) >>> 31;
            } else {
                i2 += 2;
                if (55296 <= cCharAt && cCharAt <= 57343) {
                    if (Character.codePointAt(charSequence, i) < 65536) {
                        throw new IllegalArgumentException("Unpaired surrogate at index " + i);
                    }
                    i++;
                }
            }
            i++;
        }
        return i2;
    }

    /* JADX INFO: renamed from: a */
    private static int m79706a(CharSequence charSequence, byte[] bArr, int i, int i2) {
        int i3;
        char cCharAt;
        int length = charSequence.length();
        int i4 = i2 + i;
        int i5 = 0;
        while (i5 < length && (i3 = i5 + i) < i4 && (cCharAt = charSequence.charAt(i5)) < 128) {
            bArr[i3] = (byte) cCharAt;
            i5++;
        }
        if (i5 == length) {
            return i + length;
        }
        int i6 = i + i5;
        while (i5 < length) {
            char cCharAt2 = charSequence.charAt(i5);
            if (cCharAt2 < 128 && i6 < i4) {
                bArr[i6] = (byte) cCharAt2;
                i6++;
            } else if (cCharAt2 < 2048 && i6 <= i4 - 2) {
                int i7 = i6 + 1;
                bArr[i6] = (byte) ((cCharAt2 >>> 6) | 960);
                i6 += 2;
                bArr[i7] = (byte) ((cCharAt2 & '?') | 128);
            } else {
                if ((cCharAt2 >= 55296 && 57343 >= cCharAt2) || i6 > i4 - 3) {
                    if (i6 > i4 - 4) {
                        throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt2 + " at index " + i6);
                    }
                    int i8 = i5 + 1;
                    if (i8 != charSequence.length()) {
                        char cCharAt3 = charSequence.charAt(i8);
                        if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                            int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                            bArr[i6] = (byte) ((codePoint >>> 18) | 240);
                            bArr[i6 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                            int i9 = i6 + 3;
                            bArr[i6 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                            i6 += 4;
                            bArr[i9] = (byte) ((codePoint & 63) | 128);
                            i5 = i8;
                        } else {
                            i5 = i8;
                        }
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("Unpaired surrogate at index ");
                    sb.append(i5 - 1);
                    throw new IllegalArgumentException(sb.toString());
                }
                bArr[i6] = (byte) ((cCharAt2 >>> '\f') | 480);
                int i10 = i6 + 2;
                bArr[i6 + 1] = (byte) (((cCharAt2 >>> 6) & 63) | 128);
                i6 += 3;
                bArr[i10] = (byte) ((cCharAt2 & '?') | 128);
            }
            i5++;
        }
        return i6;
    }

    /* JADX INFO: renamed from: a */
    public static int m79707a(String str) {
        int iM79704a = m79704a((CharSequence) str);
        return m79723d(iM79704a) + iM79704a;
    }

    /* JADX INFO: renamed from: a */
    public static int m79708a(boolean z) {
        return 1;
    }

    /* JADX INFO: renamed from: a */
    public static int m79709a(byte[] bArr) {
        return m79723d(bArr.length) + bArr.length;
    }

    /* JADX INFO: renamed from: a */
    public static C23255b m79710a(byte[] bArr, int i, int i2) {
        return new C23255b(bArr, i, i2);
    }

    /* JADX INFO: renamed from: a */
    private static void m79711a(CharSequence charSequence, ByteBuffer byteBuffer) {
        if (byteBuffer.isReadOnly()) {
            throw new ReadOnlyBufferException();
        }
        if (!byteBuffer.hasArray()) {
            m79718b(charSequence, byteBuffer);
            return;
        }
        try {
            byteBuffer.position(m79706a(charSequence, byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining()) - byteBuffer.arrayOffset());
        } catch (ArrayIndexOutOfBoundsException e) {
            BufferOverflowException bufferOverflowException = new BufferOverflowException();
            bufferOverflowException.initCause(e);
            throw bufferOverflowException;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m79712b(int i) {
        return 4;
    }

    /* JADX INFO: renamed from: b */
    public static int m79713b(int i, int i2) {
        return m79734g(i) + m79712b(i2);
    }

    /* JADX INFO: renamed from: b */
    public static int m79714b(int i, long j) {
        return m79734g(i) + m79716b(j);
    }

    /* JADX INFO: renamed from: b */
    public static int m79715b(int i, AbstractC23259f abstractC23259f) {
        return m79734g(i) + m79717b(abstractC23259f);
    }

    /* JADX INFO: renamed from: b */
    public static int m79716b(long j) {
        return m79722c(j);
    }

    /* JADX INFO: renamed from: b */
    public static int m79717b(AbstractC23259f abstractC23259f) {
        int serializedSize = abstractC23259f.getSerializedSize();
        return m79723d(serializedSize) + serializedSize;
    }

    /* JADX INFO: renamed from: b */
    private static void m79718b(CharSequence charSequence, ByteBuffer byteBuffer) {
        int i;
        int length = charSequence.length();
        int i2 = 0;
        while (i2 < length) {
            char cCharAt = charSequence.charAt(i2);
            int i3 = cCharAt;
            if (cCharAt >= 128) {
                if (cCharAt < 2048) {
                    i = (cCharAt >>> 6) | 960;
                } else {
                    if (cCharAt >= 55296 && 57343 >= cCharAt) {
                        int i4 = i2 + 1;
                        if (i4 != charSequence.length()) {
                            char cCharAt2 = charSequence.charAt(i4);
                            if (Character.isSurrogatePair(cCharAt, cCharAt2)) {
                                int codePoint = Character.toCodePoint(cCharAt, cCharAt2);
                                byteBuffer.put((byte) ((codePoint >>> 18) | 240));
                                byteBuffer.put((byte) (((codePoint >>> 12) & 63) | 128));
                                byteBuffer.put((byte) (((codePoint >>> 6) & 63) | 128));
                                byteBuffer.put((byte) ((codePoint & 63) | 128));
                                i2 = i4;
                            } else {
                                i2 = i4;
                            }
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append("Unpaired surrogate at index ");
                        sb.append(i2 - 1);
                        throw new IllegalArgumentException(sb.toString());
                    }
                    byteBuffer.put((byte) ((cCharAt >>> '\f') | 480));
                    i = ((cCharAt >>> 6) & 63) | 128;
                }
                byteBuffer.put((byte) i);
                i3 = (cCharAt & '?') | 128;
                byteBuffer.put((byte) i3);
            } else {
                byteBuffer.put((byte) i3);
            }
            i2++;
        }
    }

    /* JADX INFO: renamed from: c */
    public static int m79719c(int i) {
        if (i >= 0) {
            return m79723d(i);
        }
        return 10;
    }

    /* JADX INFO: renamed from: c */
    public static int m79720c(int i, int i2) {
        return m79734g(i) + m79719c(i2);
    }

    /* JADX INFO: renamed from: c */
    public static int m79721c(int i, long j) {
        return m79734g(i) + m79726d(j);
    }

    /* JADX INFO: renamed from: c */
    public static int m79722c(long j) {
        if (((-128) & j) == 0) {
            return 1;
        }
        if (((-16384) & j) == 0) {
            return 2;
        }
        if (((-2097152) & j) == 0) {
            return 3;
        }
        if (((-268435456) & j) == 0) {
            return 4;
        }
        if (((-34359738368L) & j) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j) == 0) {
            return 8;
        }
        return (j & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    /* JADX INFO: renamed from: d */
    public static int m79723d(int i) {
        if ((i & C3734a.f5361g) == 0) {
            return 1;
        }
        if ((i & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i) == 0) {
            return 3;
        }
        return (i & (-268435456)) == 0 ? 4 : 5;
    }

    /* JADX INFO: renamed from: d */
    public static int m79724d(int i, int i2) {
        return m79734g(i) + m79727e(i2);
    }

    /* JADX INFO: renamed from: d */
    public static int m79725d(int i, long j) {
        return m79734g(i) + m79730e(j);
    }

    /* JADX INFO: renamed from: d */
    public static int m79726d(long j) {
        return 8;
    }

    /* JADX INFO: renamed from: e */
    public static int m79727e(int i) {
        return 4;
    }

    /* JADX INFO: renamed from: e */
    public static int m79728e(int i, int i2) {
        return m79734g(i) + m79731f(i2);
    }

    /* JADX INFO: renamed from: e */
    public static int m79729e(int i, long j) {
        return m79734g(i) + m79733f(j);
    }

    /* JADX INFO: renamed from: e */
    public static int m79730e(long j) {
        return m79722c(m79735g(j));
    }

    /* JADX INFO: renamed from: f */
    public static int m79731f(int i) {
        return m79723d(m79737i(i));
    }

    /* JADX INFO: renamed from: f */
    public static int m79732f(int i, int i2) {
        return m79734g(i) + m79736h(i2);
    }

    /* JADX INFO: renamed from: f */
    public static int m79733f(long j) {
        return m79722c(j);
    }

    /* JADX INFO: renamed from: g */
    public static int m79734g(int i) {
        return m79723d(C23261h.m79806a(i, 0));
    }

    /* JADX INFO: renamed from: g */
    public static long m79735g(long j) {
        return (j >> 63) ^ (j << 1);
    }

    /* JADX INFO: renamed from: h */
    public static int m79736h(int i) {
        return m79723d(i);
    }

    /* JADX INFO: renamed from: i */
    public static int m79737i(int i) {
        return (i >> 31) ^ (i << 1);
    }

    /* JADX INFO: renamed from: a */
    public void m79738a() {
        if (m79740b() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m79739a(byte b) throws a {
        if (!this.f72577a.hasRemaining()) {
            throw new a(this.f72577a.position(), this.f72577a.limit());
        }
        this.f72577a.put(b);
    }

    /* JADX INFO: renamed from: b */
    public int m79740b() {
        return this.f72577a.remaining();
    }

    /* JADX INFO: renamed from: b */
    public void m79741b(double d) throws a {
        m79770j(Double.doubleToLongBits(d));
    }

    /* JADX INFO: renamed from: b */
    public void m79742b(float f) throws a {
        m79780n(Float.floatToIntBits(f));
    }

    /* JADX INFO: renamed from: b */
    public void m79743b(int i, double d) throws a {
        m79775l(i, 1);
        m79741b(d);
    }

    /* JADX INFO: renamed from: b */
    public void m79744b(int i, float f) throws a {
        m79775l(i, 5);
        m79742b(f);
    }

    /* JADX INFO: renamed from: b */
    public void m79745b(int i, int i2, Object obj) throws IOException {
        switch (i2) {
            case 1:
                m79743b(i, ((Double) obj).doubleValue());
                return;
            case 2:
                m79744b(i, ((Float) obj).floatValue());
                return;
            case 3:
                m79760g(i, ((Long) obj).longValue());
                return;
            case 4:
                m79769j(i, ((Long) obj).longValue());
                return;
            case 5:
                m79764i(i, ((Integer) obj).intValue());
                return;
            case 6:
                m79758f(i, ((Long) obj).longValue());
                return;
            case 7:
                m79761h(i, ((Integer) obj).intValue());
                return;
            case 8:
                m79747b(i, ((Boolean) obj).booleanValue());
                return;
            case 9:
                m79746b(i, (String) obj);
                return;
            case 10:
                m79753c(i, (AbstractC23259f) obj);
                return;
            case 11:
                m79756d(i, (AbstractC23259f) obj);
                return;
            case 12:
                m79748b(i, (byte[]) obj);
                return;
            case 13:
                m79778m(i, ((Integer) obj).intValue());
                return;
            case 14:
                m79759g(i, ((Integer) obj).intValue());
                return;
            case 15:
                m79768j(i, ((Integer) obj).intValue());
                return;
            case 16:
                m79762h(i, ((Long) obj).longValue());
                return;
            case 17:
                m79772k(i, ((Integer) obj).intValue());
                return;
            case 18:
                m79765i(i, ((Long) obj).longValue());
                return;
            default:
                throw new IOException("Unknown type: " + i2);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m79746b(int i, String str) throws a {
        m79775l(i, 2);
        m79749b(str);
    }

    /* JADX INFO: renamed from: b */
    public void m79747b(int i, boolean z) throws a {
        m79775l(i, 0);
        m79750b(z);
    }

    /* JADX INFO: renamed from: b */
    public void m79748b(int i, byte[] bArr) throws a {
        m79775l(i, 2);
        m79751b(bArr);
    }

    /* JADX INFO: renamed from: b */
    public void m79749b(String str) throws a {
        try {
            int iM79723d = m79723d(str.length());
            if (iM79723d != m79723d(str.length() * 3)) {
                m79782o(m79704a((CharSequence) str));
                m79711a(str, this.f72577a);
                return;
            }
            int iPosition = this.f72577a.position();
            if (this.f72577a.remaining() < iM79723d) {
                throw new a(iPosition + iM79723d, this.f72577a.limit());
            }
            this.f72577a.position(iPosition + iM79723d);
            m79711a(str, this.f72577a);
            int iPosition2 = this.f72577a.position();
            this.f72577a.position(iPosition);
            m79782o((iPosition2 - iPosition) - iM79723d);
            this.f72577a.position(iPosition2);
        } catch (BufferOverflowException e) {
            a aVar = new a(this.f72577a.position(), this.f72577a.limit());
            aVar.initCause(e);
            throw aVar;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m79750b(boolean z) throws a {
        m79777m(z ? 1 : 0);
    }

    /* JADX INFO: renamed from: b */
    public void m79751b(byte[] bArr) throws a {
        m79782o(bArr.length);
        m79755c(bArr);
    }

    /* JADX INFO: renamed from: b */
    public void m79752b(byte[] bArr, int i, int i2) throws a {
        if (this.f72577a.remaining() < i2) {
            throw new a(this.f72577a.position(), this.f72577a.limit());
        }
        this.f72577a.put(bArr, i, i2);
    }

    /* JADX INFO: renamed from: c */
    public void m79753c(int i, AbstractC23259f abstractC23259f) throws a {
        m79775l(i, 3);
        m79754c(abstractC23259f);
        m79775l(i, 4);
    }

    /* JADX INFO: renamed from: c */
    public void m79754c(AbstractC23259f abstractC23259f) {
        abstractC23259f.writeTo(this);
    }

    /* JADX INFO: renamed from: c */
    public void m79755c(byte[] bArr) throws a {
        m79752b(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: d */
    public void m79756d(int i, AbstractC23259f abstractC23259f) throws a {
        m79775l(i, 2);
        m79757d(abstractC23259f);
    }

    /* JADX INFO: renamed from: d */
    public void m79757d(AbstractC23259f abstractC23259f) throws a {
        m79782o(abstractC23259f.getCachedSize());
        abstractC23259f.writeTo(this);
    }

    /* JADX INFO: renamed from: f */
    public void m79758f(int i, long j) throws a {
        m79775l(i, 1);
        m79763h(j);
    }

    /* JADX INFO: renamed from: g */
    public void m79759g(int i, int i2) throws a {
        m79775l(i, 0);
        m79767j(i2);
    }

    /* JADX INFO: renamed from: g */
    public void m79760g(int i, long j) throws a {
        m79775l(i, 0);
        m79766i(j);
    }

    /* JADX INFO: renamed from: h */
    public void m79761h(int i, int i2) throws a {
        m79775l(i, 5);
        m79771k(i2);
    }

    /* JADX INFO: renamed from: h */
    public void m79762h(int i, long j) throws a {
        m79775l(i, 1);
        m79776l(j);
    }

    /* JADX INFO: renamed from: h */
    public void m79763h(long j) throws a {
        m79770j(j);
    }

    /* JADX INFO: renamed from: i */
    public void m79764i(int i, int i2) throws a {
        m79775l(i, 0);
        m79774l(i2);
    }

    /* JADX INFO: renamed from: i */
    public void m79765i(int i, long j) throws a {
        m79775l(i, 0);
        m79779m(j);
    }

    /* JADX INFO: renamed from: i */
    public void m79766i(long j) throws a {
        m79773k(j);
    }

    /* JADX INFO: renamed from: j */
    public void m79767j(int i) throws a {
        m79782o(i);
    }

    /* JADX INFO: renamed from: j */
    public void m79768j(int i, int i2) throws a {
        m79775l(i, 5);
        m79783p(i2);
    }

    /* JADX INFO: renamed from: j */
    public void m79769j(int i, long j) throws a {
        m79775l(i, 0);
        m79781n(j);
    }

    /* JADX INFO: renamed from: j */
    public void m79770j(long j) throws a {
        if (this.f72577a.remaining() < 8) {
            throw new a(this.f72577a.position(), this.f72577a.limit());
        }
        this.f72577a.putLong(j);
    }

    /* JADX INFO: renamed from: k */
    public void m79771k(int i) throws a {
        m79780n(i);
    }

    /* JADX INFO: renamed from: k */
    public void m79772k(int i, int i2) throws a {
        m79775l(i, 0);
        m79784q(i2);
    }

    /* JADX INFO: renamed from: k */
    public void m79773k(long j) throws a {
        while (((-128) & j) != 0) {
            m79777m((((int) j) & ScanResult.TX_POWER_NOT_PRESENT) | 128);
            j >>>= 7;
        }
        m79777m((int) j);
    }

    /* JADX INFO: renamed from: l */
    public void m79774l(int i) throws a {
        if (i >= 0) {
            m79782o(i);
        } else {
            m79773k(i);
        }
    }

    /* JADX INFO: renamed from: l */
    public void m79775l(int i, int i2) throws a {
        m79782o(C23261h.m79806a(i, i2));
    }

    /* JADX INFO: renamed from: l */
    public void m79776l(long j) throws a {
        m79770j(j);
    }

    /* JADX INFO: renamed from: m */
    public void m79777m(int i) throws a {
        m79739a((byte) i);
    }

    /* JADX INFO: renamed from: m */
    public void m79778m(int i, int i2) throws a {
        m79775l(i, 0);
        m79785r(i2);
    }

    /* JADX INFO: renamed from: m */
    public void m79779m(long j) throws a {
        m79773k(m79735g(j));
    }

    /* JADX INFO: renamed from: n */
    public void m79780n(int i) throws a {
        if (this.f72577a.remaining() < 4) {
            throw new a(this.f72577a.position(), this.f72577a.limit());
        }
        this.f72577a.putInt(i);
    }

    /* JADX INFO: renamed from: n */
    public void m79781n(long j) throws a {
        m79773k(j);
    }

    /* JADX INFO: renamed from: o */
    public void m79782o(int i) throws a {
        while ((i & C3734a.f5361g) != 0) {
            m79777m((i & ScanResult.TX_POWER_NOT_PRESENT) | 128);
            i >>>= 7;
        }
        m79777m(i);
    }

    /* JADX INFO: renamed from: p */
    public void m79783p(int i) throws a {
        m79780n(i);
    }

    /* JADX INFO: renamed from: q */
    public void m79784q(int i) throws a {
        m79782o(m79737i(i));
    }

    /* JADX INFO: renamed from: r */
    public void m79785r(int i) throws a {
        m79782o(i);
    }
}
