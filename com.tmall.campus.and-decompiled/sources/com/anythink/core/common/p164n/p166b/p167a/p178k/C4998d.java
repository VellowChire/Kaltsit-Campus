package com.anythink.core.common.p164n.p166b.p167a.p178k;

import com.alibaba.fastjson.asm.Opcodes;
import com.anythink.core.common.p164n.p179c.C5037c;
import com.anythink.core.common.p164n.p179c.C5040f;
import com.anythink.core.common.p164n.p179c.C5058x;
import com.anythink.core.common.p164n.p179c.InterfaceC5038d;
import com.anythink.core.common.p164n.p179c.InterfaceC5056v;
import com.mxchip.nordicscanner.ScanResult;
import java.io.IOException;
import java.util.Random;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.k.d */
/* JADX INFO: loaded from: classes2.dex */
final class C4998d {

    /* JADX INFO: renamed from: a */
    final boolean f16093a;

    /* JADX INFO: renamed from: b */
    final Random f16094b;

    /* JADX INFO: renamed from: c */
    final InterfaceC5038d f16095c;

    /* JADX INFO: renamed from: d */
    final C5037c f16096d;

    /* JADX INFO: renamed from: e */
    boolean f16097e;

    /* JADX INFO: renamed from: f */
    final C5037c f16098f = new C5037c();

    /* JADX INFO: renamed from: g */
    final a f16099g = new a();

    /* JADX INFO: renamed from: h */
    boolean f16100h;

    /* JADX INFO: renamed from: i */
    private final byte[] f16101i;

    /* JADX INFO: renamed from: j */
    private final C5037c.a f16102j;

    public C4998d(boolean z, InterfaceC5038d interfaceC5038d, Random random) {
        if (interfaceC5038d == null) {
            throw new NullPointerException("sink == null");
        }
        if (random == null) {
            throw new NullPointerException("random == null");
        }
        this.f16093a = z;
        this.f16095c = interfaceC5038d;
        this.f16096d = interfaceC5038d.mo13094c();
        this.f16094b = random;
        this.f16101i = z ? new byte[4] : null;
        this.f16102j = z ? new C5037c.a() : null;
    }

    /* JADX INFO: renamed from: a */
    public final void m12492a(C5040f c5040f) throws IOException {
        m12489b(9, c5040f);
    }

    /* JADX INFO: renamed from: b */
    public final void m12493b(C5040f c5040f) throws IOException {
        m12489b(10, c5040f);
    }

    /* JADX INFO: renamed from: a */
    public final void m12491a(int i, C5040f c5040f) {
        C5040f c5040fMo13140t = C5040f.f16591b;
        if (i != 0 || c5040f != null) {
            if (i != 0) {
                C4996b.m12481b(i);
            }
            C5037c c5037c = new C5037c();
            c5037c.mo13123k(i);
            if (c5040f != null) {
                c5037c.mo13100d(c5040f);
            }
            c5040fMo13140t = c5037c.mo13140t();
        }
        try {
            m12489b(8, c5040fMo13140t);
        } finally {
            this.f16097e = true;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m12489b(int i, C5040f c5040f) throws IOException {
        if (this.f16097e) {
            throw new IOException("closed");
        }
        int iMo13199j = c5040f.mo13199j();
        if (iMo13199j > 125) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125");
        }
        this.f16096d.mo13125l(i | 128);
        if (this.f16093a) {
            this.f16096d.mo13125l(iMo13199j | 128);
            this.f16094b.nextBytes(this.f16101i);
            this.f16096d.mo13101d(this.f16101i);
            if (iMo13199j > 0) {
                long jM13080b = this.f16096d.m13080b();
                this.f16096d.mo13100d(c5040f);
                this.f16096d.m13066a(this.f16102j);
                this.f16102j.m13150a(jM13080b);
                C4996b.m12480a(this.f16102j, this.f16101i);
                this.f16102j.close();
            }
        } else {
            this.f16096d.mo13125l(iMo13199j);
            this.f16096d.mo13100d(c5040f);
        }
        this.f16095c.flush();
    }

    /* JADX INFO: renamed from: a */
    private InterfaceC5056v m12488a(int i, long j) {
        if (this.f16100h) {
            throw new IllegalStateException("Another message writer is active. Did you call close()?");
        }
        this.f16100h = true;
        a aVar = this.f16099g;
        aVar.f16103a = i;
        aVar.f16104b = j;
        aVar.f16105c = true;
        aVar.f16106d = false;
        return aVar;
    }

    /* JADX INFO: renamed from: a */
    public final void m12490a(int i, long j, boolean z, boolean z2) throws IOException {
        if (this.f16097e) {
            throw new IOException("closed");
        }
        if (!z) {
            i = 0;
        }
        if (z2) {
            i |= 128;
        }
        this.f16096d.mo13125l(i);
        int i2 = this.f16093a ? 128 : 0;
        if (j <= 125) {
            this.f16096d.mo13125l(((int) j) | i2);
        } else if (j <= 65535) {
            this.f16096d.mo13125l(i2 | Opcodes.IAND);
            this.f16096d.mo13123k((int) j);
        } else {
            this.f16096d.mo13125l(i2 | ScanResult.TX_POWER_NOT_PRESENT);
            this.f16096d.mo13137q(j);
        }
        if (this.f16093a) {
            this.f16094b.nextBytes(this.f16101i);
            this.f16096d.mo13101d(this.f16101i);
            if (j > 0) {
                long jM13080b = this.f16096d.m13080b();
                this.f16096d.mo11955a(this.f16098f, j);
                this.f16096d.m13066a(this.f16102j);
                this.f16102j.m13150a(jM13080b);
                C4996b.m12480a(this.f16102j, this.f16101i);
                this.f16102j.close();
            }
        } else {
            this.f16096d.mo11955a(this.f16098f, j);
        }
        this.f16095c.mo13107f();
    }

    /* JADX INFO: renamed from: com.anythink.core.common.n.b.a.k.d$a */
    public final class a implements InterfaceC5056v {

        /* JADX INFO: renamed from: a */
        int f16103a;

        /* JADX INFO: renamed from: b */
        long f16104b;

        /* JADX INFO: renamed from: c */
        boolean f16105c;

        /* JADX INFO: renamed from: d */
        boolean f16106d;

        public a() {
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v
        /* JADX INFO: renamed from: a */
        public final void mo11955a(C5037c c5037c, long j) throws IOException {
            if (this.f16106d) {
                throw new IOException("closed");
            }
            C4998d.this.f16098f.mo11955a(c5037c, j);
            boolean z = this.f16105c && this.f16104b != -1 && C4998d.this.f16098f.m13080b() > this.f16104b - 8192;
            long jM13118j = C4998d.this.f16098f.m13118j();
            if (jM13118j <= 0 || z) {
                return;
            }
            C4998d.this.m12490a(this.f16103a, jM13118j, this.f16105c, false);
            this.f16105c = false;
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v, java.io.Flushable
        public final void flush() throws IOException {
            if (this.f16106d) {
                throw new IOException("closed");
            }
            C4998d c4998d = C4998d.this;
            c4998d.m12490a(this.f16103a, c4998d.f16098f.m13080b(), this.f16105c, false);
            this.f16105c = false;
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v
        /* JADX INFO: renamed from: a */
        public final C5058x mo12194a() {
            return C4998d.this.f16095c.mo12194a();
        }

        @Override // com.anythink.core.common.p164n.p179c.InterfaceC5056v, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.f16106d) {
                throw new IOException("closed");
            }
            C4998d c4998d = C4998d.this;
            c4998d.m12490a(this.f16103a, c4998d.f16098f.m13080b(), this.f16105c, true);
            this.f16106d = true;
            C4998d.this.f16100h = false;
        }
    }
}
