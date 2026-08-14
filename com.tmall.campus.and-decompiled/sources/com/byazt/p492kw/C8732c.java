package com.byazt.p492kw;

import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.kw.c */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1074, 527})
public class C8732c {

    /* JADX INFO: renamed from: t */
    public static final C8732c f38766t = new C8732c() { // from class: com.byazt.kw.c.1
        @Override // com.byazt.p492kw.C8732c
        /* JADX INFO: renamed from: mj */
        public void mo40510mj() throws IOException {
        }

        @Override // com.byazt.p492kw.C8732c
        /* JADX INFO: renamed from: vf */
        public C8732c mo40514vf(long j) {
            return this;
        }

        @Override // com.byazt.p492kw.C8732c
        /* JADX INFO: renamed from: vf */
        public C8732c mo40515vf(long j, TimeUnit timeUnit) {
            return this;
        }
    };

    /* JADX INFO: renamed from: a */
    public long f38767a;

    /* JADX INFO: renamed from: dt */
    public long f38768dt;

    /* JADX INFO: renamed from: vf */
    public boolean f38769vf;

    /* JADX INFO: renamed from: vf */
    public C8732c mo40515vf(long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException("timeout < 0: ".concat(String.valueOf(j)));
        }
        if (timeUnit == null) {
            throw new IllegalArgumentException("unit == null");
        }
        this.f38768dt = timeUnit.toNanos(j);
        return this;
    }

    /* JADX INFO: renamed from: n_ */
    public long mo40511n_() {
        return this.f38768dt;
    }

    /* JADX INFO: renamed from: t */
    public boolean mo40513t() {
        return this.f38769vf;
    }

    /* JADX INFO: renamed from: o_ */
    public long mo40512o_() {
        if (!this.f38769vf) {
            throw new IllegalStateException("No deadline");
        }
        return this.f38767a;
    }

    /* JADX INFO: renamed from: vf */
    public C8732c mo40514vf(long j) {
        this.f38769vf = true;
        this.f38767a = j;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public C8732c mo40509i() {
        this.f38768dt = 0L;
        return this;
    }

    /* JADX INFO: renamed from: w */
    public C8732c mo40516w() {
        this.f38769vf = false;
        return this;
    }

    /* JADX INFO: renamed from: mj */
    public void mo40510mj() throws IOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
        if (this.f38769vf && this.f38767a - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }
}
