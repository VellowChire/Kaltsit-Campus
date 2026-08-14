package com.anythink.core.common.p164n.p179c;

import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.text.Typography;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: renamed from: com.anythink.core.common.n.c.r */
/* JADX INFO: loaded from: classes2.dex */
final class C5052r implements InterfaceC5039e {

    /* JADX INFO: renamed from: a */
    public final C5037c f16642a = new C5037c();

    /* JADX INFO: renamed from: b */
    public final InterfaceC5057w f16643b;

    /* JADX INFO: renamed from: c */
    boolean f16644c;

    public C5052r(InterfaceC5057w interfaceC5057w) {
        if (interfaceC5057w == null) {
            throw new NullPointerException("source == null");
        }
        this.f16643b = interfaceC5057w;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: c */
    public final C5037c mo13094c() {
        return this.f16642a;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: d */
    public final C5037c mo13098d() {
        return this.f16642a;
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
        if (this.f16644c) {
            throw new IllegalStateException("closed");
        }
        C5037c c5037c2 = this.f16642a;
        if (c5037c2.f16580c == 0 && this.f16643b.mo11903a_(c5037c2, 8192L) == -1) {
            return -1L;
        }
        return this.f16642a.mo11903a_(c5037c, Math.min(j, this.f16642a.f16580c));
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: g */
    public final boolean mo13111g() {
        if (this.f16644c) {
            throw new IllegalStateException("closed");
        }
        return this.f16642a.mo13111g() && this.f16643b.mo11903a_(this.f16642a, 8192L) == -1;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: a */
    public final void mo13077a(long j) throws EOFException {
        if (!mo13091b(j)) {
            throw new EOFException();
        }
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: b */
    public final boolean mo13091b(long j) {
        C5037c c5037c;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (this.f16644c) {
            throw new IllegalStateException("closed");
        }
        do {
            c5037c = this.f16642a;
            if (c5037c.f16580c >= j) {
                return true;
            }
        } while (this.f16643b.mo11903a_(c5037c, 8192L) != -1);
        return false;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: k */
    public final byte mo13121k() throws EOFException {
        mo13077a(1L);
        return this.f16642a.mo13121k();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: t */
    public final C5040f mo13140t() {
        this.f16642a.mo13065a(this.f16643b);
        return this.f16642a.mo13140t();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: d */
    public final C5040f mo13102d(long j) throws EOFException {
        mo13077a(j);
        return this.f16642a.mo13102d(j);
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: a */
    public final int mo13056a(C5049o c5049o) throws EOFException {
        if (this.f16644c) {
            throw new IllegalStateException("closed");
        }
        do {
            int iM13057a = this.f16642a.m13057a(c5049o, true);
            if (iM13057a == -1) {
                return -1;
            }
            if (iM13057a != -2) {
                this.f16642a.mo13117i(c5049o.f16630a[iM13057a].mo13199j());
                return iM13057a;
            }
        } while (this.f16643b.mo11903a_(this.f16642a, 8192L) != -1);
        return -1;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: y */
    public final byte[] mo13145y() {
        this.f16642a.mo13065a(this.f16643b);
        return this.f16642a.mo13145y();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: h */
    public final byte[] mo13114h(long j) throws EOFException {
        mo13077a(j);
        return this.f16642a.mo13114h(j);
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: a */
    public final int mo13058a(byte[] bArr) {
        return mo13059a(bArr, 0, bArr.length);
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: b */
    public final void mo13090b(byte[] bArr) throws EOFException {
        try {
            mo13077a(bArr.length);
            this.f16642a.mo13090b(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                C5037c c5037c = this.f16642a;
                long j = c5037c.f16580c;
                if (j > 0) {
                    int iMo13059a = c5037c.mo13059a(bArr, i, (int) j);
                    if (iMo13059a == -1) {
                        throw new AssertionError();
                    }
                    i += iMo13059a;
                } else {
                    throw e;
                }
            }
        }
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: a */
    public final int mo13059a(byte[] bArr, int i, int i2) {
        long j = i2;
        C5059y.m13265a(bArr.length, i, j);
        C5037c c5037c = this.f16642a;
        if (c5037c.f16580c == 0 && this.f16643b.mo11903a_(c5037c, 8192L) == -1) {
            return -1;
        }
        return this.f16642a.mo13059a(bArr, i, (int) Math.min(j, this.f16642a.f16580c));
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        C5037c c5037c = this.f16642a;
        if (c5037c.f16580c == 0 && this.f16643b.mo11903a_(c5037c, 8192L) == -1) {
            return -1;
        }
        return this.f16642a.read(byteBuffer);
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: b */
    public final void mo13089b(C5037c c5037c, long j) throws EOFException {
        try {
            mo13077a(j);
            this.f16642a.mo13089b(c5037c, j);
        } catch (EOFException e) {
            c5037c.mo13065a((InterfaceC5057w) this.f16642a);
            throw e;
        }
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: a */
    public final long mo13064a(InterfaceC5056v interfaceC5056v) {
        if (interfaceC5056v == null) {
            throw new IllegalArgumentException("sink == null");
        }
        long j = 0;
        while (this.f16643b.mo11903a_(this.f16642a, 8192L) != -1) {
            long jM13118j = this.f16642a.m13118j();
            if (jM13118j > 0) {
                j += jM13118j;
                interfaceC5056v.mo11955a(this.f16642a, jM13118j);
            }
        }
        C5037c c5037c = this.f16642a;
        long j2 = c5037c.f16580c;
        if (j2 <= 0) {
            return j;
        }
        long j3 = j + j2;
        interfaceC5056v.mo11955a(c5037c, j2);
        return j3;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: u */
    public final String mo13141u() {
        this.f16642a.mo13065a(this.f16643b);
        return this.f16642a.mo13141u();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: e */
    public final String mo13105e(long j) throws EOFException {
        mo13077a(j);
        return this.f16642a.mo13105e(j);
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: a */
    public final String mo13076a(Charset charset) {
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        this.f16642a.mo13065a(this.f16643b);
        return this.f16642a.mo13076a(charset);
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: a */
    public final String mo13075a(long j, Charset charset) throws EOFException {
        mo13077a(j);
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        return this.f16642a.mo13075a(j, charset);
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: v */
    public final String mo13142v() {
        long jMo13060a = mo13060a((byte) 10);
        if (jMo13060a == -1) {
            long j = this.f16642a.f16580c;
            if (j != 0) {
                return mo13105e(j);
            }
            return null;
        }
        return this.f16642a.m13110g(jMo13060a);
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
        long j2 = j == LongCompanionObject.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jMo13062a = mo13062a((byte) 10, 0L, j2);
        if (jMo13062a != -1) {
            return this.f16642a.m13110g(jMo13062a);
        }
        if (j2 < LongCompanionObject.MAX_VALUE && mo13091b(j2) && this.f16642a.m13092c(j2 - 1) == 13 && mo13091b(1 + j2) && this.f16642a.m13092c(j2) == 10) {
            return this.f16642a.m13110g(j2);
        }
        C5037c c5037c = new C5037c();
        C5037c c5037c2 = this.f16642a;
        c5037c2.m13068a(c5037c, 0L, Math.min(32L, c5037c2.f16580c));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f16642a.f16580c, j) + " content=" + c5037c.mo13140t().mo13196g() + Typography.ellipsis);
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: x */
    public final int mo13144x() throws EOFException {
        int i;
        int i2;
        int i3;
        mo13077a(1L);
        byte bM13092c = this.f16642a.m13092c(0L);
        if ((bM13092c & 224) == 192) {
            mo13077a(2L);
        } else if ((bM13092c & 240) == 224) {
            mo13077a(3L);
        } else if ((bM13092c & 248) == 240) {
            mo13077a(4L);
        }
        C5037c c5037c = this.f16642a;
        if (c5037c.f16580c == 0) {
            throw new EOFException();
        }
        byte bM13092c2 = c5037c.m13092c(0L);
        if ((bM13092c2 & 128) == 0) {
            i = bM13092c2 & ByteCompanionObject.MAX_VALUE;
            i3 = 0;
            i2 = 1;
        } else if ((bM13092c2 & 224) == 192) {
            i = bM13092c2 & 31;
            i2 = 2;
            i3 = 128;
        } else if ((bM13092c2 & 240) == 224) {
            i = bM13092c2 & 15;
            i2 = 3;
            i3 = 2048;
        } else {
            if ((bM13092c2 & 248) != 240) {
                c5037c.mo13117i(1L);
                return 65533;
            }
            i = bM13092c2 & 7;
            i2 = 4;
            i3 = 65536;
        }
        long j = i2;
        if (c5037c.f16580c < j) {
            throw new EOFException("size < " + i2 + ResponseProtocolType.COMMENT + c5037c.f16580c + " (to read code point prefixed 0x" + Integer.toHexString(bM13092c2) + ")");
        }
        for (int i4 = 1; i4 < i2; i4++) {
            long j2 = i4;
            byte bM13092c3 = c5037c.m13092c(j2);
            if ((bM13092c3 & 192) != 128) {
                c5037c.mo13117i(j2);
                return 65533;
            }
            i = (i << 6) | (bM13092c3 & InterfaceC5106c.f17082c);
        }
        c5037c.mo13117i(j);
        if (i > 1114111) {
            return 65533;
        }
        if ((i < 55296 || i > 57343) && i >= i3) {
            return i;
        }
        return 65533;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: l */
    public final short mo13126l() throws EOFException {
        mo13077a(2L);
        return this.f16642a.mo13126l();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: o */
    public final short mo13133o() throws EOFException {
        mo13077a(2L);
        return C5059y.m13264a(this.f16642a.mo13126l());
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: m */
    public final int mo13127m() throws EOFException {
        mo13077a(4L);
        return this.f16642a.mo13127m();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: p */
    public final int mo13134p() throws EOFException {
        mo13077a(4L);
        return C5059y.m13262a(this.f16642a.mo13127m());
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: n */
    public final long mo13130n() throws EOFException {
        mo13077a(8L);
        return this.f16642a.mo13130n();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: q */
    public final long mo13136q() throws EOFException {
        mo13077a(8L);
        return C5059y.m13263a(this.f16642a.mo13130n());
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: r */
    public final long mo13138r() throws EOFException {
        byte bM13092c;
        mo13077a(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!mo13091b(i2)) {
                break;
            }
            bM13092c = this.f16642a.m13092c(i);
            if ((bM13092c < 48 || bM13092c > 57) && !(i == 0 && bM13092c == 45)) {
                break;
            }
            i = i2;
        }
        if (i == 0) {
            throw new NumberFormatException(String.format("Expected leading [0-9] or '-' character but was %#x", Byte.valueOf(bM13092c)));
        }
        return this.f16642a.mo13138r();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: s */
    public final long mo13139s() throws EOFException {
        byte bM13092c;
        mo13077a(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!mo13091b(i2)) {
                break;
            }
            bM13092c = this.f16642a.m13092c(i);
            if ((bM13092c < 48 || bM13092c > 57) && ((bM13092c < 97 || bM13092c > 102) && (bM13092c < 65 || bM13092c > 70))) {
                break;
            }
            i = i2;
        }
        if (i == 0) {
            throw new NumberFormatException(String.format("Expected leading [0-9a-fA-F] character but was %#x", Byte.valueOf(bM13092c)));
        }
        return this.f16642a.mo13139s();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: i */
    public final void mo13117i(long j) throws EOFException {
        if (this.f16644c) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            C5037c c5037c = this.f16642a;
            if (c5037c.f16580c == 0 && this.f16643b.mo11903a_(c5037c, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, this.f16642a.f16580c);
            this.f16642a.mo13117i(jMin);
            j -= jMin;
        }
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
        if (this.f16644c) {
            throw new IllegalStateException("closed");
        }
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", Long.valueOf(j), Long.valueOf(j2)));
        }
        while (j < j2) {
            long jMo13062a = this.f16642a.mo13062a(b, j, j2);
            if (jMo13062a != -1) {
                return jMo13062a;
            }
            C5037c c5037c = this.f16642a;
            long j3 = c5037c.f16580c;
            if (j3 >= j2 || this.f16643b.mo11903a_(c5037c, 8192L) == -1) {
                break;
            }
            j = Math.max(j, j3);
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
        if (this.f16644c) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jMo13063a = this.f16642a.mo13063a(c5040f, j);
            if (jMo13063a != -1) {
                return jMo13063a;
            }
            C5037c c5037c = this.f16642a;
            long j2 = c5037c.f16580c;
            if (this.f16643b.mo11903a_(c5037c, 8192L) == -1) {
                return -1L;
            }
            j = Math.max(j, (j2 - ((long) c5040f.mo13199j())) + 1);
        }
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: c */
    public final long mo13093c(C5040f c5040f) {
        return mo13082b(c5040f, 0L);
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: b */
    public final long mo13082b(C5040f c5040f, long j) {
        if (this.f16644c) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jMo13082b = this.f16642a.mo13082b(c5040f, j);
            if (jMo13082b != -1) {
                return jMo13082b;
            }
            C5037c c5037c = this.f16642a;
            long j2 = c5037c.f16580c;
            if (this.f16643b.mo11903a_(c5037c, 8192L) == -1) {
                return -1L;
            }
            j = Math.max(j, j2);
        }
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: a */
    public final boolean mo13078a(long j, C5040f c5040f) {
        return mo13079a(j, c5040f, c5040f.mo13199j());
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: a */
    public final boolean mo13079a(long j, C5040f c5040f, int i) {
        if (this.f16644c) {
            throw new IllegalStateException("closed");
        }
        if (j < 0 || i < 0 || c5040f.mo13199j() < i) {
            return false;
        }
        for (int i2 = 0; i2 < i; i2++) {
            long j2 = ((long) i2) + j;
            if (!mo13091b(1 + j2) || this.f16642a.m13092c(j2) != c5040f.mo13187b(i2)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: h */
    public final InterfaceC5039e mo13113h() {
        return C5048n.m13228a(new C5050p(this));
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: i */
    public final InputStream mo13116i() {
        return new InputStream() { // from class: com.anythink.core.common.n.c.r.1
            @Override // java.io.InputStream
            public final int read() throws IOException {
                C5052r c5052r = C5052r.this;
                if (c5052r.f16644c) {
                    throw new IOException("closed");
                }
                C5037c c5037c = c5052r.f16642a;
                if (c5037c.f16580c == 0 && c5052r.f16643b.mo11903a_(c5037c, 8192L) == -1) {
                    return -1;
                }
                return C5052r.this.f16642a.mo13121k() & 255;
            }

            @Override // java.io.InputStream
            public final int read(byte[] bArr, int i, int i2) throws IOException {
                if (C5052r.this.f16644c) {
                    throw new IOException("closed");
                }
                C5059y.m13265a(bArr.length, i, i2);
                C5052r c5052r = C5052r.this;
                C5037c c5037c = c5052r.f16642a;
                if (c5037c.f16580c == 0 && c5052r.f16643b.mo11903a_(c5037c, 8192L) == -1) {
                    return -1;
                }
                return C5052r.this.f16642a.mo13059a(bArr, i, i2);
            }

            @Override // java.io.InputStream
            public final int available() throws IOException {
                C5052r c5052r = C5052r.this;
                if (c5052r.f16644c) {
                    throw new IOException("closed");
                }
                return (int) Math.min(c5052r.f16642a.f16580c, 2147483647L);
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() {
                C5052r.this.close();
            }

            public final String toString() {
                return C5052r.this + ".inputStream()";
            }
        };
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f16644c;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f16644c) {
            return;
        }
        this.f16644c = true;
        this.f16643b.close();
        this.f16642a.m13146z();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5057w
    /* JADX INFO: renamed from: a */
    public final C5058x mo11902a() {
        return this.f16643b.mo11902a();
    }

    public final String toString() {
        return "buffer(" + this.f16643b + ")";
    }
}
