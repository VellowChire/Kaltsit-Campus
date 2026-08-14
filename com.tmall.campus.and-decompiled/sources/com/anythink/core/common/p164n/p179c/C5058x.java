package com.anythink.core.common.p164n.p179c;

import com.bykv.p828vk.component.ttvideo.player.C11367C;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.anythink.core.common.n.c.x */
/* JADX INFO: loaded from: classes2.dex */
public class C5058x {

    /* JADX INFO: renamed from: c */
    public static final C5058x f16660c = new C5058x() { // from class: com.anythink.core.common.n.c.x.1
        @Override // com.anythink.core.common.p164n.p179c.C5058x
        /* JADX INFO: renamed from: a */
        public final C5058x mo13209a(long j) {
            return this;
        }

        @Override // com.anythink.core.common.p164n.p179c.C5058x
        /* JADX INFO: renamed from: a */
        public final C5058x mo13210a(long j, TimeUnit timeUnit) {
            return this;
        }

        @Override // com.anythink.core.common.p164n.p179c.C5058x
        /* JADX INFO: renamed from: g */
        public final void mo13216g() {
        }
    };

    /* JADX INFO: renamed from: a */
    private boolean f16661a;

    /* JADX INFO: renamed from: b */
    private long f16662b;

    /* JADX INFO: renamed from: d */
    private long f16663d;

    /* JADX INFO: renamed from: a */
    private static long m13259a(long j, long j2) {
        return j == 0 ? j2 : (j2 != 0 && j >= j2) ? j2 : j;
    }

    /* JADX INFO: renamed from: a */
    public C5058x mo13210a(long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException("timeout < 0: ".concat(String.valueOf(j)));
        }
        if (timeUnit == null) {
            throw new IllegalArgumentException("unit == null");
        }
        this.f16663d = timeUnit.toNanos(j);
        return this;
    }

    /* JADX INFO: renamed from: e_ */
    public long mo13214e_() {
        return this.f16663d;
    }

    /* JADX INFO: renamed from: b_ */
    public boolean mo13211b_() {
        return this.f16661a;
    }

    /* JADX INFO: renamed from: c_ */
    public long mo13212c_() {
        if (!this.f16661a) {
            throw new IllegalStateException("No deadline");
        }
        return this.f16662b;
    }

    /* JADX INFO: renamed from: a */
    public C5058x mo13209a(long j) {
        this.f16661a = true;
        this.f16662b = j;
        return this;
    }

    /* JADX INFO: renamed from: b */
    private C5058x m13261b(long j, TimeUnit timeUnit) {
        if (j <= 0) {
            throw new IllegalArgumentException("duration <= 0: ".concat(String.valueOf(j)));
        }
        if (timeUnit == null) {
            throw new IllegalArgumentException("unit == null");
        }
        return mo13209a(System.nanoTime() + timeUnit.toNanos(j));
    }

    /* JADX INFO: renamed from: d_ */
    public C5058x mo13213d_() {
        this.f16663d = 0L;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C5058x mo13215f() {
        this.f16661a = false;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public void mo13216g() throws InterruptedIOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
        if (this.f16661a && this.f16662b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    /* JADX INFO: renamed from: a */
    private void m13260a(Object obj) throws InterruptedIOException {
        try {
            boolean zMo13211b_ = mo13211b_();
            long jMo13214e_ = mo13214e_();
            long jNanoTime = 0;
            if (!zMo13211b_ && jMo13214e_ == 0) {
                obj.wait();
                return;
            }
            long jNanoTime2 = System.nanoTime();
            if (zMo13211b_ && jMo13214e_ != 0) {
                jMo13214e_ = Math.min(jMo13214e_, mo13212c_() - jNanoTime2);
            } else if (zMo13211b_) {
                jMo13214e_ = mo13212c_() - jNanoTime2;
            }
            if (jMo13214e_ > 0) {
                long j = jMo13214e_ / C11367C.MICROS_PER_SECOND;
                obj.wait(j, (int) (jMo13214e_ - (C11367C.MICROS_PER_SECOND * j)));
                jNanoTime = System.nanoTime() - jNanoTime2;
            }
            if (jNanoTime >= jMo13214e_) {
                throw new InterruptedIOException("timeout");
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
    }
}
