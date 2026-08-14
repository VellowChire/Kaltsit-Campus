package com.kwad.components.core.p1032q;

import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.kwad.components.core.q.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13934c extends InputStream {
    private int akA;
    private volatile float akC;
    private volatile long akD;
    private InputStream akz;
    private int akw = -1;
    private int akx = 10000;
    private long aky = -1;
    private long akB = -1;
    private int akE = 20480;

    public C13934c(@NonNull InputStream inputStream, int i) {
        i = i < 20480 ? 20480 : i;
        this.akz = inputStream;
        this.akC = i / 1000.0f;
    }

    /* JADX INFO: renamed from: wj */
    public final long m64597wj() {
        return this.akD;
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (this.akB <= 0) {
            this.akB = System.currentTimeMillis();
        }
        this.akA++;
        if (!C13933b.aku || !C13933b.akt) {
            return this.akz.read();
        }
        if (this.akw < 0) {
            m64595wk();
        }
        int i = this.akz.read();
        this.akw++;
        m64596wl();
        return i;
    }

    @Override // java.io.InputStream
    public final long skip(long j) {
        return this.akz.skip(j);
    }

    @Override // java.io.InputStream
    public final int available() {
        return this.akz.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.akz.close();
        C13933b.m64587a(this);
        this.akB = -1L;
    }

    @Override // java.io.InputStream
    public final synchronized void mark(int i) {
        this.akz.mark(i);
    }

    @Override // java.io.InputStream
    public final synchronized void reset() {
        this.akz.reset();
    }

    @Override // java.io.InputStream
    public final boolean markSupported() {
        return this.akz.markSupported();
    }

    /* JADX INFO: renamed from: wk */
    private void m64595wk() {
        this.akw = 0;
        this.aky = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: wl */
    private void m64596wl() {
        if (this.akw < this.akx) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - this.aky;
        float f = this.akw / this.akC;
        this.akD = m64594g(this.akA, jCurrentTimeMillis - this.akB);
        float f2 = j;
        if (f > f2) {
            m64593T((long) (f - f2));
        }
        m64595wk();
    }

    /* JADX INFO: renamed from: g */
    private static long m64594g(long j, long j2) {
        if (j <= 0) {
            return 0L;
        }
        if (j2 <= 0) {
            return -1L;
        }
        return j / j2;
    }

    @WorkerThread
    /* JADX INFO: renamed from: T */
    private static void m64593T(long j) {
        try {
            Thread.sleep(j);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
