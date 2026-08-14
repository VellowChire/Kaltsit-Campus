package com.byazt.p492kw;

import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.byazt.kw.ju */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1074, 3})
public final class C8740ju implements InterfaceC8734dt {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8739jq f38782a;

    /* JADX INFO: renamed from: t */
    public boolean f38783t;

    /* JADX INFO: renamed from: vf */
    public final C8746t f38784vf = new C8746t();

    public C8740ju(InterfaceC8739jq interfaceC8739jq) {
        if (interfaceC8739jq == null) {
            throw new NullPointerException("sink == null");
        }
        this.f38782a = interfaceC8739jq;
    }

    @Override // com.byazt.p492kw.InterfaceC8734dt
    /* JADX INFO: renamed from: t */
    public C8746t mo40540t() {
        return this.f38784vf;
    }

    @Override // com.byazt.p492kw.InterfaceC8739jq
    /* JADX INFO: renamed from: a_ */
    public void mo26979a_(C8746t c8746t, long j) throws IOException {
        if (this.f38783t) {
            throw new IllegalStateException("closed");
        }
        this.f38784vf.mo26979a_(c8746t, j);
        mo40537ot();
    }

    @Override // com.byazt.p492kw.InterfaceC8734dt
    /* JADX INFO: renamed from: a */
    public InterfaceC8734dt mo40532a(C8749w c8749w) throws IOException {
        if (this.f38783t) {
            throw new IllegalStateException("closed");
        }
        this.f38784vf.mo40532a(c8749w);
        return mo40537ot();
    }

    @Override // com.byazt.p492kw.InterfaceC8734dt
    /* JADX INFO: renamed from: a */
    public InterfaceC8734dt mo40533a(String str) throws IOException {
        if (this.f38783t) {
            throw new IllegalStateException("closed");
        }
        this.f38784vf.mo40533a(str);
        return mo40537ot();
    }

    @Override // com.byazt.p492kw.InterfaceC8734dt
    /* JADX INFO: renamed from: t */
    public InterfaceC8734dt mo40538t(byte[] bArr) throws IOException {
        if (this.f38783t) {
            throw new IllegalStateException("closed");
        }
        this.f38784vf.mo40538t(bArr);
        return mo40537ot();
    }

    @Override // com.byazt.p492kw.InterfaceC8734dt
    /* JADX INFO: renamed from: t */
    public InterfaceC8734dt mo40539t(byte[] bArr, int i, int i2) throws IOException {
        if (this.f38783t) {
            throw new IllegalStateException("closed");
        }
        this.f38784vf.mo40539t(bArr, i, i2);
        return mo40537ot();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) throws IOException {
        if (this.f38783t) {
            throw new IllegalStateException("closed");
        }
        int iWrite = this.f38784vf.write(byteBuffer);
        mo40537ot();
        return iWrite;
    }

    @Override // com.byazt.p492kw.InterfaceC8734dt
    /* JADX INFO: renamed from: g */
    public InterfaceC8734dt mo40534g(int i) throws IOException {
        if (this.f38783t) {
            throw new IllegalStateException("closed");
        }
        this.f38784vf.mo40534g(i);
        return mo40537ot();
    }

    @Override // com.byazt.p492kw.InterfaceC8734dt
    /* JADX INFO: renamed from: y */
    public InterfaceC8734dt mo40541y(int i) throws IOException {
        if (this.f38783t) {
            throw new IllegalStateException("closed");
        }
        this.f38784vf.mo40541y(i);
        return mo40537ot();
    }

    @Override // com.byazt.p492kw.InterfaceC8734dt
    /* JADX INFO: renamed from: mj */
    public InterfaceC8734dt mo40536mj(int i) throws IOException {
        if (this.f38783t) {
            throw new IllegalStateException("closed");
        }
        this.f38784vf.mo40536mj(i);
        return mo40537ot();
    }

    @Override // com.byazt.p492kw.InterfaceC8734dt
    /* JADX INFO: renamed from: l */
    public InterfaceC8734dt mo40535l(long j) throws IOException {
        if (this.f38783t) {
            throw new IllegalStateException("closed");
        }
        this.f38784vf.mo40535l(j);
        return mo40537ot();
    }

    @Override // com.byazt.p492kw.InterfaceC8734dt
    /* JADX INFO: renamed from: z */
    public InterfaceC8734dt mo40542z(long j) throws IOException {
        if (this.f38783t) {
            throw new IllegalStateException("closed");
        }
        this.f38784vf.mo40542z(j);
        return mo40537ot();
    }

    @Override // com.byazt.p492kw.InterfaceC8734dt
    /* JADX INFO: renamed from: ot */
    public InterfaceC8734dt mo40537ot() throws IOException {
        if (this.f38783t) {
            throw new IllegalStateException("closed");
        }
        long jM40618mj = this.f38784vf.m40618mj();
        if (jM40618mj > 0) {
            this.f38782a.mo26979a_(this.f38784vf, jM40618mj);
        }
        return this;
    }

    @Override // com.byazt.p492kw.InterfaceC8734dt, com.byazt.p492kw.InterfaceC8739jq, java.io.Flushable
    public void flush() throws IOException {
        if (this.f38783t) {
            throw new IllegalStateException("closed");
        }
        C8746t c8746t = this.f38784vf;
        long j = c8746t.f38803a;
        if (j > 0) {
            this.f38782a.mo26979a_(c8746t, j);
        }
        this.f38782a.flush();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f38783t;
    }

    @Override // com.byazt.p492kw.InterfaceC8739jq, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f38783t) {
            return;
        }
        try {
            C8746t c8746t = this.f38784vf;
            long j = c8746t.f38803a;
            if (j > 0) {
                this.f38782a.mo26979a_(c8746t, j);
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            this.f38782a.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f38783t = true;
        if (th != null) {
            C8744ot.m40599vf(th);
        }
    }

    @Override // com.byazt.p492kw.InterfaceC8739jq
    /* JADX INFO: renamed from: vf */
    public C8732c mo40572vf() {
        return this.f38782a.mo40572vf();
    }

    public String toString() {
        return "buffer(" + this.f38782a + ")";
    }
}
