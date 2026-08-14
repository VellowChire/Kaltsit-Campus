package com.anythink.core.common.p164n.p179c;

import java.util.zip.CRC32;
import java.util.zip.Deflater;

/* JADX INFO: renamed from: com.anythink.core.common.n.c.k */
/* JADX INFO: loaded from: classes2.dex */
public final class C5045k implements InterfaceC5056v {

    /* JADX INFO: renamed from: a */
    private final InterfaceC5038d f16602a;

    /* JADX INFO: renamed from: b */
    private final Deflater f16603b;

    /* JADX INFO: renamed from: c */
    private final C5041g f16604c;

    /* JADX INFO: renamed from: d */
    private boolean f16605d;

    /* JADX INFO: renamed from: e */
    private final CRC32 f16606e = new CRC32();

    private C5045k(InterfaceC5056v interfaceC5056v) {
        if (interfaceC5056v == null) {
            throw new IllegalArgumentException("sink == null");
        }
        Deflater deflater = new Deflater(-1, true);
        this.f16603b = deflater;
        InterfaceC5038d interfaceC5038dM13227a = C5048n.m13227a(interfaceC5056v);
        this.f16602a = interfaceC5038dM13227a;
        this.f16604c = new C5041g(interfaceC5038dM13227a, deflater);
        C5037c c5037cMo13094c = interfaceC5038dM13227a.mo13094c();
        c5037cMo13094c.mo13123k(8075);
        c5037cMo13094c.mo13125l(8);
        c5037cMo13094c.mo13125l(0);
        c5037cMo13094c.mo13115i(0);
        c5037cMo13094c.mo13125l(0);
        c5037cMo13094c.mo13125l(0);
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v
    /* JADX INFO: renamed from: a */
    public final void mo11955a(C5037c c5037c, long j) {
        if (j < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
        }
        if (j == 0) {
            return;
        }
        m13218b(c5037c, j);
        this.f16604c.mo11955a(c5037c, j);
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v, java.io.Flushable
    public final void flush() {
        this.f16604c.flush();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v
    /* JADX INFO: renamed from: a */
    public final C5058x mo12194a() {
        return this.f16602a.mo12194a();
    }

    @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        if (this.f16605d) {
            return;
        }
        try {
            this.f16604c.m13204b();
            this.f16602a.mo13112h((int) this.f16606e.getValue());
            this.f16602a.mo13112h((int) this.f16603b.getBytesRead());
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.f16603b.end();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        try {
            this.f16602a.close();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        this.f16605d = true;
        if (th != null) {
            C5059y.m13266a(th);
        }
    }

    /* JADX INFO: renamed from: b */
    private Deflater m13217b() {
        return this.f16603b;
    }

    /* JADX INFO: renamed from: c */
    private void m13219c() {
        C5037c c5037cMo13094c = this.f16602a.mo13094c();
        c5037cMo13094c.mo13123k(8075);
        c5037cMo13094c.mo13125l(8);
        c5037cMo13094c.mo13125l(0);
        c5037cMo13094c.mo13115i(0);
        c5037cMo13094c.mo13125l(0);
        c5037cMo13094c.mo13125l(0);
    }

    /* JADX INFO: renamed from: d */
    private void m13220d() {
        this.f16602a.mo13112h((int) this.f16606e.getValue());
        this.f16602a.mo13112h((int) this.f16603b.getBytesRead());
    }

    /* JADX INFO: renamed from: b */
    private void m13218b(C5037c c5037c, long j) {
        C5053s c5053s = c5037c.f16579b;
        while (j > 0) {
            int iMin = (int) Math.min(j, c5053s.f16650e - c5053s.f16649d);
            this.f16606e.update(c5053s.f16648c, c5053s.f16649d, iMin);
            j -= (long) iMin;
            c5053s = c5053s.f16653h;
        }
    }
}
