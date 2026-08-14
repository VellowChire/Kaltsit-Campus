package com.meizu.cloud.pushsdk.p1186c.p1193g;

import java.io.IOException;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.c.g.h */
/* JADX INFO: loaded from: classes5.dex */
public final class C16615h implements InterfaceC16610c {

    /* JADX INFO: renamed from: a */
    public final C16609b f61845a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC16619l f61846b;

    /* JADX INFO: renamed from: c */
    public boolean f61847c;

    public C16615h(InterfaceC16619l interfaceC16619l) {
        this(interfaceC16619l, new C16609b());
    }

    public C16615h(InterfaceC16619l interfaceC16619l, C16609b c16609b) {
        if (interfaceC16619l == null) {
            throw new IllegalArgumentException("sink == null");
        }
        this.f61845a = c16609b;
        this.f61846b = interfaceC16619l;
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16610c
    /* JADX INFO: renamed from: a */
    public long mo72706a(InterfaceC16620m interfaceC16620m) throws IOException {
        if (interfaceC16620m == null) {
            throw new IllegalArgumentException("source == null");
        }
        long j = 0;
        while (true) {
            long jMo72714b = interfaceC16620m.mo72714b(this.f61845a, 2048L);
            if (jMo72714b == -1) {
                return j;
            }
            j += jMo72714b;
            m72756a();
        }
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC16610c m72756a() throws IOException {
        if (this.f61847c) {
            throw new IllegalStateException("closed");
        }
        long jM72729e = this.f61845a.m72729e();
        if (jM72729e > 0) {
            this.f61846b.mo72698a(this.f61845a, jM72729e);
        }
        return this;
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16619l
    /* JADX INFO: renamed from: a */
    public void mo72698a(C16609b c16609b, long j) throws IOException {
        if (this.f61847c) {
            throw new IllegalStateException("closed");
        }
        this.f61845a.mo72698a(c16609b, j);
        m72756a();
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16610c
    /* JADX INFO: renamed from: b */
    public C16609b mo72715b() {
        return this.f61845a;
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16610c
    /* JADX INFO: renamed from: b */
    public InterfaceC16610c mo72719b(C16612e c16612e) throws IOException {
        if (this.f61847c) {
            throw new IllegalStateException("closed");
        }
        this.f61845a.mo72719b(c16612e);
        return m72756a();
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16610c
    /* JADX INFO: renamed from: b */
    public InterfaceC16610c mo72720b(String str) throws IOException {
        if (this.f61847c) {
            throw new IllegalStateException("closed");
        }
        this.f61845a.mo72720b(str);
        return m72756a();
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16610c
    /* JADX INFO: renamed from: c */
    public InterfaceC16610c mo72723c(byte[] bArr) throws IOException {
        if (this.f61847c) {
            throw new IllegalStateException("closed");
        }
        this.f61845a.mo72723c(bArr);
        return m72756a();
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16610c
    /* JADX INFO: renamed from: c */
    public InterfaceC16610c mo72724c(byte[] bArr, int i, int i2) throws IOException {
        if (this.f61847c) {
            throw new IllegalStateException("closed");
        }
        this.f61845a.mo72724c(bArr, i, i2);
        return m72756a();
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16619l, java.io.Closeable, java.lang.AutoCloseable, com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16620m
    public void close() throws Throwable {
        if (this.f61847c) {
            return;
        }
        try {
            C16609b c16609b = this.f61845a;
            long j = c16609b.f61832b;
            if (j > 0) {
                this.f61846b.mo72698a(c16609b, j);
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.f61846b.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f61847c = true;
        if (th != null) {
            C16622o.m72769a(th);
        }
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16610c
    /* JADX INFO: renamed from: e */
    public InterfaceC16610c mo72730e(long j) throws IOException {
        if (this.f61847c) {
            throw new IllegalStateException("closed");
        }
        this.f61845a.mo72730e(j);
        return m72756a();
    }

    @Override // com.meizu.cloud.pushsdk.p1186c.p1193g.InterfaceC16619l, java.io.Flushable
    public void flush() throws IOException {
        if (this.f61847c) {
            throw new IllegalStateException("closed");
        }
        C16609b c16609b = this.f61845a;
        long j = c16609b.f61832b;
        if (j > 0) {
            this.f61846b.mo72698a(c16609b, j);
        }
        this.f61846b.flush();
    }

    public String toString() {
        return "buffer(" + this.f61846b + ")";
    }
}
