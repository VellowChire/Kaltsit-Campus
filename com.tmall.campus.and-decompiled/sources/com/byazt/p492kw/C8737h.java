package com.byazt.p492kw;

import com.byazt.p675tg.InterfaceC10114vf;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.text.Typography;

/* JADX INFO: renamed from: com.byazt.kw.h */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1074, 417})
public final class C8737h implements InterfaceC8738i {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8747tn f38778a;

    /* JADX INFO: renamed from: t */
    public boolean f38779t;

    /* JADX INFO: renamed from: vf */
    public final C8746t f38780vf = new C8746t();

    public C8737h(InterfaceC8747tn interfaceC8747tn) {
        if (interfaceC8747tn == null) {
            throw new NullPointerException("source == null");
        }
        this.f38778a = interfaceC8747tn;
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: t */
    public C8746t mo40559t() {
        return this.f38780vf;
    }

    @Override // com.byazt.p492kw.InterfaceC8747tn
    /* JADX INFO: renamed from: vf */
    public long mo35050vf(C8746t c8746t, long j) throws IOException {
        if (c8746t == null) {
            throw new IllegalArgumentException("sink == null");
        }
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (this.f38779t) {
            throw new IllegalStateException("closed");
        }
        C8746t c8746t2 = this.f38780vf;
        if (c8746t2.f38803a == 0 && this.f38778a.mo35050vf(c8746t2, 8192L) == -1) {
            return -1L;
        }
        return this.f38780vf.mo35050vf(c8746t, Math.min(j, this.f38780vf.f38803a));
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: i */
    public boolean mo40554i() throws IOException {
        if (this.f38779t) {
            throw new IllegalStateException("closed");
        }
        return this.f38780vf.mo40554i() && this.f38778a.mo35050vf(this.f38780vf, 8192L) == -1;
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: vf */
    public void mo40564vf(long j) throws IOException {
        if (!m40549a(j)) {
            throw new EOFException();
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m40549a(long j) throws IOException {
        C8746t c8746t;
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (this.f38779t) {
            throw new IllegalStateException("closed");
        }
        do {
            c8746t = this.f38780vf;
            if (c8746t.f38803a >= j) {
                return true;
            }
        } while (this.f38778a.mo35050vf(c8746t, 8192L) != -1);
        return false;
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: y */
    public byte mo40569y() throws IOException {
        mo40564vf(1L);
        return this.f38780vf.mo40569y();
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: t */
    public C8749w mo40560t(long j) throws IOException {
        mo40564vf(j);
        return this.f38780vf.mo40560t(j);
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: cz */
    public byte[] mo40550cz() throws IOException {
        this.f38780vf.m40623vf(this.f38778a);
        return this.f38780vf.mo40550cz();
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: mj */
    public byte[] mo40557mj(long j) throws IOException {
        mo40564vf(j);
        return this.f38780vf.mo40557mj(j);
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: vf */
    public void mo40565vf(byte[] bArr) throws IOException {
        try {
            mo40564vf(bArr.length);
            this.f38780vf.mo40565vf(bArr);
        } catch (EOFException e) {
            int i = 0;
            while (true) {
                C8746t c8746t = this.f38780vf;
                long j = c8746t.f38803a;
                if (j > 0) {
                    int iM40621vf = c8746t.m40621vf(bArr, i, (int) j);
                    if (iM40621vf == -1) {
                        throw new AssertionError();
                    }
                    i += iM40621vf;
                } else {
                    throw e;
                }
            }
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) throws IOException {
        C8746t c8746t = this.f38780vf;
        if (c8746t.f38803a == 0 && this.f38778a.mo35050vf(c8746t, 8192L) == -1) {
            return -1;
        }
        return this.f38780vf.read(byteBuffer);
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: vf */
    public String mo40563vf(Charset charset) throws IOException {
        if (charset == null) {
            throw new IllegalArgumentException("charset == null");
        }
        this.f38780vf.m40623vf(this.f38778a);
        return this.f38780vf.mo40563vf(charset);
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: qa */
    public String mo40558qa() throws IOException {
        return mo40553i(LongCompanionObject.MAX_VALUE);
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: i */
    public String mo40553i(long j) throws IOException {
        if (j < 0) {
            throw new IllegalArgumentException("limit < 0: ".concat(String.valueOf(j)));
        }
        long j2 = j == LongCompanionObject.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long jM40562vf = m40562vf((byte) 10, 0L, j2);
        if (jM40562vf != -1) {
            return this.f38780vf.m40633w(jM40562vf);
        }
        if (j2 < LongCompanionObject.MAX_VALUE && m40549a(j2) && this.f38780vf.m40603a(j2 - 1) == 13 && m40549a(1 + j2) && this.f38780vf.m40603a(j2) == 10) {
            return this.f38780vf.m40633w(j2);
        }
        C8746t c8746t = new C8746t();
        C8746t c8746t2 = this.f38780vf;
        c8746t2.m40625vf(c8746t, 0L, Math.min(32L, c8746t2.m40604a()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f38780vf.m40604a(), j) + " content=" + c8746t.m40614h().mo40521i() + Typography.ellipsis);
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: g */
    public short mo40552g() throws IOException {
        mo40564vf(2L);
        return this.f38780vf.mo40552g();
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: z */
    public short mo40571z() throws IOException {
        mo40564vf(2L);
        return this.f38780vf.mo40571z();
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: fo */
    public int mo40551fo() throws IOException {
        mo40564vf(4L);
        return this.f38780vf.mo40551fo();
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: l */
    public int mo40556l() throws IOException {
        mo40564vf(4L);
        return this.f38780vf.mo40556l();
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: ju */
    public long mo40555ju() throws IOException {
        byte bM40603a;
        mo40564vf(1L);
        int i = 0;
        while (true) {
            int i2 = i + 1;
            if (!m40549a(i2)) {
                break;
            }
            bM40603a = this.f38780vf.m40603a(i);
            if ((bM40603a < 48 || bM40603a > 57) && ((bM40603a < 97 || bM40603a > 102) && (bM40603a < 65 || bM40603a > 70))) {
                break;
            }
            i = i2;
        }
        if (i == 0) {
            throw new NumberFormatException(String.format("Expected leading [0-9a-fA-F] character but was %#x", Byte.valueOf(bM40603a)));
        }
        return this.f38780vf.mo40555ju();
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: y */
    public void mo40570y(long j) throws IOException {
        if (this.f38779t) {
            throw new IllegalStateException("closed");
        }
        while (j > 0) {
            C8746t c8746t = this.f38780vf;
            if (c8746t.f38803a == 0 && this.f38778a.mo35050vf(c8746t, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j, this.f38780vf.m40604a());
            this.f38780vf.mo40570y(jMin);
            j -= jMin;
        }
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: vf */
    public long mo40561vf(byte b) throws IOException {
        return m40562vf(b, 0L, LongCompanionObject.MAX_VALUE);
    }

    /* JADX INFO: renamed from: vf */
    public long m40562vf(byte b, long j, long j2) throws IOException {
        if (this.f38779t) {
            throw new IllegalStateException("closed");
        }
        if (j < 0 || j2 < j) {
            throw new IllegalArgumentException(String.format("fromIndex=%s toIndex=%s", Long.valueOf(j), Long.valueOf(j2)));
        }
        while (j < j2) {
            long jM40622vf = this.f38780vf.m40622vf(b, j, j2);
            if (jM40622vf != -1) {
                return jM40622vf;
            }
            C8746t c8746t = this.f38780vf;
            long j3 = c8746t.f38803a;
            if (j3 >= j2 || this.f38778a.mo35050vf(c8746t, 8192L) == -1) {
                break;
            }
            j = Math.max(j, j3);
        }
        return -1L;
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: vf */
    public boolean mo40566vf(long j, C8749w c8749w) throws IOException {
        return m40567vf(j, c8749w, 0, c8749w.mo40522mj());
    }

    /* JADX INFO: renamed from: vf */
    public boolean m40567vf(long j, C8749w c8749w, int i, int i2) throws IOException {
        if (this.f38779t) {
            throw new IllegalStateException("closed");
        }
        if (j < 0 || i < 0 || i2 < 0 || c8749w.mo40522mj() - i < i2) {
            return false;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            long j2 = ((long) i3) + j;
            if (!m40549a(1 + j2) || this.f38780vf.m40603a(j2) != c8749w.mo40524vf(i + i3)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.byazt.p492kw.InterfaceC8738i
    /* JADX INFO: renamed from: w */
    public InputStream mo40568w() {
        return new InputStream() { // from class: com.byazt.kw.h.1
            @Override // java.io.InputStream
            public int read() throws IOException {
                C8737h c8737h = C8737h.this;
                if (c8737h.f38779t) {
                    throw new IOException("closed");
                }
                C8746t c8746t = c8737h.f38780vf;
                if (c8746t.f38803a == 0 && c8737h.f38778a.mo35050vf(c8746t, 8192L) == -1) {
                    return -1;
                }
                return C8737h.this.f38780vf.mo40569y() & 255;
            }

            @Override // java.io.InputStream
            public int read(byte[] bArr, int i, int i2) throws IOException {
                if (C8737h.this.f38779t) {
                    throw new IOException("closed");
                }
                C8744ot.m40598vf(bArr.length, i, i2);
                C8737h c8737h = C8737h.this;
                C8746t c8746t = c8737h.f38780vf;
                if (c8746t.f38803a == 0 && c8737h.f38778a.mo35050vf(c8746t, 8192L) == -1) {
                    return -1;
                }
                return C8737h.this.f38780vf.m40621vf(bArr, i, i2);
            }

            @Override // java.io.InputStream
            public int available() throws IOException {
                C8737h c8737h = C8737h.this;
                if (c8737h.f38779t) {
                    throw new IOException("closed");
                }
                return (int) Math.min(c8737h.f38780vf.f38803a, 2147483647L);
            }

            @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                C8737h.this.close();
            }

            public String toString() {
                return C8737h.this + ".inputStream()";
            }
        };
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f38779t;
    }

    @Override // com.byazt.p492kw.InterfaceC8747tn, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f38779t) {
            return;
        }
        this.f38779t = true;
        this.f38778a.close();
        this.f38780vf.m40616jq();
    }

    @Override // com.byazt.p492kw.InterfaceC8747tn
    /* JADX INFO: renamed from: vf */
    public C8732c mo35051vf() {
        return this.f38778a.mo35051vf();
    }

    public String toString() {
        return "buffer(" + this.f38778a + ")";
    }
}
