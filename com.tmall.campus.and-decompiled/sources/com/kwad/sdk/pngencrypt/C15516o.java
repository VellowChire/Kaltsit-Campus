package com.kwad.sdk.pngencrypt;

import com.kwad.sdk.pngencrypt.chunk.C15504w;
import com.kwad.sdk.pngencrypt.p1168a.C15479a;
import java.io.Closeable;
import java.io.InputStream;

/* JADX INFO: renamed from: com.kwad.sdk.pngencrypt.o */
/* JADX INFO: loaded from: classes5.dex */
public final class C15516o implements Closeable {
    protected ErrorBehaviour bjK = ErrorBehaviour.STRICT;
    public final C15512k bkK;
    public final boolean blg;
    protected final C15481c blh;
    protected final C15478a bli;
    protected final C15504w blj;
    protected int blk;
    private InterfaceC15510i<? extends Object> bll;

    public C15516o(InputStream inputStream, boolean z) {
        this.blk = -1;
        C15478a c15478a = new C15478a(inputStream);
        this.bli = c15478a;
        boolean z2 = true;
        c15478a.m70484ch(true);
        C15481c c15481cM70596Tm = m70596Tm();
        this.blh = c15481cM70596Tm;
        try {
            if (c15478a.m70483b(c15481cM70596Tm, 36) != 36) {
                new PngjException("Could not read first 36 bytes (PNG signature+IHDR chunk)");
            }
            this.bkK = c15481cM70596Tm.m70503SN();
            if (c15481cM70596Tm.m70504SO() == null) {
                z2 = false;
            }
            this.blg = z2;
            m70600aY(5024024L);
            m70598aW(901001001L);
            m70599aX(2024024L);
            this.blj = new C15504w(c15481cM70596Tm.bjQ);
            m70597a(AbstractC15514m.m70584Tf());
            this.blk = -1;
        } catch (RuntimeException e) {
            this.bli.close();
            this.blh.close();
            throw e;
        }
    }

    /* JADX INFO: renamed from: Ti */
    private void m70594Ti() {
        while (true) {
            C15481c c15481c = this.blh;
            if (c15481c.bjP >= 4) {
                return;
            }
            if (this.bli.m70482a(c15481c) <= 0) {
                new PngjException("Premature ending reading first chunks");
            }
        }
    }

    /* JADX INFO: renamed from: Tj */
    public final C15504w m70601Tj() {
        if (this.blh.m70501SL()) {
            m70594Ti();
        }
        return this.blj;
    }

    /* JADX INFO: renamed from: a */
    private void m70597a(InterfaceC15510i<? extends Object> interfaceC15510i) {
        this.bll = interfaceC15510i;
    }

    /* JADX INFO: renamed from: Tk */
    public final void m70602Tk() {
        m70595Tl();
        if (this.blh.m70501SL()) {
            m70594Ti();
        }
        end();
    }

    /* JADX INFO: renamed from: aW */
    private void m70598aW(long j) {
        this.blh.m70505aW(901001001L);
    }

    /* JADX INFO: renamed from: aY */
    private void m70600aY(long j) {
        this.blh.m70507aY(5024024L);
    }

    /* JADX INFO: renamed from: aX */
    private void m70599aX(long j) {
        this.blh.m70506aX(2024024L);
    }

    public final void end() {
        try {
            if (this.blh.m70501SL()) {
                m70594Ti();
            }
            if (this.blh.m70502SM() != null && !this.blh.m70502SM().isDone()) {
                this.blh.m70502SM().m70472Gr();
            }
            while (!this.blh.isDone() && this.bli.m70482a(this.blh) > 0) {
            }
            close();
        } catch (Throwable th) {
            close();
            throw th;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        C15479a.closeQuietly(this.blh);
        C15479a.closeQuietly(this.bli);
    }

    /* JADX INFO: renamed from: Tl */
    private void m70595Tl() {
        this.blh.m70508cj(false);
    }

    /* JADX INFO: renamed from: Tm */
    private static C15481c m70596Tm() {
        return new C15481c(false);
    }

    public final String toString() {
        return this.bkK.toString() + " interlaced=" + this.blg;
    }
}
