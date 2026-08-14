package com.taobao.monitor.procedure;

/* JADX INFO: loaded from: classes6.dex */
public class BackCalculateResult {
    public final float coverageRate;
    public final long fspTimestamp;

    public BackCalculateResult(long j, float f) {
        this.fspTimestamp = j;
        this.coverageRate = f;
    }

    public long getFspTimestamp() {
        return this.fspTimestamp;
    }

    public float getCoverageRate() {
        return this.coverageRate;
    }
}
