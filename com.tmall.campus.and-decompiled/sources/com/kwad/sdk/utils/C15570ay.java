package com.kwad.sdk.utils;

import android.content.Context;
import android.os.PowerManager;
import android.os.SystemClock;

/* JADX INFO: renamed from: com.kwad.sdk.utils.ay */
/* JADX INFO: loaded from: classes5.dex */
public final class C15570ay {
    private static volatile C15570ay bpT = new C15570ay();
    private volatile boolean bpU;
    private volatile long bpV = 0;
    private volatile PowerManager bpW;

    /* JADX INFO: renamed from: VX */
    public static C15570ay m71058VX() {
        return bpT;
    }

    /* JADX INFO: renamed from: dL */
    public final boolean m71059dL(Context context) {
        if (this.bpV > 0 && SystemClock.elapsedRealtime() - this.bpV < 600) {
            return this.bpU;
        }
        if (this.bpW == null && context != null) {
            synchronized (this) {
                try {
                    if (this.bpW == null) {
                        this.bpW = (PowerManager) context.getApplicationContext().getSystemService("power");
                    }
                } finally {
                }
            }
        }
        this.bpU = this.bpW != null ? this.bpW.isInteractive() : false;
        this.bpV = SystemClock.elapsedRealtime();
        return this.bpU;
    }
}
