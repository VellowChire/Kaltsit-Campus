package com.byazt.p492kw;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.text.Typography;

/* JADX INFO: renamed from: com.byazt.kw.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1074, 15})
public final class C8746t implements InterfaceC8734dt, InterfaceC8738i, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: t */
    public static final byte[] f38802t = {48, DXNanoExpressionOPCode.OP_LOAD, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, DXNanoExpressionOPCode.MAX_COUNT, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* JADX INFO: renamed from: a */
    public long f38803a;

    /* JADX INFO: renamed from: vf */
    public C8742lg f38804vf;

    @Override // com.byazt.p492kw.InterfaceC8739jq, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // com.byazt.p492kw.InterfaceC8734dt
    /* JADX INFO: renamed from: dt, reason: merged with bridge method [inline-methods] */
    public C8746t mo40537ot() {
        return this;
    }

    @Override // com.byazt.p492kw.InterfaceC8734dt, com.byazt.p492kw.InterfaceC8739jq, java.io.Flushable
    public void flush() {
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // com.byazt.p492kw.InterfaceC8734dt
    /* JADX INFO: renamed from: t */
    public C8746t mo40540t() {
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final long m40604a() {
        return this.f38803a;
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: i */
    public boolean mo40554i() {
        return this.f38803a == 0;
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: vf */
    public void mo40564vf(long j) throws EOFException {
        if (this.f38803a < j) {
            throw new EOFException();
        }
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: w */
    public InputStream mo40568w() {
        return new InputStream() { // from class: com.byazt.kw.t.1
            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // java.io.InputStream
            public int read() {
                C8746t c8746t = C8746t.this;
                if (c8746t.f38803a > 0) {
                    return c8746t.mo40569y() & 255;
                }
                return -1;
            }

            @Override // java.io.InputStream
            public int read(byte[] bArr, int i, int i2) {
                return C8746t.this.m40621vf(bArr, i, i2);
            }

            @Override // java.io.InputStream
            public int available() {
                return (int) Math.min(C8746t.this.f38803a, 2147483647L);
            }

            public String toString() {
                return C8746t.this + ".inputStream()";
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public final C8746t m40625vf(C8746t c8746t, long j, long j2) {
        if (c8746t == null) {
            throw new IllegalArgumentException("out == null");
        }
        C8744ot.m40598vf(this.f38803a, j, j2);
        if (j2 == 0) {
            return this;
        }
        c8746t.f38803a += j2;
        C8742lg c8742lg = this.f38804vf;
        while (true) {
            int i = c8742lg.f38795t;
            int i2 = c8742lg.f38791a;
            if (j < i - i2) {
                break;
            }
            j -= (long) (i - i2);
            c8742lg = c8742lg.f38797w;
        }
        while (j2 > 0) {
            C8742lg c8742lgM40591vf = c8742lg.m40591vf();
            int i3 = (int) (((long) c8742lgM40591vf.f38791a) + j);
            c8742lgM40591vf.f38791a = i3;
            c8742lgM40591vf.f38795t = Math.min(i3 + ((int) j2), c8742lgM40591vf.f38795t);
            C8742lg c8742lg2 = c8746t.f38804vf;
            if (c8742lg2 == null) {
                c8742lgM40591vf.f38794mj = c8742lgM40591vf;
                c8742lgM40591vf.f38797w = c8742lgM40591vf;
                c8746t.f38804vf = c8742lgM40591vf;
            } else {
                c8742lg2.f38794mj.m40593vf(c8742lgM40591vf);
            }
            j2 -= (long) (c8742lgM40591vf.f38795t - c8742lgM40591vf.f38791a);
            c8742lg = c8742lg.f38797w;
            j = 0;
        }
        return this;
    }

    /* JADX INFO: renamed from: mj */
    public final long m40618mj() {
        long j = this.f38803a;
        if (j == 0) {
            return 0L;
        }
        C8742lg c8742lg = this.f38804vf.f38794mj;
        int i = c8742lg.f38795t;
        return (i >= 8192 || !c8742lg.f38793i) ? j : j - ((long) (i - c8742lg.f38791a));
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: y */
    public byte mo40569y() {
        long j = this.f38803a;
        if (j == 0) {
            throw new IllegalStateException("size == 0");
        }
        C8742lg c8742lg = this.f38804vf;
        int i = c8742lg.f38791a;
        int i2 = c8742lg.f38795t;
        int i3 = i + 1;
        byte b = c8742lg.f38796vf[i];
        this.f38803a = j - 1;
        if (i3 == i2) {
            this.f38804vf = c8742lg.m40589a();
            C8745qa.m40602vf(c8742lg);
        } else {
            c8742lg.f38791a = i3;
        }
        return b;
    }

    /* JADX INFO: renamed from: a */
    public final byte m40603a(long j) {
        int i;
        C8744ot.m40598vf(this.f38803a, j, 1L);
        long j2 = this.f38803a;
        if (j2 - j > j) {
            C8742lg c8742lg = this.f38804vf;
            while (true) {
                int i2 = c8742lg.f38795t;
                int i3 = c8742lg.f38791a;
                long j3 = i2 - i3;
                if (j >= j3) {
                    j -= j3;
                    c8742lg = c8742lg.f38797w;
                } else {
                    return c8742lg.f38796vf[i3 + ((int) j)];
                }
            }
        } else {
            long j4 = j - j2;
            try {
                C8742lg c8742lg2 = this.f38804vf;
                do {
                    c8742lg2 = c8742lg2.f38794mj;
                    int i4 = c8742lg2.f38795t;
                    i = c8742lg2.f38791a;
                    j4 += (long) (i4 - i);
                } while (j4 < 0);
                return c8742lg2.f38796vf[i + ((int) j4)];
            } catch (NullPointerException unused) {
                return (byte) 0;
            }
        }
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: g */
    public short mo40552g() {
        long j = this.f38803a;
        if (j < 2) {
            throw new IllegalStateException("size < 2: " + this.f38803a);
        }
        C8742lg c8742lg = this.f38804vf;
        int i = c8742lg.f38791a;
        int i2 = c8742lg.f38795t;
        if (i2 - i < 2) {
            return (short) (((mo40569y() & 255) << 8) | (mo40569y() & 255));
        }
        byte[] bArr = c8742lg.f38796vf;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        this.f38803a = j - 2;
        if (i5 == i2) {
            this.f38804vf = c8742lg.m40589a();
            C8745qa.m40602vf(c8742lg);
        } else {
            c8742lg.f38791a = i5;
        }
        return (short) i6;
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: fo */
    public int mo40551fo() {
        long j = this.f38803a;
        if (j < 4) {
            throw new IllegalStateException("size < 4: " + this.f38803a);
        }
        C8742lg c8742lg = this.f38804vf;
        int i = c8742lg.f38791a;
        int i2 = c8742lg.f38795t;
        if (i2 - i < 4) {
            return ((mo40569y() & 255) << 24) | ((mo40569y() & 255) << 16) | ((mo40569y() & 255) << 8) | (mo40569y() & 255);
        }
        byte[] bArr = c8742lg.f38796vf;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & 255) | i4;
        this.f38803a = j - 4;
        if (i5 == i2) {
            this.f38804vf = c8742lg.m40589a();
            C8745qa.m40602vf(c8742lg);
        } else {
            c8742lg.f38791a = i5;
        }
        return i6;
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: z */
    public short mo40571z() {
        return C8744ot.m40597vf(mo40552g());
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: l */
    public int mo40556l() {
        return C8744ot.m40596vf(mo40551fo());
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009c A[EDGE_INSN: B:43:0x009c->B:37:0x009c BREAK  A[LOOP:0: B:5:0x000b->B:45:?], SYNTHETIC] */
    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: ju */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo40555ju() {
        int i;
        if (this.f38803a == 0) {
            throw new IllegalStateException("size == 0");
        }
        int i2 = 0;
        boolean z = false;
        long j = 0;
        do {
            C8742lg c8742lg = this.f38804vf;
            byte[] bArr = c8742lg.f38796vf;
            int i3 = c8742lg.f38791a;
            int i4 = c8742lg.f38795t;
            while (i3 < i4) {
                byte b = bArr[i3];
                if (b >= 48 && b <= 57) {
                    i = b - 48;
                } else if (b >= 97 && b <= 102) {
                    i = b - 87;
                } else if (b >= 65 && b <= 70) {
                    i = b - 55;
                } else {
                    if (i2 == 0) {
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + Integer.toHexString(b));
                    }
                    z = true;
                    if (i3 != i4) {
                        this.f38804vf = c8742lg.m40589a();
                        C8745qa.m40602vf(c8742lg);
                    } else {
                        c8742lg.f38791a = i3;
                    }
                    if (!z) {
                        break;
                    }
                }
                if (((-1152921504606846976L) & j) != 0) {
                    throw new NumberFormatException("Number too large: " + new C8746t().mo40542z(j).mo40534g((int) b).m40617lg());
                }
                j = (j << 4) | ((long) i);
                i3++;
                i2++;
            }
            if (i3 != i4) {
            }
            if (!z) {
            }
        } while (this.f38804vf != null);
        this.f38803a -= (long) i2;
        return j;
    }

    /* JADX INFO: renamed from: h */
    public C8749w m40614h() throws EOFException {
        return new C8749w(mo40550cz());
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: t */
    public C8749w mo40560t(long j) throws EOFException {
        return new C8749w(mo40557mj(j));
    }

    /* JADX INFO: renamed from: lg */
    public String m40617lg() {
        try {
            return m40630vf(this.f38803a, C8744ot.f38799vf);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    /* JADX INFO: renamed from: dt */
    public String m40611dt(long j) throws EOFException {
        return m40630vf(j, C8744ot.f38799vf);
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: vf */
    public String mo40563vf(Charset charset) {
        try {
            return m40630vf(this.f38803a, charset);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public String m40630vf(long j, Charset charset) throws EOFException {
        C8744ot.m40598vf(this.f38803a, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
        }
        if (j == 0) {
            return "";
        }
        C8742lg c8742lg = this.f38804vf;
        int i = c8742lg.f38791a;
        if (((long) i) + j > c8742lg.f38795t) {
            return new String(mo40557mj(j), charset);
        }
        String str = new String(c8742lg.f38796vf, i, (int) j, charset);
        int i2 = (int) (((long) c8742lg.f38791a) + j);
        c8742lg.f38791a = i2;
        this.f38803a -= j;
        if (i2 == c8742lg.f38795t) {
            this.f38804vf = c8742lg.m40589a();
            C8745qa.m40602vf(c8742lg);
        }
        return str;
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: qa */
    public String mo40558qa() throws EOFException {
        return mo40553i(LongCompanionObject.MAX_VALUE);
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: i */
    public String mo40553i(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException("limit < 0: ".concat(String.valueOf(j)));
        }
        long j2 = LongCompanionObject.MAX_VALUE;
        if (j != LongCompanionObject.MAX_VALUE) {
            j2 = j + 1;
        }
        long jM40622vf = m40622vf((byte) 10, 0L, j2);
        if (jM40622vf != -1) {
            return m40633w(jM40622vf);
        }
        if (j2 < m40604a() && m40603a(j2 - 1) == 13 && m40603a(j2) == 10) {
            return m40633w(j2);
        }
        C8746t c8746t = new C8746t();
        m40625vf(c8746t, 0L, Math.min(32L, m40604a()));
        throw new EOFException("\\n not found: limit=" + Math.min(m40604a(), j) + " content=" + c8746t.m40614h().mo40521i() + Typography.ellipsis);
    }

    /* JADX INFO: renamed from: w */
    public String m40633w(long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (m40603a(j2) == 13) {
                String strM40611dt = m40611dt(j2);
                mo40570y(2L);
                return strM40611dt;
            }
        }
        String strM40611dt2 = m40611dt(j);
        mo40570y(1L);
        return strM40611dt2;
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: cz */
    public byte[] mo40550cz() throws EOFException {
        return mo40557mj(this.f38803a);
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: mj */
    public byte[] mo40557mj(long j) throws EOFException {
        C8744ot.m40598vf(this.f38803a, 0L, j);
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
        }
        byte[] bArr = new byte[(int) j];
        mo40565vf(bArr);
        return bArr;
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: vf */
    public void mo40565vf(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int iM40621vf = m40621vf(bArr, i, bArr.length - i);
            if (iM40621vf == -1) {
                throw new EOFException();
            }
            i += iM40621vf;
        }
    }

    /* JADX INFO: renamed from: vf */
    public int m40621vf(byte[] bArr, int i, int i2) {
        C8744ot.m40598vf(bArr.length, i, i2);
        C8742lg c8742lg = this.f38804vf;
        if (c8742lg == null) {
            return -1;
        }
        int iMin = Math.min(i2, c8742lg.f38795t - c8742lg.f38791a);
        System.arraycopy(c8742lg.f38796vf, c8742lg.f38791a, bArr, i, iMin);
        int i3 = c8742lg.f38791a + iMin;
        c8742lg.f38791a = i3;
        this.f38803a -= (long) iMin;
        if (i3 == c8742lg.f38795t) {
            this.f38804vf = c8742lg.m40589a();
            C8745qa.m40602vf(c8742lg);
        }
        return iMin;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        C8742lg c8742lg = this.f38804vf;
        if (c8742lg == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), c8742lg.f38795t - c8742lg.f38791a);
        byteBuffer.put(c8742lg.f38796vf, c8742lg.f38791a, iMin);
        int i = c8742lg.f38791a + iMin;
        c8742lg.f38791a = i;
        this.f38803a -= (long) iMin;
        if (i == c8742lg.f38795t) {
            this.f38804vf = c8742lg.m40589a();
            C8745qa.m40602vf(c8742lg);
        }
        return iMin;
    }

    /* JADX INFO: renamed from: jq */
    public final void m40616jq() {
        try {
            mo40570y(this.f38803a);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: y */
    public void mo40570y(long j) throws EOFException {
        C8742lg c8742lg;
        while (j > 0 && (c8742lg = this.f38804vf) != null) {
            int iMin = (int) Math.min(j, c8742lg.f38795t - c8742lg.f38791a);
            long j2 = iMin;
            this.f38803a -= j2;
            j -= j2;
            C8742lg c8742lg2 = this.f38804vf;
            int i = c8742lg2.f38791a + iMin;
            c8742lg2.f38791a = i;
            if (i == c8742lg2.f38795t) {
                this.f38804vf = c8742lg2.m40589a();
                C8745qa.m40602vf(c8742lg2);
            }
        }
    }

    @Override // com.byazt.p492kw.InterfaceC8734dt
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public C8746t mo40532a(C8749w c8749w) {
        if (c8749w == null) {
            throw new IllegalArgumentException("byteString == null");
        }
        c8749w.mo40527vf(this);
        return this;
    }

    @Override // com.byazt.p492kw.InterfaceC8734dt
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public C8746t mo40533a(String str) {
        return m40628vf(str, 0, str.length());
    }

    /* JADX INFO: renamed from: vf */
    public C8746t m40628vf(String str, int i, int i2) {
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
                C8742lg c8742lgM40615i = m40615i(1);
                byte[] bArr = c8742lgM40615i.f38796vf;
                int i3 = c8742lgM40615i.f38795t - i;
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
                int i5 = c8742lgM40615i.f38795t;
                int i6 = (i3 + i) - i5;
                c8742lgM40615i.f38795t = i5 + i6;
                this.f38803a += (long) i6;
            } else {
                if (cCharAt2 < 2048) {
                    mo40534g((cCharAt2 >> 6) | 192);
                    mo40534g((cCharAt2 & '?') | 128);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    mo40534g((cCharAt2 >> '\f') | 224);
                    mo40534g(((cCharAt2 >> 6) & 63) | 128);
                    mo40534g((cCharAt2 & '?') | 128);
                } else {
                    int i7 = i + 1;
                    char cCharAt3 = i7 < i2 ? str.charAt(i7) : (char) 0;
                    if (cCharAt2 > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                        mo40534g(63);
                        i = i7;
                    } else {
                        int i8 = (((cCharAt2 & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                        mo40534g((i8 >> 18) | 240);
                        mo40534g(((i8 >> 12) & 63) | 128);
                        mo40534g(((i8 >> 6) & 63) | 128);
                        mo40534g((i8 & 63) | 128);
                        i += 2;
                    }
                }
                i++;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C8746t m40624vf(int i) {
        if (i < 128) {
            mo40534g(i);
        } else if (i < 2048) {
            mo40534g((i >> 6) | 192);
            mo40534g((i & 63) | 128);
        } else if (i < 65536) {
            if (i >= 55296 && i <= 57343) {
                mo40534g(63);
            } else {
                mo40534g((i >> 12) | 224);
                mo40534g(((i >> 6) & 63) | 128);
                mo40534g((i & 63) | 128);
            }
        } else if (i <= 1114111) {
            mo40534g((i >> 18) | 240);
            mo40534g(((i >> 12) & 63) | 128);
            mo40534g(((i >> 6) & 63) | 128);
            mo40534g((i & 63) | 128);
        } else {
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
        }
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C8746t m40629vf(String str, int i, int i2, Charset charset) {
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
        if (charset.equals(C8744ot.f38799vf)) {
            return m40628vf(str, i, i2);
        }
        byte[] bytes = str.substring(i, i2).getBytes(charset);
        return mo40539t(bytes, 0, bytes.length);
    }

    @Override // com.byazt.p492kw.InterfaceC8734dt
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C8746t mo40538t(byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        return mo40539t(bArr, 0, bArr.length);
    }

    @Override // com.byazt.p492kw.InterfaceC8734dt
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C8746t mo40539t(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = i2;
        C8744ot.m40598vf(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            C8742lg c8742lgM40615i = m40615i(1);
            int iMin = Math.min(i3 - i, 8192 - c8742lgM40615i.f38795t);
            System.arraycopy(bArr, i, c8742lgM40615i.f38796vf, c8742lgM40615i.f38795t, iMin);
            i += iMin;
            c8742lgM40615i.f38795t += iMin;
        }
        this.f38803a += j;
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
            C8742lg c8742lgM40615i = m40615i(1);
            int iMin = Math.min(i, 8192 - c8742lgM40615i.f38795t);
            byteBuffer.get(c8742lgM40615i.f38796vf, c8742lgM40615i.f38795t, iMin);
            i -= iMin;
            c8742lgM40615i.f38795t += iMin;
        }
        this.f38803a += (long) iRemaining;
        return iRemaining;
    }

    /* JADX INFO: renamed from: vf */
    public long m40623vf(InterfaceC8747tn interfaceC8747tn) throws IOException {
        if (interfaceC8747tn == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long jMo35050vf = interfaceC8747tn.mo35050vf(this, 8192L);
            if (jMo35050vf == -1) {
                return j;
            }
            j += jMo35050vf;
        }
    }

    @Override // com.byazt.p492kw.InterfaceC8734dt
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C8746t mo40534g(int i) {
        C8742lg c8742lgM40615i = m40615i(1);
        byte[] bArr = c8742lgM40615i.f38796vf;
        int i2 = c8742lgM40615i.f38795t;
        c8742lgM40615i.f38795t = i2 + 1;
        bArr[i2] = (byte) i;
        this.f38803a++;
        return this;
    }

    @Override // com.byazt.p492kw.InterfaceC8734dt
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public C8746t mo40541y(int i) {
        C8742lg c8742lgM40615i = m40615i(2);
        byte[] bArr = c8742lgM40615i.f38796vf;
        int i2 = c8742lgM40615i.f38795t;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        c8742lgM40615i.f38795t = i2 + 2;
        this.f38803a += 2;
        return this;
    }

    @Override // com.byazt.p492kw.InterfaceC8734dt
    /* JADX INFO: renamed from: dt, reason: merged with bridge method [inline-methods] */
    public C8746t mo40536mj(int i) {
        C8742lg c8742lgM40615i = m40615i(4);
        byte[] bArr = c8742lgM40615i.f38796vf;
        int i2 = c8742lgM40615i.f38795t;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        c8742lgM40615i.f38795t = i2 + 4;
        this.f38803a += 4;
        return this;
    }

    @Override // com.byazt.p492kw.InterfaceC8734dt
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public C8746t mo40535l(long j) {
        boolean z;
        if (j == 0) {
            return mo40534g(48);
        }
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                return mo40533a("-9223372036854775808");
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
        C8742lg c8742lgM40615i = m40615i(i);
        byte[] bArr = c8742lgM40615i.f38796vf;
        int i2 = c8742lgM40615i.f38795t + i;
        while (j != 0) {
            i2--;
            bArr[i2] = f38802t[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        c8742lgM40615i.f38795t += i;
        this.f38803a += (long) i;
        return this;
    }

    @Override // com.byazt.p492kw.InterfaceC8734dt
    /* JADX INFO: renamed from: fo, reason: merged with bridge method [inline-methods] */
    public C8746t mo40542z(long j) {
        if (j == 0) {
            return mo40534g(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        C8742lg c8742lgM40615i = m40615i(iNumberOfTrailingZeros);
        byte[] bArr = c8742lgM40615i.f38796vf;
        int i = c8742lgM40615i.f38795t;
        for (int i2 = (i + iNumberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = f38802t[(int) (15 & j)];
            j >>>= 4;
        }
        c8742lgM40615i.f38795t += iNumberOfTrailingZeros;
        this.f38803a += (long) iNumberOfTrailingZeros;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public C8742lg m40615i(int i) {
        if (i <= 0 || i > 8192) {
            throw new IllegalArgumentException();
        }
        C8742lg c8742lg = this.f38804vf;
        if (c8742lg == null) {
            C8742lg c8742lgM40601vf = C8745qa.m40601vf();
            this.f38804vf = c8742lgM40601vf;
            c8742lgM40601vf.f38794mj = c8742lgM40601vf;
            c8742lgM40601vf.f38797w = c8742lgM40601vf;
            return c8742lgM40601vf;
        }
        C8742lg c8742lg2 = c8742lg.f38794mj;
        return (c8742lg2.f38795t + i > 8192 || !c8742lg2.f38793i) ? c8742lg2.m40593vf(C8745qa.m40601vf()) : c8742lg2;
    }

    @Override // com.byazt.p492kw.InterfaceC8739jq
    /* JADX INFO: renamed from: a_ */
    public void mo26979a_(C8746t c8746t, long j) {
        C8742lg c8742lg;
        if (c8746t == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (c8746t == this) {
            throw new IllegalArgumentException("source == this");
        }
        C8744ot.m40598vf(c8746t.f38803a, 0L, j);
        while (j > 0 && (c8742lg = c8746t.f38804vf) != null) {
            if (j < c8742lg.f38795t - c8742lg.f38791a) {
                C8742lg c8742lg2 = this.f38804vf;
                C8742lg c8742lg3 = c8742lg2 != null ? c8742lg2.f38794mj : null;
                if (c8742lg3 != null && c8742lg3.f38793i) {
                    if ((((long) c8742lg3.f38795t) + j) - ((long) (c8742lg3.f38792dt ? 0 : c8742lg3.f38791a)) <= 8192) {
                        c8742lg.m40594vf(c8742lg3, (int) j);
                        c8746t.f38803a -= j;
                        this.f38803a += j;
                        return;
                    }
                }
                c8746t.f38804vf = c8742lg.m40592vf((int) j);
            }
            C8742lg c8742lg4 = c8746t.f38804vf;
            long j2 = c8742lg4.f38795t - c8742lg4.f38791a;
            c8746t.f38804vf = c8742lg4.m40589a();
            C8742lg c8742lg5 = this.f38804vf;
            if (c8742lg5 == null) {
                this.f38804vf = c8742lg4;
                c8742lg4.f38794mj = c8742lg4;
                c8742lg4.f38797w = c8742lg4;
            } else {
                c8742lg5.f38794mj.m40593vf(c8742lg4).m40590t();
            }
            c8746t.f38803a -= j2;
            this.f38803a += j2;
            j -= j2;
        }
    }

    @Override // com.byazt.p492kw.InterfaceC8747tn
    /* JADX INFO: renamed from: vf */
    public long mo35050vf(C8746t c8746t, long j) {
        if (c8746t == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        long j2 = this.f38803a;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        c8746t.mo26979a_(this, j);
        return j;
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: vf */
    public long mo40561vf(byte b) {
        return m40622vf(b, 0L, LongCompanionObject.MAX_VALUE);
    }

    /* JADX INFO: renamed from: vf */
    public long m40622vf(byte b, long j, long j2) {
        C8742lg c8742lg;
        long j3 = 0;
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.f38803a), Long.valueOf(j), Long.valueOf(j2)));
        }
        long j4 = this.f38803a;
        long j5 = j2 > j4 ? j4 : j2;
        if (j == j5 || (c8742lg = this.f38804vf) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                c8742lg = c8742lg.f38794mj;
                j4 -= (long) (c8742lg.f38795t - c8742lg.f38791a);
            }
        } else {
            while (true) {
                long j6 = ((long) (c8742lg.f38795t - c8742lg.f38791a)) + j3;
                if (j6 >= j) {
                    break;
                }
                c8742lg = c8742lg.f38797w;
                j3 = j6;
            }
            j4 = j3;
        }
        long j7 = j;
        while (j4 < j5) {
            byte[] bArr = c8742lg.f38796vf;
            int iMin = (int) Math.min(c8742lg.f38795t, (((long) c8742lg.f38791a) + j5) - j4);
            for (int i = (int) ((((long) c8742lg.f38791a) + j7) - j4); i < iMin; i++) {
                if (bArr[i] == b) {
                    return ((long) (i - c8742lg.f38791a)) + j4;
                }
            }
            j4 += (long) (c8742lg.f38795t - c8742lg.f38791a);
            c8742lg = c8742lg.f38797w;
            j7 = j4;
        }
        return -1L;
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: vf */
    public boolean mo40566vf(long j, C8749w c8749w) {
        return m40631vf(j, c8749w, 0, c8749w.mo40522mj());
    }

    /* JADX INFO: renamed from: vf */
    public boolean m40631vf(long j, C8749w c8749w, int i, int i2) {
        if (j < 0 || i < 0 || i2 < 0 || this.f38803a - j < i2 || c8749w.mo40522mj() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            if (m40603a(((long) i3) + j) != c8749w.mo40524vf(i + i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.byazt.p492kw.InterfaceC8739jq
    /* JADX INFO: renamed from: vf */
    public C8732c mo40572vf() {
        return C8732c.f38766t;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8746t)) {
            return false;
        }
        C8746t c8746t = (C8746t) obj;
        long j = this.f38803a;
        if (j != c8746t.f38803a) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        C8742lg c8742lg = this.f38804vf;
        C8742lg c8742lg2 = c8746t.f38804vf;
        int i = c8742lg.f38791a;
        int i2 = c8742lg2.f38791a;
        while (j2 < this.f38803a) {
            long jMin = Math.min(c8742lg.f38795t - i, c8742lg2.f38795t - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (c8742lg.f38796vf[i] != c8742lg2.f38796vf[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == c8742lg.f38795t) {
                c8742lg = c8742lg.f38797w;
                i = c8742lg.f38791a;
            }
            if (i2 == c8742lg2.f38795t) {
                c8742lg2 = c8742lg2.f38797w;
                i2 = c8742lg2.f38791a;
            }
            j2 += jMin;
        }
        return true;
    }

    public int hashCode() {
        C8742lg c8742lg = this.f38804vf;
        if (c8742lg == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = c8742lg.f38795t;
            for (int i3 = c8742lg.f38791a; i3 < i2; i3++) {
                i = (i * 31) + c8742lg.f38796vf[i3];
            }
            c8742lg = c8742lg.f38797w;
        } while (c8742lg != this.f38804vf);
        return i;
    }

    public String toString() {
        return m40608c().toString();
    }

    /* JADX INFO: renamed from: tn, reason: merged with bridge method [inline-methods] */
    public C8746t clone() {
        C8746t c8746t = new C8746t();
        if (this.f38803a == 0) {
            return c8746t;
        }
        C8742lg c8742lgM40591vf = this.f38804vf.m40591vf();
        c8746t.f38804vf = c8742lgM40591vf;
        c8742lgM40591vf.f38794mj = c8742lgM40591vf;
        c8742lgM40591vf.f38797w = c8742lgM40591vf;
        C8742lg c8742lg = this.f38804vf;
        while (true) {
            c8742lg = c8742lg.f38797w;
            if (c8742lg != this.f38804vf) {
                c8746t.f38804vf.f38794mj.m40593vf(c8742lg.m40591vf());
            } else {
                c8746t.f38803a = this.f38803a;
                return c8746t;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final C8749w m40608c() {
        long j = this.f38803a;
        if (j > 2147483647L) {
            throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.f38803a);
        }
        return m40632w((int) j);
    }

    /* JADX INFO: renamed from: w */
    public final C8749w m40632w(int i) {
        if (i == 0) {
            return C8749w.f38816a;
        }
        return new C8733cz(this, i);
    }
}
