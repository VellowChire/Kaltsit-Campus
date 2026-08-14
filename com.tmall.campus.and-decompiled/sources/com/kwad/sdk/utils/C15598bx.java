package com.kwad.sdk.utils;

import android.os.SystemClock;

/* JADX INFO: renamed from: com.kwad.sdk.utils.bx */
/* JADX INFO: loaded from: classes5.dex */
public final class C15598bx {
    private long brs;
    private long brt;
    private boolean bru;

    public C15598bx() {
        reset();
    }

    public final void startTiming() {
        reset();
        this.bru = true;
        this.brt = SystemClock.elapsedRealtime();
    }

    private void reset() {
        this.brs = 0L;
        this.brt = -1L;
    }

    /* JADX INFO: renamed from: Xe */
    public final void m71272Xe() {
        if (this.bru && this.brt < 0) {
            this.brt = SystemClock.elapsedRealtime();
        }
    }

    /* JADX INFO: renamed from: Xf */
    public final void m71273Xf() {
        if (this.bru && this.brt > 0) {
            this.brs += SystemClock.elapsedRealtime() - this.brt;
            this.brt = -1L;
        }
    }

    /* JADX INFO: renamed from: Xg */
    public final long m71274Xg() {
        if (!this.bru) {
            return 0L;
        }
        this.bru = false;
        if (this.brt > 0) {
            this.brs += SystemClock.elapsedRealtime() - this.brt;
            this.brt = -1L;
        }
        return this.brs;
    }

    public final long getTime() {
        if (this.brt > 0) {
            return (this.brs + SystemClock.elapsedRealtime()) - this.brt;
        }
        return this.brs;
    }
}
