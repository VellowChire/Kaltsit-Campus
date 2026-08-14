package com.kwad.components.core.video;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.video.p1127a.p1128a.C15169a;

/* JADX INFO: renamed from: com.kwad.components.core.video.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C14009j {
    private volatile boolean anQ;
    private long anR;
    private a anS = new a();

    /* JADX INFO: renamed from: com.kwad.components.core.video.j$a */
    public static class a {
        private long anT = 0;
        private int anU = 0;

        public final void accumulate(long j) {
            this.anT += j;
            this.anU++;
        }

        /* JADX INFO: renamed from: xV */
        public final int m64911xV() {
            return this.anU;
        }

        /* JADX INFO: renamed from: xW */
        public final long m64912xW() {
            return this.anT;
        }

        public final void reset() {
            this.anT = 0L;
            this.anU = 0;
        }
    }

    /* JADX INFO: renamed from: xQ */
    public final void m64906xQ() {
        if (this.anQ) {
            return;
        }
        this.anQ = true;
        this.anR = SystemClock.elapsedRealtime();
        C15169a.m69272fs("videoStartBlock");
    }

    /* JADX INFO: renamed from: xR */
    public final void m64907xR() {
        if (this.anQ) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.anR;
            this.anS.accumulate(jElapsedRealtime);
            this.anQ = false;
            C15169a.m69272fs("videoEndBlock");
            C15169a.m69272fs("videoBlockTime_" + jElapsedRealtime);
        }
    }

    /* JADX INFO: renamed from: xS */
    public final boolean m64908xS() {
        return this.anQ;
    }

    @NonNull
    /* JADX INFO: renamed from: xT */
    public final a m64909xT() {
        if (this.anQ) {
            this.anS.accumulate(SystemClock.elapsedRealtime() - this.anR);
            this.anQ = false;
        }
        return this.anS;
    }

    /* JADX INFO: renamed from: xU */
    public final long m64910xU() {
        return this.anR;
    }

    public final void reset() {
        this.anQ = false;
        this.anR = 0L;
        this.anS.reset();
    }
}
