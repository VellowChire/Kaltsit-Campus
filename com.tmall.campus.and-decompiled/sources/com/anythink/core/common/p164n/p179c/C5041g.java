package com.anythink.core.common.p164n.p179c;

import java.util.zip.Deflater;

/* JADX INFO: renamed from: com.anythink.core.common.n.c.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C5041g implements InterfaceC5056v {

    /* JADX INFO: renamed from: a */
    private final InterfaceC5038d f16596a;

    /* JADX INFO: renamed from: b */
    private final Deflater f16597b;

    /* JADX INFO: renamed from: c */
    private boolean f16598c;

    private C5041g(InterfaceC5056v interfaceC5056v, Deflater deflater) {
        this(C5048n.m13227a(interfaceC5056v), deflater);
    }

    public C5041g(InterfaceC5038d interfaceC5038d, Deflater deflater) {
        if (interfaceC5038d == null) {
            throw new IllegalArgumentException("source == null");
        }
        if (deflater == null) {
            throw new IllegalArgumentException("inflater == null");
        }
        this.f16596a = interfaceC5038d;
        this.f16597b = deflater;
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v
    /* JADX INFO: renamed from: a */
    public final void mo11955a(C5037c c5037c, long j) {
        C5059y.m13265a(c5037c.f16580c, 0L, j);
        while (j > 0) {
            C5053s c5053s = c5037c.f16579b;
            int iMin = (int) Math.min(j, c5053s.f16650e - c5053s.f16649d);
            this.f16597b.setInput(c5053s.f16648c, c5053s.f16649d, iMin);
            m13203a(false);
            long j2 = iMin;
            c5037c.f16580c -= j2;
            int i = c5053s.f16649d + iMin;
            c5053s.f16649d = i;
            if (i == c5053s.f16650e) {
                c5037c.f16579b = c5053s.m13252c();
                C5054t.m13255a(c5053s);
            }
            j -= j2;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m13203a(boolean z) {
        C5053s c5053sM13109g;
        int iDeflate;
        C5037c c5037cMo13094c = this.f16596a.mo13094c();
        while (true) {
            c5053sM13109g = c5037cMo13094c.m13109g(1);
            if (z) {
                Deflater deflater = this.f16597b;
                byte[] bArr = c5053sM13109g.f16648c;
                int i = c5053sM13109g.f16650e;
                iDeflate = deflater.deflate(bArr, i, 8192 - i, 2);
            } else {
                Deflater deflater2 = this.f16597b;
                byte[] bArr2 = c5053sM13109g.f16648c;
                int i2 = c5053sM13109g.f16650e;
                iDeflate = deflater2.deflate(bArr2, i2, 8192 - i2);
            }
            if (iDeflate > 0) {
                c5053sM13109g.f16650e += iDeflate;
                c5037cMo13094c.f16580c += (long) iDeflate;
                this.f16596a.mo13055A();
            } else if (this.f16597b.needsInput()) {
                break;
            }
        }
        if (c5053sM13109g.f16649d == c5053sM13109g.f16650e) {
            c5037cMo13094c.f16579b = c5053sM13109g.m13252c();
            C5054t.m13255a(c5053sM13109g);
        }
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v, java.io.Flushable
    public final void flush() {
        m13203a(true);
        this.f16596a.flush();
    }

    /* JADX INFO: renamed from: b */
    public final void m13204b() {
        this.f16597b.finish();
        m13203a(false);
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        if (this.f16598c) {
            return;
        }
        try {
            m13204b();
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.f16597b.end();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        try {
            this.f16596a.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.f16598c = true;
        if (th != null) {
            C5059y.m13266a(th);
        }
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v
    /* JADX INFO: renamed from: a */
    public final C5058x mo12194a() {
        return this.f16596a.mo12194a();
    }

    public final String toString() {
        return "DeflaterSink(" + this.f16596a + ")";
    }
}
