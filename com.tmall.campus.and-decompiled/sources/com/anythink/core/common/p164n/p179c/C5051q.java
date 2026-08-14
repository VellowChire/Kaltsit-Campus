package com.anythink.core.common.p164n.p179c;

import java.io.EOFException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: com.anythink.core.common.n.c.q */
/* JADX INFO: loaded from: classes2.dex */
final class C5051q implements InterfaceC5038d {

    /* JADX INFO: renamed from: a */
    public final C5037c f16638a = new C5037c();

    /* JADX INFO: renamed from: b */
    public final InterfaceC5056v f16639b;

    /* JADX INFO: renamed from: c */
    boolean f16640c;

    public C5051q(InterfaceC5056v interfaceC5056v) {
        if (interfaceC5056v == null) {
            throw new NullPointerException("sink == null");
        }
        this.f16639b = interfaceC5056v;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d, com.anythink.core.common.p164n.p179c.InterfaceC5039e
    /* JADX INFO: renamed from: c */
    public final C5037c mo13094c() {
        return this.f16638a;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v
    /* JADX INFO: renamed from: a */
    public final void mo11955a(C5037c c5037c, long j) {
        if (this.f16640c) {
            throw new IllegalStateException("closed");
        }
        this.f16638a.mo11955a(c5037c, j);
        mo13055A();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: d */
    public final InterfaceC5038d mo13100d(C5040f c5040f) {
        if (this.f16640c) {
            throw new IllegalStateException("closed");
        }
        this.f16638a.mo13100d(c5040f);
        return mo13055A();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: b */
    public final InterfaceC5038d mo13085b(String str) {
        if (this.f16640c) {
            throw new IllegalStateException("closed");
        }
        this.f16638a.mo13085b(str);
        return mo13055A();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: b */
    public final InterfaceC5038d mo13086b(String str, int i, int i2) {
        if (this.f16640c) {
            throw new IllegalStateException("closed");
        }
        this.f16638a.mo13086b(str, i, i2);
        return mo13055A();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: m */
    public final InterfaceC5038d mo13129m(int i) {
        if (this.f16640c) {
            throw new IllegalStateException("closed");
        }
        this.f16638a.mo13129m(i);
        return mo13055A();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: b */
    public final InterfaceC5038d mo13088b(String str, Charset charset) {
        if (this.f16640c) {
            throw new IllegalStateException("closed");
        }
        this.f16638a.mo13088b(str, charset);
        return mo13055A();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: b */
    public final InterfaceC5038d mo13087b(String str, int i, int i2, Charset charset) {
        if (this.f16640c) {
            throw new IllegalStateException("closed");
        }
        this.f16638a.mo13087b(str, i, i2, charset);
        return mo13055A();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: d */
    public final InterfaceC5038d mo13101d(byte[] bArr) {
        if (this.f16640c) {
            throw new IllegalStateException("closed");
        }
        this.f16638a.mo13101d(bArr);
        return mo13055A();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: c */
    public final InterfaceC5038d mo13097c(byte[] bArr, int i, int i2) {
        if (this.f16640c) {
            throw new IllegalStateException("closed");
        }
        this.f16638a.mo13097c(bArr, i, i2);
        return mo13055A();
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        if (this.f16640c) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.f16638a.write(byteBuffer);
        mo13055A();
        return iWrite;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: a */
    public final long mo13065a(InterfaceC5057w interfaceC5057w) {
        if (interfaceC5057w == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long jMo11903a_ = interfaceC5057w.mo11903a_(this.f16638a, 8192L);
            if (jMo11903a_ == -1) {
                return j;
            }
            j += jMo11903a_;
            mo13055A();
        }
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: a */
    public final InterfaceC5038d mo13074a(InterfaceC5057w interfaceC5057w, long j) throws EOFException {
        while (j > 0) {
            long jMo11903a_ = interfaceC5057w.mo11903a_(this.f16638a, j);
            if (jMo11903a_ == -1) {
                throw new EOFException();
            }
            j -= jMo11903a_;
            mo13055A();
        }
        return this;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: l */
    public final InterfaceC5038d mo13125l(int i) {
        if (this.f16640c) {
            throw new IllegalStateException("closed");
        }
        this.f16638a.mo13125l(i);
        return mo13055A();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: k */
    public final InterfaceC5038d mo13123k(int i) {
        if (this.f16640c) {
            throw new IllegalStateException("closed");
        }
        this.f16638a.mo13123k(i);
        return mo13055A();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: j */
    public final InterfaceC5038d mo13120j(int i) {
        if (this.f16640c) {
            throw new IllegalStateException("closed");
        }
        this.f16638a.mo13120j(i);
        return mo13055A();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: i */
    public final InterfaceC5038d mo13115i(int i) {
        if (this.f16640c) {
            throw new IllegalStateException("closed");
        }
        this.f16638a.mo13115i(i);
        return mo13055A();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: h */
    public final InterfaceC5038d mo13112h(int i) {
        if (this.f16640c) {
            throw new IllegalStateException("closed");
        }
        this.f16638a.mo13112h(i);
        return mo13055A();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: q */
    public final InterfaceC5038d mo13137q(long j) {
        if (this.f16640c) {
            throw new IllegalStateException("closed");
        }
        this.f16638a.mo13137q(j);
        return mo13055A();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: p */
    public final InterfaceC5038d mo13135p(long j) {
        if (this.f16640c) {
            throw new IllegalStateException("closed");
        }
        this.f16638a.mo13135p(j);
        return mo13055A();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: o */
    public final InterfaceC5038d mo13132o(long j) {
        if (this.f16640c) {
            throw new IllegalStateException("closed");
        }
        this.f16638a.mo13132o(j);
        return mo13055A();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: n */
    public final InterfaceC5038d mo13131n(long j) {
        if (this.f16640c) {
            throw new IllegalStateException("closed");
        }
        this.f16638a.mo13131n(j);
        return mo13055A();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: A */
    public final InterfaceC5038d mo13055A() {
        if (this.f16640c) {
            throw new IllegalStateException("closed");
        }
        long jM13118j = this.f16638a.m13118j();
        if (jM13118j > 0) {
            this.f16639b.mo11955a(this.f16638a, jM13118j);
        }
        return this;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: f */
    public final InterfaceC5038d mo13107f() {
        if (this.f16640c) {
            throw new IllegalStateException("closed");
        }
        C5037c c5037c = this.f16638a;
        long j = c5037c.f16580c;
        if (j > 0) {
            this.f16639b.mo11955a(c5037c, j);
        }
        return this;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d
    /* JADX INFO: renamed from: e */
    public final OutputStream mo13104e() {
        return new OutputStream() { // from class: com.anythink.core.common.n.c.q.1
            @Override // java.io.OutputStream
            public final void write(int i) throws IOException {
                C5051q c5051q = C5051q.this;
                if (c5051q.f16640c) {
                    throw new IOException("closed");
                }
                c5051q.f16638a.mo13125l((int) ((byte) i));
                C5051q.this.mo13055A();
            }

            @Override // java.io.OutputStream
            public final void write(byte[] bArr, int i, int i2) throws IOException {
                C5051q c5051q = C5051q.this;
                if (c5051q.f16640c) {
                    throw new IOException("closed");
                }
                c5051q.f16638a.mo13097c(bArr, i, i2);
                C5051q.this.mo13055A();
            }

            @Override // java.io.OutputStream, java.io.Flushable
            public final void flush() {
                C5051q c5051q = C5051q.this;
                if (c5051q.f16640c) {
                    return;
                }
                c5051q.flush();
            }

            @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
            public final void close() throws Throwable {
                C5051q.this.close();
            }

            public final String toString() {
                return C5051q.this + ".outputStream()";
            }
        };
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5038d, com.anythink.core.common.p164n.p179c.InterfaceC5056v, java.io.Flushable
    public final void flush() {
        if (this.f16640c) {
            throw new IllegalStateException("closed");
        }
        C5037c c5037c = this.f16638a;
        long j = c5037c.f16580c;
        if (j > 0) {
            this.f16639b.mo11955a(c5037c, j);
        }
        this.f16639b.flush();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f16640c;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        if (this.f16640c) {
            return;
        }
        try {
            C5037c c5037c = this.f16638a;
            long j = c5037c.f16580c;
            if (j > 0) {
                this.f16639b.mo11955a(c5037c, j);
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.f16639b.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f16640c = true;
        if (th != null) {
            C5059y.m13266a(th);
        }
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v
    /* JADX INFO: renamed from: a */
    public final C5058x mo12194a() {
        return this.f16639b.mo12194a();
    }

    public final String toString() {
        return "buffer(" + this.f16639b + ")";
    }
}
