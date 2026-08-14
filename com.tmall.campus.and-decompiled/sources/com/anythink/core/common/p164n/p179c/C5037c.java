package com.anythink.core.common.p164n.p179c;

import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.text.Typography;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: renamed from: com.anythink.core.common.n.c.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C5037c implements InterfaceC5038d, InterfaceC5039e, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: a */
    static final int f16577a = 65533;

    /* JADX INFO: renamed from: d */
    private static final byte[] f16578d = {48, DXNanoExpressionOPCode.OP_LOAD, DXNanoExpressionOPCode.OP_CALL_MEGA_CALLBACK, DXNanoExpressionOPCode.MAX_COUNT, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* JADX INFO: renamed from: b */
    C5053s f16579b;

    /* JADX INFO: renamed from: c */
    long f16580c;

    /* JADX INFO: renamed from: B */
    private C5037c m13030B() {
        return this;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: A */
    public final /* bridge */ /* synthetic */ InterfaceC5038d mo13055A() {
        return this;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d, com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: c */
    public final C5037c mo13094c() {
        return this;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: d */
    public final C5037c mo13098d() {
        return this;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: f */
    public final InterfaceC5038d mo13107f() {
        return this;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d, com.anythink.core.common.p164n.p179c.InterfaceC5056v, java.io.Flushable
    public final void flush() {
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final long m13080b() {
        return this.f16580c;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: e */
    public final OutputStream mo13104e() {
        return new OutputStream() { // from class: com.anythink.core.common.n.c.c.1
            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public final void flush() {
            }

            @Override // java.io.OutputStream
            public final void write(int i) {
                C5037c.this.mo13125l((int) ((byte) i));
            }

            @Override // java.io.OutputStream
            public final void write(byte[] bArr, int i, int i2) {
                C5037c.this.mo13097c(bArr, i, i2);
            }

            public final String toString() {
                return C5037c.this + ".outputStream()";
            }
        };
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: g */
    public final boolean mo13111g() {
        return this.f16580c == 0;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: a */
    public final void mo13077a(long j) throws EOFException {
        if (this.f16580c < j) {
            throw new EOFException();
        }
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: b */
    public final boolean mo13091b(long j) {
        return this.f16580c >= j;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: h */
    public final InterfaceC5039e mo13113h() {
        return C5048n.m13228a(new C5050p(this));
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: i */
    public final InputStream mo13116i() {
        return new InputStream() { // from class: com.anythink.core.common.n.c.c.2
            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
            }

            @Override // java.io.InputStream
            public final int read() {
                C5037c c5037c = C5037c.this;
                if (c5037c.f16580c > 0) {
                    return c5037c.mo13121k() & 255;
                }
                return -1;
            }

            @Override // java.io.InputStream
            public final int read(byte[] bArr, int i, int i2) {
                return C5037c.this.mo13059a(bArr, i, i2);
            }

            @Override // java.io.InputStream
            public final int available() {
                return (int) Math.min(C5037c.this.f16580c, 2147483647L);
            }

            public final String toString() {
                return C5037c.this + ".inputStream()";
            }
        };
    }

    /* JADX INFO: renamed from: a */
    private C5037c m13042a(OutputStream outputStream) throws IOException {
        long j = this.f16580c;
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        C5059y.m13265a(j, 0L, j);
        if (j != 0) {
            C5053s c5053s = this.f16579b;
            long j2 = 0;
            while (true) {
                int i = c5053s.f16650e;
                int i2 = c5053s.f16649d;
                if (j2 < i - i2) {
                    break;
                }
                j2 -= (long) (i - i2);
                c5053s = c5053s.f16653h;
            }
            while (j > 0) {
                int i3 = (int) (((long) c5053s.f16649d) + j2);
                int iMin = (int) Math.min(c5053s.f16650e - i3, j);
                outputStream.write(c5053s.f16648c, i3, iMin);
                j -= (long) iMin;
                c5053s = c5053s.f16653h;
                j2 = 0;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    private C5037c m13044a(OutputStream outputStream, long j, long j2) throws IOException {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        C5059y.m13265a(this.f16580c, 0L, j2);
        if (j2 == 0) {
            return this;
        }
        C5053s c5053s = this.f16579b;
        while (true) {
            int i = c5053s.f16650e;
            int i2 = c5053s.f16649d;
            if (j < i - i2) {
                break;
            }
            j -= (long) (i - i2);
            c5053s = c5053s.f16653h;
        }
        while (j2 > 0) {
            int i3 = (int) (((long) c5053s.f16649d) + j);
            int iMin = (int) Math.min(c5053s.f16650e - i3, j2);
            outputStream.write(c5053s.f16648c, i3, iMin);
            j2 -= (long) iMin;
            c5053s = c5053s.f16653h;
            j = 0;
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    public final C5037c m13068a(C5037c c5037c, long j, long j2) {
        if (c5037c == null) {
            throw new IllegalArgumentException("out == null");
        }
        C5059y.m13265a(this.f16580c, j, j2);
        if (j2 == 0) {
            return this;
        }
        c5037c.f16580c += j2;
        C5053s c5053s = this.f16579b;
        while (true) {
            int i = c5053s.f16650e;
            int i2 = c5053s.f16649d;
            if (j < i - i2) {
                break;
            }
            j -= (long) (i - i2);
            c5053s = c5053s.f16653h;
        }
        while (j2 > 0) {
            C5053s c5053sM13247a = c5053s.m13247a();
            int i3 = (int) (((long) c5053sM13247a.f16649d) + j);
            c5053sM13247a.f16649d = i3;
            c5053sM13247a.f16650e = Math.min(i3 + ((int) j2), c5053sM13247a.f16650e);
            C5053s c5053s2 = c5037c.f16579b;
            if (c5053s2 == null) {
                c5053sM13247a.f16654i = c5053sM13247a;
                c5053sM13247a.f16653h = c5053sM13247a;
                c5037c.f16579b = c5053sM13247a;
            } else {
                c5053s2.f16654i.m13249a(c5053sM13247a);
            }
            j2 -= (long) (c5053sM13247a.f16650e - c5053sM13247a.f16649d);
            c5053s = c5053s.f16653h;
            j = 0;
        }
        return this;
    }

    /* JADX INFO: renamed from: b */
    private C5037c m13049b(OutputStream outputStream) throws IOException {
        long j = this.f16580c;
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        C5059y.m13265a(j, 0L, j);
        C5053s c5053s = this.f16579b;
        while (j > 0) {
            int iMin = (int) Math.min(j, c5053s.f16650e - c5053s.f16649d);
            outputStream.write(c5053s.f16648c, c5053s.f16649d, iMin);
            int i = c5053s.f16649d + iMin;
            c5053s.f16649d = i;
            long j2 = iMin;
            this.f16580c -= j2;
            j -= j2;
            if (i == c5053s.f16650e) {
                C5053s c5053sM13252c = c5053s.m13252c();
                this.f16579b = c5053sM13252c;
                C5054t.m13255a(c5053s);
                c5053s = c5053sM13252c;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    private C5037c m13043a(OutputStream outputStream, long j) throws IOException {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        }
        C5059y.m13265a(this.f16580c, 0L, j);
        C5053s c5053s = this.f16579b;
        while (j > 0) {
            int iMin = (int) Math.min(j, c5053s.f16650e - c5053s.f16649d);
            outputStream.write(c5053s.f16648c, c5053s.f16649d, iMin);
            int i = c5053s.f16649d + iMin;
            c5053s.f16649d = i;
            long j2 = iMin;
            this.f16580c -= j2;
            j -= j2;
            if (i == c5053s.f16650e) {
                C5053s c5053sM13252c = c5053s.m13252c();
                this.f16579b = c5053sM13252c;
                C5054t.m13255a(c5053s);
                c5053s = c5053sM13252c;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: a */
    private C5037c m13040a(InputStream inputStream) throws IOException {
        m13046a(inputStream, LongCompanionObject.MAX_VALUE, true);
        return this;
    }

    /* JADX INFO: renamed from: a */
    private C5037c m13041a(InputStream inputStream, long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        m13046a(inputStream, j, false);
        return this;
    }

    /* JADX INFO: renamed from: a */
    private void m13046a(InputStream inputStream, long j, boolean z) throws IOException {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        while (true) {
            if (j <= 0 && !z) {
                return;
            }
            C5053s c5053sM13109g = m13109g(1);
            int i = inputStream.read(c5053sM13109g.f16648c, c5053sM13109g.f16650e, (int) Math.min(j, 8192 - c5053sM13109g.f16650e));
            if (i == -1) {
                if (!z) {
                    throw new EOFException();
                }
                return;
            } else {
                c5053sM13109g.f16650e += i;
                long j2 = i;
                this.f16580c += j2;
                j -= j2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final long m13118j() {
        long j = this.f16580c;
        if (j == 0) {
            return 0L;
        }
        C5053s c5053s = this.f16579b.f16654i;
        int i = c5053s.f16650e;
        return (i >= 8192 || !c5053s.f16652g) ? j : j - ((long) (i - c5053s.f16649d));
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: k */
    public final byte mo13121k() {
        long j = this.f16580c;
        if (j == 0) {
            throw new IllegalStateException("size == 0");
        }
        C5053s c5053s = this.f16579b;
        int i = c5053s.f16649d;
        int i2 = c5053s.f16650e;
        int i3 = i + 1;
        byte b = c5053s.f16648c[i];
        this.f16580c = j - 1;
        if (i3 == i2) {
            this.f16579b = c5053s.m13252c();
            C5054t.m13255a(c5053s);
        } else {
            c5053s.f16649d = i3;
        }
        return b;
    }

    /* JADX INFO: renamed from: c */
    public final byte m13092c(long j) {
        int i;
        C5059y.m13265a(this.f16580c, j, 1L);
        long j2 = this.f16580c;
        if (j2 - j > j) {
            C5053s c5053s = this.f16579b;
            while (true) {
                int i2 = c5053s.f16650e;
                int i3 = c5053s.f16649d;
                long j3 = i2 - i3;
                if (j >= j3) {
                    j -= j3;
                    c5053s = c5053s.f16653h;
                } else {
                    return c5053s.f16648c[i3 + ((int) j)];
                }
            }
        } else {
            long j4 = j - j2;
            C5053s c5053s2 = this.f16579b;
            do {
                c5053s2 = c5053s2.f16654i;
                int i4 = c5053s2.f16650e;
                i = c5053s2.f16649d;
                j4 += (long) (i4 - i);
            } while (j4 < 0);
            return c5053s2.f16648c[i + ((int) j4)];
        }
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: l */
    public final short mo13126l() {
        long j = this.f16580c;
        if (j < 2) {
            throw new IllegalStateException("size < 2: " + this.f16580c);
        }
        C5053s c5053s = this.f16579b;
        int i = c5053s.f16649d;
        int i2 = c5053s.f16650e;
        if (i2 - i < 2) {
            return (short) (((mo13121k() & 255) << 8) | (mo13121k() & 255));
        }
        byte[] bArr = c5053s.f16648c;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        this.f16580c = j - 2;
        if (i5 == i2) {
            this.f16579b = c5053s.m13252c();
            C5054t.m13255a(c5053s);
        } else {
            c5053s.f16649d = i5;
        }
        return (short) i6;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: m */
    public final int mo13127m() {
        long j = this.f16580c;
        if (j < 4) {
            throw new IllegalStateException("size < 4: " + this.f16580c);
        }
        C5053s c5053s = this.f16579b;
        int i = c5053s.f16649d;
        int i2 = c5053s.f16650e;
        if (i2 - i < 4) {
            return ((mo13121k() & 255) << 24) | ((mo13121k() & 255) << 16) | ((mo13121k() & 255) << 8) | (mo13121k() & 255);
        }
        byte[] bArr = c5053s.f16648c;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & 255) | i4;
        this.f16580c = j - 4;
        if (i5 == i2) {
            this.f16579b = c5053s.m13252c();
            C5054t.m13255a(c5053s);
        } else {
            c5053s.f16649d = i5;
        }
        return i6;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: n */
    public final long mo13130n() {
        long j = this.f16580c;
        if (j < 8) {
            throw new IllegalStateException("size < 8: " + this.f16580c);
        }
        C5053s c5053s = this.f16579b;
        int i = c5053s.f16649d;
        int i2 = c5053s.f16650e;
        if (i2 - i < 8) {
            return ((((long) mo13127m()) & 4294967295L) << 32) | (4294967295L & ((long) mo13127m()));
        }
        byte[] bArr = c5053s.f16648c;
        int i3 = i + 7;
        long j2 = ((((long) bArr[i + 1]) & 255) << 48) | ((((long) bArr[i]) & 255) << 56) | ((((long) bArr[i + 2]) & 255) << 40) | ((((long) bArr[i + 3]) & 255) << 32) | ((((long) bArr[i + 4]) & 255) << 24) | ((((long) bArr[i + 5]) & 255) << 16) | ((((long) bArr[i + 6]) & 255) << 8);
        int i4 = i + 8;
        long j3 = j2 | (((long) bArr[i3]) & 255);
        this.f16580c = j - 8;
        if (i4 == i2) {
            this.f16579b = c5053s.m13252c();
            C5054t.m13255a(c5053s);
        } else {
            c5053s.f16649d = i4;
        }
        return j3;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: o */
    public final short mo13133o() {
        return C5059y.m13264a(mo13126l());
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: p */
    public final int mo13134p() {
        return C5059y.m13262a(mo13127m());
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: q */
    public final long mo13136q() {
        return C5059y.m13263a(mo13130n());
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a6 A[EDGE_INSN: B:48:0x00a6->B:38:0x00a6 BREAK  A[LOOP:0: B:5:0x000f->B:50:?], SYNTHETIC] */
    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo13138r() {
        if (this.f16580c == 0) {
            throw new IllegalStateException("size == 0");
        }
        int i = 0;
        boolean z = false;
        long j = -7;
        long j2 = 0;
        boolean z2 = false;
        do {
            C5053s c5053s = this.f16579b;
            byte[] bArr = c5053s.f16648c;
            int i2 = c5053s.f16649d;
            int i3 = c5053s.f16650e;
            while (i2 < i3) {
                byte b = bArr[i2];
                if (b >= 48 && b <= 57) {
                    int i4 = 48 - b;
                    if (j2 < -922337203685477580L || (j2 == -922337203685477580L && i4 < j)) {
                        C5037c c5037cMo13125l = new C5037c().mo13132o(j2).mo13125l((int) b);
                        if (!z) {
                            c5037cMo13125l.mo13121k();
                        }
                        throw new NumberFormatException("Number too large: " + c5037cMo13125l.mo13141u());
                    }
                    j2 = (j2 * 10) + ((long) i4);
                } else if (b == 45 && i == 0) {
                    j--;
                    z = true;
                } else {
                    if (i == 0) {
                        throw new NumberFormatException("Expected leading [0-9] or '-' character but was 0x" + Integer.toHexString(b));
                    }
                    z2 = true;
                    if (i2 != i3) {
                        this.f16579b = c5053s.m13252c();
                        C5054t.m13255a(c5053s);
                    } else {
                        c5053s.f16649d = i2;
                    }
                    if (!z2) {
                        break;
                    }
                }
                i2++;
                i++;
            }
            if (i2 != i3) {
            }
            if (!z2) {
            }
        } while (this.f16579b != null);
        this.f16580c -= (long) i;
        return z ? j2 : -j2;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009c A[EDGE_INSN: B:43:0x009c->B:37:0x009c BREAK  A[LOOP:0: B:5:0x000b->B:45:?], SYNTHETIC] */
    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo13139s() {
        int i;
        if (this.f16580c == 0) {
            throw new IllegalStateException("size == 0");
        }
        int i2 = 0;
        boolean z = false;
        long j = 0;
        do {
            C5053s c5053s = this.f16579b;
            byte[] bArr = c5053s.f16648c;
            int i3 = c5053s.f16649d;
            int i4 = c5053s.f16650e;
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
                        this.f16579b = c5053s.m13252c();
                        C5054t.m13255a(c5053s);
                    } else {
                        c5053s.f16649d = i3;
                    }
                    if (!z) {
                        break;
                    }
                }
                if (((-1152921504606846976L) & j) != 0) {
                    throw new NumberFormatException("Number too large: " + new C5037c().mo13131n(j).mo13125l((int) b).mo13141u());
                }
                j = (j << 4) | ((long) i);
                i3++;
                i2++;
            }
            if (i3 != i4) {
            }
            if (!z) {
            }
        } while (this.f16579b != null);
        this.f16580c -= (long) i2;
        return j;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: t */
    public final C5040f mo13140t() {
        return new C5040f(mo13145y());
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: d */
    public final C5040f mo13102d(long j) {
        return new C5040f(mo13114h(j));
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: a */
    public final int mo13056a(C5049o c5049o) {
        int iM13057a = m13057a(c5049o, false);
        if (iM13057a == -1) {
            return -1;
        }
        try {
            mo13117i(c5049o.f16630a[iM13057a].mo13199j());
            return iM13057a;
        } catch (EOFException unused) {
            throw new AssertionError();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x0097, code lost:
    
        if (r19 == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0099, code lost:
    
        return -2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x009a, code lost:
    
        return r11;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m13057a(C5049o c5049o, boolean z) {
        int i;
        int i2;
        C5053s c5053s;
        int i3;
        int i4;
        C5053s c5053s2 = this.f16579b;
        if (c5053s2 == null) {
            if (z) {
                return -2;
            }
            return c5049o.indexOf(C5040f.f16591b);
        }
        byte[] bArr = c5053s2.f16648c;
        int i5 = c5053s2.f16649d;
        int i6 = c5053s2.f16650e;
        int[] iArr = c5049o.f16631b;
        C5053s c5053s3 = c5053s2;
        int i7 = -1;
        int i8 = 0;
        loop0: while (true) {
            int i9 = i8 + 1;
            int i10 = iArr[i8];
            int i11 = i8 + 2;
            int i12 = iArr[i9];
            if (i12 != -1) {
                i7 = i12;
            }
            if (c5053s3 == null) {
                break;
            }
            if (i10 >= 0) {
                i = i5 + 1;
                int i13 = bArr[i5] & 255;
                int i14 = i11 + i10;
                while (i11 != i14) {
                    if (i13 == iArr[i11]) {
                        i2 = iArr[i11 + i10];
                        if (i == i6) {
                            c5053s3 = c5053s3.f16653h;
                            i = c5053s3.f16649d;
                            bArr = c5053s3.f16648c;
                            i6 = c5053s3.f16650e;
                            if (c5053s3 == c5053s2) {
                                c5053s3 = null;
                            }
                        }
                    } else {
                        i11++;
                    }
                }
                return i7;
            }
            int i15 = i11 + (i10 * (-1));
            while (true) {
                int i16 = i5 + 1;
                int i17 = i11 + 1;
                if ((bArr[i5] & 255) != iArr[i11]) {
                    return i7;
                }
                boolean z2 = i17 == i15;
                if (i16 == i6) {
                    C5053s c5053s4 = c5053s3.f16653h;
                    i4 = c5053s4.f16649d;
                    byte[] bArr2 = c5053s4.f16648c;
                    i3 = c5053s4.f16650e;
                    if (c5053s4 != c5053s2) {
                        c5053s = c5053s4;
                        bArr = bArr2;
                    } else {
                        if (!z2) {
                            break loop0;
                        }
                        bArr = bArr2;
                        c5053s = null;
                    }
                } else {
                    c5053s = c5053s3;
                    i3 = i6;
                    i4 = i16;
                }
                if (z2) {
                    i2 = iArr[i17];
                    i = i4;
                    i6 = i3;
                    c5053s3 = c5053s;
                    break;
                }
                i5 = i4;
                i6 = i3;
                c5053s3 = c5053s;
                i11 = i17;
            }
            if (i2 >= 0) {
                return i2;
            }
            i8 = -i2;
            i5 = i;
        }
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: b */
    public final void mo13089b(C5037c c5037c, long j) throws EOFException {
        long j2 = this.f16580c;
        if (j2 < j) {
            c5037c.mo11955a(this, j2);
            throw new EOFException();
        }
        c5037c.mo11955a(this, j);
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: a */
    public final long mo13064a(InterfaceC5056v interfaceC5056v) {
        long j = this.f16580c;
        if (j > 0) {
            interfaceC5056v.mo11955a(this, j);
        }
        return j;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: u */
    public final String mo13141u() {
        try {
            return mo13075a(this.f16580c, C5059y.f16664a);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: e */
    public final String mo13105e(long j) {
        return mo13075a(j, C5059y.f16664a);
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: a */
    public final String mo13076a(Charset charset) {
        try {
            return mo13075a(this.f16580c, charset);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: a */
    public final String mo13075a(long j, Charset charset) {
        C5059y.m13265a(this.f16580c, 0L, j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
        }
        if (j == 0) {
            return "";
        }
        C5053s c5053s = this.f16579b;
        int i = c5053s.f16649d;
        if (((long) i) + j > c5053s.f16650e) {
            return new String(mo13114h(j), charset);
        }
        String str = new String(c5053s.f16648c, i, (int) j, charset);
        int i2 = (int) (((long) c5053s.f16649d) + j);
        c5053s.f16649d = i2;
        this.f16580c -= j;
        if (i2 == c5053s.f16650e) {
            this.f16579b = c5053s.m13252c();
            C5054t.m13255a(c5053s);
        }
        return str;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: v */
    public final String mo13142v() {
        long jMo13060a = mo13060a((byte) 10);
        if (jMo13060a == -1) {
            long j = this.f16580c;
            if (j != 0) {
                return mo13105e(j);
            }
            return null;
        }
        return m13110g(jMo13060a);
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: w */
    public final String mo13143w() {
        return mo13108f(LongCompanionObject.MAX_VALUE);
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: f */
    public final String mo13108f(long j) throws EOFException {
        if (j < 0) {
            throw new IllegalArgumentException("limit < 0: ".concat(String.valueOf(j)));
        }
        long j2 = LongCompanionObject.MAX_VALUE;
        if (j != LongCompanionObject.MAX_VALUE) {
            j2 = j + 1;
        }
        long jMo13062a = mo13062a((byte) 10, 0L, j2);
        if (jMo13062a != -1) {
            return m13110g(jMo13062a);
        }
        if (j2 < this.f16580c && m13092c(j2 - 1) == 13 && m13092c(j2) == 10) {
            return m13110g(j2);
        }
        C5037c c5037c = new C5037c();
        m13068a(c5037c, 0L, Math.min(32L, this.f16580c));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f16580c, j) + " content=" + c5037c.mo13140t().mo13196g() + Typography.ellipsis);
    }

    /* JADX INFO: renamed from: g */
    public final String m13110g(long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (m13092c(j2) == 13) {
                String strMo13105e = mo13105e(j2);
                mo13117i(2L);
                return strMo13105e;
            }
        }
        String strMo13105e2 = mo13105e(j);
        mo13117i(1L);
        return strMo13105e2;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: x */
    public final int mo13144x() throws EOFException {
        int i;
        int i2;
        int i3;
        if (this.f16580c == 0) {
            throw new EOFException();
        }
        byte bM13092c = m13092c(0L);
        if ((bM13092c & 128) == 0) {
            i = bM13092c & ByteCompanionObject.MAX_VALUE;
            i3 = 0;
            i2 = 1;
        } else if ((bM13092c & 224) == 192) {
            i = bM13092c & 31;
            i2 = 2;
            i3 = 128;
        } else if ((bM13092c & 240) == 224) {
            i = bM13092c & 15;
            i2 = 3;
            i3 = 2048;
        } else {
            if ((bM13092c & 248) != 240) {
                mo13117i(1L);
                return f16577a;
            }
            i = bM13092c & 7;
            i2 = 4;
            i3 = 65536;
        }
        long j = i2;
        if (this.f16580c < j) {
            throw new EOFException("size < " + i2 + ResponseProtocolType.COMMENT + this.f16580c + " (to read code point prefixed 0x" + Integer.toHexString(bM13092c) + ")");
        }
        for (int i4 = 1; i4 < i2; i4++) {
            long j2 = i4;
            byte bM13092c2 = m13092c(j2);
            if ((bM13092c2 & 192) != 128) {
                mo13117i(j2);
                return f16577a;
            }
            i = (i << 6) | (bM13092c2 & InterfaceC5106c.f17082c);
        }
        mo13117i(j);
        return i > 1114111 ? f16577a : ((i < 55296 || i > 57343) && i >= i3) ? i : f16577a;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: y */
    public final byte[] mo13145y() {
        try {
            return mo13114h(this.f16580c);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: h */
    public final byte[] mo13114h(long j) throws EOFException {
        C5059y.m13265a(this.f16580c, 0L, j);
        if (j > 2147483647L) {
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j)));
        }
        byte[] bArr = new byte[(int) j];
        mo13090b(bArr);
        return bArr;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: a */
    public final int mo13058a(byte[] bArr) {
        return mo13059a(bArr, 0, bArr.length);
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: b */
    public final void mo13090b(byte[] bArr) throws EOFException {
        int i = 0;
        while (i < bArr.length) {
            int iMo13059a = mo13059a(bArr, i, bArr.length - i);
            if (iMo13059a == -1) {
                throw new EOFException();
            }
            i += iMo13059a;
        }
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: a */
    public final int mo13059a(byte[] bArr, int i, int i2) {
        C5059y.m13265a(bArr.length, i, i2);
        C5053s c5053s = this.f16579b;
        if (c5053s == null) {
            return -1;
        }
        int iMin = Math.min(i2, c5053s.f16650e - c5053s.f16649d);
        System.arraycopy(c5053s.f16648c, c5053s.f16649d, bArr, i, iMin);
        int i3 = c5053s.f16649d + iMin;
        c5053s.f16649d = i3;
        this.f16580c -= (long) iMin;
        if (i3 == c5053s.f16650e) {
            this.f16579b = c5053s.m13252c();
            C5054t.m13255a(c5053s);
        }
        return iMin;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        C5053s c5053s = this.f16579b;
        if (c5053s == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), c5053s.f16650e - c5053s.f16649d);
        byteBuffer.put(c5053s.f16648c, c5053s.f16649d, iMin);
        int i = c5053s.f16649d + iMin;
        c5053s.f16649d = i;
        this.f16580c -= (long) iMin;
        if (i == c5053s.f16650e) {
            this.f16579b = c5053s.m13252c();
            C5054t.m13255a(c5053s);
        }
        return iMin;
    }

    /* JADX INFO: renamed from: z */
    public final void m13146z() {
        try {
            mo13117i(this.f16580c);
        } catch (EOFException e) {
            throw new AssertionError(e);
        }
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: i */
    public final void mo13117i(long j) throws EOFException {
        while (j > 0) {
            if (this.f16579b == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j, r0.f16650e - r0.f16649d);
            long j2 = iMin;
            this.f16580c -= j2;
            j -= j2;
            C5053s c5053s = this.f16579b;
            int i = c5053s.f16649d + iMin;
            c5053s.f16649d = i;
            if (i == c5053s.f16650e) {
                this.f16579b = c5053s.m13252c();
                C5054t.m13255a(c5053s);
            }
        }
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C5037c mo13100d(C5040f c5040f) {
        if (c5040f == null) {
            throw new IllegalArgumentException("byteString == null");
        }
        c5040f.mo13183a(this);
        return this;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C5037c mo13085b(String str) {
        return mo13086b(str, 0, str.length());
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C5037c mo13086b(String str, int i, int i2) {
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
                C5053s c5053sM13109g = m13109g(1);
                byte[] bArr = c5053sM13109g.f16648c;
                int i3 = c5053sM13109g.f16650e - i;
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
                int i5 = c5053sM13109g.f16650e;
                int i6 = (i3 + i) - i5;
                c5053sM13109g.f16650e = i5 + i6;
                this.f16580c += (long) i6;
            } else {
                if (cCharAt2 < 2048) {
                    mo13125l((cCharAt2 >> 6) | 192);
                    mo13125l((cCharAt2 & '?') | 128);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    mo13125l((cCharAt2 >> '\f') | 224);
                    mo13125l(((cCharAt2 >> 6) & 63) | 128);
                    mo13125l((cCharAt2 & '?') | 128);
                } else {
                    int i7 = i + 1;
                    char cCharAt3 = i7 < i2 ? str.charAt(i7) : (char) 0;
                    if (cCharAt2 > 56319 || cCharAt3 < 56320 || cCharAt3 > 57343) {
                        mo13125l(63);
                        i = i7;
                    } else {
                        int i8 = (((cCharAt2 & 10239) << 10) | (9215 & cCharAt3)) + 65536;
                        mo13125l((i8 >> 18) | 240);
                        mo13125l(((i8 >> 12) & 63) | 128);
                        mo13125l(((i8 >> 6) & 63) | 128);
                        mo13125l((i8 & 63) | 128);
                        i += 2;
                    }
                }
                i++;
            }
        }
        return this;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C5037c mo13129m(int i) {
        if (i < 128) {
            mo13125l(i);
        } else if (i < 2048) {
            mo13125l((i >> 6) | 192);
            mo13125l((i & 63) | 128);
        } else if (i < 65536) {
            if (i >= 55296 && i <= 57343) {
                mo13125l(63);
            } else {
                mo13125l((i >> 12) | 224);
                mo13125l(((i >> 6) & 63) | 128);
                mo13125l((i & 63) | 128);
            }
        } else if (i <= 1114111) {
            mo13125l((i >> 18) | 240);
            mo13125l(((i >> 12) & 63) | 128);
            mo13125l(((i >> 6) & 63) | 128);
            mo13125l((i & 63) | 128);
        } else {
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i));
        }
        return this;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C5037c mo13088b(String str, Charset charset) {
        return mo13087b(str, 0, str.length(), charset);
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C5037c mo13087b(String str, int i, int i2, Charset charset) {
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
        if (charset.equals(C5059y.f16664a)) {
            return mo13086b(str, i, i2);
        }
        byte[] bytes = str.substring(i, i2).getBytes(charset);
        return mo13097c(bytes, 0, bytes.length);
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final C5037c mo13101d(byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        return mo13097c(bArr, 0, bArr.length);
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C5037c mo13097c(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = i2;
        C5059y.m13265a(bArr.length, i, j);
        int i3 = i2 + i;
        while (i < i3) {
            C5053s c5053sM13109g = m13109g(1);
            int iMin = Math.min(i3 - i, 8192 - c5053sM13109g.f16650e);
            System.arraycopy(bArr, i, c5053sM13109g.f16648c, c5053sM13109g.f16650e, iMin);
            i += iMin;
            c5053sM13109g.f16650e += iMin;
        }
        this.f16580c += j;
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            throw new IllegalArgumentException("source == null");
        }
        int iRemaining = byteBuffer.remaining();
        int i = iRemaining;
        while (i > 0) {
            C5053s c5053sM13109g = m13109g(1);
            int iMin = Math.min(i, 8192 - c5053sM13109g.f16650e);
            byteBuffer.get(c5053sM13109g.f16648c, c5053sM13109g.f16650e, iMin);
            i -= iMin;
            c5053sM13109g.f16650e += iMin;
        }
        this.f16580c += (long) iRemaining;
        return iRemaining;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: a */
    public final long mo13065a(InterfaceC5057w interfaceC5057w) {
        if (interfaceC5057w == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long jMo11903a_ = interfaceC5057w.mo11903a_(this, 8192L);
            if (jMo11903a_ == -1) {
                return j;
            }
            j += jMo11903a_;
        }
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: a */
    public final InterfaceC5038d mo13074a(InterfaceC5057w interfaceC5057w, long j) throws EOFException {
        while (j > 0) {
            long jMo11903a_ = interfaceC5057w.mo11903a_(this, j);
            if (jMo11903a_ == -1) {
                throw new EOFException();
            }
            j -= jMo11903a_;
        }
        return this;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C5037c mo13125l(int i) {
        C5053s c5053sM13109g = m13109g(1);
        byte[] bArr = c5053sM13109g.f16648c;
        int i2 = c5053sM13109g.f16650e;
        c5053sM13109g.f16650e = i2 + 1;
        bArr[i2] = (byte) i;
        this.f16580c++;
        return this;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final C5037c mo13123k(int i) {
        C5053s c5053sM13109g = m13109g(2);
        byte[] bArr = c5053sM13109g.f16648c;
        int i2 = c5053sM13109g.f16650e;
        bArr[i2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 1] = (byte) (i & 255);
        c5053sM13109g.f16650e = i2 + 2;
        this.f16580c += 2;
        return this;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final C5037c mo13120j(int i) {
        return mo13123k((int) C5059y.m13264a((short) i));
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final C5037c mo13115i(int i) {
        C5053s c5053sM13109g = m13109g(4);
        byte[] bArr = c5053sM13109g.f16648c;
        int i2 = c5053sM13109g.f16650e;
        bArr[i2] = (byte) ((i >>> 24) & 255);
        bArr[i2 + 1] = (byte) ((i >>> 16) & 255);
        bArr[i2 + 2] = (byte) ((i >>> 8) & 255);
        bArr[i2 + 3] = (byte) (i & 255);
        c5053sM13109g.f16650e = i2 + 4;
        this.f16580c += 4;
        return this;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final C5037c mo13112h(int i) {
        return mo13115i(C5059y.m13262a(i));
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public final C5037c mo13137q(long j) {
        C5053s c5053sM13109g = m13109g(8);
        byte[] bArr = c5053sM13109g.f16648c;
        int i = c5053sM13109g.f16650e;
        bArr[i] = (byte) ((j >>> 56) & 255);
        bArr[i + 1] = (byte) ((j >>> 48) & 255);
        bArr[i + 2] = (byte) ((j >>> 40) & 255);
        bArr[i + 3] = (byte) ((j >>> 32) & 255);
        bArr[i + 4] = (byte) ((j >>> 24) & 255);
        bArr[i + 5] = (byte) ((j >>> 16) & 255);
        bArr[i + 6] = (byte) ((j >>> 8) & 255);
        bArr[i + 7] = (byte) (j & 255);
        c5053sM13109g.f16650e = i + 8;
        this.f16580c += 8;
        return this;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final C5037c mo13135p(long j) {
        return mo13137q(C5059y.m13263a(j));
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final C5037c mo13132o(long j) {
        boolean z;
        if (j == 0) {
            return mo13125l(48);
        }
        int i = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                return mo13085b("-9223372036854775808");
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
        C5053s c5053sM13109g = m13109g(i);
        byte[] bArr = c5053sM13109g.f16648c;
        int i2 = c5053sM13109g.f16650e + i;
        while (j != 0) {
            i2--;
            bArr[i2] = f16578d[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i2 - 1] = 45;
        }
        c5053sM13109g.f16650e += i;
        this.f16580c += (long) i;
        return this;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final C5037c mo13131n(long j) {
        if (j == 0) {
            return mo13125l(48);
        }
        int iNumberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j)) / 4) + 1;
        C5053s c5053sM13109g = m13109g(iNumberOfTrailingZeros);
        byte[] bArr = c5053sM13109g.f16648c;
        int i = c5053sM13109g.f16650e;
        for (int i2 = (i + iNumberOfTrailingZeros) - 1; i2 >= i; i2--) {
            bArr[i2] = f16578d[(int) (15 & j)];
            j >>>= 4;
        }
        c5053sM13109g.f16650e += iNumberOfTrailingZeros;
        this.f16580c += (long) iNumberOfTrailingZeros;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final C5053s m13109g(int i) {
        if (i <= 0 || i > 8192) {
            throw new IllegalArgumentException();
        }
        C5053s c5053s = this.f16579b;
        if (c5053s == null) {
            C5053s c5053sM13254a = C5054t.m13254a();
            this.f16579b = c5053sM13254a;
            c5053sM13254a.f16654i = c5053sM13254a;
            c5053sM13254a.f16653h = c5053sM13254a;
            return c5053sM13254a;
        }
        C5053s c5053s2 = c5053s.f16654i;
        return (c5053s2.f16650e + i > 8192 || !c5053s2.f16652g) ? c5053s2.m13249a(C5054t.m13254a()) : c5053s2;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v
    /* JADX INFO: renamed from: a */
    public final void mo11955a(C5037c c5037c, long j) {
        if (c5037c == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (c5037c == this) {
            throw new IllegalArgumentException("source == this");
        }
        C5059y.m13265a(c5037c.f16580c, 0L, j);
        while (j > 0) {
            C5053s c5053s = c5037c.f16579b;
            if (j < c5053s.f16650e - c5053s.f16649d) {
                C5053s c5053s2 = this.f16579b;
                C5053s c5053s3 = c5053s2 != null ? c5053s2.f16654i : null;
                if (c5053s3 != null && c5053s3.f16652g) {
                    if ((((long) c5053s3.f16650e) + j) - ((long) (c5053s3.f16651f ? 0 : c5053s3.f16649d)) <= 8192) {
                        c5053s.m13250a(c5053s3, (int) j);
                        c5037c.f16580c -= j;
                        this.f16580c += j;
                        return;
                    }
                }
                c5037c.f16579b = c5053s.m13248a((int) j);
            }
            C5053s c5053s4 = c5037c.f16579b;
            long j2 = c5053s4.f16650e - c5053s4.f16649d;
            c5037c.f16579b = c5053s4.m13252c();
            C5053s c5053s5 = this.f16579b;
            if (c5053s5 == null) {
                this.f16579b = c5053s4;
                c5053s4.f16654i = c5053s4;
                c5053s4.f16653h = c5053s4;
            } else {
                c5053s5.f16654i.m13249a(c5053s4).m13253d();
            }
            c5037c.f16580c -= j2;
            this.f16580c += j2;
            j -= j2;
        }
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w
    /* JADX INFO: renamed from: a_ */
    public final long mo11903a_(C5037c c5037c, long j) {
        if (c5037c == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        long j2 = this.f16580c;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        c5037c.mo11955a(this, j);
        return j;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: a */
    public final long mo13060a(byte b) {
        return mo13062a(b, 0L, LongCompanionObject.MAX_VALUE);
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: a */
    public final long mo13061a(byte b, long j) {
        return mo13062a(b, j, LongCompanionObject.MAX_VALUE);
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: a */
    public final long mo13062a(byte b, long j, long j2) {
        C5053s c5053s;
        long j3 = 0;
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("size=%s fromIndex=%s toIndex=%s", Long.valueOf(this.f16580c), Long.valueOf(j), Long.valueOf(j2)));
        }
        long j4 = this.f16580c;
        long j5 = j2 > j4 ? j4 : j2;
        if (j == j5 || (c5053s = this.f16579b) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                c5053s = c5053s.f16654i;
                j4 -= (long) (c5053s.f16650e - c5053s.f16649d);
            }
        } else {
            while (true) {
                long j6 = ((long) (c5053s.f16650e - c5053s.f16649d)) + j3;
                if (j6 >= j) {
                    break;
                }
                c5053s = c5053s.f16653h;
                j3 = j6;
            }
            j4 = j3;
        }
        long j7 = j;
        while (j4 < j5) {
            byte[] bArr = c5053s.f16648c;
            int iMin = (int) Math.min(c5053s.f16650e, (((long) c5053s.f16649d) + j5) - j4);
            for (int i = (int) ((((long) c5053s.f16649d) + j7) - j4); i < iMin; i++) {
                if (bArr[i] == b) {
                    return ((long) (i - c5053s.f16649d)) + j4;
                }
            }
            j4 += (long) (c5053s.f16650e - c5053s.f16649d);
            c5053s = c5053s.f16653h;
            j7 = j4;
        }
        return -1L;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: b */
    public final long mo13081b(C5040f c5040f) {
        return mo13063a(c5040f, 0L);
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: a */
    public final long mo13063a(C5040f c5040f, long j) {
        if (c5040f.mo13199j() == 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        long j2 = 0;
        if (j < 0) {
            throw new IllegalArgumentException("fromIndex < 0");
        }
        C5053s c5053s = this.f16579b;
        long j3 = -1;
        if (c5053s == null) {
            return -1L;
        }
        long j4 = this.f16580c;
        if (j4 - j < j) {
            while (j4 > j) {
                c5053s = c5053s.f16654i;
                j4 -= (long) (c5053s.f16650e - c5053s.f16649d);
            }
        } else {
            while (true) {
                long j5 = ((long) (c5053s.f16650e - c5053s.f16649d)) + j2;
                if (j5 >= j) {
                    break;
                }
                c5053s = c5053s.f16653h;
                j2 = j5;
            }
            j4 = j2;
        }
        byte bMo13187b = c5040f.mo13187b(0);
        int iMo13199j = c5040f.mo13199j();
        long j6 = (this.f16580c - ((long) iMo13199j)) + 1;
        long j7 = j4;
        long j8 = j;
        while (j7 < j6) {
            byte[] bArr = c5053s.f16648c;
            int iMin = (int) Math.min(c5053s.f16650e, (((long) c5053s.f16649d) + j6) - j7);
            for (int i = (int) ((((long) c5053s.f16649d) + j8) - j7); i < iMin; i++) {
                if (bArr[i] == bMo13187b && m13047a(c5053s, i + 1, c5040f, iMo13199j)) {
                    return ((long) (i - c5053s.f16649d)) + j7;
                }
            }
            j7 += (long) (c5053s.f16650e - c5053s.f16649d);
            c5053s = c5053s.f16653h;
            j8 = j7;
            j3 = -1;
        }
        return j3;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: c */
    public final long mo13093c(C5040f c5040f) {
        return mo13082b(c5040f, 0L);
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: b */
    public final long mo13082b(C5040f c5040f, long j) {
        int i;
        int i2;
        long j2 = 0;
        if (j < 0) {
            throw new IllegalArgumentException("fromIndex < 0");
        }
        C5053s c5053s = this.f16579b;
        if (c5053s == null) {
            return -1L;
        }
        long j3 = this.f16580c;
        if (j3 - j < j) {
            while (j3 > j) {
                c5053s = c5053s.f16654i;
                j3 -= (long) (c5053s.f16650e - c5053s.f16649d);
            }
        } else {
            while (true) {
                long j4 = ((long) (c5053s.f16650e - c5053s.f16649d)) + j2;
                if (j4 >= j) {
                    break;
                }
                c5053s = c5053s.f16653h;
                j2 = j4;
            }
            j3 = j2;
        }
        if (c5040f.mo13199j() == 2) {
            byte bMo13187b = c5040f.mo13187b(0);
            byte bMo13187b2 = c5040f.mo13187b(1);
            while (j3 < this.f16580c) {
                byte[] bArr = c5053s.f16648c;
                i = (int) ((((long) c5053s.f16649d) + j) - j3);
                int i3 = c5053s.f16650e;
                while (i < i3) {
                    byte b = bArr[i];
                    if (b == bMo13187b || b == bMo13187b2) {
                        i2 = c5053s.f16649d;
                        return ((long) (i - i2)) + j3;
                    }
                    i++;
                }
                j3 += (long) (c5053s.f16650e - c5053s.f16649d);
                c5053s = c5053s.f16653h;
                j = j3;
            }
            return -1L;
        }
        byte[] bArrMo13201l = c5040f.mo13201l();
        while (j3 < this.f16580c) {
            byte[] bArr2 = c5053s.f16648c;
            i = (int) ((((long) c5053s.f16649d) + j) - j3);
            int i4 = c5053s.f16650e;
            while (i < i4) {
                byte b2 = bArr2[i];
                for (byte b3 : bArrMo13201l) {
                    if (b2 == b3) {
                        i2 = c5053s.f16649d;
                        return ((long) (i - i2)) + j3;
                    }
                }
                i++;
            }
            j3 += (long) (c5053s.f16650e - c5053s.f16649d);
            c5053s = c5053s.f16653h;
            j = j3;
        }
        return -1L;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: a */
    public final boolean mo13078a(long j, C5040f c5040f) {
        return mo13079a(j, c5040f, c5040f.mo13199j());
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: a */
    public final boolean mo13079a(long j, C5040f c5040f, int i) {
        if (j < 0 || i < 0 || this.f16580c - j < i || c5040f.mo13199j() < i) {
            return false;
        }
        for (int i2 = 0; i2 < i; i2++) {
            if (m13092c(((long) i2) + j) != c5040f.mo13187b(i2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m13047a(C5053s c5053s, int i, C5040f c5040f, int i2) {
        int i3 = c5053s.f16650e;
        byte[] bArr = c5053s.f16648c;
        for (int i4 = 1; i4 < i2; i4++) {
            if (i == i3) {
                c5053s = c5053s.f16653h;
                bArr = c5053s.f16648c;
                i = c5053s.f16649d;
                i3 = c5053s.f16650e;
            }
            if (bArr[i] != c5040f.mo13187b(i4)) {
                return false;
            }
            i++;
        }
        return true;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v
    /* JADX INFO: renamed from: a */
    public final C5058x mo12194a() {
        return C5058x.f16660c;
    }

    /* JADX INFO: renamed from: C */
    private List<Integer> m13031C() {
        if (this.f16579b == null) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        C5053s c5053s = this.f16579b;
        arrayList.add(Integer.valueOf(c5053s.f16650e - c5053s.f16649d));
        C5053s c5053s2 = this.f16579b;
        while (true) {
            c5053s2 = c5053s2.f16653h;
            if (c5053s2 == this.f16579b) {
                return arrayList;
            }
            arrayList.add(Integer.valueOf(c5053s2.f16650e - c5053s2.f16649d));
        }
    }

    /* JADX INFO: renamed from: D */
    private C5040f m13032D() {
        return m13050c("MD5");
    }

    /* JADX INFO: renamed from: E */
    private C5040f m13033E() {
        return m13050c("SHA-1");
    }

    /* JADX INFO: renamed from: F */
    private C5040f m13034F() {
        return m13050c("SHA-256");
    }

    /* JADX INFO: renamed from: G */
    private C5040f m13035G() {
        return m13050c("SHA-512");
    }

    /* JADX INFO: renamed from: c */
    private C5040f m13050c(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            C5053s c5053s = this.f16579b;
            if (c5053s != null) {
                byte[] bArr = c5053s.f16648c;
                int i = c5053s.f16649d;
                messageDigest.update(bArr, i, c5053s.f16650e - i);
                C5053s c5053s2 = this.f16579b;
                while (true) {
                    c5053s2 = c5053s2.f16653h;
                    if (c5053s2 == this.f16579b) {
                        break;
                    }
                    byte[] bArr2 = c5053s2.f16648c;
                    int i2 = c5053s2.f16649d;
                    messageDigest.update(bArr2, i2, c5053s2.f16650e - i2);
                }
            }
            return C5040f.m13158a(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: e */
    private C5040f m13051e(C5040f c5040f) {
        return m13045a("HmacSHA1", c5040f);
    }

    /* JADX INFO: renamed from: f */
    private C5040f m13052f(C5040f c5040f) {
        return m13045a("HmacSHA256", c5040f);
    }

    /* JADX INFO: renamed from: g */
    private C5040f m13053g(C5040f c5040f) {
        return m13045a("HmacSHA512", c5040f);
    }

    /* JADX INFO: renamed from: a */
    private C5040f m13045a(String str, C5040f c5040f) {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(new SecretKeySpec(c5040f.mo13200k(), str));
            C5053s c5053s = this.f16579b;
            if (c5053s != null) {
                byte[] bArr = c5053s.f16648c;
                int i = c5053s.f16649d;
                mac.update(bArr, i, c5053s.f16650e - i);
                C5053s c5053s2 = this.f16579b;
                while (true) {
                    c5053s2 = c5053s2.f16653h;
                    if (c5053s2 == this.f16579b) {
                        break;
                    }
                    byte[] bArr2 = c5053s2.f16648c;
                    int i2 = c5053s2.f16649d;
                    mac.update(bArr2, i2, c5053s2.f16650e - i2);
                }
            }
            return C5040f.m13158a(mac.doFinal());
        } catch (InvalidKeyException e) {
            throw new IllegalArgumentException(e);
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5037c)) {
            return false;
        }
        C5037c c5037c = (C5037c) obj;
        long j = this.f16580c;
        if (j != c5037c.f16580c) {
            return false;
        }
        long j2 = 0;
        if (j == 0) {
            return true;
        }
        C5053s c5053s = this.f16579b;
        C5053s c5053s2 = c5037c.f16579b;
        int i = c5053s.f16649d;
        int i2 = c5053s2.f16649d;
        while (j2 < this.f16580c) {
            long jMin = Math.min(c5053s.f16650e - i, c5053s2.f16650e - i2);
            int i3 = 0;
            while (i3 < jMin) {
                int i4 = i + 1;
                int i5 = i2 + 1;
                if (c5053s.f16648c[i] != c5053s2.f16648c[i2]) {
                    return false;
                }
                i3++;
                i = i4;
                i2 = i5;
            }
            if (i == c5053s.f16650e) {
                c5053s = c5053s.f16653h;
                i = c5053s.f16649d;
            }
            if (i2 == c5053s2.f16650e) {
                c5053s2 = c5053s2.f16653h;
                i2 = c5053s2.f16649d;
            }
            j2 += jMin;
        }
        return true;
    }

    public final int hashCode() {
        C5053s c5053s = this.f16579b;
        if (c5053s == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = c5053s.f16650e;
            for (int i3 = c5053s.f16649d; i3 < i2; i3++) {
                i = (i * 31) + c5053s.f16648c[i3];
            }
            c5053s = c5053s.f16653h;
        } while (c5053s != this.f16579b);
        return i;
    }

    /* JADX INFO: renamed from: H */
    private C5037c m13036H() {
        C5037c c5037c = new C5037c();
        if (this.f16580c == 0) {
            return c5037c;
        }
        C5053s c5053sM13247a = this.f16579b.m13247a();
        c5037c.f16579b = c5053sM13247a;
        c5053sM13247a.f16654i = c5053sM13247a;
        c5053sM13247a.f16653h = c5053sM13247a;
        C5053s c5053s = this.f16579b;
        while (true) {
            c5053s = c5053s.f16653h;
            if (c5053s != this.f16579b) {
                c5037c.f16579b.f16654i.m13249a(c5053s.m13247a());
            } else {
                c5037c.f16580c = this.f16580c;
                return c5037c;
            }
        }
    }

    /* JADX INFO: renamed from: I */
    private C5040f m13037I() {
        long j = this.f16580c;
        if (j > 2147483647L) {
            throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.f16580c);
        }
        int i = (int) j;
        if (i == 0) {
            return C5040f.f16591b;
        }
        return new C5055u(this, i);
    }

    /* JADX INFO: renamed from: n */
    private C5040f m13054n(int i) {
        if (i == 0) {
            return C5040f.f16591b;
        }
        return new C5055u(this, i);
    }

    /* JADX INFO: renamed from: J */
    private a m13038J() {
        a aVar = new a();
        if (aVar.f16583a != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        aVar.f16583a = this;
        aVar.f16584b = false;
        return aVar;
    }

    /* JADX INFO: renamed from: b */
    private a m13048b(a aVar) {
        if (aVar.f16583a != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        aVar.f16583a = this;
        aVar.f16584b = false;
        return aVar;
    }

    /* JADX INFO: renamed from: K */
    private a m13039K() {
        return m13066a(new a());
    }

    /* JADX INFO: renamed from: a */
    public final a m13066a(a aVar) {
        if (aVar.f16583a != null) {
            throw new IllegalStateException("already attached to a buffer");
        }
        aVar.f16583a = this;
        aVar.f16584b = true;
        return aVar;
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.c.c$a */
    public static final class a implements Closeable {

        /* JADX INFO: renamed from: a */
        public C5037c f16583a;

        /* JADX INFO: renamed from: b */
        public boolean f16584b;

        /* JADX INFO: renamed from: d */
        public byte[] f16586d;

        /* JADX INFO: renamed from: g */
        private C5053s f16589g;

        /* JADX INFO: renamed from: c */
        public long f16585c = -1;

        /* JADX INFO: renamed from: e */
        public int f16587e = -1;

        /* JADX INFO: renamed from: f */
        public int f16588f = -1;

        /* JADX INFO: renamed from: a */
        public final int m13149a() {
            long j = this.f16585c;
            if (j == this.f16583a.f16580c) {
                throw new IllegalStateException();
            }
            if (j == -1) {
                return m13150a(0L);
            }
            return m13150a(j + ((long) (this.f16588f - this.f16587e)));
        }

        /* JADX INFO: renamed from: a */
        public final int m13150a(long j) {
            if (j >= -1) {
                C5037c c5037c = this.f16583a;
                long j2 = c5037c.f16580c;
                if (j <= j2) {
                    if (j == -1 || j == j2) {
                        this.f16589g = null;
                        this.f16585c = j;
                        this.f16586d = null;
                        this.f16587e = -1;
                        this.f16588f = -1;
                        return -1;
                    }
                    C5053s c5053s = c5037c.f16579b;
                    C5053s c5053sM13249a = this.f16589g;
                    long j3 = 0;
                    if (c5053sM13249a != null) {
                        long j4 = this.f16585c - ((long) (this.f16587e - c5053sM13249a.f16649d));
                        if (j4 > j) {
                            j2 = j4;
                            c5053sM13249a = c5053s;
                            c5053s = c5053sM13249a;
                        } else {
                            j3 = j4;
                        }
                    } else {
                        c5053sM13249a = c5053s;
                    }
                    if (j2 - j > j - j3) {
                        while (true) {
                            int i = c5053sM13249a.f16650e;
                            int i2 = c5053sM13249a.f16649d;
                            if (j < ((long) (i - i2)) + j3) {
                                break;
                            }
                            j3 += (long) (i - i2);
                            c5053sM13249a = c5053sM13249a.f16653h;
                        }
                    } else {
                        while (j2 > j) {
                            c5053s = c5053s.f16654i;
                            j2 -= (long) (c5053s.f16650e - c5053s.f16649d);
                        }
                        c5053sM13249a = c5053s;
                        j3 = j2;
                    }
                    if (this.f16584b && c5053sM13249a.f16651f) {
                        C5053s c5053sM13251b = c5053sM13249a.m13251b();
                        C5037c c5037c2 = this.f16583a;
                        if (c5037c2.f16579b == c5053sM13249a) {
                            c5037c2.f16579b = c5053sM13251b;
                        }
                        c5053sM13249a = c5053sM13249a.m13249a(c5053sM13251b);
                        c5053sM13249a.f16654i.m13252c();
                    }
                    this.f16589g = c5053sM13249a;
                    this.f16585c = j;
                    this.f16586d = c5053sM13249a.f16648c;
                    int i3 = c5053sM13249a.f16649d + ((int) (j - j3));
                    this.f16587e = i3;
                    int i4 = c5053sM13249a.f16650e;
                    this.f16588f = i4;
                    return i4 - i3;
                }
            }
            throw new ArrayIndexOutOfBoundsException(String.format("offset=%s > size=%s", Long.valueOf(j), Long.valueOf(this.f16583a.f16580c)));
        }

        /* JADX INFO: renamed from: b */
        private long m13148b(long j) {
            C5037c c5037c = this.f16583a;
            if (c5037c == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.f16584b) {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
            }
            long j2 = c5037c.f16580c;
            if (j <= j2) {
                if (j < 0) {
                    throw new IllegalArgumentException("newSize < 0: ".concat(String.valueOf(j)));
                }
                long j3 = j2 - j;
                while (true) {
                    if (j3 <= 0) {
                        break;
                    }
                    C5037c c5037c2 = this.f16583a;
                    C5053s c5053s = c5037c2.f16579b.f16654i;
                    int i = c5053s.f16650e;
                    long j4 = i - c5053s.f16649d;
                    if (j4 <= j3) {
                        c5037c2.f16579b = c5053s.m13252c();
                        C5054t.m13255a(c5053s);
                        j3 -= j4;
                    } else {
                        c5053s.f16650e = (int) (((long) i) - j3);
                        break;
                    }
                }
                this.f16589g = null;
                this.f16585c = j;
                this.f16586d = null;
                this.f16587e = -1;
                this.f16588f = -1;
            } else if (j > j2) {
                long j5 = j - j2;
                boolean z = true;
                while (j5 > 0) {
                    C5053s c5053sM13109g = this.f16583a.m13109g(1);
                    int iMin = (int) Math.min(j5, 8192 - c5053sM13109g.f16650e);
                    int i2 = c5053sM13109g.f16650e + iMin;
                    c5053sM13109g.f16650e = i2;
                    j5 -= (long) iMin;
                    if (z) {
                        this.f16589g = c5053sM13109g;
                        this.f16585c = j2;
                        this.f16586d = c5053sM13109g.f16648c;
                        this.f16587e = i2 - iMin;
                        this.f16588f = i2;
                        z = false;
                    }
                }
            }
            this.f16583a.f16580c = j;
            return j2;
        }

        /* JADX INFO: renamed from: a */
        private long m13147a(int i) {
            if (i <= 0) {
                throw new IllegalArgumentException("minByteCount <= 0: ".concat(String.valueOf(i)));
            }
            if (i > 8192) {
                throw new IllegalArgumentException("minByteCount > Segment.SIZE: ".concat(String.valueOf(i)));
            }
            C5037c c5037c = this.f16583a;
            if (c5037c == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.f16584b) {
                throw new IllegalStateException("expandBuffer() only permitted for read/write buffers");
            }
            long j = c5037c.f16580c;
            C5053s c5053sM13109g = c5037c.m13109g(i);
            int i2 = 8192 - c5053sM13109g.f16650e;
            c5053sM13109g.f16650e = 8192;
            long j2 = i2;
            this.f16583a.f16580c = j + j2;
            this.f16589g = c5053sM13109g;
            this.f16585c = j;
            this.f16586d = c5053sM13109g.f16648c;
            this.f16587e = 8192 - i2;
            this.f16588f = 8192;
            return j2;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.f16583a == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.f16583a = null;
            this.f16589g = null;
            this.f16585c = -1L;
            this.f16586d = null;
            this.f16587e = -1;
            this.f16588f = -1;
        }
    }

    public final String toString() {
        C5040f c5055u;
        long j = this.f16580c;
        if (j <= 2147483647L) {
            int i = (int) j;
            if (i == 0) {
                c5055u = C5040f.f16591b;
            } else {
                c5055u = new C5055u(this, i);
            }
            return c5055u.toString();
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.f16580c);
    }

    public final /* synthetic */ Object clone() {
        C5037c c5037c = new C5037c();
        if (this.f16580c == 0) {
            return c5037c;
        }
        C5053s c5053sM13247a = this.f16579b.m13247a();
        c5037c.f16579b = c5053sM13247a;
        c5053sM13247a.f16654i = c5053sM13247a;
        c5053sM13247a.f16653h = c5053sM13247a;
        C5053s c5053s = this.f16579b;
        while (true) {
            c5053s = c5053s.f16653h;
            if (c5053s != this.f16579b) {
                c5037c.f16579b.f16654i.m13249a(c5053s.m13247a());
            } else {
                c5037c.f16580c = this.f16580c;
                return c5037c;
            }
        }
    }
}
